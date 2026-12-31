package p053n0;

import C1.i;
import U.A;
import U.B;
import U.C0098x;
import U.T;
import X.G;
import Z.z;
import android.net.Uri;
import java.util.ArrayList;
import javax.net.SocketFactory;
import k2.a;
import p030g3.n;
import p072r0.AbstractC0314a;
import p072r0.InterfaceC0338z;
import p072r0.g0;

/* JADX INFO: loaded from: classes.dex */
public final class v extends AbstractC0314a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final InterfaceC0283d f7486r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f7487s = "AndroidXMedia3/1.9.2";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Uri f7488t;
    public final SocketFactory u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f7489v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f7490w;
    public boolean x;
    public boolean y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public A f7491z;

    static {
        B.a("media3.exoplayer.rtsp");
    }

    public v(A a4, InterfaceC0283d interfaceC0283d, SocketFactory socketFactory) {
        this.f7491z = a4;
        this.f7486r = interfaceC0283d;
        C0098x c0098x = a4.f2026b;
        c0098x.getClass();
        Uri uri = c0098x.f2288a;
        String scheme = uri.getScheme();
        if (scheme != null && a.p("rtspt", scheme)) {
            uri = Uri.parse("rtsp" + uri.toString().substring(5));
        }
        this.f7488t = uri;
        this.u = socketFactory;
        this.f7489v = -9223372036854775807L;
        this.y = true;
    }

    @Override // p072r0.AbstractC0314a
    public final InterfaceC0338z b(p072r0.B b5, i iVar, long j4) {
        return new s(iVar, this.f7486r, this.f7488t, new n(17, this), this.f7487s, this.u);
    }

    @Override // p072r0.AbstractC0314a
    public final synchronized A k() {
        return this.f7491z;
    }

    @Override // p072r0.AbstractC0314a
    public final void o(z zVar) {
        x();
    }

    @Override // p072r0.AbstractC0314a
    public final void q(InterfaceC0338z interfaceC0338z) {
        s sVar = (s) interfaceC0338z;
        ArrayList arrayList = sVar.f7476o;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            r rVar = (r) arrayList.get(i4);
            if (!rVar.f7465e) {
                rVar.f7463b.e(null);
                rVar.f7464c.D();
                rVar.f7465e = true;
            }
        }
        G.h(sVar.n);
        sVar.f7468B = true;
    }

    @Override // p072r0.AbstractC0314a
    public final synchronized void v(A a4) {
        this.f7491z = a4;
    }

    public final void x() {
        T g0Var = new g0(this.f7489v, this.f7490w, this.x, k());
        if (this.y) {
            g0Var = new t(g0Var, 0);
        }
        p(g0Var);
    }

    @Override // p072r0.AbstractC0314a
    public final void m() {
    }

    @Override // p072r0.AbstractC0314a
    public final void s() {
    }
}
