package io.sentry.util;

import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class UUIDGenerator {
    public static long randomHalfLengthUUID() {
        byte[] bArr = new byte[8];
        SentryRandom.current().nextBytes(bArr);
        byte b5 = (byte) (bArr[6] & 15);
        bArr[6] = b5;
        bArr[6] = (byte) (b5 | 64);
        long j4 = 0;
        for (int i4 = 0; i4 < 8; i4++) {
            j4 = (j4 << 8) | ((long) (bArr[i4] & 255));
        }
        return j4;
    }

    public static UUID randomUUID() {
        byte[] bArr = new byte[16];
        SentryRandom.current().nextBytes(bArr);
        byte b5 = (byte) (bArr[6] & 15);
        bArr[6] = b5;
        bArr[6] = (byte) (b5 | 64);
        byte b6 = (byte) (bArr[8] & 63);
        bArr[8] = b6;
        bArr[8] = (byte) (b6 | 128);
        long j4 = 0;
        long j5 = 0;
        for (int i4 = 0; i4 < 8; i4++) {
            j5 = (j5 << 8) | ((long) (bArr[i4] & 255));
        }
        for (int i5 = 8; i5 < 16; i5++) {
            j4 = (j4 << 8) | ((long) (bArr[i5] & 255));
        }
        return new UUID(j5, j4);
    }
}
