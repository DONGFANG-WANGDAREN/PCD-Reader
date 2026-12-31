package Y;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Comparable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f3082l = -9223372036854775807L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f3081k = new ArrayList();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f3082l, ((u) obj).f3082l);
    }
}
