package X0;

import W0.i;

/* JADX INFO: loaded from: classes.dex */
public final class g extends i implements Comparable {
    public long u;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        g gVar = (g) obj;
        if (d(4) != gVar.d(4)) {
            return d(4) ? 1 : -1;
        }
        long j4 = this.f3328q - gVar.f3328q;
        if (j4 == 0) {
            j4 = this.u - gVar.u;
            if (j4 == 0) {
                return 0;
            }
        }
        return j4 > 0 ? 1 : -1;
    }
}
