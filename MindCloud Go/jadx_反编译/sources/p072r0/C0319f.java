package p072r0;

import U.C0078c;
import U.Q;
import U.S;
import U.T;
import X.G;

/* JADX INFO: renamed from: r0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0319f extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8224c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f8225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8226f;

    public C0319f(T t4, long j4, long j5) throws C0320g {
        super(t4);
        if (j5 != Long.MIN_VALUE && j5 < j4) {
            throw new C0320g(2, j4, j5);
        }
        boolean z4 = false;
        if (t4.h() != 1) {
            throw new C0320g(0);
        }
        S sM = t4.m(0, new S(), 0L);
        long jMax = Math.max(0L, j4);
        if (!sM.f2111k && jMax != 0 && !sM.f2108h) {
            throw new C0320g(1);
        }
        long jMax2 = j5 == Long.MIN_VALUE ? sM.f2113m : Math.max(0L, j5);
        long j6 = sM.f2113m;
        if (j6 != -9223372036854775807L) {
            jMax2 = jMax2 > j6 ? j6 : jMax2;
            if (jMax > jMax2) {
                jMax = jMax2;
            }
        }
        this.f8224c = jMax;
        this.d = jMax2;
        this.f8225e = jMax2 != -9223372036854775807L ? jMax2 - jMax : -9223372036854775807L;
        if (sM.f2109i && (jMax2 == -9223372036854775807L || (j6 != -9223372036854775807L && jMax2 == j6))) {
            z4 = true;
        }
        this.f8226f = z4;
    }

    @Override // p072r0.r, U.T
    public final Q f(int i4, Q q4, boolean z4) {
        this.f8281b.f(0, q4, z4);
        long j4 = q4.f2099e - this.f8224c;
        long j5 = this.f8225e;
        q4.h(q4.f2096a, q4.f2097b, 0, j5 != -9223372036854775807L ? j5 - j4 : -9223372036854775807L, j4, C0078c.f2173c, false);
        return q4;
    }

    @Override // p072r0.r, U.T
    public final S m(int i4, S s4, long j4) {
        this.f8281b.m(0, s4, 0L);
        long j5 = s4.f2115p;
        long j6 = this.f8224c;
        s4.f2115p = j5 + j6;
        s4.f2113m = this.f8225e;
        s4.f2109i = this.f8226f;
        long j7 = s4.f2112l;
        if (j7 != -9223372036854775807L) {
            long jMax = Math.max(j7, j6);
            s4.f2112l = jMax;
            long j8 = this.d;
            if (j8 != -9223372036854775807L) {
                jMax = Math.min(jMax, j8);
            }
            s4.f2112l = jMax - j6;
        }
        long jZ = G.Z(j6);
        long j9 = s4.f2106e;
        if (j9 != -9223372036854775807L) {
            s4.f2106e = j9 + jZ;
        }
        long j10 = s4.f2107f;
        if (j10 != -9223372036854775807L) {
            s4.f2107f = j10 + jZ;
        }
        return s4;
    }
}
