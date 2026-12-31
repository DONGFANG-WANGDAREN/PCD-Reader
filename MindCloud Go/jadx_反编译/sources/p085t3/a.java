package p085t3;

import U.C0091p;
import U.e0;
import java.util.ArrayList;
import java.util.Objects;
import p006b0.E;
import p006b0.InterfaceC0180o;
import p053n0.n;
import p075r3.h;
import p075r3.j;
import p075r3.x;

/* JADX INFO: loaded from: classes.dex */
public final class a extends h {
    public final boolean d;

    public a(InterfaceC0180o interfaceC0180o, x xVar, boolean z4) {
        super(interfaceC0180o, xVar);
        this.d = z4;
    }

    @Override // p075r3.h
    public final void e() {
        E e5 = (E) this.f8333b;
        e5.N();
        e0 e0Var = e5.f3987g0;
        int i4 = e0Var.f2180a;
        int i5 = e0Var.f2181b;
        int iA = 1;
        if (i4 != 0 && i5 != 0 && !this.d) {
            e5.N();
            C0091p c0091p = e5.f3970S;
            Objects.requireNonNull(c0091p);
            try {
                iA = p066q.a.a(c0091p.f2274z);
            } catch (IllegalArgumentException unused) {
            }
        }
        long jU = e5.u();
        int iB = p066q.a.b(iA);
        n nVar = this.f8334c.f8365a;
        ((ArrayList) nVar.f7455l).add(new j(jU, i4, i5, iB));
        nVar.c();
    }
}
