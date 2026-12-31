package A0;

import A2.j;
import U.C0090o;
import U.C0093s;
import U.H;
import X.G;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p104z0.F;
import p104z0.n;
import p104z0.o;
import p104z0.p;
import p104z0.q;
import p104z0.w;
import p104z0.y;

/* JADX INFO: loaded from: classes.dex */
public final class b implements o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f5q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f6r = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte[] f7s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final byte[] f8t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f10b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f15i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public q f16j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public F f17k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public F f18l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public y f19m;
    public boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f20o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f21p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f9a = new byte[1];
    public int g = -1;

    static {
        String str = G.f2730a;
        Charset charset = StandardCharsets.UTF_8;
        f7s = "#!AMR\n".getBytes(charset);
        f8t = "#!AMR-WB\n".getBytes(charset);
    }

    public b() {
        n nVar = new n();
        this.f10b = nVar;
        this.f18l = nVar;
    }

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        this.d = 0L;
        this.f12e = 0;
        this.f13f = 0;
        this.f20o = j5;
        y yVar = this.f19m;
        if (!(yVar instanceof w)) {
            if (j4 == 0 || !(yVar instanceof S0.a)) {
                this.f15i = 0L;
                return;
            } else {
                S0.a aVar = (S0.a) yVar;
                this.f15i = (Math.max(0L, j4 - aVar.f1756b) * 8000000) / ((long) aVar.f1758e);
                return;
            }
        }
        w wVar = (w) yVar;
        D.b bVar = wVar.f9393b;
        long jD = bVar.f226l == 0 ? -9223372036854775807L : bVar.d(G.c(wVar.f9392a, j4));
        this.f15i = jD;
        if (Math.abs(this.f20o - jD) < 20000) {
            return;
        }
        this.n = true;
        this.f18l = this.f10b;
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        return g(pVar);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00eb A[PHI: r4
      0x00eb: PHI (r4v1 z0.p) = (r4v0 z0.p), (r4v6 z0.p) binds: [B:53:0x00e9, B:56:0x00f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:61:0x0102  */
    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) throws H {
        p pVar2;
        int iB;
        int i4;
        this.f17k.getClass();
        String str = G.f2730a;
        if (pVar.getPosition() == 0 && !g(pVar)) {
            throw H.a(null, "Could not find AMR header.");
        }
        if (!this.f21p) {
            this.f21p = true;
            boolean z4 = this.f11c;
            String str2 = z4 ? "audio/amr-wb" : "audio/amr";
            String str3 = z4 ? "audio/amr-wb" : "audio/3gpp";
            int i5 = z4 ? 16000 : 8000;
            int i6 = z4 ? f6r[8] : f5q[7];
            F f3 = this.f17k;
            C0090o c0090o = new C0090o();
            c0090o.f2229l = U.G.n(str2);
            c0090o.f2230m = U.G.n(str3);
            c0090o.n = i6;
            c0090o.f2211E = 1;
            c0090o.f2212F = i5;
            j.p(c0090o, f3);
        }
        int i7 = 0;
        if (this.f13f == 0) {
            try {
                int iF = f(pVar);
                this.f12e = iF;
                this.f13f = iF;
                if (this.g == -1) {
                    pVar.getPosition();
                    this.g = this.f12e;
                }
                if (this.g == this.f12e) {
                    this.f14h++;
                }
                y yVar = this.f19m;
                if (yVar instanceof w) {
                    w wVar = (w) yVar;
                    long j4 = this.f15i + this.d + 20000;
                    long position = pVar.getPosition() + ((long) this.f12e);
                    D.b bVar = wVar.f9393b;
                    int i8 = bVar.f226l;
                    if (i8 == 0 || j4 - bVar.d(i8 - 1) >= 100000) {
                        D.b bVar2 = wVar.f9392a;
                        D.b bVar3 = wVar.f9393b;
                        if (bVar3.f226l == 0 && j4 > 0) {
                            bVar2.b(0L);
                            bVar3.b(0L);
                        }
                        bVar2.b(position);
                        bVar3.b(j4);
                    }
                    if (this.n && Math.abs(this.f20o - j4) < 20000) {
                        this.n = false;
                        this.f18l = this.f17k;
                    }
                }
                pVar2 = pVar;
                iB = this.f18l.b(pVar2, this.f13f, true);
                if (iB == -1) {
                    i7 = -1;
                } else {
                    i4 = this.f13f - iB;
                    this.f13f = i4;
                    if (i4 <= 0) {
                        this.f18l.g(this.d + this.f15i, 1, this.f12e, 0, null);
                        this.d += 20000;
                    }
                }
            } catch (EOFException unused) {
                pVar2 = pVar;
            }
        } else {
            pVar2 = pVar;
            iB = this.f18l.b(pVar2, this.f13f, true);
            if (iB == -1) {
                i7 = -1;
            } else {
                i4 = this.f13f - iB;
                this.f13f = i4;
                if (i4 <= 0) {
                    this.f18l.g(this.d + this.f15i, 1, this.f12e, 0, null);
                    this.d += 20000;
                }
            }
        }
        pVar2.getLength();
        if (this.f19m == null) {
            B0.b bVar4 = new B0.b(-9223372036854775807L);
            this.f19m = bVar4;
            this.f16j.o(bVar4);
        }
        if (i7 == -1) {
            y yVar2 = this.f19m;
            if (yVar2 instanceof w) {
                long j5 = this.f15i + this.d;
                ((w) yVar2).f9394c = j5;
                this.f16j.o(yVar2);
                this.f17k.f(j5);
            }
        }
        return i7;
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        this.f16j = qVar;
        F fU = qVar.u(0, 1);
        this.f17k = fU;
        this.f18l = fU;
        qVar.f();
    }

    public final int f(p pVar) throws H {
        boolean z4;
        pVar.p();
        byte[] bArr = this.f9a;
        pVar.D(bArr, 0, 1);
        byte b5 = bArr[0];
        if ((b5 & 131) > 0) {
            throw H.a(null, "Invalid padding bits for frame header " + ((int) b5));
        }
        int i4 = (b5 >> 3) & 15;
        if (i4 >= 0 && i4 <= 15 && (((z4 = this.f11c) && (i4 < 10 || i4 > 13)) || (!z4 && (i4 < 12 || i4 > 14)))) {
            return z4 ? f6r[i4] : f5q[i4];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.f11c ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i4);
        throw H.a(null, sb.toString());
    }

    public final boolean g(p pVar) {
        pVar.p();
        byte[] bArr = f7s;
        byte[] bArr2 = new byte[bArr.length];
        pVar.D(bArr2, 0, bArr.length);
        if (Arrays.equals(bArr2, bArr)) {
            this.f11c = false;
            pVar.q(bArr.length);
            return true;
        }
        pVar.p();
        byte[] bArr3 = f8t;
        byte[] bArr4 = new byte[bArr3.length];
        pVar.D(bArr4, 0, bArr3.length);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.f11c = true;
        pVar.q(bArr3.length);
        return true;
    }

    @Override // p104z0.o
    public final void release() {
    }
}
