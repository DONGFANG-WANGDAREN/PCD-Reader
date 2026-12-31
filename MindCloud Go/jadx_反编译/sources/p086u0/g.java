package p086u0;

import U.C0091p;
import U.U;
import p006b0.AbstractC0166a;

/* JADX INFO: loaded from: classes.dex */
public final class g extends n implements Comparable {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f8578o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f8579p;

    public g(int i4, U u, int i5, j jVar, int i6) {
        int i7;
        super(i4, u, i5);
        this.f8578o = AbstractC0166a.n(i6, jVar.f8591B) ? 1 : 0;
        C0091p c0091p = this.n;
        int i8 = c0091p.u;
        int i9 = -1;
        if (i8 != -1 && (i7 = c0091p.f2272v) != -1) {
            i9 = i8 * i7;
        }
        this.f8579p = i9;
    }

    @Override // p086u0.n
    public final int a() {
        return this.f8578o;
    }

    @Override // p086u0.n
    public final /* bridge */ /* synthetic */ boolean b(n nVar) {
        return false;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f8579p, ((g) obj).f8579p);
    }
}
