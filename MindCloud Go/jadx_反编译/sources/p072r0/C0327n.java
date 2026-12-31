package p072r0;

import java.util.List;
import p000a.a;
import p006b0.P;
import p091v2.F;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: renamed from: r0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0327n implements e0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a0 f8269k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f8270l;

    public C0327n(List list, List list2) {
        F fI = I.i();
        a.i(list.size() == list2.size());
        for (int i4 = 0; i4 < list.size(); i4++) {
            fI.b(new C0326m((e0) list.get(i4), (List) list2.get(i4)));
        }
        this.f8269k = fI.f();
        this.f8270l = -9223372036854775807L;
    }

    @Override // p072r0.e0
    public final boolean c() {
        int i4 = 0;
        while (true) {
            a0 a0Var = this.f8269k;
            if (i4 >= a0Var.n) {
                return false;
            }
            if (((C0326m) a0Var.get(i4)).f8267k.c()) {
                return true;
            }
            i4++;
        }
    }

    @Override // p072r0.e0
    public final long i() {
        int i4 = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            a0 a0Var = this.f8269k;
            if (i4 >= a0Var.n) {
                break;
            }
            long jI = ((C0326m) a0Var.get(i4)).f8267k.i();
            if (jI != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jI);
            }
            i4++;
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // p072r0.e0
    public final long q() {
        int i4 = 0;
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        while (true) {
            a0 a0Var = this.f8269k;
            if (i4 >= a0Var.n) {
                break;
            }
            C0326m c0326m = (C0326m) a0Var.get(i4);
            long jQ = c0326m.f8267k.q();
            I i5 = c0326m.f8268l;
            if ((i5.contains(1) || i5.contains(2) || i5.contains(4)) && jQ != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jQ);
            }
            if (jQ != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jQ);
            }
            i4++;
        }
        if (jMin != Long.MAX_VALUE) {
            this.f8270l = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j4 = this.f8270l;
        return j4 != -9223372036854775807L ? j4 : jMin2;
    }

    @Override // p072r0.e0
    public final boolean s(P p2) {
        boolean zS;
        boolean z4 = false;
        do {
            long jI = i();
            if (jI == Long.MIN_VALUE) {
                return z4;
            }
            int i4 = 0;
            zS = false;
            while (true) {
                a0 a0Var = this.f8269k;
                if (i4 >= a0Var.n) {
                    break;
                }
                long jI2 = ((C0326m) a0Var.get(i4)).f8267k.i();
                boolean z5 = jI2 != Long.MIN_VALUE && jI2 <= p2.f4086a;
                if (jI2 == jI || z5) {
                    zS |= ((C0326m) a0Var.get(i4)).f8267k.s(p2);
                }
                i4++;
            }
            z4 |= zS;
        } while (zS);
        return z4;
    }

    @Override // p072r0.e0
    public final void x(long j4) {
        int i4 = 0;
        while (true) {
            a0 a0Var = this.f8269k;
            if (i4 >= a0Var.n) {
                return;
            }
            ((C0326m) a0Var.get(i4)).x(j4);
            i4++;
        }
    }
}
