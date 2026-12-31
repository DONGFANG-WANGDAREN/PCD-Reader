package io.sentry.flutter;

/* JADX INFO: loaded from: classes.dex */
public interface ReplayRecorderCallbacks {
    void replayConfigChanged(int i4, int i5, int i6);

    void replayPaused();

    void replayReset();

    void replayResumed();

    void replayStarted(String str, boolean z4);

    void replayStopped();
}
