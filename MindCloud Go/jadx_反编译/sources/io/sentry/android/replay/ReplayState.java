package io.sentry.android.replay;

/* JADX INFO: loaded from: classes.dex */
public enum ReplayState {
    INITIAL,
    STARTED,
    RESUMED,
    PAUSED,
    STOPPED,
    CLOSED;

    private static final /* synthetic */ C3.a $ENTRIES = d4.a.p(values());

    public static C3.a getEntries() {
        return $ENTRIES;
    }
}
