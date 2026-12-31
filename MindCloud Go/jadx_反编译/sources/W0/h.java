package W0;

import U.C0090o;
import U.C0091p;
import U.C0093s;
import U.H;
import X.G;
import X.s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import p104z0.F;
import p104z0.o;
import p104z0.p;
import p104z0.q;
import p104z0.w;

/* JADX INFO: loaded from: classes.dex */
public final class h implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f2574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0091p f2575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f2576c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F f2578f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2579h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long[] f2580i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f2581j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f2577e = G.f2731b;
    public final s d = new s();

    public h(l lVar, C0091p c0091p) {
        C0091p c0091p2;
        this.f2574a = lVar;
        if (c0091p != null) {
            C0090o c0090oA = c0091p.a();
            c0090oA.f2230m = U.G.n("application/x-media3-cues");
            c0090oA.f2227j = c0091p.n;
            c0090oA.f2217K = lVar.c();
            c0091p2 = new C0091p(c0090oA);
        } else {
            c0091p2 = null;
        }
        this.f2575b = c0091p2;
        this.f2576c = new ArrayList();
        this.f2579h = 0;
        this.f2580i = G.f2732c;
        this.f2581j = -9223372036854775807L;
    }

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        int i4 = this.f2579h;
        p000a.a.u((i4 == 0 || i4 == 5) ? false : true);
        this.f2581j = j5;
        if (this.f2579h == 2) {
            this.f2579h = 1;
        }
        if (this.f2579h == 4) {
            this.f2579h = 3;
        }
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0084 A[Catch: RuntimeException -> 0x00c6, TryCatch #0 {RuntimeException -> 0x00c6, blocks: (B:33:0x007e, B:35:0x0084, B:38:0x008f, B:39:0x00b1, B:41:0x00b7, B:44:0x00c8, B:37:0x008c), top: B:68:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x008c A[Catch: RuntimeException -> 0x00c6, TryCatch #0 {RuntimeException -> 0x00c6, blocks: (B:33:0x007e, B:35:0x0084, B:38:0x008f, B:39:0x00b1, B:41:0x00b7, B:44:0x00c8, B:37:0x008c), top: B:68:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b7 A[Catch: RuntimeException -> 0x00c6, LOOP:1: B:39:0x00b1->B:41:0x00b7, LOOP_END, TryCatch #0 {RuntimeException -> 0x00c6, blocks: (B:33:0x007e, B:35:0x0084, B:38:0x008f, B:39:0x00b1, B:41:0x00b7, B:44:0x00c8, B:37:0x008c), top: B:68:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:68:0x007e A[EXC_TOP_SPLITTER, PHI: r22
      0x007e: PHI (r22v4 int) = (r22v5 int), (r22v6 int) binds: [B:32:0x007c, B:29:0x0077] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) throws H {
        int i4;
        long j4;
        k kVar;
        int i5;
        int i6 = this.f2579h;
        p000a.a.u((i6 == 0 || i6 == 5) ? false : true);
        if (this.f2579h == 1) {
            int iC = pVar.getLength() != -1 ? p095w1.g.c(pVar.getLength()) : 1024;
            if (iC > this.f2577e.length) {
                this.f2577e = new byte[iC];
            }
            this.g = 0;
            this.f2579h = 2;
        }
        int i7 = this.f2579h;
        ArrayList arrayList = this.f2576c;
        if (i7 == 2) {
            byte[] bArr = this.f2577e;
            if (bArr.length == this.g) {
                this.f2577e = Arrays.copyOf(bArr, bArr.length + 1024);
            }
            byte[] bArr2 = this.f2577e;
            int i8 = this.g;
            int i9 = pVar.read(bArr2, i8, bArr2.length - i8);
            if (i9 != -1) {
                this.g += i9;
            }
            long length = pVar.getLength();
            if (length != -1) {
                i4 = 0;
                if (this.g == length) {
                    try {
                        j4 = this.f2581j;
                        if (j4 != -9223372036854775807L) {
                            kVar = new k(j4, true);
                        } else {
                            kVar = k.f2584c;
                        }
                        this.f2574a.a(this.f2577e, 0, this.g, kVar, new E0.a(5, this));
                        Collections.sort(arrayList);
                        this.f2580i = new long[arrayList.size()];
                        for (i5 = i4; i5 < arrayList.size(); i5++) {
                            this.f2580i[i5] = ((g) arrayList.get(i5)).f2572k;
                        }
                        this.f2577e = G.f2731b;
                        this.f2579h = 4;
                    } catch (RuntimeException e5) {
                        throw H.a(e5, "SubtitleParser failed.");
                    }
                }
            } else {
                i4 = 0;
            }
            if (i9 == -1) {
                j4 = this.f2581j;
                if (j4 != -9223372036854775807L) {
                    kVar = new k(j4, true);
                } else {
                    kVar = k.f2584c;
                }
                this.f2574a.a(this.f2577e, 0, this.g, kVar, new E0.a(5, this));
                Collections.sort(arrayList);
                this.f2580i = new long[arrayList.size()];
                while (i5 < arrayList.size()) {
                    this.f2580i[i5] = ((g) arrayList.get(i5)).f2572k;
                }
                this.f2577e = G.f2731b;
                this.f2579h = 4;
            }
        } else {
            i4 = 0;
        }
        if (this.f2579h == 3) {
            if (pVar.d(pVar.getLength() != -1 ? p095w1.g.c(pVar.getLength()) : 1024) == -1) {
                long j5 = this.f2581j;
                for (int iF = j5 == -9223372036854775807L ? i4 : G.f(this.f2580i, j5, true); iF < arrayList.size(); iF++) {
                    f((g) arrayList.get(iF));
                }
                this.f2579h = 4;
            }
        }
        if (this.f2579h == 4) {
            return -1;
        }
        return i4;
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        p000a.a.u(this.f2579h == 0);
        F fU = qVar.u(0, 3);
        this.f2578f = fU;
        C0091p c0091p = this.f2575b;
        if (c0091p != null) {
            fU.a(c0091p);
            qVar.f();
            qVar.o(new w(-9223372036854775807L, new long[]{0}, new long[]{0}));
        }
        this.f2579h = 1;
    }

    public final void f(g gVar) {
        this.f2578f.getClass();
        byte[] bArr = gVar.f2573l;
        int length = bArr.length;
        s sVar = this.d;
        sVar.getClass();
        sVar.K(bArr, bArr.length);
        this.f2578f.e(length, sVar);
        this.f2578f.g(gVar.f2572k, 1, length, 0, null);
    }

    @Override // p104z0.o
    public final void release() {
        if (this.f2579h == 5) {
            return;
        }
        this.f2574a.reset();
        this.f2579h = 5;
    }
}
