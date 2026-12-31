package X;

import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;

/* JADX INFO: renamed from: X.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0133h implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f2765q = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Handler f2766k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int[] f2767l = new int[1];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public EGLDisplay f2768m;
    public EGLContext n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public EGLSurface f2769o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public SurfaceTexture f2770p;

    public RunnableC0133h(Handler handler) {
        this.f2766k = handler;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f2766k.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceTexture surfaceTexture = this.f2770p;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }
}
