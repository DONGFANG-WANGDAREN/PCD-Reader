package p067q0;

import U.C0091p;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7979c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7981f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f7983i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0091p[] f7984j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f7985k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f7986l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f7987m;
    public final List n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long[] f7988o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f7989p;

    public b(String str, String str2, int i4, String str3, long j4, String str4, int i5, int i6, int i7, int i8, String str5, C0091p[] c0091pArr, List list, long[] jArr, long j5) {
        this.f7986l = str;
        this.f7987m = str2;
        this.f7977a = i4;
        this.f7978b = str3;
        this.f7979c = j4;
        this.d = str4;
        this.f7980e = i5;
        this.f7981f = i6;
        this.g = i7;
        this.f7982h = i8;
        this.f7983i = str5;
        this.f7984j = c0091pArr;
        this.n = list;
        this.f7988o = jArr;
        this.f7989p = j5;
        this.f7985k = list.size();
    }

    public final b a(C0091p[] c0091pArr) {
        return new b(this.f7986l, this.f7987m, this.f7977a, this.f7978b, this.f7979c, this.d, this.f7980e, this.f7981f, this.g, this.f7982h, this.f7983i, c0091pArr, this.n, this.f7988o, this.f7989p);
    }

    public final long b(int i4) {
        if (i4 == this.f7985k - 1) {
            return this.f7989p;
        }
        long[] jArr = this.f7988o;
        return jArr[i4 + 1] - jArr[i4];
    }
}
