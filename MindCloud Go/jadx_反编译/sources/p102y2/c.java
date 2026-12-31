package p102y2;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f9270a;

    static {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i4 = 0; i4 < 10; i4++) {
            bArr[i4 + 48] = (byte) i4;
        }
        for (int i5 = 0; i5 < 26; i5++) {
            byte b5 = (byte) (i5 + 10);
            bArr[i5 + 65] = b5;
            bArr[i5 + 97] = b5;
        }
        f9270a = bArr;
    }
}
