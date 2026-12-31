package p080s3;

import U.C0091p;
import java.util.ArrayList;
import java.util.Objects;
import p006b0.E;
import p053n0.n;
import p066q.a;
import p075r3.h;
import p075r3.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends h {
    @Override // p075r3.h
    public final void e() {
        E e5 = (E) this.f8333b;
        e5.N();
        C0091p c0091p = e5.f3970S;
        Objects.requireNonNull(c0091p);
        int iA = a.a(c0091p.f2274z);
        int i4 = c0091p.u;
        int i5 = c0091p.f2272v;
        if (iA == 2 || iA == 4) {
            iA = a.a(0);
            i4 = i5;
            i5 = i4;
        }
        long jU = e5.u();
        int iB = a.b(iA);
        n nVar = this.f8334c.f8365a;
        ((ArrayList) nVar.f7455l).add(new j(jU, i4, i5, iB));
        nVar.c();
    }
}
