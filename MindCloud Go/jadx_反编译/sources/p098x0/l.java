package p098x0;

import X.AbstractC0126a;
import X.C0134i;
import X.G;
import X.RunnableC0133h;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class l extends HandlerThread implements Handler.Callback {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public RunnableC0133h f9167k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Handler f9168l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Error f9169m;
    public RuntimeException n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public m f9170o;

    public final void a(int i4) throws C0134i {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        this.f9167k.getClass();
        RunnableC0133h runnableC0133h = this.f9167k;
        int[] iArr = runnableC0133h.f2767l;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        AbstractC0126a.c("eglGetDisplay failed", eGLDisplayEglGetDisplay != null);
        int[] iArr2 = new int[2];
        AbstractC0126a.c("eglInitialize failed", EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr2, 0, iArr2, 1));
        runnableC0133h.f2768m = eGLDisplayEglGetDisplay;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr3 = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, RunnableC0133h.f2765q, 0, eGLConfigArr, 0, 1, iArr3, 0);
        boolean z4 = zEglChooseConfig && iArr3[0] > 0 && eGLConfigArr[0] != null;
        Object[] objArr = {Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr3[0]), eGLConfigArr[0]};
        String str = G.f2730a;
        AbstractC0126a.c(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", objArr), z4);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(runnableC0133h.f2768m, eGLConfig, EGL14.EGL_NO_CONTEXT, i4 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        AbstractC0126a.c("eglCreateContext failed", eGLContextEglCreateContext != null);
        runnableC0133h.n = eGLContextEglCreateContext;
        EGLDisplay eGLDisplay = runnableC0133h.f2768m;
        if (i4 == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i4 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            AbstractC0126a.c("eglCreatePbufferSurface failed", eGLSurfaceEglCreatePbufferSurface != null);
        }
        AbstractC0126a.c("eglMakeCurrent failed", EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext));
        runnableC0133h.f2769o = eGLSurfaceEglCreatePbufferSurface;
        GLES20.glGenTextures(1, iArr, 0);
        AbstractC0126a.b();
        SurfaceTexture surfaceTexture = new SurfaceTexture(iArr[0]);
        runnableC0133h.f2770p = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(runnableC0133h);
        SurfaceTexture surfaceTexture2 = this.f9167k.f2770p;
        surfaceTexture2.getClass();
        this.f9170o = new m(this, surfaceTexture2, i4 != 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        this.f9167k.getClass();
        RunnableC0133h runnableC0133h = this.f9167k;
        runnableC0133h.f2766k.removeCallbacks(runnableC0133h);
        try {
            SurfaceTexture surfaceTexture = runnableC0133h.f2770p;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, runnableC0133h.f2767l, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = runnableC0133h.f2768m;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = runnableC0133h.f2768m;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = runnableC0133h.f2769o;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(runnableC0133h.f2768m, runnableC0133h.f2769o);
            }
            EGLContext eGLContext = runnableC0133h.n;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(runnableC0133h.f2768m, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay3 = runnableC0133h.f2768m;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(runnableC0133h.f2768m);
            }
            runnableC0133h.f2768m = null;
            runnableC0133h.n = null;
            runnableC0133h.f2769o = null;
            runnableC0133h.f2770p = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i4 = message.what;
        try {
            if (i4 == 1) {
                try {
                    a(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                    return true;
                } catch (C0134i e5) {
                    AbstractC0126a.f("PlaceholderSurface", "Failed to initialize placeholder surface", e5);
                    this.n = new IllegalStateException(e5);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e6) {
                    AbstractC0126a.f("PlaceholderSurface", "Failed to initialize placeholder surface", e6);
                    this.f9169m = e6;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e7) {
                    AbstractC0126a.f("PlaceholderSurface", "Failed to initialize placeholder surface", e7);
                    this.n = e7;
                    synchronized (this) {
                        notify();
                    }
                }
            } else if (i4 == 2) {
                try {
                    b();
                    quit();
                    return true;
                } catch (Throwable th) {
                    try {
                        AbstractC0126a.f("PlaceholderSurface", "Failed to release placeholder surface", th);
                        return true;
                    } finally {
                        quit();
                    }
                }
            }
            return true;
        } catch (Throwable th2) {
            synchronized (this) {
                notify();
                throw th2;
            }
        }
    }
}
