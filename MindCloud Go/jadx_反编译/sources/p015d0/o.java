package p015d0;

import G2.b;
import U.e0;
import android.os.Handler;
import io.sentry.android.ndk.a;
import p006b0.C0168c;
import p006b0.SurfaceHolderCallbackC0190z;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f4865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SurfaceHolderCallbackC0190z f4866b;

    public o(Handler handler, SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z, int i4) {
        switch (i4) {
            case 1:
                if (surfaceHolderCallbackC0190z != null) {
                    handler.getClass();
                } else {
                    handler = null;
                }
                this.f4865a = handler;
                this.f4866b = surfaceHolderCallbackC0190z;
                break;
            default:
                this.f4865a = handler;
                this.f4866b = surfaceHolderCallbackC0190z;
                break;
        }
    }

    public void a(C0168c c0168c) {
        synchronized (c0168c) {
        }
        Handler handler = this.f4865a;
        if (handler != null) {
            handler.post(new b(23, this, c0168c));
        }
    }

    public void b(e0 e0Var) {
        Handler handler = this.f4865a;
        if (handler != null) {
            handler.post(new a(25, this, e0Var));
        }
    }
}
