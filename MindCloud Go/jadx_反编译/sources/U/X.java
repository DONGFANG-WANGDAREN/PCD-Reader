package U;

import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2124a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2125b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2126c = Integer.MAX_VALUE;
    public int d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2127e = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2128f = Integer.MAX_VALUE;
    public boolean g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2129h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p091v2.I f2130i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p091v2.I f2131j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p091v2.I f2132k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p091v2.I f2133l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p091v2.I f2134m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2135o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public p091v2.I f2136p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public W f2137q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p091v2.I f2138r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2139s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public p091v2.I f2140t;
    public HashMap u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public HashSet f2141v;

    public X() {
        p091v2.G g = p091v2.I.f8912l;
        p091v2.a0 a0Var = p091v2.a0.f8942o;
        this.f2130i = a0Var;
        this.f2131j = a0Var;
        this.f2132k = a0Var;
        this.f2133l = a0Var;
        this.f2134m = a0Var;
        this.n = Integer.MAX_VALUE;
        this.f2135o = Integer.MAX_VALUE;
        this.f2136p = a0Var;
        this.f2137q = W.f2123a;
        this.f2138r = a0Var;
        this.f2139s = true;
        this.f2140t = a0Var;
        this.u = new HashMap();
        this.f2141v = new HashSet();
    }

    public final void a(Y y) {
        this.f2124a = y.f2142a;
        this.f2125b = y.f2143b;
        this.f2126c = y.f2144c;
        this.d = y.d;
        this.f2127e = y.f2145e;
        this.f2128f = y.f2146f;
        this.g = y.g;
        this.f2129h = y.f2147h;
        this.f2131j = y.f2149j;
        this.f2130i = y.f2148i;
        this.f2132k = y.f2150k;
        this.f2133l = y.f2151l;
        this.f2134m = y.f2152m;
        this.n = y.n;
        this.f2135o = y.f2153o;
        this.f2136p = y.f2154p;
        this.f2137q = y.f2155q;
        this.f2138r = y.f2156r;
        this.f2139s = y.f2158t;
        this.f2140t = y.f2157s;
        this.f2141v = new HashSet(y.f2159v);
        this.u = new HashMap(y.u);
    }
}
