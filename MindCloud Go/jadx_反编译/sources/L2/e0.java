package L2;

import android.content.Context;
import android.opengl.GLSurfaceView;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends GLSurfaceView {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1075k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1076l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1077m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(Context context) {
        super(context);
        K3.i.e(context, "context");
        setEGLContextClientVersion(2);
        setPreserveEGLContextOnPause(true);
        setRenderer(new c0(this, 1));
        setRenderMode(1);
    }
}
