package T0;

import U.H;
import p104z0.AbstractC0392b;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1842c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final X.s f1844f;
    public final X.s g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1846i;

    public c(X.s sVar, X.s sVar2, boolean z4) throws H {
        this.g = sVar;
        this.f1844f = sVar2;
        this.f1843e = z4;
        sVar2.M(12);
        this.f1840a = sVar2.D();
        sVar.M(12);
        this.f1846i = sVar.D();
        AbstractC0392b.e("first_chunk must be 1", sVar.m() == 1);
        this.f1841b = -1;
    }

    public final boolean a() {
        int i4 = this.f1841b + 1;
        this.f1841b = i4;
        if (i4 == this.f1840a) {
            return false;
        }
        boolean z4 = this.f1843e;
        X.s sVar = this.f1844f;
        this.d = z4 ? sVar.F() : sVar.B();
        if (this.f1841b == this.f1845h) {
            X.s sVar2 = this.g;
            this.f1842c = sVar2.D();
            sVar2.N(4);
            int i5 = this.f1846i - 1;
            this.f1846i = i5;
            this.f1845h = i5 > 0 ? sVar2.D() - 1 : -1;
        }
        return true;
    }
}
