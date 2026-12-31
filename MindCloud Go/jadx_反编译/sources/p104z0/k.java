package p104z0;

import X.G;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class k implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f9347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f9348c;
    public final long[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f9349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f9350f;

    public k(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f9347b = iArr;
        this.f9348c = jArr;
        this.d = jArr2;
        this.f9349e = jArr3;
        int length = iArr.length;
        this.f9346a = length;
        if (length > 0) {
            this.f9350f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f9350f = 0L;
        }
    }

    @Override // p104z0.y
    public final boolean d() {
        return true;
    }

    @Override // p104z0.y
    public final x e(long j4) {
        long[] jArr = this.f9349e;
        int iF = G.f(jArr, j4, true);
        long j5 = jArr[iF];
        long[] jArr2 = this.f9348c;
        z zVar = new z(j5, jArr2[iF]);
        if (j5 >= j4 || iF == this.f9346a - 1) {
            return new x(zVar, zVar);
        }
        int i4 = iF + 1;
        return new x(zVar, new z(jArr[i4], jArr2[i4]));
    }

    @Override // p104z0.y
    public final long g() {
        return this.f9350f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.f9346a + ", sizes=" + Arrays.toString(this.f9347b) + ", offsets=" + Arrays.toString(this.f9348c) + ", timeUs=" + Arrays.toString(this.f9349e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
