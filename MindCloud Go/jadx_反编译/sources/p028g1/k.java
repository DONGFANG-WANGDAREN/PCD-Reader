package p028g1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f5494f = {0, 0, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5497c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f5498e;

    public final void a(byte[] bArr, int i4, int i5) {
        if (this.f5495a) {
            int i6 = i5 - i4;
            byte[] bArr2 = this.f5498e;
            int length = bArr2.length;
            int i7 = this.f5497c + i6;
            if (length < i7) {
                this.f5498e = Arrays.copyOf(bArr2, i7 * 2);
            }
            System.arraycopy(bArr, i4, this.f5498e, this.f5497c, i6);
            this.f5497c += i6;
        }
    }
}
