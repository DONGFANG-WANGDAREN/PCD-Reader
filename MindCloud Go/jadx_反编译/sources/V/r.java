package V;

import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class r implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short[] f2462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public short[] f2463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short[] f2464c;
    public short[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2466f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s f2467h;

    public r(s sVar) {
        this.f2467h = sVar;
        int i4 = sVar.f2473h;
        this.f2462a = new short[i4];
        int i5 = i4 * sVar.f2469b;
        this.f2463b = new short[i5];
        this.f2464c = new short[i5];
        this.d = new short[i5];
    }

    @Override // V.q
    public final void a(int i4, ByteBuffer byteBuffer) {
        ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
        short[] sArr = this.f2463b;
        s sVar = this.f2467h;
        shortBufferAsShortBuffer.get(sArr, sVar.f2475j * sVar.f2469b, i4 / 2);
        byteBuffer.position(byteBuffer.position() + i4);
    }

    @Override // V.q
    public final void b(int i4) {
        this.f2464c = r(this.f2464c, this.f2467h.f2476k, i4);
    }

    @Override // V.q
    public final boolean c() {
        int i4 = this.f2465e;
        return i4 != 0 && this.f2467h.f2480p != 0 && this.f2466f <= i4 * 3 && i4 * 2 > this.g * 3;
    }

    @Override // V.q
    public final void d(int i4, ByteBuffer byteBuffer) {
        ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
        short[] sArr = this.f2464c;
        s sVar = this.f2467h;
        shortBufferAsShortBuffer.put(sArr, 0, sVar.f2469b * i4);
        byteBuffer.position((i4 * 2 * sVar.f2469b) + byteBuffer.position());
    }

    @Override // V.q
    public final void e(int i4, long j4, long j5) {
        int i5 = 0;
        while (true) {
            s sVar = this.f2467h;
            int i6 = sVar.f2469b;
            if (i5 >= i6) {
                return;
            }
            short[] sArr = this.f2464c;
            int i7 = (sVar.f2476k * i6) + i5;
            short[] sArr2 = this.d;
            int i8 = (i4 * i6) + i5;
            short s4 = sArr2[i8];
            short s5 = sArr2[i8 + i6];
            long j6 = ((long) sVar.n) * j4;
            int i9 = sVar.f2478m;
            long j7 = ((long) (i9 + 1)) * j5;
            long j8 = j7 - j6;
            long j9 = j7 - (((long) i9) * j5);
            sArr[i7] = (short) ((((j9 - j8) * ((long) s5)) + (((long) s4) * j8)) / j9);
            i5++;
        }
    }

    @Override // V.q
    public final void f(int i4, int i5) {
        for (int i6 = 0; i6 < this.f2467h.f2469b * i5; i6++) {
            this.f2463b[i4 + i6] = 0;
        }
    }

    @Override // V.q
    public final void flush() {
        this.g = 0;
        this.f2465e = 0;
        this.f2466f = 0;
    }

    @Override // V.q
    public final Object g() {
        return this.d;
    }

    @Override // V.q
    public final void h(int i4, int i5, int i6, int i7, int i8) {
        short[] sArr = this.f2464c;
        short[] sArr2 = this.f2463b;
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = (i6 * i5) + i9;
            int i11 = (i8 * i5) + i9;
            int i12 = (i7 * i5) + i9;
            for (int i13 = 0; i13 < i4; i13++) {
                sArr[i10] = (short) (((sArr2[i11] * i13) + ((i4 - i13) * sArr2[i12])) / i4);
                i10 += i5;
                i12 += i5;
                i11 += i5;
            }
        }
    }

    @Override // V.q
    public final void i(int i4, int i5) {
        short[] sArr = this.f2463b;
        s sVar = this.f2467h;
        int i6 = sVar.f2473h / i5;
        int i7 = sVar.f2469b;
        int i8 = i5 * i7;
        int i9 = i4 * i7;
        for (int i10 = 0; i10 < i6; i10++) {
            int i11 = 0;
            for (int i12 = 0; i12 < i8; i12++) {
                i11 += sArr[(i10 * i8) + i9 + i12];
            }
            this.f2462a[i10] = (short) (i11 / i8);
        }
    }

    @Override // V.q
    public final int j(int i4, int i5, int i6) {
        return s(this.f2463b, i4, i5, i6);
    }

    @Override // V.q
    public final void k(int i4) {
        this.d = r(this.d, this.f2467h.f2477l, i4);
    }

    @Override // V.q
    public final int l() {
        return 2;
    }

    @Override // V.q
    public final void m(int i4) {
        this.f2463b = r(this.f2463b, this.f2467h.f2475j, i4);
    }

    @Override // V.q
    public final void n() {
        this.g = this.f2465e;
    }

    @Override // V.q
    public final Object o() {
        return this.f2463b;
    }

    @Override // V.q
    public final Object p() {
        return this.f2464c;
    }

    @Override // V.q
    public final int q(int i4, int i5) {
        return s(this.f2462a, 0, i4, i5);
    }

    public final short[] r(short[] sArr, int i4, int i5) {
        int length = sArr.length;
        int i6 = this.f2467h.f2469b;
        int i7 = length / i6;
        return i4 + i5 <= i7 ? sArr : Arrays.copyOf(sArr, (((i7 * 3) / 2) + i5) * i6);
    }

    public final int s(short[] sArr, int i4, int i5, int i6) {
        int i7 = i4 * this.f2467h.f2469b;
        int i8 = 255;
        int i9 = 1;
        int i10 = 0;
        int i11 = 0;
        while (i5 <= i6) {
            int iAbs = 0;
            for (int i12 = 0; i12 < i5; i12++) {
                iAbs += Math.abs(sArr[i7 + i12] - sArr[(i7 + i5) + i12]);
            }
            if (iAbs * i10 < i9 * i5) {
                i10 = i5;
                i9 = iAbs;
            }
            if (iAbs * i8 > i11 * i5) {
                i8 = i5;
                i11 = iAbs;
            }
            i5++;
        }
        this.f2465e = i9 / i10;
        this.f2466f = i11 / i8;
        return i10;
    }
}
