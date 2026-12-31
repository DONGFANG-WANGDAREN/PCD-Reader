package io.sentry.flutter;

import K3.f;
import K3.i;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class SafeReplayRecorderCallbacks implements ReplayRecorderCallbacks {
    public static final Companion Companion = new Companion(null);
    private static final AtomicInteger generationCounter = new AtomicInteger(0);
    private final ReplayRecorderCallbacks delegate;
    private final int generationSnapshot;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void bumpGeneration() {
            SafeReplayRecorderCallbacks.generationCounter.incrementAndGet();
        }

        public final int currentGeneration() {
            return SafeReplayRecorderCallbacks.generationCounter.get();
        }

        private Companion() {
        }
    }

    public SafeReplayRecorderCallbacks(ReplayRecorderCallbacks replayRecorderCallbacks) {
        i.e(replayRecorderCallbacks, "delegate");
        this.delegate = replayRecorderCallbacks;
        this.generationSnapshot = Companion.currentGeneration();
    }

    private final void guard(J3.a aVar) {
        if (this.generationSnapshot != Companion.currentGeneration()) {
            return;
        }
        try {
            aVar.invoke();
        } catch (Throwable th) {
            Log.w("Sentry", "Replay recorder callback failed", th);
        }
    }

    @Override // io.sentry.flutter.ReplayRecorderCallbacks
    public void replayConfigChanged(int i4, int i5, int i6) {
        if (this.generationSnapshot == Companion.currentGeneration()) {
            try {
                this.delegate.replayConfigChanged(i4, i5, i6);
            } catch (Throwable th) {
                Log.w("Sentry", "Replay recorder callback failed", th);
            }
        }
    }

    @Override // io.sentry.flutter.ReplayRecorderCallbacks
    public void replayPaused() {
        if (this.generationSnapshot == Companion.currentGeneration()) {
            try {
                this.delegate.replayPaused();
            } catch (Throwable th) {
                Log.w("Sentry", "Replay recorder callback failed", th);
            }
        }
    }

    @Override // io.sentry.flutter.ReplayRecorderCallbacks
    public void replayReset() {
        if (this.generationSnapshot == Companion.currentGeneration()) {
            try {
                this.delegate.replayReset();
            } catch (Throwable th) {
                Log.w("Sentry", "Replay recorder callback failed", th);
            }
        }
    }

    @Override // io.sentry.flutter.ReplayRecorderCallbacks
    public void replayResumed() {
        if (this.generationSnapshot == Companion.currentGeneration()) {
            try {
                this.delegate.replayResumed();
            } catch (Throwable th) {
                Log.w("Sentry", "Replay recorder callback failed", th);
            }
        }
    }

    @Override // io.sentry.flutter.ReplayRecorderCallbacks
    public void replayStarted(String str, boolean z4) {
        i.e(str, "replayId");
        if (this.generationSnapshot == Companion.currentGeneration()) {
            try {
                this.delegate.replayStarted(str, z4);
            } catch (Throwable th) {
                Log.w("Sentry", "Replay recorder callback failed", th);
            }
        }
    }

    @Override // io.sentry.flutter.ReplayRecorderCallbacks
    public void replayStopped() {
        if (this.generationSnapshot == Companion.currentGeneration()) {
            try {
                this.delegate.replayStopped();
            } catch (Throwable th) {
                Log.w("Sentry", "Replay recorder callback failed", th);
            }
        }
    }
}
