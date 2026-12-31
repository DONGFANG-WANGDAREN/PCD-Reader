package h1;

import T0.h;
import X.G;
import java.math.RoundingMode;
import p104z0.x;
import p104z0.y;
import p104z0.z;

/* JADX INFO: loaded from: classes.dex */
public final class g implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f5961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5963c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5964e;

    public g(h hVar, int i4, long j4, long j5) {
        this.f5961a = hVar;
        this.f5962b = i4;
        this.f5963c = j4;
        long j6 = (j5 - j4) / ((long) hVar.f1858c);
        this.d = j6;
        this.f5964e = h(j6);
    }

    @Override // p104z0.y
    public final boolean d() {
        return true;
    }

    @Override // p104z0.y
    public final x e(long j4) {
        h hVar = this.f5961a;
        long j5 = (((long) hVar.f1857b) * j4) / (((long) this.f5962b) * 1000000);
        long j6 = this.d;
        long jK = G.k(j5, 0L, j6 - 1);
        long j7 = ((long) hVar.f1858c) * jK;
        long j8 = this.f5963c;
        long jH = h(jK);
        z zVar = new z(jH, j7 + j8);
        if (jH >= j4 || jK == j6 - 1) {
            return new x(zVar, zVar);
        }
        long j9 = jK + 1;
        return new x(zVar, new z(h(j9), (((long) hVar.f1858c) * j9) + j8));
    }

    @Override // p104z0.y
    public final long g() {
        return this.f5964e;
    }

    public final long h(long j4) {
        long j5 = j4 * ((long) this.f5962b);
        long j6 = this.f5961a.f1857b;
        String str = G.f2730a;
        return G.U(j5, 1000000L, j6, RoundingMode.DOWN);
    }
}
