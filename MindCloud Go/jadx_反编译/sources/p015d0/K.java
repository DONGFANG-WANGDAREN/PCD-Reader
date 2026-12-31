package p015d0;

import V.k;
import V.m;
import V.o;
import X.G;
import java.nio.ByteBuffer;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class K extends o {
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4796o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4797p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f4798q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte[] f4800s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public byte[] f4802v;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4799r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4801t = 0;
    public int u = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f4794l = 100000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f4791i = 0.2f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f4795m = 2000000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4793k = 10;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final short f4792j = 1024;

    public K() {
        byte[] bArr = G.f2731b;
        this.f4800s = bArr;
        this.f4802v = bArr;
    }

    @Override // V.o, V.n
    public final boolean a() {
        return super.a() && this.f4796o;
    }

    @Override // V.n
    public final void f(ByteBuffer byteBuffer) {
        int iLimit;
        int iPosition;
        while (byteBuffer.hasRemaining() && !this.g.hasRemaining()) {
            int i4 = this.f4797p;
            short s4 = this.f4792j;
            if (i4 == 0) {
                int iLimit2 = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit2, byteBuffer.position() + this.f4800s.length));
                int iLimit3 = byteBuffer.limit() - 1;
                while (true) {
                    if (iLimit3 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(iLimit3) << 8) | (byteBuffer.get(iLimit3 - 1) & 255)) > s4) {
                        int i5 = this.n;
                        iPosition = ((iLimit3 / i5) * i5) + i5;
                        break;
                    }
                    iLimit3 -= 2;
                }
                if (iPosition == byteBuffer.position()) {
                    this.f4797p = 1;
                } else {
                    byteBuffer.limit(Math.min(iPosition, byteBuffer.capacity()));
                    l(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(iLimit2);
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException();
                }
                a.u(this.f4801t < this.f4800s.length);
                int iLimit4 = byteBuffer.limit();
                int iPosition2 = byteBuffer.position() + 1;
                while (true) {
                    if (iPosition2 >= byteBuffer.limit()) {
                        iLimit = byteBuffer.limit();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(iPosition2) << 8) | (byteBuffer.get(iPosition2 - 1) & 255)) > s4) {
                        int i6 = this.n;
                        iLimit = (iPosition2 / i6) * i6;
                        break;
                    }
                    iPosition2 += 2;
                }
                int iPosition3 = iLimit - byteBuffer.position();
                int length = this.f4801t;
                int i7 = this.u;
                int length2 = length + i7;
                byte[] bArr = this.f4800s;
                if (length2 < bArr.length) {
                    length = bArr.length;
                } else {
                    length2 = i7 - (bArr.length - length);
                }
                int i8 = length - length2;
                boolean z4 = iLimit < iLimit4;
                int iMin = Math.min(iPosition3, i8);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBuffer.get(this.f4800s, length2, iMin);
                int i9 = this.u + iMin;
                this.u = i9;
                a.u(i9 <= this.f4800s.length);
                boolean z5 = z4 && iPosition3 < i8;
                n(z5);
                if (z5) {
                    this.f4797p = 0;
                    this.f4799r = 0;
                }
                byteBuffer.limit(iLimit4);
            }
        }
    }

    @Override // V.o
    public final k h(k kVar) throws m {
        if (kVar.f2447c == 2) {
            return kVar.f2445a == -1 ? k.f2444e : kVar;
        }
        throw new m(kVar);
    }

    @Override // V.o
    public final void i() {
        if (a()) {
            k kVar = this.f2451b;
            int i4 = kVar.f2446b * 2;
            this.n = i4;
            int i5 = ((((int) ((this.f4794l * ((long) kVar.f2445a)) / 1000000)) / 2) / i4) * i4 * 2;
            if (this.f4800s.length != i5) {
                this.f4800s = new byte[i5];
                this.f4802v = new byte[i5];
            }
        }
        this.f4797p = 0;
        this.f4798q = 0L;
        this.f4799r = 0;
        this.f4801t = 0;
        this.u = 0;
    }

    @Override // V.o
    public final void j() {
        if (this.u > 0) {
            n(true);
            this.f4799r = 0;
        }
    }

    @Override // V.o
    public final void k() {
        this.f4796o = false;
        byte[] bArr = G.f2731b;
        this.f4800s = bArr;
        this.f4802v = bArr;
    }

    public final int m(int i4) {
        int length = ((((int) ((this.f4795m * ((long) this.f2451b.f2445a)) / 1000000)) - this.f4799r) * this.n) - (this.f4800s.length / 2);
        a.u(length >= 0);
        int iMin = (int) Math.min((i4 * this.f4791i) + 0.5f, length);
        int i5 = this.n;
        return (iMin / i5) * i5;
    }

    public final void n(boolean z4) {
        int length;
        int iM;
        int i4 = this.u;
        byte[] bArr = this.f4800s;
        if (i4 == bArr.length || z4) {
            if (this.f4799r == 0) {
                if (z4) {
                    o(i4, 3);
                    length = i4;
                } else {
                    a.u(i4 >= bArr.length / 2);
                    length = this.f4800s.length / 2;
                    o(length, 0);
                }
                iM = length;
            } else if (z4) {
                int length2 = i4 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iM2 = m(length2) + (this.f4800s.length / 2);
                o(iM2, 2);
                iM = iM2;
                length = length3;
            } else {
                length = i4 - (bArr.length / 2);
                iM = m(length);
                o(iM, 1);
            }
            if (!(length % this.n == 0)) {
                throw new IllegalStateException(d4.a.A("bytesConsumed is not aligned to frame size: %s", Integer.valueOf(length)));
            }
            a.u(i4 >= iM);
            this.u -= length;
            int i5 = this.f4801t + length;
            this.f4801t = i5;
            this.f4801t = i5 % this.f4800s.length;
            int i6 = this.f4799r;
            int i7 = this.n;
            this.f4799r = (iM / i7) + i6;
            this.f4798q += (long) ((length - iM) / i7);
        }
    }

    public final void o(int i4, int i5) {
        if (i4 == 0) {
            return;
        }
        a.i(this.u >= i4);
        if (i5 == 2) {
            int i6 = this.f4801t;
            int i7 = this.u;
            int i8 = i6 + i7;
            byte[] bArr = this.f4800s;
            if (i8 <= bArr.length) {
                System.arraycopy(bArr, i8 - i4, this.f4802v, 0, i4);
            } else {
                int length = i7 - (bArr.length - i6);
                if (length >= i4) {
                    System.arraycopy(bArr, length - i4, this.f4802v, 0, i4);
                } else {
                    int i9 = i4 - length;
                    System.arraycopy(bArr, bArr.length - i9, this.f4802v, 0, i9);
                    System.arraycopy(this.f4800s, 0, this.f4802v, i9, length);
                }
            }
        } else {
            int i10 = this.f4801t;
            int i11 = i10 + i4;
            byte[] bArr2 = this.f4800s;
            if (i11 <= bArr2.length) {
                System.arraycopy(bArr2, i10, this.f4802v, 0, i4);
            } else {
                int length2 = bArr2.length - i10;
                System.arraycopy(bArr2, i10, this.f4802v, 0, length2);
                System.arraycopy(this.f4800s, 0, this.f4802v, length2, i4 - length2);
            }
        }
        a.g(i4, "sizeToOutput is not aligned to frame size: %s", i4 % this.n == 0);
        a.u(this.f4801t < this.f4800s.length);
        byte[] bArr3 = this.f4802v;
        a.g(i4, "byteOutput size is not aligned to frame size %s", i4 % this.n == 0);
        if (i5 != 3) {
            for (int i12 = 0; i12 < i4; i12 += 2) {
                int i13 = i12 + 1;
                int i14 = (bArr3[i13] << 8) | (bArr3[i12] & 255);
                int i15 = this.f4793k;
                if (i5 == 0) {
                    i15 = ((((i12 * 1000) / (i4 - 1)) * (i15 - 100)) / 1000) + 100;
                } else if (i5 == 2) {
                    i15 += (((i12 * 1000) * (100 - i15)) / (i4 - 1)) / 1000;
                }
                int i16 = (i14 * i15) / 100;
                if (i16 >= 32767) {
                    bArr3[i12] = -1;
                    bArr3[i13] = 127;
                } else if (i16 <= -32768) {
                    bArr3[i12] = 0;
                    bArr3[i13] = -128;
                } else {
                    bArr3[i12] = (byte) (i16 & 255);
                    bArr3[i13] = (byte) (i16 >> 8);
                }
            }
        }
        l(i4).put(bArr3, 0, i4).flip();
    }
}
