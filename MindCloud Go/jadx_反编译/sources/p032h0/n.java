package p032h0;

import G3.c;
import T2.d;
import U.C0091p;
import X.G;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import p001a0.f;
import p066q.a;
import p072r0.c0;
import p095w1.g;

/* JADX INFO: loaded from: classes.dex */
public final class n implements c0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5861k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r f5862l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5863m = -1;

    public n(r rVar, int i4) {
        this.f5862l = rVar;
        this.f5861k = i4;
    }

    @Override // p072r0.c0
    public final void a() throws IOException {
        int i4 = this.f5863m;
        r rVar = this.f5862l;
        if (i4 == -2) {
            rVar.k();
            throw new c(a.d("Unable to bind a sample queue to TrackGroup with MIME type ", rVar.f5891S.a(this.f5861k).d[0].n, "."));
        }
        if (i4 == -1) {
            rVar.G();
        } else if (i4 != -3) {
            rVar.G();
            rVar.f5879F[i4].z();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    public final void b() {
        p000a.a.i(this.f5863m == -1);
        r rVar = this.f5862l;
        rVar.k();
        rVar.f5893U.getClass();
        int[] iArr = rVar.f5893U;
        int i4 = this.f5861k;
        int i5 = iArr[i4];
        if (i5 != -1) {
            boolean[] zArr = rVar.f5896X;
            if (zArr[i5]) {
                i5 = -2;
            } else {
                zArr[i5] = true;
            }
        } else if (rVar.f5892T.contains(rVar.f5891S.a(i4))) {
            i5 = -3;
        } else {
            i5 = -2;
        }
        this.f5863m = i5;
    }

    public final boolean c() {
        int i4 = this.f5863m;
        return (i4 == -1 || i4 == -3 || i4 == -2) ? false : true;
    }

    @Override // p072r0.c0
    public final int f(d dVar, f fVar, int i4) {
        C0091p c0091p;
        if (this.f5863m == -3) {
            fVar.b(4);
            return -4;
        }
        if (c()) {
            int i5 = this.f5863m;
            r rVar = this.f5862l;
            ArrayList arrayList = rVar.x;
            if (!rVar.E()) {
                int i6 = 0;
                if (!arrayList.isEmpty()) {
                    int i7 = 0;
                    loop0: while (i7 < arrayList.size() - 1) {
                        int i8 = ((k) arrayList.get(i7)).u;
                        int length = rVar.f5879F.length;
                        for (int i9 = 0; i9 < length; i9++) {
                            if (rVar.f5896X[i9] && rVar.f5879F[i9].B() == i8) {
                                break loop0;
                            }
                        }
                        i7++;
                    }
                    G.R(arrayList, 0, i7);
                    k kVar = (k) arrayList.get(0);
                    C0091p c0091p2 = kVar.n;
                    if (!c0091p2.equals(rVar.f5889Q)) {
                        rVar.u.b(rVar.f5908l, c0091p2, kVar.f8430o, kVar.f8431p, kVar.f8432q);
                    }
                    rVar.f5889Q = c0091p2;
                }
                if (arrayList.isEmpty() || ((k) arrayList.get(0)).g()) {
                    int iC = rVar.f5879F[i5].C(dVar, fVar, i4, rVar.f5902d0);
                    if (iC == -5) {
                        C0091p c0091pD = (C0091p) dVar.f2006m;
                        c0091pD.getClass();
                        if (i5 == rVar.L) {
                            int iC2 = g.c(rVar.f5879F[i5].B());
                            while (i6 < arrayList.size() && ((k) arrayList.get(i6)).u != iC2) {
                                i6++;
                            }
                            if (i6 < arrayList.size()) {
                                c0091p = ((k) arrayList.get(i6)).n;
                            } else {
                                c0091p = rVar.f5888P;
                                c0091p.getClass();
                            }
                            c0091pD = c0091pD.d(c0091p);
                        }
                        dVar.f2006m = c0091pD;
                    }
                    return iC;
                }
            }
        }
        return -3;
    }

    @Override // p072r0.c0
    public final boolean k() {
        if (this.f5863m == -3) {
            return true;
        }
        if (!c()) {
            return false;
        }
        int i4 = this.f5863m;
        r rVar = this.f5862l;
        return !rVar.E() && rVar.f5879F[i4].x(rVar.f5902d0);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    @Override // p072r0.c0
    public final int o(long j4) {
        Object next;
        Object obj;
        if (!c()) {
            return 0;
        }
        int i4 = this.f5863m;
        r rVar = this.f5862l;
        if (rVar.E()) {
            return 0;
        }
        q qVar = rVar.f5879F[i4];
        int iV = qVar.v(j4, rVar.f5902d0);
        ArrayList arrayList = rVar.x;
        if (arrayList == null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                do {
                    next = it.next();
                } while (it.hasNext());
                obj = next;
            } else {
                obj = null;
            }
        } else if (arrayList.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList.get(arrayList.size() - 1);
        }
        k kVar = (k) obj;
        if (kVar != null && !kVar.g()) {
            iV = Math.min(iV, kVar.f(i4) - qVar.t());
        }
        qVar.H(iV);
        return iV;
    }
}
