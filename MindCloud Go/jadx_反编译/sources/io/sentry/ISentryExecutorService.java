package io.sentry;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public interface ISentryExecutorService {
    void close(long j4);

    boolean isClosed();

    void prewarm();

    Future<?> schedule(Runnable runnable, long j4);

    Future<?> submit(Runnable runnable);

    <T> Future<T> submit(Callable<T> callable);
}
