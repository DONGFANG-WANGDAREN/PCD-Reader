package p024f0;

import C1.i;
import U.C0091p;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;
import p099x2.a;

/* JADX INFO: loaded from: classes.dex */
public final class p extends n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f5302j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f5303k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f5304l;

    public p(j jVar, long j4, long j5, long j6, long j7, long j8, List list, long j9, i iVar, i iVar2, long j10, long j11) {
        super(jVar, j4, j5, j6, j8, list, j9, j10, j11);
        this.f5302j = iVar;
        this.f5303k = iVar2;
        this.f5304l = j7;
    }

    @Override // p024f0.s
    public final j a(m mVar) {
        i iVar = this.f5302j;
        if (iVar == null) {
            return this.f5308a;
        }
        C0091p c0091p = mVar.f5293k;
        return new j(0L, -1L, iVar.y(c0091p.f2255a, 0L, c0091p.f2262j, 0L));
    }

    @Override // p024f0.n
    public final long d(long j4) {
        List list = this.f5298f;
        if (list != null) {
            return list.size();
        }
        long j5 = this.f5304l;
        if (j5 != -1) {
            return (j5 - this.d) + 1;
        }
        if (j4 == -9223372036854775807L) {
            return -1L;
        }
        BigInteger bigIntegerMultiply = BigInteger.valueOf(j4).multiply(BigInteger.valueOf(this.f5309b));
        BigInteger bigIntegerMultiply2 = BigInteger.valueOf(this.f5297e).multiply(BigInteger.valueOf(1000000L));
        RoundingMode roundingMode = RoundingMode.CEILING;
        int i4 = a.f9243a;
        return new BigDecimal(bigIntegerMultiply).divide(new BigDecimal(bigIntegerMultiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // p024f0.n
    public final j h(k kVar, long j4) {
        long j5 = this.d;
        List list = this.f5298f;
        long j6 = list != null ? ((q) list.get((int) (j4 - j5))).f5305a : (j4 - j5) * this.f5297e;
        C0091p c0091p = kVar.f5293k;
        return new j(0L, -1L, this.f5303k.y(c0091p.f2255a, j4, c0091p.f2262j, j6));
    }
}
