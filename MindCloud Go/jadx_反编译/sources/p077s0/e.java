package p077s0;

import R0.d;
import U.C0091p;
import U.C0093s;
import android.util.SparseArray;
import p000a.a;
import p053n0.n;
import p104z0.F;
import p104z0.k;
import p104z0.o;
import p104z0.q;
import p104z0.y;

/* JADX INFO: loaded from: classes.dex */
public final class e implements q {
    public static final C0093s u = new C0093s();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final o f8418k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f8419l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0091p f8420m;
    public final SparseArray n = new SparseArray();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final d f8421o = d.f8417a;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f8422p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public n f8423q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f8424r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public y f8425s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0091p[] f8426t;

    public e(o oVar, int i4, C0091p c0091p) {
        this.f8418k = oVar;
        this.f8419l = i4;
        this.f8420m = c0091p;
    }

    public final k a() {
        y yVar = this.f8425s;
        if (yVar instanceof k) {
            return (k) yVar;
        }
        if (yVar instanceof d) {
            return ((d) yVar).f1499a;
        }
        return null;
    }

    public final void b(n nVar, long j4, long j5) {
        this.f8423q = nVar;
        this.f8424r = j5;
        boolean z4 = this.f8422p;
        o oVar = this.f8418k;
        if (!z4) {
            oVar.e(this);
            if (j4 != -9223372036854775807L) {
                oVar.a(0L, j4);
            }
            this.f8422p = true;
            return;
        }
        if (j4 == -9223372036854775807L) {
            j4 = 0;
        }
        oVar.a(0L, j4);
        int i4 = 0;
        while (true) {
            SparseArray sparseArray = this.n;
            if (i4 >= sparseArray.size()) {
                return;
            }
            c cVar = (c) sparseArray.valueAt(i4);
            if (nVar == null) {
                cVar.f8416f = cVar.f8414c;
            } else {
                cVar.g = j5;
                F fD = nVar.d(cVar.f8412a);
                cVar.f8416f = fD;
                C0091p c0091p = cVar.f8415e;
                if (c0091p != null) {
                    fD.a(c0091p);
                }
            }
            i4++;
        }
    }

    @Override // p104z0.q
    public final void f() {
        SparseArray sparseArray = this.n;
        C0091p[] c0091pArr = new C0091p[sparseArray.size()];
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            C0091p c0091p = ((c) sparseArray.valueAt(i4)).f8415e;
            c0091p.getClass();
            c0091pArr[i4] = c0091p;
        }
        this.f8426t = c0091pArr;
    }

    @Override // p104z0.q
    public final void o(y yVar) {
        this.f8425s = yVar;
    }

    @Override // p104z0.q
    public final F u(int i4, int i5) {
        SparseArray sparseArray = this.n;
        c cVar = (c) sparseArray.get(i4);
        if (cVar == null) {
            a.u(this.f8426t == null);
            cVar = new c(i4, i5, i5 == this.f8419l ? this.f8420m : null, this.f8421o);
            n nVar = this.f8423q;
            long j4 = this.f8424r;
            if (nVar == null) {
                cVar.f8416f = cVar.f8414c;
            } else {
                cVar.g = j4;
                F fD = nVar.d(i5);
                cVar.f8416f = fD;
                C0091p c0091p = cVar.f8415e;
                if (c0091p != null) {
                    fD.a(c0091p);
                }
            }
            sparseArray.put(i4, cVar);
        }
        return cVar;
    }
}
