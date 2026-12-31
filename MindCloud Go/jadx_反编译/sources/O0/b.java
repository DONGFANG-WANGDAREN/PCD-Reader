package O0;

import U.E;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1358a;

    public b(ArrayList arrayList) {
        this.f1358a = arrayList;
        boolean z4 = false;
        if (!arrayList.isEmpty()) {
            long j4 = ((a) arrayList.get(0)).f1356b;
            for (int i4 = 1; i4 < arrayList.size(); i4++) {
                if (((a) arrayList.get(i4)).f1355a < j4) {
                    z4 = true;
                    break;
                }
                j4 = ((a) arrayList.get(i4)).f1356b;
            }
        }
        p000a.a.i(!z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        return this.f1358a.equals(((b) obj).f1358a);
    }

    public final int hashCode() {
        return this.f1358a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.f1358a;
    }
}
