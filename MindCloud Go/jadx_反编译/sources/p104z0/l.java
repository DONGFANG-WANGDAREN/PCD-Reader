package p104z0;

import U.B;
import U.InterfaceC0083h;
import X.G;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class l implements p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final InterfaceC0083h f9352l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f9353m;
    public long n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f9355p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f9356q;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte[] f9354o = new byte[65536];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final byte[] f9351k = new byte[4096];

    static {
        B.a("media3.extractor");
    }

    public l(InterfaceC0083h interfaceC0083h, long j4, long j5) {
        this.f9352l = interfaceC0083h;
        this.n = j4;
        this.f9353m = j5;
    }

    @Override // p104z0.p
    public final long B() {
        return this.n + ((long) this.f9355p);
    }

    @Override // p104z0.p
    public final void D(byte[] bArr, int i4, int i5) {
        y(bArr, i4, i5, false);
    }

    @Override // p104z0.p
    public final void E(int i4) {
        a(i4, false);
    }

    public final boolean a(int i4, boolean z4) {
        b(i4);
        int iE = this.f9356q - this.f9355p;
        while (iE < i4) {
            int i5 = i4;
            boolean z5 = z4;
            iE = e(this.f9354o, this.f9355p, i5, iE, z5);
            if (iE == -1) {
                return false;
            }
            this.f9356q = this.f9355p + iE;
            i4 = i5;
            z4 = z5;
        }
        this.f9355p += i4;
        return true;
    }

    public final void b(int i4) {
        int i5 = this.f9355p + i4;
        byte[] bArr = this.f9354o;
        if (i5 > bArr.length) {
            this.f9354o = Arrays.copyOf(this.f9354o, G.j(bArr.length * 2, 65536 + i5, i5 + 524288));
        }
    }

    @Override // p104z0.p
    public final int d(int i4) throws EOFException, InterruptedIOException {
        l lVar;
        int iMin = Math.min(this.f9356q, i4);
        f(iMin);
        if (iMin == 0) {
            byte[] bArr = this.f9351k;
            lVar = this;
            iMin = lVar.e(bArr, 0, Math.min(i4, bArr.length), 0, true);
        } else {
            lVar = this;
        }
        if (iMin != -1) {
            lVar.n += (long) iMin;
        }
        return iMin;
    }

    public final int e(byte[] bArr, int i4, int i5, int i6, boolean z4) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i7 = this.f9352l.read(bArr, i4 + i6, i5 - i6);
        if (i7 != -1) {
            return i6 + i7;
        }
        if (i6 == 0 && z4) {
            return -1;
        }
        throw new EOFException();
    }

    public final void f(int i4) {
        int i5 = this.f9356q - i4;
        this.f9356q = i5;
        this.f9355p = 0;
        byte[] bArr = this.f9354o;
        byte[] bArr2 = i5 < bArr.length - 524288 ? new byte[65536 + i5] : bArr;
        System.arraycopy(bArr, i4, bArr2, 0, i5);
        this.f9354o = bArr2;
    }

    @Override // p104z0.p
    public final long getLength() {
        return this.f9353m;
    }

    @Override // p104z0.p
    public final long getPosition() {
        return this.n;
    }

    @Override // p104z0.p
    public final boolean h(byte[] bArr, int i4, int i5, boolean z4) throws EOFException, InterruptedIOException {
        int iMin;
        int i6 = this.f9356q;
        if (i6 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i6, i5);
            System.arraycopy(this.f9354o, 0, bArr, i4, iMin);
            f(iMin);
        }
        int iE = iMin;
        while (iE < i5 && iE != -1) {
            iE = e(bArr, i4, i5, iE, z4);
        }
        if (iE != -1) {
            this.n += (long) iE;
        }
        return iE != -1;
    }

    @Override // p104z0.p
    public final int k(byte[] bArr, int i4, int i5) throws EOFException, InterruptedIOException {
        l lVar;
        int iMin;
        b(i5);
        int i6 = this.f9356q;
        int i7 = this.f9355p;
        int i8 = i6 - i7;
        if (i8 == 0) {
            lVar = this;
            iMin = lVar.e(this.f9354o, i7, i5, 0, true);
            if (iMin == -1) {
                return -1;
            }
            lVar.f9356q += iMin;
        } else {
            lVar = this;
            iMin = Math.min(i5, i8);
        }
        System.arraycopy(lVar.f9354o, lVar.f9355p, bArr, i4, iMin);
        lVar.f9355p += iMin;
        return iMin;
    }

    @Override // p104z0.p
    public final void p() {
        this.f9355p = 0;
    }

    @Override // p104z0.p
    public final void q(int i4) throws EOFException, InterruptedIOException {
        w(i4, false);
    }

    @Override // U.InterfaceC0083h
    public final int read(byte[] bArr, int i4, int i5) throws EOFException, InterruptedIOException {
        l lVar;
        int i6 = this.f9356q;
        int iE = 0;
        if (i6 != 0) {
            int iMin = Math.min(i6, i5);
            System.arraycopy(this.f9354o, 0, bArr, i4, iMin);
            f(iMin);
            iE = iMin;
        }
        if (iE == 0) {
            lVar = this;
            iE = lVar.e(bArr, i4, i5, 0, true);
        } else {
            lVar = this;
        }
        if (iE != -1) {
            lVar.n += (long) iE;
        }
        return iE;
    }

    @Override // p104z0.p
    public final void readFully(byte[] bArr, int i4, int i5) throws EOFException, InterruptedIOException {
        h(bArr, i4, i5, false);
    }

    @Override // p104z0.p
    public final boolean w(int i4, boolean z4) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.f9356q, i4);
        f(iMin);
        int iE = iMin;
        while (iE < i4 && iE != -1) {
            byte[] bArr = this.f9351k;
            iE = e(bArr, -iE, Math.min(i4, bArr.length + iE), iE, z4);
        }
        if (iE != -1) {
            this.n += (long) iE;
        }
        return iE != -1;
    }

    @Override // p104z0.p
    public final boolean y(byte[] bArr, int i4, int i5, boolean z4) {
        if (!a(i5, z4)) {
            return false;
        }
        System.arraycopy(this.f9354o, this.f9355p - i5, bArr, i4, i5);
        return true;
    }
}
