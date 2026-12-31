package p080s3;

import F0.e;
import U.N;
import android.view.Surface;
import android.view.SurfaceHolder;
import p006b0.E;
import p006b0.InterfaceC0180o;

/* JADX INFO: loaded from: classes.dex */
public final class a implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0180o f8492k;

    public a(InterfaceC0180o interfaceC0180o) {
        this.f8492k = interfaceC0180o;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        Surface surface = surfaceHolder.getSurface();
        N n = this.f8492k;
        ((E) n).H(surface);
        e eVar = (e) n;
        eVar.getClass();
        eVar.i(1L, ((E) eVar).o());
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        ((E) this.f8492k).H(null);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i4, int i5, int i6) {
    }
}
