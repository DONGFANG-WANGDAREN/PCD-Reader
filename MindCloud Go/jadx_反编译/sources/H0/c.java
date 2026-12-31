package H0;

import X.G;
import p020e0.i;
import p024f0.j;
import p104z0.D;
import p104z0.F;
import p104z0.k;
import p104z0.p;
import p104z0.q;
import p104z0.y;

/* JADX INFO: loaded from: classes.dex */
public final class c implements i, p, q {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f540k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f541l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f542m;

    public /* synthetic */ c(long j4, Object obj, int i4) {
        this.f540k = i4;
        this.f541l = j4;
        this.f542m = obj;
    }

    @Override // p020e0.i
    public long A(long j4, long j5) {
        return ((k) this.f542m).f9346a;
    }

    @Override // p104z0.p
    public long B() {
        return ((p) this.f542m).B() - this.f541l;
    }

    @Override // p104z0.p
    public void D(byte[] bArr, int i4, int i5) {
        ((p) this.f542m).D(bArr, i4, i5);
    }

    @Override // p104z0.p
    public void E(int i4) {
        ((p) this.f542m).E(i4);
    }

    public int F(int i4) {
        c cVar = (c) this.f542m;
        if (cVar == null) {
            return i4 >= 64 ? Long.bitCount(this.f541l) : Long.bitCount(this.f541l & ((1 << i4) - 1));
        }
        if (i4 < 64) {
            return Long.bitCount(this.f541l & ((1 << i4) - 1));
        }
        return Long.bitCount(this.f541l) + cVar.F(i4 - 64);
    }

    public boolean G(int i4) {
        if (i4 < 64) {
            return (this.f541l & (1 << i4)) != 0;
        }
        if (((c) this.f542m) == null) {
            this.f542m = new c();
        }
        return ((c) this.f542m).G(i4 - 64);
    }

    public void H() {
        this.f541l = 0L;
        c cVar = (c) this.f542m;
        if (cVar != null) {
            cVar.H();
        }
    }

    @Override // p020e0.i
    public long a(long j4) {
        return ((k) this.f542m).f9349e[(int) j4] - this.f541l;
    }

    @Override // p020e0.i
    public long b(long j4, long j5) {
        return G.f(((k) this.f542m).f9349e, j4 + this.f541l, true);
    }

    @Override // p104z0.p
    public int d(int i4) {
        return ((p) this.f542m).d(i4);
    }

    @Override // p020e0.i
    public long e(long j4, long j5) {
        return ((k) this.f542m).d[(int) j4];
    }

    @Override // p104z0.q
    public void f() {
        ((q) this.f542m).f();
    }

    @Override // p104z0.p
    public long getLength() {
        return ((p) this.f542m).getLength() - this.f541l;
    }

    @Override // p104z0.p
    public long getPosition() {
        return ((p) this.f542m).getPosition() - this.f541l;
    }

    @Override // p104z0.p
    public boolean h(byte[] bArr, int i4, int i5, boolean z4) {
        return ((p) this.f542m).h(bArr, 0, i5, z4);
    }

    @Override // p020e0.i
    public long j(long j4, long j5) {
        return 0L;
    }

    @Override // p104z0.p
    public int k(byte[] bArr, int i4, int i5) {
        return ((p) this.f542m).k(bArr, i4, i5);
    }

    @Override // p020e0.i
    public long m(long j4, long j5) {
        return -9223372036854775807L;
    }

    @Override // p020e0.i
    public j n(long j4) {
        k kVar = (k) this.f542m;
        int i4 = (int) j4;
        return new j(kVar.f9348c[i4], kVar.f9347b[i4], null);
    }

    @Override // p104z0.q
    public void o(y yVar) {
        ((q) this.f542m).o(new D(this, yVar, yVar));
    }

    @Override // p104z0.p
    public void p() {
        ((p) this.f542m).p();
    }

    @Override // p104z0.p
    public void q(int i4) {
        ((p) this.f542m).q(i4);
    }

    @Override // U.InterfaceC0083h
    public int read(byte[] bArr, int i4, int i5) {
        return ((p) this.f542m).read(bArr, i4, i5);
    }

    @Override // p104z0.p
    public void readFully(byte[] bArr, int i4, int i5) {
        ((p) this.f542m).readFully(bArr, i4, i5);
    }

    @Override // p020e0.i
    public boolean s() {
        return true;
    }

    public String toString() {
        switch (this.f540k) {
            case 3:
                if (((c) this.f542m) == null) {
                    return Long.toBinaryString(this.f541l);
                }
                return ((c) this.f542m).toString() + "xx" + Long.toBinaryString(this.f541l);
            default:
                return super.toString();
        }
    }

    @Override // p104z0.q
    public F u(int i4, int i5) {
        return ((q) this.f542m).u(i4, i5);
    }

    @Override // p020e0.i
    public long v() {
        return 0L;
    }

    @Override // p104z0.p
    public boolean w(int i4, boolean z4) {
        return ((p) this.f542m).w(i4, true);
    }

    @Override // p104z0.p
    public boolean y(byte[] bArr, int i4, int i5, boolean z4) {
        return ((p) this.f542m).y(bArr, i4, i5, z4);
    }

    @Override // p020e0.i
    public long z(long j4) {
        return ((k) this.f542m).f9346a;
    }

    public /* synthetic */ c(Object obj, long j4, int i4) {
        this.f540k = i4;
        this.f542m = obj;
        this.f541l = j4;
    }

    public c(p pVar, long j4) {
        this.f540k = 4;
        this.f542m = pVar;
        p000a.a.i(pVar.getPosition() >= j4);
        this.f541l = j4;
    }

    public c() {
        this.f540k = 3;
        this.f541l = 0L;
    }
}
