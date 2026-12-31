package U;

import p091v2.f0;

/* JADX INFO: loaded from: classes.dex */
public class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2144c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2145e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2146f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p091v2.I f2148i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p091v2.I f2149j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p091v2.I f2150k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p091v2.I f2151l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p091v2.I f2152m;
    public final int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f2153o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p091v2.I f2154p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final W f2155q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final p091v2.I f2156r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final p091v2.I f2157s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f2158t;
    public final f0 u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final p091v2.M f2159v;

    static {
        new Y(new X());
        X.G.G(1);
        X.G.G(2);
        X.G.G(3);
        X.G.G(4);
        A2.j.m(5, 6, 7, 8, 9);
        A2.j.m(10, 11, 12, 13, 14);
        A2.j.m(15, 16, 17, 18, 19);
        A2.j.m(20, 21, 22, 23, 24);
        A2.j.m(25, 26, 27, 28, 29);
        A2.j.m(30, 31, 32, 33, 34);
        X.G.G(35);
        X.G.G(36);
        X.G.G(37);
        X.G.G(38);
    }

    public Y(X x) {
        this.f2142a = x.f2124a;
        this.f2143b = x.f2125b;
        this.f2144c = x.f2126c;
        this.d = x.d;
        this.f2145e = x.f2127e;
        this.f2146f = x.f2128f;
        this.g = x.g;
        this.f2147h = x.f2129h;
        this.f2148i = x.f2130i;
        this.f2149j = x.f2131j;
        this.f2150k = x.f2132k;
        this.f2151l = x.f2133l;
        this.n = x.n;
        this.f2152m = x.f2134m;
        this.f2153o = x.f2135o;
        this.f2154p = x.f2136p;
        this.f2155q = x.f2137q;
        this.f2156r = x.f2138r;
        this.f2158t = x.f2139s;
        this.f2157s = x.f2140t;
        this.u = f0.a(x.u);
        this.f2159v = p091v2.M.j(x.f2141v);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Y y = (Y) obj;
        if (this.f2142a != y.f2142a || this.f2143b != y.f2143b || this.f2144c != y.f2144c || this.d != y.d || this.f2147h != y.f2147h || this.f2145e != y.f2145e || this.f2146f != y.f2146f || this.g != y.g || !this.f2148i.equals(y.f2148i) || !this.f2149j.equals(y.f2149j) || !this.f2150k.equals(y.f2150k) || !this.f2151l.equals(y.f2151l) || this.n != y.n || !this.f2152m.equals(y.f2152m) || this.f2153o != y.f2153o || !this.f2154p.equals(y.f2154p) || !this.f2155q.equals(y.f2155q) || !this.f2157s.equals(y.f2157s) || !this.f2156r.equals(y.f2156r) || this.f2158t != y.f2158t) {
            return false;
        }
        f0 f0Var = y.u;
        f0 f0Var2 = this.u;
        f0Var2.getClass();
        return p091v2.r.f(f0Var2, f0Var) && this.f2159v.equals(y.f2159v);
    }

    public int hashCode() {
        int iHashCode = (this.f2154p.hashCode() + ((((this.f2152m.hashCode() + ((((this.f2151l.hashCode() + ((this.f2150k.hashCode() + ((this.f2149j.hashCode() + ((this.f2148i.hashCode() + ((((((((((((((((this.f2142a + 31) * 31) + this.f2143b) * 31) + this.f2144c) * 31) + this.d) * 28629151) + (this.f2147h ? 1 : 0)) * 31) + this.f2145e) * 31) + this.f2146f) * 31) + (this.g ? 1 : 0)) * 31)) * 31)) * 31)) * 961)) * 961) + this.n) * 31)) * 31) + this.f2153o) * 31)) * 31;
        this.f2155q.getClass();
        return this.f2159v.hashCode() + ((this.u.hashCode() + ((this.f2157s.hashCode() + ((((this.f2156r.hashCode() + ((iHashCode + 29791) * 961)) * 961) + (this.f2158t ? 1 : 0)) * 31)) * 887503681)) * 31);
    }
}
