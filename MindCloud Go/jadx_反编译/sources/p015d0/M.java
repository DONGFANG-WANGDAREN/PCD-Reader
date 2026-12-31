package p015d0;

import V.k;
import V.m;
import V.o;
import X.G;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class M extends o {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4804i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4805j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4806k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4807l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f4808m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f4809o;

    @Override // V.o, V.n
    public final boolean b() {
        return super.b() && this.n == 0;
    }

    @Override // V.o, V.n
    public final ByteBuffer c() {
        int i4;
        if (super.b() && (i4 = this.n) > 0) {
            l(i4).put(this.f4808m, 0, this.n).flip();
            this.n = 0;
        }
        return super.c();
    }

    @Override // V.n
    public final void f(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i4 = iLimit - iPosition;
        if (i4 == 0) {
            return;
        }
        int iMin = Math.min(i4, this.f4807l);
        this.f4809o += (long) (iMin / this.f2451b.d);
        this.f4807l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f4807l > 0) {
            return;
        }
        int i5 = i4 - iMin;
        int length = (this.n + i5) - this.f4808m.length;
        ByteBuffer byteBufferL = l(length);
        int iJ = G.j(length, 0, this.n);
        byteBufferL.put(this.f4808m, 0, iJ);
        int iJ2 = G.j(length - iJ, 0, i5);
        byteBuffer.limit(byteBuffer.position() + iJ2);
        byteBufferL.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i6 = i5 - iJ2;
        int i7 = this.n - iJ;
        this.n = i7;
        byte[] bArr = this.f4808m;
        System.arraycopy(bArr, iJ, bArr, 0, i7);
        byteBuffer.get(this.f4808m, this.n, i6);
        this.n += i6;
        byteBufferL.flip();
    }

    @Override // V.n
    public final long g(long j4) {
        return Math.max(0L, j4 - G.S(this.f4805j + this.f4804i, this.f2451b.f2445a));
    }

    @Override // V.o
    public final k h(k kVar) throws m {
        if (!G.H(kVar.f2447c)) {
            throw new m(kVar);
        }
        this.f4806k = true;
        return (this.f4804i == 0 && this.f4805j == 0) ? k.f2444e : kVar;
    }

    @Override // V.o
    public final void i() {
        if (this.f4806k) {
            this.f4806k = false;
            int i4 = this.f4805j;
            int i5 = this.f2451b.d;
            this.f4808m = new byte[i4 * i5];
            this.f4807l = this.f4804i * i5;
        }
        this.n = 0;
    }

    @Override // V.o
    public final void j() {
        if (this.f4806k) {
            int i4 = this.n;
            if (i4 > 0) {
                this.f4809o += (long) (i4 / this.f2451b.d);
            }
            this.n = 0;
        }
    }

    @Override // V.o
    public final void k() {
        this.f4808m = G.f2731b;
    }
}
