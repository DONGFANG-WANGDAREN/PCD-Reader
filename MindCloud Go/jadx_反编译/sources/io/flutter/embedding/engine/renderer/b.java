package io.flutter.embedding.engine.renderer;

import io.flutter.view.y;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6217k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ y f6218l;

    public /* synthetic */ b(y yVar, int i4) {
        this.f6217k = i4;
        this.f6218l = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6217k) {
            case 0:
                ((FlutterRenderer$ImageReaderSurfaceProducer) this.f6218l).lambda$dequeueImage$0();
                break;
            default:
                ((g) this.f6218l).getClass();
                break;
        }
    }
}
