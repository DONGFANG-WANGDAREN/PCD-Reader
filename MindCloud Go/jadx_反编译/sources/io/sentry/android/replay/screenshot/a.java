package io.sentry.android.replay.screenshot;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6651k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ CanvasStrategy f6652l;

    public /* synthetic */ a(CanvasStrategy canvasStrategy, int i4) {
        this.f6651k = i4;
        this.f6652l = canvasStrategy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6651k) {
            case 0:
                CanvasStrategy.pictureRenderTask$lambda$3(this.f6652l);
                break;
            default:
                CanvasStrategy.close$lambda$6(this.f6652l);
                break;
        }
    }
}
