package io.sentry.flutter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6669k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ SentryFlutterReplayRecorder f6670l;

    public /* synthetic */ a(SentryFlutterReplayRecorder sentryFlutterReplayRecorder, int i4) {
        this.f6669k = i4;
        this.f6670l = sentryFlutterReplayRecorder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6669k) {
            case 0:
                SentryFlutterReplayRecorder.start$lambda$0(this.f6670l);
                break;
            case 1:
                SentryFlutterReplayRecorder.pause$lambda$0(this.f6670l);
                break;
            case 2:
                SentryFlutterReplayRecorder.stop$lambda$0(this.f6670l);
                break;
            case 3:
                SentryFlutterReplayRecorder.resume$lambda$0(this.f6670l);
                break;
            default:
                SentryFlutterReplayRecorder.reset$lambda$0(this.f6670l);
                break;
        }
    }
}
