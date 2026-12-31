package p086u0;

import U.C0091p;
import U.U;
import p006b0.AbstractC0166a;
import p091v2.AbstractC0385z;
import p091v2.I;
import p091v2.Y;
import p091v2.Z;

/* JADX INFO: loaded from: classes.dex */
public final class l extends n implements Comparable {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f8598o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f8599p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f8600q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f8601r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f8602s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f8603t;
    public final int u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f8604v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f8605w;
    public final boolean x;

    public l(int i4, U u, int i5, j jVar, int i6, String str, String str2) {
        int iD;
        super(i4, u, i5);
        int i7 = 0;
        this.f8599p = AbstractC0166a.n(i6, false);
        int i8 = this.n.f2258e;
        jVar.getClass();
        I i9 = jVar.f2156r;
        this.f8600q = (i8 & 1) != 0;
        this.f8601r = (i8 & 2) != 0;
        I iN = str2 != null ? I.n(str2) : i9.isEmpty() ? I.n("") : i9;
        int i10 = 0;
        while (true) {
            if (i10 >= iN.size()) {
                iD = 0;
                i10 = Integer.MAX_VALUE;
                break;
            } else {
                iD = p.d(this.n, (String) iN.get(i10), false);
                if (iD > 0) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        this.f8602s = i10;
        this.f8603t = iD;
        int i11 = str2 != null ? 1088 : 0;
        int i12 = this.n.f2259f;
        Z z4 = p.f8625k;
        int iBitCount = (i12 == 0 || i12 != i11) ? Integer.bitCount(i11 & i12) : Integer.MAX_VALUE;
        this.u = iBitCount;
        C0091p c0091p = this.n;
        this.x = (1088 & c0091p.f2259f) != 0;
        int iB = p.b(c0091p, jVar.f2157s);
        this.f8604v = iB;
        int iD2 = p.d(this.n, str, p.f(str) == null);
        this.f8605w = iD2;
        boolean z5 = iD > 0 || (i9.isEmpty() && iBitCount > 0) || ((i9.isEmpty() && iB != Integer.MAX_VALUE) || this.f8600q || (this.f8601r && iD2 > 0));
        if (AbstractC0166a.n(i6, jVar.f8591B) && z5) {
            i7 = 1;
        }
        this.f8598o = i7;
    }

    @Override // p086u0.n
    public final int a() {
        return this.f8598o;
    }

    @Override // p086u0.n
    public final /* bridge */ /* synthetic */ boolean b(n nVar) {
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(l lVar) {
        AbstractC0385z abstractC0385zC = AbstractC0385z.f9014a.c(this.f8599p, lVar.f8599p);
        Integer numValueOf = Integer.valueOf(this.f8602s);
        Integer numValueOf2 = Integer.valueOf(lVar.f8602s);
        Y y = Y.f8935l;
        Y y3 = Y.f8936m;
        AbstractC0385z abstractC0385zB = abstractC0385zC.b(numValueOf, numValueOf2, y3);
        int i4 = lVar.f8603t;
        int i5 = this.f8603t;
        AbstractC0385z abstractC0385zA = abstractC0385zB.a(i5, i4);
        int i6 = lVar.u;
        int i7 = this.u;
        AbstractC0385z abstractC0385zC2 = abstractC0385zA.a(i7, i6).b(Integer.valueOf(this.f8604v), Integer.valueOf(lVar.f8604v), y3).c(this.f8600q, lVar.f8600q);
        Boolean boolValueOf = Boolean.valueOf(this.f8601r);
        Boolean boolValueOf2 = Boolean.valueOf(lVar.f8601r);
        if (i5 != 0) {
            y = y3;
        }
        AbstractC0385z abstractC0385zA2 = abstractC0385zC2.b(boolValueOf, boolValueOf2, y).a(this.f8605w, lVar.f8605w);
        if (i7 == 0) {
            abstractC0385zA2 = abstractC0385zA2.d(this.x, lVar.x);
        }
        return abstractC0385zA2.e();
    }
}
