package p006b0;

import java.util.Arrays;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4015c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4016e;

    public I(int i4) {
        this.f4013a = i4;
        byte[] bArr = new byte[131];
        this.f4016e = bArr;
        bArr[2] = 1;
    }

    public void a(byte[] bArr, int i4, int i5) {
        if (this.f4014b) {
            int i6 = i5 - i4;
            byte[] bArr2 = (byte[]) this.f4016e;
            int length = bArr2.length;
            int i7 = this.d;
            if (length < i7 + i6) {
                this.f4016e = Arrays.copyOf(bArr2, (i7 + i6) * 2);
            }
            System.arraycopy(bArr, i4, (byte[]) this.f4016e, this.d, i6);
            this.d += i6;
        }
    }

    public boolean b(int i4) {
        if (!this.f4014b) {
            return false;
        }
        this.d -= i4;
        this.f4014b = false;
        this.f4015c = true;
        return true;
    }

    public void c(int i4) {
        this.f4014b |= i4 > 0;
        this.f4013a += i4;
    }

    public void d() {
        this.f4014b = false;
        this.f4015c = false;
    }

    public void e(int i4) {
        a.u(!this.f4014b);
        boolean z4 = i4 == this.f4013a;
        this.f4014b = z4;
        if (z4) {
            this.d = 3;
            this.f4015c = false;
        }
    }

    public I(e0 e0Var) {
        this.f4016e = e0Var;
    }
}
