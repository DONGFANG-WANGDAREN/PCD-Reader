package T0;

/* JADX INFO: loaded from: classes.dex */
public final class q implements p104z0.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r[] f1923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1924c;

    public q(long j4, r[] rVarArr, int i4) {
        this.f1922a = j4;
        this.f1923b = rVarArr;
        this.f1924c = i4;
    }

    @Override // p104z0.y
    public final boolean d() {
        return true;
    }

    @Override // p104z0.y
    public final p104z0.x e(long j4) {
        long j5;
        long jMin;
        long j6;
        long j7;
        int iB;
        long j8 = j4;
        r[] rVarArr = this.f1923b;
        int length = rVarArr.length;
        p104z0.z zVar = p104z0.z.f9397c;
        if (length == 0) {
            return new p104z0.x(zVar, zVar);
        }
        int i4 = this.f1924c;
        int i5 = -1;
        if (i4 != -1) {
            A a4 = rVarArr[i4].f1926b;
            int iA = a4.a(j8);
            if (iA == -1) {
                iA = a4.b(j8);
            }
            long[] jArr = a4.f1829c;
            long[] jArr2 = a4.f1831f;
            if (iA == -1) {
                return new p104z0.x(zVar, zVar);
            }
            long j9 = jArr2[iA];
            j5 = jArr[iA];
            if (j9 >= j8 || iA >= a4.f1828b - 1 || (iB = a4.b(j8)) == -1 || iB == iA) {
                j7 = -1;
                j6 = -9223372036854775807L;
            } else {
                j6 = jArr2[iB];
                j7 = jArr[iB];
            }
            jMin = j7;
            j8 = j9;
        } else {
            j5 = Long.MAX_VALUE;
            jMin = -1;
            j6 = -9223372036854775807L;
        }
        int i6 = 0;
        long jMin2 = j5;
        while (i6 < rVarArr.length) {
            if (i6 != i4) {
                A a5 = rVarArr[i6].f1926b;
                long[] jArr3 = a5.f1829c;
                int iA2 = a5.a(j8);
                if (iA2 == i5) {
                    iA2 = a5.b(j8);
                }
                if (iA2 != i5) {
                    jMin2 = Math.min(jArr3[iA2], jMin2);
                }
                if (j6 != -9223372036854775807L) {
                    long j10 = j6;
                    int iA3 = a5.a(j10);
                    if (iA3 == -1) {
                        iA3 = a5.b(j10);
                    }
                    if (iA3 == -1) {
                        j6 = j10;
                    } else {
                        j6 = j10;
                        jMin = Math.min(jArr3[iA3], jMin);
                    }
                }
            } else {
                j6 = j6;
            }
            i6++;
            j6 = j6;
            i5 = -1;
        }
        long j11 = j6;
        p104z0.z zVar2 = new p104z0.z(j8, jMin2);
        return j11 == -9223372036854775807L ? new p104z0.x(zVar2, zVar2) : new p104z0.x(zVar2, new p104z0.z(j11, jMin));
    }

    @Override // p104z0.y
    public final long g() {
        return this.f1922a;
    }
}
