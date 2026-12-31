package V;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class p implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f2456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f2457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f2458c;
    public float[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f2459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f2460f;
    public double g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s f2461h;

    public p(s sVar) {
        this.f2461h = sVar;
        int i4 = sVar.f2473h;
        this.f2456a = new float[i4];
        int i5 = i4 * sVar.f2469b;
        this.f2457b = new float[i5];
        this.f2458c = new float[i5];
        this.d = new float[i5];
    }

    @Override // V.q
    public final void a(int i4, ByteBuffer byteBuffer) {
        FloatBuffer floatBufferAsFloatBuffer = byteBuffer.asFloatBuffer();
        float[] fArr = this.f2457b;
        s sVar = this.f2461h;
        floatBufferAsFloatBuffer.get(fArr, sVar.f2475j * sVar.f2469b, i4 / 4);
        byteBuffer.position(byteBuffer.position() + i4);
    }

    @Override // V.q
    public final void b(int i4) {
        this.f2458c = r(this.f2458c, this.f2461h.f2476k, i4);
    }

    @Override // V.q
    public final boolean c() {
        double d = this.f2459e;
        return d != 0.0d && this.f2461h.f2480p != 0 && this.f2460f <= d * 3.0d && d * 2.0d > this.g * 3.0d;
    }

    @Override // V.q
    public final void d(int i4, ByteBuffer byteBuffer) {
        FloatBuffer floatBufferAsFloatBuffer = byteBuffer.asFloatBuffer();
        float[] fArr = this.f2458c;
        s sVar = this.f2461h;
        floatBufferAsFloatBuffer.put(fArr, 0, sVar.f2469b * i4);
        byteBuffer.position((i4 * 4 * sVar.f2469b) + byteBuffer.position());
    }

    @Override // V.q
    public final void e(int i4, long j4, long j5) {
        int i5 = 0;
        while (true) {
            s sVar = this.f2461h;
            int i6 = sVar.f2469b;
            if (i5 >= i6) {
                return;
            }
            float[] fArr = this.f2458c;
            int i7 = (sVar.f2476k * i6) + i5;
            float[] fArr2 = this.d;
            int i8 = (i4 * i6) + i5;
            float f3 = fArr2[i8];
            float f5 = fArr2[i8 + i6];
            long j6 = ((long) sVar.n) * j4;
            int i9 = sVar.f2478m;
            long j7 = ((long) (i9 + 1)) * j5;
            long j8 = j7 - j6;
            long j9 = j7 - (((long) i9) * j5);
            fArr[i7] = (((j9 - j8) * f5) + (j8 * f3)) / j9;
            i5++;
        }
    }

    @Override // V.q
    public final void f(int i4, int i5) {
        for (int i6 = 0; i6 < this.f2461h.f2469b * i5; i6++) {
            this.f2457b[i4 + i6] = 0.0f;
        }
    }

    @Override // V.q
    public final void flush() {
        this.g = 0.0d;
        this.f2459e = 0.0d;
        this.f2460f = 0.0d;
    }

    @Override // V.q
    public final Object g() {
        return this.d;
    }

    @Override // V.q
    public final void h(int i4, int i5, int i6, int i7, int i8) {
        float[] fArr = this.f2458c;
        float[] fArr2 = this.f2457b;
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = (i6 * i5) + i9;
            int i11 = (i8 * i5) + i9;
            int i12 = (i7 * i5) + i9;
            for (int i13 = 0; i13 < i4; i13++) {
                fArr[i10] = ((fArr2[i11] * i13) + (fArr2[i12] * (i4 - i13))) / i4;
                i10 += i5;
                i12 += i5;
                i11 += i5;
            }
        }
    }

    @Override // V.q
    public final void i(int i4, int i5) {
        s sVar = this.f2461h;
        int i6 = sVar.f2473h / i5;
        int i7 = sVar.f2469b;
        int i8 = i5 * i7;
        int i9 = i4 * i7;
        for (int i10 = 0; i10 < i6; i10++) {
            double d = 0.0d;
            for (int i11 = 0; i11 < i8; i11++) {
                d += (double) this.f2457b[(i10 * i8) + i9 + i11];
            }
            this.f2456a[i10] = (float) (d / ((double) i8));
        }
    }

    @Override // V.q
    public final int j(int i4, int i5, int i6) {
        return s(this.f2457b, i4, i5, i6);
    }

    @Override // V.q
    public final void k(int i4) {
        this.d = r(this.d, this.f2461h.f2477l, i4);
    }

    @Override // V.q
    public final int l() {
        return 4;
    }

    @Override // V.q
    public final void m(int i4) {
        this.f2457b = r(this.f2457b, this.f2461h.f2475j, i4);
    }

    @Override // V.q
    public final void n() {
        this.g = this.f2459e;
    }

    @Override // V.q
    public final Object o() {
        return this.f2457b;
    }

    @Override // V.q
    public final Object p() {
        return this.f2458c;
    }

    @Override // V.q
    public final int q(int i4, int i5) {
        return s(this.f2456a, 0, i4, i5);
    }

    public final float[] r(float[] fArr, int i4, int i5) {
        int length = fArr.length;
        int i6 = this.f2461h.f2469b;
        int i7 = length / i6;
        return i4 + i5 <= i7 ? fArr : Arrays.copyOf(fArr, (((i7 * 3) / 2) + i5) * i6);
    }

    public final int s(float[] fArr, int i4, int i5, int i6) {
        int i7 = this.f2461h.f2469b * i4;
        double d = 1.0d;
        int i8 = 0;
        double d5 = 0.0d;
        int i9 = 255;
        int i10 = i5;
        while (i10 <= i6) {
            double dAbs = 0.0d;
            for (int i11 = 0; i11 < i10; i11++) {
                dAbs += (double) Math.abs(fArr[i7 + i11] - fArr[(i7 + i10) + i11]);
            }
            int i12 = i7;
            double d6 = i10;
            if (((double) i8) * dAbs < d * d6) {
                i8 = i10;
                d = dAbs;
            }
            if (((double) i9) * dAbs > d6 * d5) {
                i9 = i10;
                d5 = dAbs;
            }
            i10++;
            i7 = i12;
        }
        this.f2459e = d / ((double) i8);
        this.f2460f = d5 / ((double) i9);
        return i8;
    }
}
