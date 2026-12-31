package io.sentry.logger;

import L2.b0;
import io.sentry.DataCategory;
import io.sentry.ISentryClient;
import io.sentry.ISentryExecutorService;
import io.sentry.ISentryLifecycleToken;
import io.sentry.SentryExecutorService;
import io.sentry.SentryLevel;
import io.sentry.SentryLogEvent;
import io.sentry.SentryLogEvents;
import io.sentry.SentryOptions;
import io.sentry.clientreport.DiscardReason;
import io.sentry.clientreport.IClientReportRecorder;
import io.sentry.transport.ReusableCountLatch;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.JsonSerializationUtils;
import java.util.ArrayList;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class LoggerBatchProcessor implements ILoggerBatchProcessor {
    public static final int FLUSH_AFTER_MS = 5000;
    public static final int MAX_BATCH_SIZE = 100;
    public static final int MAX_QUEUE_SIZE = 1000;
    private final ISentryClient client;
    private final ISentryExecutorService executorService;
    private volatile boolean hasScheduled;
    private volatile boolean isShuttingDown;
    protected final SentryOptions options;
    private final ReusableCountLatch pendingCount;
    private final Queue<SentryLogEvent> queue;
    private final AutoClosableReentrantLock scheduleLock;
    private volatile Future<?> scheduledFlush;

    public class BatchRunnable implements Runnable {
        private BatchRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LoggerBatchProcessor.this.flush();
        }
    }

    public LoggerBatchProcessor(SentryOptions sentryOptions, ISentryClient iSentryClient) {
        this(sentryOptions, iSentryClient, new SentryExecutorService(sentryOptions));
    }

    private void flushBatch() {
        ArrayList arrayList = new ArrayList(100);
        do {
            SentryLogEvent sentryLogEventPoll = this.queue.poll();
            if (sentryLogEventPoll != null) {
                arrayList.add(sentryLogEventPoll);
            }
            if (this.queue.isEmpty()) {
                break;
            }
        } while (arrayList.size() < 100);
        if (arrayList.isEmpty()) {
            return;
        }
        this.client.captureBatchedLogEvents(new SentryLogEvents(arrayList));
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            this.pendingCount.decrement();
        }
    }

    private void flushInternal() {
        do {
            flushBatch();
        } while (this.queue.size() >= 100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$close$0() {
        this.executorService.close(this.options.getShutdownTimeoutMillis());
    }

    private void maybeSchedule(boolean z4, boolean z5) {
        if (!this.hasScheduled || z4) {
            ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.scheduleLock.acquire();
            try {
                Future<?> future = this.scheduledFlush;
                if (z4 || future == null || future.isDone() || future.isCancelled()) {
                    this.hasScheduled = true;
                    try {
                        this.scheduledFlush = this.executorService.schedule(new BatchRunnable(), z5 ? 0 : 5000);
                    } catch (RejectedExecutionException e5) {
                        this.hasScheduled = false;
                        this.options.getLogger().log(SentryLevel.WARNING, "Logs batch processor flush task rejected", e5);
                    }
                }
                if (iSentryLifecycleTokenAcquire != null) {
                    iSentryLifecycleTokenAcquire.close();
                }
            } catch (Throwable th) {
                if (iSentryLifecycleTokenAcquire != null) {
                    try {
                        iSentryLifecycleTokenAcquire.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    @Override // io.sentry.logger.ILoggerBatchProcessor
    public void add(SentryLogEvent sentryLogEvent) {
        if (this.isShuttingDown) {
            return;
        }
        if (this.pendingCount.getCount() < 1000) {
            this.pendingCount.increment();
            this.queue.offer(sentryLogEvent);
            maybeSchedule(false, false);
        } else {
            IClientReportRecorder clientReportRecorder = this.options.getClientReportRecorder();
            DiscardReason discardReason = DiscardReason.QUEUE_OVERFLOW;
            clientReportRecorder.recordLostEvent(discardReason, DataCategory.LogItem);
            this.options.getClientReportRecorder().recordLostEvent(discardReason, DataCategory.LogByte, JsonSerializationUtils.byteSizeOf(this.options.getSerializer(), this.options.getLogger(), sentryLogEvent));
        }
    }

    @Override // io.sentry.logger.ILoggerBatchProcessor
    public void close(boolean z4) {
        this.isShuttingDown = true;
        if (z4) {
            maybeSchedule(true, true);
            this.executorService.submit(new b0(24, this));
        } else {
            this.executorService.close(this.options.getShutdownTimeoutMillis());
            while (!this.queue.isEmpty()) {
                flushBatch();
            }
        }
    }

    @Override // io.sentry.logger.ILoggerBatchProcessor
    public void flush(long j4) {
        maybeSchedule(true, true);
        try {
            this.pendingCount.waitTillZero(j4, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e5) {
            this.options.getLogger().log(SentryLevel.ERROR, "Failed to flush log events", e5);
            Thread.currentThread().interrupt();
        }
    }

    public LoggerBatchProcessor(SentryOptions sentryOptions, ISentryClient iSentryClient, ISentryExecutorService iSentryExecutorService) {
        this.scheduleLock = new AutoClosableReentrantLock();
        this.hasScheduled = false;
        this.isShuttingDown = false;
        this.pendingCount = new ReusableCountLatch();
        this.options = sentryOptions;
        this.client = iSentryClient;
        this.queue = new ConcurrentLinkedQueue();
        this.executorService = iSentryExecutorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void flush() {
        flushInternal();
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.scheduleLock.acquire();
        try {
            if (!this.queue.isEmpty()) {
                maybeSchedule(true, false);
            } else {
                this.hasScheduled = false;
            }
            if (iSentryLifecycleTokenAcquire != null) {
                iSentryLifecycleTokenAcquire.close();
            }
        } catch (Throwable th) {
            if (iSentryLifecycleTokenAcquire != null) {
                try {
                    iSentryLifecycleTokenAcquire.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
