package p020e0;

import C1.i;
import I0.a;
import T2.d;
import U.C0091p;
import U.H;
import U.InterfaceC0083h;
import X.G;
import X.s;
import android.os.Handler;
import p072r0.X;
import p072r0.b0;
import p104z0.E;
import p104z0.F;

/* JADX INFO: loaded from: classes.dex */
public final class o implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f5122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f5123b = new d(27, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f5124c = new a(1);
    public long d = -9223372036854775807L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f5125e;

    public o(p pVar, i iVar) {
        this.f5125e = pVar;
        this.f5122a = new b0(iVar, null, null);
    }

    @Override // p104z0.F
    public final void a(C0091p c0091p) {
        this.f5122a.a(c0091p);
    }

    @Override // p104z0.F
    public final void c(s sVar, int i4, int i5) {
        this.f5122a.c(sVar, i4, 0);
    }

    @Override // p104z0.F
    public final int d(InterfaceC0083h interfaceC0083h, int i4, boolean z4) {
        return this.f5122a.d(interfaceC0083h, i4, z4);
    }

    @Override // p104z0.F
    public final void g(long j4, int i4, int i5, int i6, E e5) {
        long jI;
        long jP;
        this.f5122a.g(j4, i4, i5, i6, e5);
        while (this.f5122a.x(false)) {
            a aVar = this.f5124c;
            aVar.e();
            if (this.f5122a.C(this.f5123b, aVar, 0, false) == -4) {
                aVar.i();
            } else {
                aVar = null;
            }
            if (aVar != null) {
                long j5 = aVar.f3328q;
                U.F fJ = this.f5125e.f5128m.j(aVar);
                if (fJ != null) {
                    K0.a aVar2 = (K0.a) fJ.f2074a[0];
                    String str = aVar2.f876a;
                    String str2 = aVar2.f877b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            jP = G.P(G.p(aVar2.f879e));
                        } catch (H unused) {
                            jP = -9223372036854775807L;
                        }
                        if (jP != -9223372036854775807L) {
                            n nVar = new n(j5, jP);
                            Handler handler = this.f5125e.n;
                            handler.sendMessage(handler.obtainMessage(1, nVar));
                        }
                    }
                }
            }
        }
        b0 b0Var = this.f5122a;
        X x = b0Var.f8191a;
        synchronized (b0Var) {
            int i7 = b0Var.f8206s;
            jI = i7 == 0 ? -1L : b0Var.i(i7);
        }
        x.a(jI);
    }
}
