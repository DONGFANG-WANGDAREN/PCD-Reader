package L2;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import p006b0.InterfaceC0180o;

/* JADX INFO: renamed from: L2.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0056g implements io.flutter.plugin.platform.g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1081k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f1082l;

    public C0056g(Context context) {
        K3.i.e(context, "context");
        this.f1082l = new e0(context);
    }

    @Override // io.flutter.plugin.platform.g
    public final void a() {
        switch (this.f1081k) {
            case 0:
                ((TextureViewSurfaceTextureListenerC0060k) this.f1082l).c();
                break;
            case 1:
                ((e0) this.f1082l).onPause();
                break;
            case 2:
                ((SurfaceView) this.f1082l).getHolder().getSurface().release();
                break;
        }
    }

    @Override // io.flutter.plugin.platform.g
    public final View getView() {
        switch (this.f1081k) {
            case 0:
                return (TextureViewSurfaceTextureListenerC0060k) this.f1082l;
            case 1:
                return (e0) this.f1082l;
            case 2:
                return (SurfaceView) this.f1082l;
            default:
                return (View) this.f1082l;
        }
    }

    public C0056g(Context context, InterfaceC0180o interfaceC0180o) {
        SurfaceView surfaceView = new SurfaceView(context);
        this.f1082l = surfaceView;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 == 28) {
            surfaceView.getHolder().addCallback(new p080s3.a(interfaceC0180o));
            return;
        }
        if (i4 <= 25) {
            surfaceView.setZOrderMediaOverlay(true);
        }
        p006b0.E e5 = (p006b0.E) interfaceC0180o;
        e5.N();
        SurfaceHolder holder = surfaceView.getHolder();
        e5.N();
        if (holder == null) {
            e5.N();
            e5.E();
            e5.G(null);
            e5.C(0, 0);
            return;
        }
        e5.E();
        e5.f3974W = true;
        e5.f3973V = holder;
        holder.addCallback(e5.x);
        Surface surface = holder.getSurface();
        if (surface != null && surface.isValid()) {
            e5.G(surface);
            Rect surfaceFrame = holder.getSurfaceFrame();
            e5.C(surfaceFrame.width(), surfaceFrame.height());
        } else {
            e5.G(null);
            e5.C(0, 0);
        }
    }

    public C0056g(View view) {
        this.f1082l = view;
    }

    public C0056g(Context context, int i4, String str, h3.p pVar) {
        K3.i.e(context, "context");
        K3.i.e(pVar, "statsChannel");
        this.f1082l = new TextureViewSurfaceTextureListenerC0060k(context, i4, str, pVar);
    }

    private final void b() {
    }
}
