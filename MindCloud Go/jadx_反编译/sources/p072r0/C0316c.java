package p072r0;

import T2.d;
import U.C0090o;
import U.C0091p;
import p001a0.f;

/* JADX INFO: renamed from: r0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0316c implements c0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c0 f8211k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8212l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0317d f8213m;

    public C0316c(C0317d c0317d, c0 c0Var) {
        this.f8213m = c0317d;
        this.f8211k = c0Var;
    }

    @Override // p072r0.c0
    public final void a() {
        this.f8211k.a();
    }

    @Override // p072r0.c0
    public final int f(d dVar, f fVar, int i4) {
        C0317d c0317d = this.f8213m;
        if (c0317d.a()) {
            return -3;
        }
        if (this.f8212l) {
            fVar.f3024l = 4;
            return -4;
        }
        long jQ = c0317d.q();
        int iF = this.f8211k.f(dVar, fVar, i4);
        if (iF != -5) {
            long j4 = c0317d.f8219q;
            if (j4 == Long.MIN_VALUE || ((iF != -4 || fVar.f3328q < j4) && !(iF == -3 && jQ == Long.MIN_VALUE && !fVar.f3327p))) {
                return iF;
            }
            fVar.e();
            fVar.f3024l = 4;
            this.f8212l = true;
            return -4;
        }
        C0091p c0091p = (C0091p) dVar.f2006m;
        c0091p.getClass();
        int i5 = c0091p.f2249J;
        int i6 = c0091p.f2248I;
        if (i6 == 0 && i5 == 0) {
            return -5;
        }
        if (c0317d.f8218p != 0) {
            i6 = 0;
        }
        if (c0317d.f8219q != Long.MIN_VALUE) {
            i5 = 0;
        }
        C0090o c0090oA = c0091p.a();
        c0090oA.f2214H = i6;
        c0090oA.f2215I = i5;
        dVar.f2006m = new C0091p(c0090oA);
        return -5;
    }

    @Override // p072r0.c0
    public final boolean k() {
        return !this.f8213m.a() && this.f8211k.k();
    }

    @Override // p072r0.c0
    public final int o(long j4) {
        if (this.f8213m.a()) {
            return -3;
        }
        return this.f8211k.o(j4);
    }
}
