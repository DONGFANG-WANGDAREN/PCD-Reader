package p098x0;

import U.e0;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import io.sentry.android.core.m;
import p006b0.G;
import p015d0.o;

/* JADX INFO: loaded from: classes.dex */
public final class g implements C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f9115b;

    public g(k kVar) {
        this.f9115b = kVar;
    }

    @Override // p098x0.C
    public final void b() {
        k kVar = this.f9115b;
        Surface surface = kVar.i1;
        if (surface != null) {
            o oVar = kVar.f9138T0;
            Handler handler = oVar.f4865a;
            if (handler != null) {
                handler.post(new m(oVar, surface, SystemClock.elapsedRealtime(), 2));
            }
            kVar.f9153l1 = true;
        }
    }

    @Override // p098x0.C
    public final void c() {
        k kVar = this.f9115b;
        if (kVar.i1 != null) {
            kVar.R0(0, 1);
        }
    }

    @Override // p098x0.C
    public final void d() {
        G g = this.f9115b.f7213S;
        if (g != null) {
            g.a();
        }
    }

    @Override // p098x0.C
    public final void a(e0 e0Var) {
    }
}
