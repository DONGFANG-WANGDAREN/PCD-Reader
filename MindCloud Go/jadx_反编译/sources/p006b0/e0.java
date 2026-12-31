package p006b0;

import U.J;
import U.P;
import U.T;
import X.G;
import android.os.SystemClock;
import java.util.List;
import p072r0.B;
import p072r0.k0;
import p086u0.v;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {
    public static final B u = new B(new Object());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f4197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f4198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4199c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0175j f4201f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k0 f4202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v f4203i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f4204j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final B f4205k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f4206l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f4207m;
    public final int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final J f4208o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f4209p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile long f4210q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile long f4211r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile long f4212s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile long f4213t;

    public e0(T t4, B b5, long j4, long j5, int i4, C0175j c0175j, boolean z4, k0 k0Var, v vVar, List list, B b6, boolean z5, int i5, int i6, J j6, long j7, long j8, long j9, long j10, boolean z6) {
        this.f4197a = t4;
        this.f4198b = b5;
        this.f4199c = j4;
        this.d = j5;
        this.f4200e = i4;
        this.f4201f = c0175j;
        this.g = z4;
        this.f4202h = k0Var;
        this.f4203i = vVar;
        this.f4204j = list;
        this.f4205k = b6;
        this.f4206l = z5;
        this.f4207m = i5;
        this.n = i6;
        this.f4208o = j6;
        this.f4210q = j7;
        this.f4211r = j8;
        this.f4212s = j9;
        this.f4213t = j10;
        this.f4209p = z6;
    }

    public static e0 k(v vVar) {
        P p2 = T.f2116a;
        k0 k0Var = k0.d;
        a0 a0Var = a0.f8942o;
        J j4 = J.d;
        B b5 = u;
        return new e0(p2, b5, -9223372036854775807L, 0L, 1, null, false, k0Var, vVar, a0Var, b5, false, 1, 0, j4, 0L, 0L, 0L, 0L, false);
    }

    public final e0 a() {
        return new e0(this.f4197a, this.f4198b, this.f4199c, this.d, this.f4200e, this.f4201f, this.g, this.f4202h, this.f4203i, this.f4204j, this.f4205k, this.f4206l, this.f4207m, this.n, this.f4208o, this.f4210q, this.f4211r, l(), SystemClock.elapsedRealtime(), this.f4209p);
    }

    public final e0 b(boolean z4) {
        return new e0(this.f4197a, this.f4198b, this.f4199c, this.d, this.f4200e, this.f4201f, z4, this.f4202h, this.f4203i, this.f4204j, this.f4205k, this.f4206l, this.f4207m, this.n, this.f4208o, this.f4210q, this.f4211r, this.f4212s, this.f4213t, this.f4209p);
    }

    public final e0 c(B b5) {
        return new e0(this.f4197a, this.f4198b, this.f4199c, this.d, this.f4200e, this.f4201f, this.g, this.f4202h, this.f4203i, this.f4204j, b5, this.f4206l, this.f4207m, this.n, this.f4208o, this.f4210q, this.f4211r, this.f4212s, this.f4213t, this.f4209p);
    }

    public final e0 d(B b5, long j4, long j5, long j6, long j7, k0 k0Var, v vVar, List list) {
        return new e0(this.f4197a, b5, j5, j6, this.f4200e, this.f4201f, this.g, k0Var, vVar, list, this.f4205k, this.f4206l, this.f4207m, this.n, this.f4208o, this.f4210q, j7, j4, SystemClock.elapsedRealtime(), this.f4209p);
    }

    public final e0 e(int i4, int i5, boolean z4) {
        return new e0(this.f4197a, this.f4198b, this.f4199c, this.d, this.f4200e, this.f4201f, this.g, this.f4202h, this.f4203i, this.f4204j, this.f4205k, z4, i4, i5, this.f4208o, this.f4210q, this.f4211r, this.f4212s, this.f4213t, this.f4209p);
    }

    public final e0 f(C0175j c0175j) {
        return new e0(this.f4197a, this.f4198b, this.f4199c, this.d, this.f4200e, c0175j, this.g, this.f4202h, this.f4203i, this.f4204j, this.f4205k, this.f4206l, this.f4207m, this.n, this.f4208o, this.f4210q, this.f4211r, this.f4212s, this.f4213t, this.f4209p);
    }

    public final e0 g(J j4) {
        return new e0(this.f4197a, this.f4198b, this.f4199c, this.d, this.f4200e, this.f4201f, this.g, this.f4202h, this.f4203i, this.f4204j, this.f4205k, this.f4206l, this.f4207m, this.n, j4, this.f4210q, this.f4211r, this.f4212s, this.f4213t, this.f4209p);
    }

    public final e0 h(int i4) {
        return new e0(this.f4197a, this.f4198b, this.f4199c, this.d, i4, this.f4201f, this.g, this.f4202h, this.f4203i, this.f4204j, this.f4205k, this.f4206l, this.f4207m, this.n, this.f4208o, this.f4210q, this.f4211r, this.f4212s, this.f4213t, this.f4209p);
    }

    public final e0 i(boolean z4) {
        return new e0(this.f4197a, this.f4198b, this.f4199c, this.d, this.f4200e, this.f4201f, this.g, this.f4202h, this.f4203i, this.f4204j, this.f4205k, this.f4206l, this.f4207m, this.n, this.f4208o, this.f4210q, this.f4211r, this.f4212s, this.f4213t, z4);
    }

    public final e0 j(T t4) {
        return new e0(t4, this.f4198b, this.f4199c, this.d, this.f4200e, this.f4201f, this.g, this.f4202h, this.f4203i, this.f4204j, this.f4205k, this.f4206l, this.f4207m, this.n, this.f4208o, this.f4210q, this.f4211r, this.f4212s, this.f4213t, this.f4209p);
    }

    public final long l() {
        long j4;
        long j5;
        if (!m()) {
            return this.f4212s;
        }
        do {
            j4 = this.f4213t;
            j5 = this.f4212s;
        } while (j4 != this.f4213t);
        return G.M(G.Z(j5) + ((long) ((SystemClock.elapsedRealtime() - j4) * this.f4208o.f2082a)));
    }

    public final boolean m() {
        return this.f4200e == 3 && this.f4206l && this.n == 0;
    }
}
