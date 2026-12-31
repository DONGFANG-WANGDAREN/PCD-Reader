package R0;

import p104z0.p;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final long[] d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f1611a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1613c;

    public static long a(int i4, boolean z4, byte[] bArr) {
        long j4 = ((long) bArr[0]) & 255;
        if (z4) {
            j4 &= ~d[i4 - 1];
        }
        for (int i5 = 1; i5 < i4; i5++) {
            j4 = (j4 << 8) | (((long) bArr[i5]) & 255);
        }
        return j4;
    }

    public final long b(p pVar, boolean z4, boolean z5, int i4) {
        int i5;
        int i6 = this.f1612b;
        byte[] bArr = this.f1611a;
        if (i6 == 0) {
            if (!pVar.h(bArr, 0, 1, z4)) {
                return -1L;
            }
            int i7 = bArr[0] & 255;
            int i8 = 0;
            while (true) {
                if (i8 >= 8) {
                    i5 = -1;
                    break;
                }
                if ((d[i8] & ((long) i7)) != 0) {
                    i5 = i8 + 1;
                    break;
                }
                i8++;
            }
            this.f1613c = i5;
            if (i5 == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f1612b = 1;
        }
        int i9 = this.f1613c;
        if (i9 > i4) {
            this.f1612b = 0;
            return -2L;
        }
        if (i9 != 1) {
            pVar.readFully(bArr, 1, i9 - 1);
        }
        this.f1612b = 0;
        return a(this.f1613c, z5, bArr);
    }
}
