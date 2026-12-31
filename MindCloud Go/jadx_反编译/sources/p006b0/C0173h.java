package p006b0;

import B2.b;
import O.m;
import T2.d;
import V.n;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import p000a.a;
import p015d0.C;
import p015d0.C0192b;
import p015d0.G;
import p015d0.H;
import p015d0.I;
import p015d0.x;
import p039j0.g;
import p082t0.e;
import p098x0.i;
import p098x0.k;

/* JADX INFO: renamed from: b0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0173h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f4238b;

    public C0173h(Context context) {
        this.f4237a = context;
        this.f4238b = new m(context, (byte) 0);
    }

    public final AbstractC0166a[] a(Handler handler, SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z, SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z2, SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z3, SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z4) {
        ArrayList arrayList = new ArrayList();
        Context context = this.f4237a;
        i iVar = new i(context);
        m mVar = this.f4238b;
        iVar.f9121c = mVar;
        iVar.d = 5000L;
        iVar.f9122e = handler;
        iVar.f9123f = surfaceHolderCallbackC0190z;
        iVar.g = 50;
        a.u(!iVar.f9120b);
        Handler handler2 = iVar.f9122e;
        a.u((handler2 == null && iVar.f9123f == null) || !(handler2 == null || iVar.f9123f == null));
        iVar.f9120b = true;
        arrayList.add(new k(iVar));
        C c5 = new C(context);
        a.u(!c5.d);
        c5.d = true;
        if (c5.f4709c == null) {
            c5.f4709c = new C1.i(new n[0]);
        }
        if (c5.f4711f == null) {
            if (c5.g == null) {
                c5.g = new d(context, 29);
            }
            if (c5.f4710e == null) {
                c5.f4710e = H.f4771a;
            }
            b bVar = new b(context);
            C0192b c0192b = context != null ? null : c5.f4708b;
            Context context2 = (Context) bVar.n;
            if (context2 == null) {
                bVar.f164o = c0192b;
            }
            d dVar = c5.g;
            bVar.f162l = dVar;
            bVar.f163m = c5.f4710e;
            if (dVar == null) {
                bVar.f162l = new d(context2, 29);
            }
            c5.f4711f = new x(bVar);
        } else {
            a.u(c5.g == null);
            a.u(c5.f4710e == null);
        }
        arrayList.add(new I(this.f4237a, mVar, handler, surfaceHolderCallbackC0190z2, new G(c5)));
        arrayList.add(new e(surfaceHolderCallbackC0190z3, handler.getLooper()));
        Looper looper = handler.getLooper();
        arrayList.add(new p046l0.b(surfaceHolderCallbackC0190z4, looper));
        arrayList.add(new p046l0.b(surfaceHolderCallbackC0190z4, looper));
        arrayList.add(new p101y0.a());
        arrayList.add(new g(new m(context, 1)));
        return (AbstractC0166a[]) arrayList.toArray(new AbstractC0166a[0]);
    }
}
