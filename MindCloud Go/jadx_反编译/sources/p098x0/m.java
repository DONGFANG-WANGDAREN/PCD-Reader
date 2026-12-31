package p098x0;

import X.AbstractC0126a;
import X.C0134i;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public final class m extends Surface {
    public static int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f9171o;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f9172k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final l f9173l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9174m;

    public m(l lVar, SurfaceTexture surfaceTexture, boolean z4) {
        super(surfaceTexture);
        this.f9173l = lVar;
        this.f9172k = z4;
    }

    public static int a(Context context) {
        try {
            int i4 = Build.VERSION.SDK_INT;
            if (((i4 >= 26 || !("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL))) && (i4 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance"))) ? AbstractC0126a.l("EGL_EXT_protected_content") : false) {
                return AbstractC0126a.l("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (C0134i e5) {
            AbstractC0126a.e("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e5.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        try {
            if (!f9171o) {
                n = a(context);
                f9171o = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return n != 0;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.f9173l) {
            try {
                if (!this.f9174m) {
                    l lVar = this.f9173l;
                    lVar.f9168l.getClass();
                    lVar.f9168l.sendEmptyMessage(2);
                    this.f9174m = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
