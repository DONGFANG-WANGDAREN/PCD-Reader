package p035i0;

import U.C0087l;

/* JADX INFO: loaded from: classes.dex */
public abstract class j implements Comparable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f6090k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f6091l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f6092m;
    public final int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f6093o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0087l f6094p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f6095q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f6096r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f6097s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f6098t;
    public final boolean u;

    public j(String str, i iVar, long j4, int i4, long j5, C0087l c0087l, String str2, String str3, long j6, long j7, boolean z4) {
        this.f6090k = str;
        this.f6091l = iVar;
        this.f6092m = j4;
        this.n = i4;
        this.f6093o = j5;
        this.f6094p = c0087l;
        this.f6095q = str2;
        this.f6096r = str3;
        this.f6097s = j6;
        this.f6098t = j7;
        this.u = z4;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Long l3 = (Long) obj;
        long jLongValue = l3.longValue();
        long j4 = this.f6093o;
        if (j4 > jLongValue) {
            return 1;
        }
        return j4 < l3.longValue() ? -1 : 0;
    }
}
