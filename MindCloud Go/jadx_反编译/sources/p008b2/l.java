package p008b2;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class l extends k {
    public final byte[] d;

    public l(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.d = bArr;
    }

    @Override // p008b2.k
    public final byte[] j() {
        return this.d;
    }
}
