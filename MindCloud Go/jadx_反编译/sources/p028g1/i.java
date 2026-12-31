package p028g1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f5475e = {0, 0, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5478c;
    public byte[] d;

    public final void a(byte[] bArr, int i4, int i5) {
        if (this.f5476a) {
            int i6 = i5 - i4;
            byte[] bArr2 = this.d;
            int length = bArr2.length;
            int i7 = this.f5477b + i6;
            if (length < i7) {
                this.d = Arrays.copyOf(bArr2, i7 * 2);
            }
            System.arraycopy(bArr, i4, this.d, this.f5477b, i6);
            this.f5477b += i6;
        }
    }
}
