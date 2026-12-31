package p082t0;

import W0.a;
import java.util.ArrayList;
import p072r0.Y;
import p091v2.A;
import p091v2.C0377q;
import p091v2.F;
import p091v2.G;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final A f8503b = new A(new C0377q(new Y(2), p091v2.Y.f8935l), new C0377q(new Y(3), p091v2.Y.f8936m));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f8504a = new ArrayList();

    @Override // p082t0.a
    public final I a(long j4) {
        ArrayList arrayList = this.f8504a;
        if (!arrayList.isEmpty()) {
            if (j4 >= ((a) arrayList.get(0)).f2563b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    a aVar = (a) arrayList.get(i4);
                    if (j4 >= aVar.f2563b && j4 < aVar.d) {
                        arrayList2.add(aVar);
                    }
                    if (j4 < aVar.f2563b) {
                        break;
                    }
                }
                a0 a0VarP = I.p(f8503b, arrayList2);
                F fI = I.i();
                for (int i5 = 0; i5 < a0VarP.n; i5++) {
                    fI.c(((a) a0VarP.get(i5)).f2562a);
                }
                return fI.f();
            }
        }
        G g = I.f8912l;
        return a0.f8942o;
    }

    @Override // p082t0.a
    public final long b(long j4) {
        int i4 = 0;
        long jMin = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.f8504a;
            if (i4 >= arrayList.size()) {
                break;
            }
            long j5 = ((a) arrayList.get(i4)).f2563b;
            long j6 = ((a) arrayList.get(i4)).d;
            if (j4 < j5) {
                if (jMin != -9223372036854775807L) {
                    jMin = Math.min(jMin, j5);
                    break;
                }
                jMin = j5;
                break;
            }
            if (j4 < j6) {
                jMin = jMin == -9223372036854775807L ? j6 : Math.min(jMin, j6);
            }
            i4++;
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // p082t0.a
    public final long c(long j4) {
        ArrayList arrayList = this.f8504a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j4 < ((a) arrayList.get(0)).f2563b) {
            return -9223372036854775807L;
        }
        long jMax = ((a) arrayList.get(0)).f2563b;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            long j5 = ((a) arrayList.get(i4)).f2563b;
            long j6 = ((a) arrayList.get(i4)).d;
            if (j6 > j4) {
                if (j5 > j4) {
                    break;
                }
                jMax = Math.max(jMax, j5);
            } else {
                jMax = Math.max(jMax, j6);
            }
        }
        return jMax;
    }

    @Override // p082t0.a
    public final void clear() {
        this.f8504a.clear();
    }

    @Override // p082t0.a
    public final boolean d(a aVar, long j4) {
        long j5 = aVar.f2563b;
        p000a.a.i(j5 != -9223372036854775807L);
        p000a.a.i(aVar.f2564c != -9223372036854775807L);
        boolean z4 = j5 <= j4 && j4 < aVar.d;
        ArrayList arrayList = this.f8504a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j5 >= ((a) arrayList.get(size)).f2563b) {
                arrayList.add(size + 1, aVar);
                return z4;
            }
        }
        arrayList.add(0, aVar);
        return z4;
    }

    @Override // p082t0.a
    public final void e(long j4) {
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.f8504a;
            if (i4 >= arrayList.size()) {
                return;
            }
            long j5 = ((a) arrayList.get(i4)).f2563b;
            if (j4 > j5 && j4 > ((a) arrayList.get(i4)).d) {
                arrayList.remove(i4);
                i4--;
            } else if (j4 < j5) {
                return;
            }
            i4++;
        }
    }
}
