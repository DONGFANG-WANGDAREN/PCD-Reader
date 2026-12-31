package U;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Object f2101q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final A f2102r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2104b;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2107f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2109i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C0097w f2110j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2111k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f2112l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f2113m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2114o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f2115p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2103a = f2101q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public A f2105c = f2102r;

    static {
        C0093s c0093s = new C0093s();
        p091v2.G g = p091v2.I.f8912l;
        p091v2.a0 a0Var = p091v2.a0.f8942o;
        List list = Collections.EMPTY_LIST;
        p091v2.a0 a0Var2 = p091v2.a0.f8942o;
        C0096v c0096v = new C0096v();
        C0099y c0099y = C0099y.f2292a;
        Uri uri = Uri.EMPTY;
        f2102r = new A("androidx.media3.common.Timeline", new C0095u(c0093s), uri != null ? new C0098x(uri, null, null, list, a0Var2, -9223372036854775807L) : null, new C0097w(c0096v), D.f2052B, c0099y);
        A2.j.m(1, 2, 3, 4, 5);
        A2.j.m(6, 7, 8, 9, 10);
        X.G.G(11);
        X.G.G(12);
        X.G.G(13);
    }

    public final boolean a() {
        return this.f2110j != null;
    }

    public final void b(A a4, Object obj, long j4, long j5, long j6, boolean z4, boolean z5, C0097w c0097w, long j7, long j8, int i4, long j9) {
        this.f2103a = f2101q;
        this.f2105c = a4 != null ? a4 : f2102r;
        if (a4 != null) {
            C0098x c0098x = a4.f2026b;
        }
        this.f2104b = null;
        this.d = obj;
        this.f2106e = j4;
        this.f2107f = j5;
        this.g = j6;
        this.f2108h = z4;
        this.f2109i = z5;
        this.f2110j = c0097w;
        this.f2112l = j7;
        this.f2113m = j8;
        this.n = 0;
        this.f2114o = i4;
        this.f2115p = j9;
        this.f2111k = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !S.class.equals(obj.getClass())) {
            return false;
        }
        S s4 = (S) obj;
        return Objects.equals(this.f2103a, s4.f2103a) && Objects.equals(this.f2105c, s4.f2105c) && Objects.equals(this.d, s4.d) && Objects.equals(this.f2110j, s4.f2110j) && this.f2106e == s4.f2106e && this.f2107f == s4.f2107f && this.g == s4.g && this.f2108h == s4.f2108h && this.f2109i == s4.f2109i && this.f2111k == s4.f2111k && this.f2112l == s4.f2112l && this.f2113m == s4.f2113m && this.n == s4.n && this.f2114o == s4.f2114o && this.f2115p == s4.f2115p;
    }

    public final int hashCode() {
        int iHashCode = (this.f2105c.hashCode() + ((this.f2103a.hashCode() + 217) * 31)) * 31;
        Object obj = this.d;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        C0097w c0097w = this.f2110j;
        int iHashCode3 = (iHashCode2 + (c0097w != null ? c0097w.hashCode() : 0)) * 31;
        long j4 = this.f2106e;
        int i4 = (iHashCode3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.f2107f;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.g;
        int i6 = (((((((i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + (this.f2108h ? 1 : 0)) * 31) + (this.f2109i ? 1 : 0)) * 31) + (this.f2111k ? 1 : 0)) * 31;
        long j7 = this.f2112l;
        int i7 = (i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.f2113m;
        int i8 = (((((i7 + ((int) (j8 ^ (j8 >>> 32)))) * 31) + this.n) * 31) + this.f2114o) * 31;
        long j9 = this.f2115p;
        return i8 + ((int) (j9 ^ (j9 >>> 32)));
    }
}
