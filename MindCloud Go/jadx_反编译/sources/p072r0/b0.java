package p072r0;

import T2.d;
import U.C0087l;
import U.C0090o;
import U.C0091p;
import U.G;
import U.InterfaceC0083h;
import X.AbstractC0126a;
import X.s;
import android.util.SparseArray;
import java.io.EOFException;
import java.util.Objects;
import p004a3.b;
import p006b0.C0172g;
import p011c0.k;
import p027g0.c;
import p027g0.e;
import p027g0.h;
import p027g0.i;
import p039j0.f;
import p104z0.E;
import p104z0.F;
import v0.a;

/* JADX INFO: loaded from: classes.dex */
public class b0 implements F {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public C0091p f8184A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public C0091p f8185B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f8186C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f8187D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f8188E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f8189F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f8190G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X f8191a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f8193c;
    public final i d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f8194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a0 f8195f;
    public C0091p g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f8196h;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8203p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f8204q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f8205r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8206s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f8207t;
    public long u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f8208v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f8209w;
    public boolean x;
    public boolean y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f8210z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f8192b = new f();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8197i = 1000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long[] f8198j = new long[1000];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long[] f8199k = new long[1000];
    public long[] n = new long[1000];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f8201m = new int[1000];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int[] f8200l = new int[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public E[] f8202o = new E[1000];

    public b0(C1.i iVar, i iVar2, e eVar) {
        this.d = iVar2;
        this.f8194e = eVar;
        this.f8191a = new X(iVar);
        Y y = new Y(0);
        k kVar = new k();
        kVar.f4442l = new SparseArray();
        kVar.f4443m = y;
        kVar.f4441k = -1;
        this.f8193c = kVar;
        this.f8207t = Long.MIN_VALUE;
        this.u = Long.MIN_VALUE;
        this.f8208v = Long.MIN_VALUE;
        this.y = true;
        this.x = true;
        this.f8187D = true;
    }

    public final void A(C0091p c0091p, d dVar) {
        C0091p c0091p2;
        C0091p c0091p3 = this.g;
        boolean z4 = c0091p3 == null;
        C0087l c0087l = c0091p3 == null ? null : c0091p3.f2269r;
        this.g = c0091p;
        C0087l c0087l2 = c0091p.f2269r;
        i iVar = this.d;
        if (iVar != null) {
            int iC = iVar.c(c0091p);
            C0090o c0090oA = c0091p.a();
            c0090oA.f2219N = iC;
            c0091p2 = new C0091p(c0090oA);
        } else {
            c0091p2 = c0091p;
        }
        dVar.f2006m = c0091p2;
        dVar.f2005l = this.f8196h;
        if (iVar == null) {
            return;
        }
        if (z4 || !Objects.equals(c0087l, c0087l2)) {
            b bVar = this.f8196h;
            e eVar = this.f8194e;
            b bVarB = iVar.b(eVar, c0091p);
            this.f8196h = bVarB;
            dVar.f2005l = bVarB;
            if (bVar != null) {
                bVar.w(eVar);
            }
        }
    }

    public final synchronized long B() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return this.f8206s != this.f8203p ? this.f8198j[u(this.f8206s)] : this.f8186C;
    }

