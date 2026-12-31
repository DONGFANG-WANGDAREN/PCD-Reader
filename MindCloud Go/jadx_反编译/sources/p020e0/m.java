package p020e0;

import T2.d;
import U.C0091p;
import X.G;
import p001a0.f;
import p024f0.g;
import p072r0.c0;

/* JADX INFO: loaded from: classes.dex */
public final class m implements c0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0091p f5113k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long[] f5115m;
    public boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public g f5116o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5117p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5118q;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f5114l = new d(5);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f5119r = -9223372036854775807L;

    public m(g gVar, C0091p c0091p, boolean z4) {
        this.f5113k = c0091p;
        this.f5116o = gVar;
        this.f5115m = gVar.f5278b;
        b(gVar, z4);
    }

    public final void b(g gVar, boolean z4) {
        int i4 = this.f5118q;
        long j4 = -9223372036854775807L;
        long j5 = i4 == 0 ? -9223372036854775807L : this.f5115m[i4 - 1];
        this.n = z4;
        this.f5116o = gVar;
        long[] jArr = gVar.f5278b;
        this.f5115m = jArr;
        long j6 = this.f5119r;
        if (j6 == -9223372036854775807L) {
            if (j5 != -9223372036854775807L) {
                this.f5118q = G.b(jArr, j5, false);
            }
        } else {
            int iB = G.b(jArr, j6, true);
            this.f5118q = iB;
            if (this.n && iB == this.f5115m.length) {
                j4 = j6;
            }
            this.f5119r = j4;
        }
    }

    @Override // p072r0.c0
    public final int f(d dVar, f fVar, int i4) {
        int i5 = this.f5118q;
        boolean z4 = i5 == this.f5115m.length;
        if (z4 && !this.n) {
            fVar.f3024l = 4;
            return -4;
        }
        if ((i4 & 2) != 0 || !this.f5117p) {
            dVar.f2006m = this.f5113k;
            this.f5117p = true;
            return -5;
        }
        if (z4) {
            return -3;
        }
        if ((i4 & 1) == 0) {
            this.f5118q = i5 + 1;
        }
        if ((i4 & 4) == 0) {
            byte[] bArrH = this.f5114l.h(this.f5116o.f5277a[i5]);
            fVar.h(bArrH.length);
            fVar.f3326o.put(bArrH);
        }
        fVar.f3328q = this.f5115m[i5];
        fVar.f3024l = 1;
        return -4;
    }

    @Override // p072r0.c0
    public final boolean k() {
        return true;
    }

    @Override // p072r0.c0
    public final int o(long j4) {
        int iMax = Math.max(this.f5118q, G.b(this.f5115m, j4, true));
        int i4 = iMax - this.f5118q;
        this.f5118q = iMax;
        return i4;
    }

    @Override // p072r0.c0
    public final void a() {
    }
}
