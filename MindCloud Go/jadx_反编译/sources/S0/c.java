package S0;

import X.G;
import android.util.Pair;
import p104z0.x;
import p104z0.z;

/* JADX INFO: loaded from: classes.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f1766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f1767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1768c;

    public c(long j4, long[] jArr, long[] jArr2) {
        this.f1766a = jArr;
        this.f1767b = jArr2;
        this.f1768c = j4 == -9223372036854775807L ? G.M(jArr2[jArr2.length - 1]) : j4;
    }

    public static Pair h(long j4, long[] jArr, long[] jArr2) {
        int iF = G.f(jArr, j4, true);
        long j5 = jArr[iF];
        long j6 = jArr2[iF];
        int i4 = iF + 1;
        if (i4 == jArr.length) {
            return Pair.create(Long.valueOf(j5), Long.valueOf(j6));
        }
        long j7 = jArr[i4];
        return Pair.create(Long.valueOf(j4), Long.valueOf(((long) ((j7 == j5 ? 0.0d : (j4 - j5) / (j7 - j5)) * (jArr2[i4] - j6))) + j6));
    }

    @Override // S0.h
    public final long a(long j4) {
        return G.M(((Long) h(j4, this.f1766a, this.f1767b).second).longValue());
    }

    @Override // S0.h
    public final long b() {
        return -1L;
    }

    @Override // p104z0.y
    public final boolean d() {
        return true;
    }

    @Override // p104z0.y
    public final x e(long j4) {
        Pair pairH = h(G.Z(G.k(j4, 0L, this.f1768c)), this.f1767b, this.f1766a);
        z zVar = new z(G.M(((Long) pairH.first).longValue()), ((Long) pairH.second).longValue());
        return new x(zVar, zVar);
    }

    @Override // S0.h
    public final int f() {
        return -2147483647;
    }

    @Override // p104z0.y
    public final long g() {
        return this.f1768c;
    }
}
