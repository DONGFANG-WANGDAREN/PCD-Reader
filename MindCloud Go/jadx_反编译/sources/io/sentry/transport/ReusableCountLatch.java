package io.sentry.transport;

import A2.j;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.AbstractQueuedSynchronizer;

/* JADX INFO: loaded from: classes.dex */
public final class ReusableCountLatch {
    private final Sync sync;

    public static final class Sync extends AbstractQueuedSynchronizer {
        private static final long serialVersionUID = 5970133580157457018L;

        public Sync(int i4) {
            setState(i4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void decrement() {
            releaseShared(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getCount() {
            return getState();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void increment() {
            int state;
            do {
                state = getState();
            } while (!compareAndSetState(state, state + 1));
        }

        @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
        public int tryAcquireShared(int i4) {
            return getState() == 0 ? 1 : -1;
        }

        @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
        public boolean tryReleaseShared(int i4) {
            int state;
            int i5;
            do {
                state = getState();
                if (state == 0) {
                    return false;
                }
                i5 = state - 1;
            } while (!compareAndSetState(state, i5));
            return i5 == 0;
        }
    }

    public ReusableCountLatch(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(j.j("negative initial count '", i4, "' is not allowed"));
        }
        this.sync = new Sync(i4);
    }

    public void decrement() {
        this.sync.decrement();
    }

    public int getCount() {
        return this.sync.getCount();
    }

    public void increment() {
        this.sync.increment();
    }

    public void waitTillZero() throws InterruptedException {
        this.sync.acquireSharedInterruptibly(1);
    }

    public boolean waitTillZero(long j4, TimeUnit timeUnit) {
        return this.sync.tryAcquireSharedNanos(1, timeUnit.toNanos(j4));
    }

    public ReusableCountLatch() {
        this(0);
    }
}
