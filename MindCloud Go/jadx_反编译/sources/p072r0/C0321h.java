package p072r0;

import C1.i;
import U.S;
import U.T;
import java.util.ArrayList;
import p000a.a;

/* JADX INFO: renamed from: r0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0321h extends m0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public C0320g f8240A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f8241B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f8242C;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final long f8243v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f8244w;
    public final ArrayList x;
    public final S y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C0319f f8245z;

    public C0321h(C0318e c0318e) {
        super(c0318e.f8221a);
        this.f8243v = c0318e.f8222b;
        this.f8244w = c0318e.f8223c;
        this.x = new ArrayList();
        this.y = new S();
    }

    @Override // p072r0.m0
    public final void D(T t4) {
        if (this.f8240A != null) {
            return;
        }
        G(t4);
    }

    public final void G(T t4) {
        long j4;
        S s4 = this.y;
        t4.n(0, s4);
        long j5 = s4.f2115p;
        C0319f c0319f = this.f8245z;
        long j6 = this.f8243v;
        ArrayList arrayList = this.x;
        if (c0319f == null || arrayList.isEmpty()) {
            this.f8241B = j5;
            this.f8242C = j6 != Long.MIN_VALUE ? j5 + j6 : Long.MIN_VALUE;
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                C0317d c0317d = (C0317d) arrayList.get(i4);
                long j7 = this.f8241B;
                long j8 = this.f8242C;
                c0317d.f8218p = j7;
                c0317d.f8219q = j8;
            }
            j4 = 0;
        } else {
            j4 = this.f8241B - j5;
            j6 = j6 == Long.MIN_VALUE ? Long.MIN_VALUE : this.f8242C - j5;
        }
        try {
            C0319f c0319f2 = new C0319f(t4, j4, j6);
            this.f8245z = c0319f2;
            p(c0319f2);
        } catch (C0320g e5) {
            this.f8240A = e5;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                ((C0317d) arrayList.get(i5)).f8220r = this.f8240A;
            }
        }
    }

    @Override // p072r0.AbstractC0314a
    public final InterfaceC0338z b(B b5, i iVar, long j4) {
        C0317d c0317d = new C0317d(this.u.b(b5, iVar, j4), this.f8244w, this.f8241B, this.f8242C);
        this.x.add(c0317d);
        return c0317d;
    }

    @Override // p072r0.AbstractC0325l, p072r0.AbstractC0314a
    public final void m() throws C0320g {
        C0320g c0320g = this.f8240A;
        if (c0320g != null) {
            throw c0320g;
        }
        super.m();
    }

    @Override // p072r0.AbstractC0314a
    public final void q(InterfaceC0338z interfaceC0338z) {
        ArrayList arrayList = this.x;
        a.u(arrayList.remove(interfaceC0338z));
        this.u.q(((C0317d) interfaceC0338z).f8214k);
        if (arrayList.isEmpty()) {
            C0319f c0319f = this.f8245z;
            c0319f.getClass();
            G(c0319f.f8281b);
        }
    }

    @Override // p072r0.AbstractC0325l, p072r0.AbstractC0314a
    public final void s() {
        super.s();
        this.f8240A = null;
        this.f8245z = null;
    }
}
