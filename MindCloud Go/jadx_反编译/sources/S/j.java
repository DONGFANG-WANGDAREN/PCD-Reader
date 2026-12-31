package S;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p091v2.G;
import p091v2.I;
import p091v2.a0;
import p091v2.r;

/* JADX INFO: loaded from: classes.dex */
public final class j implements p082t0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f1747a;

    public j(int i4) {
        switch (i4) {
            case 2:
                this.f1747a = new ArrayList();
                break;
            default:
                this.f1747a = new ArrayList();
                new HashMap();
                new HashMap();
                break;
        }
    }

    @Override // p082t0.a
    public I a(long j4) {
        int iG = g(j4);
        if (iG == 0) {
            G g = I.f8912l;
            return a0.f8942o;
        }
        W0.a aVar = (W0.a) this.f1747a.get(iG - 1);
        long j5 = aVar.d;
        if (j5 == -9223372036854775807L || j4 < j5) {
            return aVar.f2562a;
        }
        G g5 = I.f8912l;
        return a0.f8942o;
    }

    @Override // p082t0.a
    public long b(long j4) {
        ArrayList arrayList = this.f1747a;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j4 < ((W0.a) arrayList.get(0)).f2563b) {
            return ((W0.a) arrayList.get(0)).f2563b;
        }
        for (int i4 = 1; i4 < arrayList.size(); i4++) {
            W0.a aVar = (W0.a) arrayList.get(i4);
            long j5 = aVar.f2563b;
            long j6 = aVar.f2563b;
            if (j4 < j5) {
                long j7 = ((W0.a) arrayList.get(i4 - 1)).d;
                return (j7 == -9223372036854775807L || j7 <= j4 || j7 >= j6) ? j6 : j7;
            }
        }
        long j8 = ((W0.a) r.j(arrayList)).d;
        if (j8 == -9223372036854775807L || j4 >= j8) {
            return Long.MIN_VALUE;
        }
        return j8;
    }

    @Override // p082t0.a
    public long c(long j4) {
        ArrayList arrayList = this.f1747a;
        if (arrayList.isEmpty() || j4 < ((W0.a) arrayList.get(0)).f2563b) {
            return -9223372036854775807L;
        }
        for (int i4 = 1; i4 < arrayList.size(); i4++) {
            long j5 = ((W0.a) arrayList.get(i4)).f2563b;
            if (j4 == j5) {
                return j5;
            }
            if (j4 < j5) {
                W0.a aVar = (W0.a) arrayList.get(i4 - 1);
                long j6 = aVar.d;
                return (j6 == -9223372036854775807L || j6 > j4) ? aVar.f2563b : j6;
            }
        }
        W0.a aVar2 = (W0.a) r.j(arrayList);
        long j7 = aVar2.d;
        return (j7 == -9223372036854775807L || j4 < j7) ? aVar2.f2563b : j7;
    }

    @Override // p082t0.a
    public void clear() {
        this.f1747a.clear();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // p082t0.a
    public boolean d(W0.a aVar, long j4) {
        boolean z4;
        ArrayList arrayList = this.f1747a;
        long j5 = aVar.f2563b;
        p000a.a.i(j5 != -9223372036854775807L);
        if (j5 <= j4) {
            long j6 = aVar.d;
            if (j6 == -9223372036854775807L || j4 < j6) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j5 >= ((W0.a) arrayList.get(size)).f2563b) {
                arrayList.add(size + 1, aVar);
                return z4;
            }
            if (((W0.a) arrayList.get(size)).f2563b <= j4) {
                z4 = false;
            }
        }
        arrayList.add(0, aVar);
        return z4;
    }

    @Override // p082t0.a
    public void e(long j4) {
        ArrayList arrayList = this.f1747a;
        int iG = g(j4);
        if (iG == 0) {
            return;
        }
        long j5 = ((W0.a) arrayList.get(iG - 1)).d;
        if (j5 == -9223372036854775807L || j5 >= j4) {
            iG--;
        }
        arrayList.subList(0, iG).clear();
    }

    public List f() {
        ArrayList arrayList;
        if (this.f1747a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f1747a) {
            arrayList = new ArrayList(this.f1747a);
        }
        return arrayList;
    }

    public int g(long j4) {
        ArrayList arrayList = this.f1747a;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (j4 < ((W0.a) arrayList.get(i4)).f2563b) {
                return i4;
            }
        }
        return arrayList.size();
    }
}
