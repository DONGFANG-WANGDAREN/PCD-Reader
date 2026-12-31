package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0148l extends d4.a {
    public static final Logger g = Logger.getLogger(C0148l.class.getName());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f3742h = i0.f3734e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E f3743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f3744c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final K.m0 f3746f;

    public C0148l(K.m0 m0Var, int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int iMax = Math.max(i4, 20);
        this.f3744c = new byte[iMax];
        this.d = iMax;
        this.f3746f = m0Var;
    }

    public static int h0(int i4, C0143g c0143g) {
        int iJ0 = j0(i4);
        int size = c0143g.size();
        return k0(size) + size + iJ0;
    }

    public static int i0(String str) {
        int length;
        try {
            length = l0.a(str);
        } catch (k0 unused) {
            length = str.getBytes(AbstractC0159x.f3778a).length;
        }
        return k0(length) + length;
    }

    public static int j0(int i4) {
        return k0(i4 << 3);
    }

    public static int k0(int i4) {
        return (352 - (Integer.numberOfLeadingZeros(i4) * 9)) >>> 6;
    }

    public static int l0(long j4) {
        return (640 - (Long.numberOfLeadingZeros(j4) * 9)) >>> 6;
    }

    public final void A0(int i4, String str) throws IOException {
        C0(i4, 2);
        B0(str);
    }

    public final void B0(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iK0 = k0(length);
            int i4 = iK0 + length;
            int i5 = this.d;
            if (i4 > i5) {
                byte[] bArr = new byte[length];
                int iH = l0.f3747a.H(str, bArr, 0, length);
                E0(iH);
                p0(bArr, 0, iH);
                return;
            }
            if (i4 > i5 - this.f3745e) {
                m0();
            }
            int iK1 = k0(str.length());
            int i6 = this.f3745e;
            byte[] bArr2 = this.f3744c;
            try {
                if (iK1 == iK0) {
                    int i7 = i6 + iK1;
                    this.f3745e = i7;
                    int iH2 = l0.f3747a.H(str, bArr2, i7, i5 - i7);
                    this.f3745e = i6;
                    f0((iH2 - i6) - iK1);
                    this.f3745e = iH2;
                } else {
                    int iA = l0.a(str);
                    f0(iA);
                    this.f3745e = l0.f3747a.H(str, bArr2, this.f3745e, iA);
                }
            } catch (k0 e5) {
                this.f3745e = i6;
                throw e5;
            } catch (ArrayIndexOutOfBoundsException e6) {
                throw new G3.c(e6);
            }
        } catch (k0 e7) {
            g.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e7);
            byte[] bytes = str.getBytes(AbstractC0159x.f3778a);
            try {
                E0(bytes.length);
                X(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e8) {
                throw new G3.c(e8);
            }
        }
    }

    public final void C0(int i4, int i5) {
        E0((i4 << 3) | i5);
    }

    public final void D0(int i4, int i5) throws IOException {
        n0(20);
        e0(i4, 0);
        f0(i5);
    }

    public final void E0(int i4) throws IOException {
        n0(5);
        f0(i4);
    }

    public final void F0(long j4, int i4) {
        n0(20);
        e0(i4, 0);
        g0(j4);
    }

    public final void G0(long j4) throws IOException {
        n0(10);
        g0(j4);
    }

    @Override // d4.a
    public final void X(byte[] bArr, int i4, int i5) throws IOException {
        p0(bArr, i4, i5);
    }

    public final void c0(int i4) {
        int i5 = this.f3745e;
        int i6 = i5 + 1;
        this.f3745e = i6;
        byte[] bArr = this.f3744c;
        bArr[i5] = (byte) (i4 & 255);
        int i7 = i5 + 2;
        this.f3745e = i7;
        bArr[i6] = (byte) ((i4 >> 8) & 255);
        int i8 = i5 + 3;
        this.f3745e = i8;
        bArr[i7] = (byte) ((i4 >> 16) & 255);
        this.f3745e = i5 + 4;
        bArr[i8] = (byte) ((i4 >> 24) & 255);
    }

    public final void d0(long j4) {
        int i4 = this.f3745e;
        int i5 = i4 + 1;
        this.f3745e = i5;
        byte[] bArr = this.f3744c;
        bArr[i4] = (byte) (j4 & 255);
        int i6 = i4 + 2;
        this.f3745e = i6;
        bArr[i5] = (byte) ((j4 >> 8) & 255);
        int i7 = i4 + 3;
        this.f3745e = i7;
        bArr[i6] = (byte) ((j4 >> 16) & 255);
        int i8 = i4 + 4;
        this.f3745e = i8;
        bArr[i7] = (byte) (255 & (j4 >> 24));
        int i9 = i4 + 5;
        this.f3745e = i9;
        bArr[i8] = (byte) (((int) (j4 >> 32)) & 255);
        int i10 = i4 + 6;
        this.f3745e = i10;
        bArr[i9] = (byte) (((int) (j4 >> 40)) & 255);
        int i11 = i4 + 7;
        this.f3745e = i11;
        bArr[i10] = (byte) (((int) (j4 >> 48)) & 255);
        this.f3745e = i4 + 8;
        bArr[i11] = (byte) (((int) (j4 >> 56)) & 255);
    }

    public final void e0(int i4, int i5) {
        f0((i4 << 3) | i5);
    }

    public final void f0(int i4) {
        boolean z4 = f3742h;
        byte[] bArr = this.f3744c;
        if (z4) {
            while ((i4 & (-128)) != 0) {
                int i5 = this.f3745e;
                this.f3745e = i5 + 1;
                i0.j(bArr, i5, (byte) ((i4 | 128) & 255));
                i4 >>>= 7;
            }
            int i6 = this.f3745e;
            this.f3745e = i6 + 1;
            i0.j(bArr, i6, (byte) i4);
            return;
        }
        while ((i4 & (-128)) != 0) {
            int i7 = this.f3745e;
            this.f3745e = i7 + 1;
            bArr[i7] = (byte) ((i4 | 128) & 255);
            i4 >>>= 7;
        }
        int i8 = this.f3745e;
        this.f3745e = i8 + 1;
        bArr[i8] = (byte) i4;
    }

    public final void g0(long j4) {
        boolean z4 = f3742h;
        byte[] bArr = this.f3744c;
        if (z4) {
            while ((j4 & (-128)) != 0) {
                int i4 = this.f3745e;
                this.f3745e = i4 + 1;
                i0.j(bArr, i4, (byte) ((((int) j4) | 128) & 255));
                j4 >>>= 7;
            }
            int i5 = this.f3745e;
            this.f3745e = i5 + 1;
            i0.j(bArr, i5, (byte) j4);
            return;
        }
        while ((j4 & (-128)) != 0) {
            int i6 = this.f3745e;
            this.f3745e = i6 + 1;
            bArr[i6] = (byte) ((((int) j4) | 128) & 255);
            j4 >>>= 7;
        }
        int i7 = this.f3745e;
        this.f3745e = i7 + 1;
        bArr[i7] = (byte) j4;
    }

    public final void m0() throws IOException {
        this.f3746f.write(this.f3744c, 0, this.f3745e);
        this.f3745e = 0;
    }

    public final void n0(int i4) throws IOException {
        if (this.d - this.f3745e < i4) {
            m0();
        }
    }

    public final void o0(byte b5) throws IOException {
        if (this.f3745e == this.d) {
            m0();
        }
        int i4 = this.f3745e;
        this.f3745e = i4 + 1;
        this.f3744c[i4] = b5;
    }

    public final void p0(byte[] bArr, int i4, int i5) throws IOException {
        int i6 = this.f3745e;
        int i7 = this.d;
        int i8 = i7 - i6;
        byte[] bArr2 = this.f3744c;
        if (i8 >= i5) {
            System.arraycopy(bArr, i4, bArr2, i6, i5);
            this.f3745e += i5;
            return;
        }
        System.arraycopy(bArr, i4, bArr2, i6, i8);
        int i9 = i4 + i8;
        int i10 = i5 - i8;
        this.f3745e = i7;
        m0();
        if (i10 > i7) {
            this.f3746f.write(bArr, i9, i10);
        } else {
            System.arraycopy(bArr, i9, bArr2, 0, i10);
            this.f3745e = i10;
        }
    }

    public final void q0(int i4, boolean z4) throws IOException {
        n0(11);
        e0(i4, 0);
        byte b5 = z4 ? (byte) 1 : (byte) 0;
        int i5 = this.f3745e;
        this.f3745e = i5 + 1;
        this.f3744c[i5] = b5;
    }

    public final void r0(int i4, C0143g c0143g) {
        C0(i4, 2);
        s0(c0143g);
    }

    public final void s0(C0143g c0143g) throws IOException {
        E0(c0143g.size());
        X(c0143g.f3718l, c0143g.e(), c0143g.size());
    }

    public final void t0(int i4, int i5) {
        n0(14);
        e0(i4, 5);
        c0(i5);
    }

    public final void u0(int i4) throws IOException {
        n0(4);
        c0(i4);
    }

    public final void v0(long j4, int i4) {
        n0(18);
        e0(i4, 1);
        d0(j4);
    }

    public final void w0(long j4) throws IOException {
        n0(8);
        d0(j4);
    }

    public final void x0(int i4, int i5) throws IOException {
        n0(20);
        e0(i4, 0);
        if (i5 >= 0) {
            f0(i5);
        } else {
            g0(i5);
        }
    }

    public final void y0(int i4) throws IOException {
        if (i4 >= 0) {
            E0(i4);
        } else {
            G0(i4);
        }
    }

    public final void z0(int i4, AbstractC0137a abstractC0137a, V v4) throws IOException {
        C0(i4, 2);
        E0(abstractC0137a.a(v4));
        v4.b(abstractC0137a, this.f3743b);
    }
}
