package Y;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class d extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f3020m;
    public final ArrayList n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f3021o;

    public d(long j4, int i4) {
        super(i4);
        this.f3020m = j4;
        this.n = new ArrayList();
        this.f3021o = new ArrayList();
    }

    public final d e(int i4) {
        ArrayList arrayList = this.f3021o;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            d dVar = (d) arrayList.get(i5);
            if (dVar.f3024l == i4) {
                return dVar;
            }
        }
        return null;
    }

    public final e f(int i4) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            e eVar = (e) arrayList.get(i5);
            if (eVar.f3024l == i4) {
                return eVar;
            }
        }
        return null;
    }

    @Override // Y.f
    public final String toString() {
        return f.c(this.f3024l) + " leaves: " + Arrays.toString(this.n.toArray()) + " containers: " + Arrays.toString(this.f3021o.toArray());
    }
}
