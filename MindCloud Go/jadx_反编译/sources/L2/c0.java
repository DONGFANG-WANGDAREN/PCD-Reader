package L2;

import android.opengl.GLSurfaceView;
import com.mindcloudgo.go.McgNative;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements GLSurfaceView.Renderer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GLSurfaceView f1051b;

    public /* synthetic */ c0(GLSurfaceView gLSurfaceView, int i4) {
        this.f1050a = i4;
        this.f1051b = gLSurfaceView;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        switch (this.f1050a) {
            case 0:
                if (((d0) this.f1051b).f1062m && !((d0) this.f1051b).n) {
                    McgNative.nativeRenderFrame();
                }
                d0 d0Var = (d0) this.f1051b;
                synchronized (d0Var.f1058D) {
                    try {
                        if (d0Var.f1063o && (d0Var.f1065q || d0Var.f1057C)) {
                            d0.a(d0Var);
                            if (!d0Var.f1065q) {
                                d0Var.f1057C = false;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                if (((e0) this.f1051b).f1077m) {
                    McgNative.nativeRenderVideoFrame();
                    return;
                }
                return;
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i4, int i5) {
        switch (this.f1050a) {
            case 0:
                if (i4 > 0 && i5 > 0) {
                    d0 d0Var = (d0) this.f1051b;
                    d0Var.f1060k = i4;
                    d0Var.f1061l = i5;
                    if (!d0Var.f1062m) {
                        McgNative.nativeInitRenderer(i4, i5);
                        ((d0) this.f1051b).f1062m = true;
                    } else {
                        McgNative.nativeResize(i4, i5);
                    }
                    break;
                }
                break;
            default:
                e0 e0Var = (e0) this.f1051b;
                e0Var.f1075k = i4;
                e0Var.f1076l = i5;
                if (!e0Var.f1077m) {
                    McgNative.nativeInitVideoViewer(i4, i5);
                    e0Var.f1077m = true;
                } else {
                    McgNative.nativeResizeVideoViewer(i4, i5);
                }
                break;
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        int i4;
        switch (this.f1050a) {
            case 0:
                McgNative.nativeInitRenderer(Math.max(1, ((d0) this.f1051b).getWidth()), Math.max(1, ((d0) this.f1051b).getHeight()));
                ((d0) this.f1051b).f1062m = true;
                break;
            default:
                e0 e0Var = (e0) this.f1051b;
                int i5 = e0Var.f1075k;
                if (i5 > 0 && (i4 = e0Var.f1076l) > 0) {
                    McgNative.nativeInitVideoViewer(i5, i4);
                    e0Var.f1077m = true;
                    break;
                }
                break;
        }
    }
}