    public final int C(d dVar, p001a0.f fVar, int i4, boolean z4) {
        int i5;
        boolean z5 = (i4 & 2) != 0;
        f fVar2 = this.f8192b;
        synchronized (this) {
            try {
                fVar.f3327p = false;
                i5 = -3;
                if (this.f8206s != this.f8203p) {
                    C0091p c0091p = ((Z) this.f8193c.c(t())).f8176a;
                    if (z5 || c0091p != this.g) {
                        A(c0091p, dVar);
                        i5 = -5;
                    } else {
                        int iU = u(this.f8206s);
                        if (y(iU)) {
                            fVar.f3024l = this.f8201m[iU];
                            if (this.f8206s == this.f8203p - 1 && (z4 || this.f8209w)) {
                                fVar.b(536870912);
                            }
                            fVar.f3328q = this.n[iU];
                            fVar2.f6868a = this.f8200l[iU];
                            fVar2.f6869b = this.f8199k[iU];
                            fVar2.f6870c = this.f8202o[iU];
                            i5 = -4;
                        } else {
                            fVar.f3327p = true;
                        }
                    }
                } else if (z4 || this.f8209w) {
                    fVar.f3024l = 4;
                    fVar.f3328q = Long.MIN_VALUE;
                    i5 = -4;
                } else {
                    C0091p c0091p2 = this.f8185B;
                    if (c0091p2 != null && (z5 || c0091p2 != this.g)) {
                        A(c0091p2, dVar);
                        i5 = -5;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i5 == -4 && !fVar.d(4)) {
            boolean z6 = (i4 & 1) != 0;
            if ((i4 & 4) == 0) {
                if (z6) {
                    X x = this.f8191a;
                    X.e(x.f8173e, fVar, this.f8192b, x.f8172c);
                } else {
                    X x4 = this.f8191a;
                    x4.f8173e = X.e(x4.f8173e, fVar, this.f8192b, x4.f8172c);
                }
            }
            if (!z6) {
                this.f8206s++;
            }
        }
        return i5;
    }

    public final void D() {
        E(true);
        b bVar = this.f8196h;
        if (bVar != null) {
            bVar.w(this.f8194e);
            this.f8196h = null;
            this.g = null;
        }
    }

    public final void E(boolean z4) {
        X x = this.f8191a;
        T0.d dVar = x.d;
        if (((a) dVar.f1849m) != null) {
            C1.i iVar = x.f8170a;
            synchronized (iVar) {
                ((C0172g) iVar.n).f4225c.b(dVar);
                T0.d dVar2 = dVar;
                while (dVar2 != null) {
                    a aVar = (a) dVar2.f1849m;
                    aVar.getClass();
                    iVar.X(aVar);
                    dVar2 = (T0.d) dVar2.n;
                    if (dVar2 == null || ((a) dVar2.f1849m) == null) {
                        dVar2 = null;
                    }
                }
            }
            dVar.f1849m = null;
            dVar.n = null;
        }
        T0.d dVar3 = x.d;
        int i4 = x.f8171b;
        p000a.a.u(((a) dVar3.f1849m) == null);
        dVar3.f1847k = 0L;
        dVar3.f1848l = i4;
        T0.d dVar4 = x.d;
        x.f8173e = dVar4;
        x.f8174f = dVar4;
        x.g = 0L;
        C1.i iVar2 = x.f8170a;
        synchronized (iVar2) {
            ((C0172g) iVar2.n).f4225c.d();
        }
        this.f8203p = 0;
        this.f8204q = 0;
        this.f8205r = 0;
        this.f8206s = 0;
        this.x = true;
        this.f8207t = Long.MIN_VALUE;
        this.u = Long.MIN_VALUE;
        this.f8208v = Long.MIN_VALUE;
        this.f8209w = false;
        k kVar = this.f8193c;
        SparseArray sparseArray = (SparseArray) kVar.f4442l;
        for (int i5 = 0; i5 < sparseArray.size(); i5++) {
            ((Y) kVar.f4443m).accept(sparseArray.valueAt(i5));
        }
        kVar.f4441k = -1;
        sparseArray.clear();
        if (z4) {
            this.f8184A = null;
            this.f8185B = null;
            this.y = true;
            this.f8187D = true;
        }
    }

    public final synchronized boolean F(int i4) {
        synchronized (this) {
            this.f8206s = 0;
            X x = this.f8191a;
            x.f8173e = x.d;
        }
        int i5 = this.f8204q;
        if (i4 >= i5 && i4 <= this.f8203p + i5) {
            this.f8207t = Long.MIN_VALUE;
            this.f8206s = i4 - i5;
            return true;
        }
        return false;
    }

    public final synchronized boolean G(long j4, boolean z4) throws Throwable {
        Throwable th;
        b0 b0Var;
        long j5;
        int iO;
        try {
            synchronized (this) {
                try {
                    try {
                        this.f8206s = 0;
                        X x = this.f8191a;
                        x.f8173e = x.d;
                        int iU = u(0);
                        int i4 = this.f8206s;
                        int i5 = this.f8203p;
                        if (!(i4 != i5) || j4 < this.n[iU] || (j4 > this.f8208v && !z4)) {
                            return false;
                        }
                        if (this.f8187D) {
                            iO = i5 - i4;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= iO) {
                                    if (!z4) {
                                        iO = -1;
                                        break;
                                    }
                                    break;
                                }
                                try {
                                    if (this.n[iU] >= j4) {
                                        iO = i6;
                                        break;
                                    }
                                    iU++;
                                    if (iU == this.f8197i) {
                                        iU = 0;
                                    }
                                    i6++;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            b0Var = this;
                            j5 = j4;
                        } else {
                            b0Var = this;
                            j5 = j4;
                            iO = b0Var.o(iU, i5 - i4, j5, true);
                        }
                        if (iO == -1) {
                            return false;
                        }
                        b0Var.f8207t = j5;
                        b0Var.f8206s += iO;
                        return true;
                    } catch (Throwable th3) {
                        th = th3;
                        while (true) {
                            try {
                                throw th;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    th = th;
                }
                th = th;
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    public final synchronized void H(int i4) {
        boolean z4;
        if (i4 >= 0) {
            try {
                if (this.f8206s + i4 <= this.f8203p) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z4 = false;
        }
        p000a.a.i(z4);
        this.f8206s += i4;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0059 A[Catch: all -> 0x0057, TryCatch #0 {all -> 0x0057, blocks: (B:4:0x000a, B:8:0x0016, B:13:0x0028, B:15:0x0041, B:19:0x005b, B:18:0x0059), top: B:29:0x000a }] */
    @Override // p104z0.F
    public final void a(C0091p c0091p) {
        C0091p c0091pP = p(c0091p);
        boolean z4 = false;
        this.f8210z = false;
        this.f8184A = c0091p;
        synchronized (this) {
            try {
                this.y = false;
                if (!Objects.equals(c0091pP, this.f8185B)) {
                    if (((SparseArray) this.f8193c.f4442l).size() == 0) {
                        this.f8185B = c0091pP;
                    } else {
                        SparseArray sparseArray = (SparseArray) this.f8193c.f4442l;
                        if (((Z) sparseArray.valueAt(sparseArray.size() - 1)).f8176a.equals(c0091pP)) {
                            SparseArray sparseArray2 = (SparseArray) this.f8193c.f4442l;
                            this.f8185B = ((Z) sparseArray2.valueAt(sparseArray2.size() - 1)).f8176a;
                        } else {
                            this.f8185B = c0091pP;
                        }
                    }
                    boolean z5 = this.f8187D;
                    C0091p c0091p2 = this.f8185B;
                    this.f8187D = z5 & G.a(c0091p2.n, c0091p2.f2263k);
                    this.f8188E = false;
                    z4 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        a0 a0Var = this.f8195f;
        if (a0Var == null || !z4) {
            return;
        }
        a0Var.a();
    }

    @Override // p104z0.F
    public final void c(s sVar, int i4, int i5) {
        while (true) {
            X x = this.f8191a;
            if (i4 <= 0) {
                x.getClass();
                return;
            }
            int iB = x.b(i4);
            T0.d dVar = x.f8174f;
            a aVar = (a) dVar.f1849m;
            sVar.k(aVar.f8833a, ((int) (x.g - dVar.f1847k)) + aVar.f8834b, iB);
            i4 -= iB;
            long j4 = x.g + ((long) iB);
            x.g = j4;
            T0.d dVar2 = x.f8174f;
            if (j4 == dVar2.f1848l) {
                x.f8174f = (T0.d) dVar2.n;
            }
        }
    }

    @Override // p104z0.F
    public final int d(InterfaceC0083h interfaceC0083h, int i4, boolean z4) throws EOFException {
        X x = this.f8191a;
        int iB = x.b(i4);
        T0.d dVar = x.f8174f;
        a aVar = (a) dVar.f1849m;
        int i5 = interfaceC0083h.read(aVar.f8833a, ((int) (x.g - dVar.f1847k)) + aVar.f8834b, iB);
        if (i5 == -1) {
            if (z4) {
                return -1;
            }
            throw new EOFException();
        }
        long j4 = x.g + ((long) i5);
        x.g = j4;
        T0.d dVar2 = x.f8174f;
        if (j4 == dVar2.f1848l) {
            x.f8174f = (T0.d) dVar2.n;
        }
        return i5;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x010c A[Catch: all -> 0x00ab, TryCatch #1 {all -> 0x00ab, blocks: (B:55:0x008d, B:57:0x0091, B:61:0x00a7, B:64:0x00ae, B:68:0x00b6, B:73:0x00f1, B:96:0x016c, B:98:0x0175, B:75:0x010c, B:77:0x0115, B:79:0x011d, B:81:0x0132, B:85:0x013b, B:86:0x0140, B:88:0x0146, B:92:0x0154, B:94:0x0159, B:95:0x0169, B:78:0x011b), top: B:104:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0115 A[Catch: all -> 0x00ab, TryCatch #1 {all -> 0x00ab, blocks: (B:55:0x008d, B:57:0x0091, B:61:0x00a7, B:64:0x00ae, B:68:0x00b6, B:73:0x00f1, B:96:0x016c, B:98:0x0175, B:75:0x010c, B:77:0x0115, B:79:0x011d, B:81:0x0132, B:85:0x013b, B:86:0x0140, B:88:0x0146, B:92:0x0154, B:94:0x0159, B:95:0x0169, B:78:0x011b), top: B:104:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:78:0x011b A[Catch: all -> 0x00ab, TryCatch #1 {all -> 0x00ab, blocks: (B:55:0x008d, B:57:0x0091, B:61:0x00a7, B:64:0x00ae, B:68:0x00b6, B:73:0x00f1, B:96:0x016c, B:98:0x0175, B:75:0x010c, B:77:0x0115, B:79:0x011d, B:81:0x0132, B:85:0x013b, B:86:0x0140, B:88:0x0146, B:92:0x0154, B:94:0x0159, B:95:0x0169, B:78:0x011b), top: B:104:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0132 A[Catch: all -> 0x00ab, TryCatch #1 {all -> 0x00ab, blocks: (B:55:0x008d, B:57:0x0091, B:61:0x00a7, B:64:0x00ae, B:68:0x00b6, B:73:0x00f1, B:96:0x016c, B:98:0x0175, B:75:0x010c, B:77:0x0115, B:79:0x011d, B:81:0x0132, B:85:0x013b, B:86:0x0140, B:88:0x0146, B:92:0x0154, B:94:0x0159, B:95:0x0169, B:78:0x011b), top: B:104:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0138  */
    /* JADX WARN: Code duplicated, block: B:84:0x013a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0146 A[Catch: all -> 0x00ab, TryCatch #1 {all -> 0x00ab, blocks: (B:55:0x008d, B:57:0x0091, B:61:0x00a7, B:64:0x00ae, B:68:0x00b6, B:73:0x00f1, B:96:0x016c, B:98:0x0175, B:75:0x010c, B:77:0x0115, B:79:0x011d, B:81:0x0132, B:85:0x013b, B:86:0x0140, B:88:0x0146, B:92:0x0154, B:94:0x0159, B:95:0x0169, B:78:0x011b), top: B:104:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0151  */
    /* JADX WARN: Code duplicated, block: B:91:0x0153  */
    /* JADX WARN: Code duplicated, block: B:94:0x0159 A[Catch: all -> 0x00ab, TryCatch #1 {all -> 0x00ab, blocks: (B:55:0x008d, B:57:0x0091, B:61:0x00a7, B:64:0x00ae, B:68:0x00b6, B:73:0x00f1, B:96:0x016c, B:98:0x0175, B:75:0x010c, B:77:0x0115, B:79:0x011d, B:81:0x0132, B:85:0x013b, B:86:0x0140, B:88:0x0146, B:92:0x0154, B:94:0x0159, B:95:0x0169, B:78:0x011b), top: B:104:0x008d }] */
    @Override // p104z0.F
    public void g(long j4, int i4, int i5, int i6, E e5) {
        i iVar;
        h hVar;
        k kVar;
        int i7;
        SparseArray sparseArray;
        int iKeyAt;
        boolean z4;
        boolean z5;
        boolean z6;
        if (this.f8210z) {
            C0091p c0091p = this.f8184A;
            c0091p.getClass();
            a(c0091p);
        }
        int i8 = i4 & 1;
        boolean z7 = i8 != 0;
        if (this.x) {
            if (!z7) {
                return;
            } else {
                this.x = false;
            }
        }
        long j5 = j4 + this.f8189F;
        if (this.f8187D) {
            if (j5 < this.f8207t) {
                return;
            }
            if (i8 == 0) {
                if (!this.f8188E) {
                    AbstractC0126a.s("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.f8185B);
                    this.f8188E = true;
                }
                i4 |= 1;
            }
        }
        if (this.f8190G) {
            if (!z7) {
                return;
            }
            synchronized (this) {
                if (this.f8203p == 0) {
                    z6 = j5 > this.u;
                } else if (r() >= j5) {
                    z6 = false;
                } else {
                    m(this.f8204q + h(j5));
                    z6 = true;
                }
            }
            if (!z6) {
                return;
            } else {
                this.f8190G = false;
            }
        }
        long j6 = (this.f8191a.g - ((long) i5)) - ((long) i6);
        synchronized (this) {
            try {
                int i9 = this.f8203p;
                if (i9 > 0) {
                    int iU = u(i9 - 1);
                    p000a.a.i(this.f8199k[iU] + ((long) this.f8200l[iU]) <= j6);
                }
                this.f8209w = (536870912 & i4) != 0;
                this.f8208v = Math.max(this.f8208v, j5);
                int iU2 = u(this.f8203p);
                this.n[iU2] = j5;
                this.f8199k[iU2] = j6;
                this.f8200l[iU2] = i5;
                this.f8201m[iU2] = i4;
                this.f8202o[iU2] = e5;
                this.f8198j[iU2] = this.f8186C;
                if (((SparseArray) this.f8193c.f4442l).size() == 0) {
                    C0091p c0091p2 = this.f8185B;
                    c0091p2.getClass();
                    iVar = this.d;
                    if (iVar != null) {
                        iVar.getClass();
                        hVar = h.f5378a;
                    } else {
                        hVar = h.f5378a;
                    }
                    kVar = this.f8193c;
                    i7 = this.f8204q + this.f8203p;
                    Z z8 = new Z(c0091p2, hVar);
                    sparseArray = (SparseArray) kVar.f4442l;
                    if (kVar.f4441k == -1) {
                        if (sparseArray.size() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        p000a.a.u(z5);
                        kVar.f4441k = 0;
                    }
                    if (sparseArray.size() > 0) {
                        iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                        if (i7 >= iKeyAt) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        p000a.a.i(z4);
                        if (iKeyAt == i7) {
                            ((Y) kVar.f4443m).accept(sparseArray.valueAt(sparseArray.size() - 1));
                        }
                    }
                    sparseArray.append(i7, z8);
                } else {
                    SparseArray sparseArray2 = (SparseArray) this.f8193c.f4442l;
                    if (!((Z) sparseArray2.valueAt(sparseArray2.size() - 1)).f8176a.equals(this.f8185B)) {
                        C0091p c0091p3 = this.f8185B;
                        c0091p3.getClass();
                        iVar = this.d;
                        if (iVar != null) {
                            iVar.getClass();
                            hVar = h.f5378a;
                        } else {
                            hVar = h.f5378a;
                        }
                        kVar = this.f8193c;
                        i7 = this.f8204q + this.f8203p;
                        Z z9 = new Z(c0091p3, hVar);
                        sparseArray = (SparseArray) kVar.f4442l;
                        if (kVar.f4441k == -1) {
                            if (sparseArray.size() == 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            p000a.a.u(z5);
                            kVar.f4441k = 0;
                        }
                        if (sparseArray.size() > 0) {
                            iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                            if (i7 >= iKeyAt) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            p000a.a.i(z4);
                            if (iKeyAt == i7) {
                                ((Y) kVar.f4443m).accept(sparseArray.valueAt(sparseArray.size() - 1));
                            }
                        }
                        sparseArray.append(i7, z9);
                    }
                }
                int i10 = this.f8203p + 1;
                this.f8203p = i10;
                int i11 = this.f8197i;
                if (i10 == i11) {
                    int i12 = i11 + 1000;
                    long[] jArr = new long[i12];
                    long[] jArr2 = new long[i12];
                    long[] jArr3 = new long[i12];
                    int[] iArr = new int[i12];
                    int[] iArr2 = new int[i12];
                    E[] eArr = new E[i12];
                    int i13 = this.f8205r;
                    int i14 = i11 - i13;
                    System.arraycopy(this.f8199k, i13, jArr2, 0, i14);
                    System.arraycopy(this.n, this.f8205r, jArr3, 0, i14);
                    System.arraycopy(this.f8201m, this.f8205r, iArr, 0, i14);
                    System.arraycopy(this.f8200l, this.f8205r, iArr2, 0, i14);
                    System.arraycopy(this.f8202o, this.f8205r, eArr, 0, i14);
                    System.arraycopy(this.f8198j, this.f8205r, jArr, 0, i14);
                    int i15 = this.f8205r;
                    System.arraycopy(this.f8199k, 0, jArr2, i14, i15);
                    System.arraycopy(this.n, 0, jArr3, i14, i15);
                    System.arraycopy(this.f8201m, 0, iArr, i14, i15);
                    System.arraycopy(this.f8200l, 0, iArr2, i14, i15);
                    System.arraycopy(this.f8202o, 0, eArr, i14, i15);
                    System.arraycopy(this.f8198j, 0, jArr, i14, i15);
                    this.f8199k = jArr2;
                    this.n = jArr3;
                    this.f8201m = iArr;
                    this.f8200l = iArr2;
                    this.f8202o = eArr;
                    this.f8198j = jArr;
                    this.f8205r = 0;
                    this.f8197i = i12;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int h(long j4) {
        int i4 = this.f8203p;
        int iU = u(i4 - 1);
        while (i4 > this.f8206s && this.n[iU] >= j4) {
            i4--;
            iU--;
            if (iU == -1) {
                iU = this.f8197i - 1;
            }
        }
        return i4;
    }

    public final long i(int i4) {
        this.u = Math.max(this.u, s(i4));
        this.f8203p -= i4;
        int i5 = this.f8204q + i4;
        this.f8204q = i5;
        int i6 = this.f8205r + i4;
        this.f8205r = i6;
        int i7 = this.f8197i;
        if (i6 >= i7) {
            this.f8205r = i6 - i7;
        }
        int i8 = this.f8206s - i4;
        this.f8206s = i8;
        int i9 = 0;
        if (i8 < 0) {
            this.f8206s = 0;
        }
        k kVar = this.f8193c;
        SparseArray sparseArray = (SparseArray) kVar.f4442l;
        while (i9 < sparseArray.size() - 1) {
            int i10 = i9 + 1;
            if (i5 < sparseArray.keyAt(i10)) {
                break;
            }
            ((Y) kVar.f4443m).accept(sparseArray.valueAt(i9));
            sparseArray.removeAt(i9);
            int i11 = kVar.f4441k;
            if (i11 > 0) {
                kVar.f4441k = i11 - 1;
            }
            i9 = i10;
        }
        if (this.f8203p != 0) {
            return this.f8199k[this.f8205r];
        }
        int i12 = this.f8205r;
        if (i12 == 0) {
            i12 = this.f8197i;
        }
        int i13 = i12 - 1;
        return this.f8199k[i13] + ((long) this.f8200l[i13]);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public final void j(long j4, boolean z4) {
        Throwable th;
        X x = this.f8191a;
        synchronized (this) {
            try {
                try {
                    int i4 = this.f8203p;
                    long jI = -1;
                    if (i4 != 0) {
                        long[] jArr = this.n;
                        int i5 = this.f8205r;
                        if (j4 >= jArr[i5]) {
                            if (z4) {
                                try {
                                    int i6 = this.f8206s;
                                    if (i6 != i4) {
                                        i4 = i6 + 1;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                            int iO = o(i5, i4, j4, false);
                            if (iO != -1) {
                                jI = i(iO);
                            }
                        }
                    }
                    x.a(jI);
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        }
    }

    public final void k() {
        long jI;
        X x = this.f8191a;
        synchronized (this) {
            int i4 = this.f8203p;
            jI = i4 == 0 ? -1L : i(i4);
        }
        x.a(jI);
    }

    public final void l(long j4) {
        if (this.f8203p == 0) {
            return;
        }
        p000a.a.i(j4 > r());
        n(this.f8204q + h(j4));
    }

    public final long m(int i4) {
        int i5 = this.f8204q;
        int i6 = this.f8203p;
        int i7 = (i5 + i6) - i4;
        boolean z4 = false;
        p000a.a.i(i7 >= 0 && i7 <= i6 - this.f8206s);
        int i8 = this.f8203p - i7;
        this.f8203p = i8;
        this.f8208v = Math.max(this.u, s(i8));
        if (i7 == 0 && this.f8209w) {
            z4 = true;
        }
        this.f8209w = z4;
        k kVar = this.f8193c;
        SparseArray sparseArray = (SparseArray) kVar.f4442l;
        for (int size = sparseArray.size() - 1; size >= 0 && i4 < sparseArray.keyAt(size); size--) {
            ((Y) kVar.f4443m).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        kVar.f4441k = sparseArray.size() > 0 ? Math.min(kVar.f4441k, sparseArray.size() - 1) : -1;
        int i9 = this.f8203p;
        if (i9 == 0) {
            return 0L;
        }
        int iU = u(i9 - 1);
        return this.f8199k[iU] + ((long) this.f8200l[iU]);
    }

    public final void n(int i4) {
        X x = this.f8191a;
        long jM = m(i4);
        int i5 = x.f8171b;
        p000a.a.i(jM <= x.g);
        x.g = jM;
        if (jM != 0) {
            T0.d dVar = x.d;
            if (jM != dVar.f1847k) {
                while (x.g > dVar.f1848l) {
                    dVar = (T0.d) dVar.n;
                }
                T0.d dVar2 = (T0.d) dVar.n;
                dVar2.getClass();
                if (((a) dVar2.f1849m) != null) {
                    C1.i iVar = x.f8170a;
                    synchronized (iVar) {
                        ((C0172g) iVar.n).f4225c.b(dVar2);
                        T0.d dVar3 = dVar2;
                        while (dVar3 != null) {
                            a aVar = (a) dVar3.f1849m;
                            aVar.getClass();
                            iVar.X(aVar);
                            dVar3 = (T0.d) dVar3.n;
                            if (dVar3 == null || ((a) dVar3.f1849m) == null) {
                                dVar3 = null;
                            }
                        }
                    }
                    dVar2.f1849m = null;
                    dVar2.n = null;
                }
                T0.d dVar4 = new T0.d(dVar.f1848l, i5);
                dVar.n = dVar4;
                if (x.g == dVar.f1848l) {
                    dVar = dVar4;
                }
                x.f8174f = dVar;
                if (x.f8173e == dVar2) {
                    x.f8173e = dVar4;
                    return;
                }
                return;
            }
        }
        T0.d dVar5 = x.d;
        if (((a) dVar5.f1849m) != null) {
            C1.i iVar2 = x.f8170a;
            synchronized (iVar2) {
                ((C0172g) iVar2.n).f4225c.b(dVar5);
                T0.d dVar6 = dVar5;
                while (dVar6 != null) {
                    a aVar2 = (a) dVar6.f1849m;
                    aVar2.getClass();
                    iVar2.X(aVar2);
                    dVar6 = (T0.d) dVar6.n;
                    if (dVar6 == null || ((a) dVar6.f1849m) == null) {
                        dVar6 = null;
                    }
                }
            }
            dVar5.f1849m = null;
            dVar5.n = null;
        }
        T0.d dVar7 = new T0.d(x.g, i5);
        x.d = dVar7;
        x.f8173e = dVar7;
        x.f8174f = dVar7;
    }

    public final int o(int i4, int i5, long j4, boolean z4) {
        int i6 = -1;
        for (int i7 = 0; i7 < i5; i7++) {
            long j5 = this.n[i4];
            if (j5 > j4) {
                break;
            }
            if (!z4 || (this.f8201m[i4] & 1) != 0) {
                if (j5 == j4) {
                    return i7;
                }
                i6 = i7;
            }
            i4++;
            if (i4 == this.f8197i) {
                i4 = 0;
            }
        }
        return i6;
    }

    public C0091p p(C0091p c0091p) {
        if (this.f8189F == 0 || c0091p.f2270s == Long.MAX_VALUE) {
            return c0091p;
        }
        C0090o c0090oA = c0091p.a();
        c0090oA.f2234r = c0091p.f2270s + this.f8189F;
        return new C0091p(c0090oA);
    }

    public final synchronized long q() {
        return this.f8208v;
    }

    public final synchronized long r() {
        return Math.max(this.u, s(this.f8206s));
    }

    public final long s(int i4) {
        long jMax = Long.MIN_VALUE;
        if (i4 == 0) {
            return Long.MIN_VALUE;
        }
        int iU = u(i4 - 1);
        for (int i5 = 0; i5 < i4; i5++) {
            jMax = Math.max(jMax, this.n[iU]);
            if ((this.f8201m[iU] & 1) != 0) {
                return jMax;
            }
            iU--;
            if (iU == -1) {
                iU = this.f8197i - 1;
            }
        }
        return jMax;
    }

    public final int t() {
        return this.f8204q + this.f8206s;
    }

    public final int u(int i4) {
        int i5 = this.f8205r + i4;
        int i6 = this.f8197i;
        return i5 < i6 ? i5 : i5 - i6;
    }

    public final synchronized int v(long j4, boolean z4) {
        try {
            try {
                int iU = u(this.f8206s);
                int i4 = this.f8206s;
                int i5 = this.f8203p;
                if (!(i4 != i5) || j4 < this.n[iU]) {
                    return 0;
                }
                if (j4 > this.f8208v && z4) {
                    return i5 - i4;
                }
                int iO = o(iU, i5 - i4, j4, true);
                if (iO == -1) {
                    return 0;
                }
                return iO;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized C0091p w() {
        return this.y ? null : this.f8185B;
    }

    public final synchronized boolean x(boolean z4) {
        C0091p c0091p;
        boolean z5 = false;
        if (this.f8206s != this.f8203p) {
            if (((Z) this.f8193c.c(t())).f8176a != this.g) {
                return true;
            }
            return y(u(this.f8206s));
        }
        if (z4 || this.f8209w || ((c0091p = this.f8185B) != null && c0091p != this.g)) {
            z5 = true;
        }
        return z5;
    }

    public final boolean y(int i4) {
        b bVar = this.f8196h;
        if (bVar == null || bVar.o() == 4) {
            return true;
        }
        if ((this.f8201m[i4] & 1073741824) != 0) {
            return false;
        }
        this.f8196h.getClass();
        return false;
    }

    public final void z() throws c {
        b bVar = this.f8196h;
        if (bVar == null || bVar.o() != 1) {
            return;
        }
        c cVarK = this.f8196h.k();
        cVarK.getClass();
        throw cVarK;
    }
}
