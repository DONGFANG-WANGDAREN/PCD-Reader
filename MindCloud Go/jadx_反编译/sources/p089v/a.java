package p089v;

import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8798c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f8800f;

    public a(float f3, float f5, float f6, float f7, float f8, float f9) {
        this.f8796a = f3;
        this.f8797b = f5;
        this.f8798c = f6;
        this.d = f7;
        this.f8799e = f8;
        this.f8800f = f9;
    }

    public static a a(int i4) {
        l lVar = l.f8824k;
        float fC = b.c(Color.red(i4));
        float fC2 = b.c(Color.green(i4));
        float fC3 = b.c(Color.blue(i4));
        float[][] fArr = b.d;
        float[] fArr2 = fArr[0];
        float f3 = (fArr2[2] * fC3) + (fArr2[1] * fC2) + (fArr2[0] * fC);
        float[] fArr3 = fArr[1];
        float f5 = (fArr3[2] * fC3) + (fArr3[1] * fC2) + (fArr3[0] * fC);
        float[] fArr4 = fArr[2];
        float f6 = (fC3 * fArr4[2]) + (fC2 * fArr4[1]) + (fC * fArr4[0]);
        float[][] fArr5 = b.f8801a;
        float[] fArr6 = fArr5[0];
        float f7 = (fArr6[2] * f6) + (fArr6[1] * f5) + (fArr6[0] * f3);
        float[] fArr7 = fArr5[1];
        float f8 = (fArr7[2] * f6) + (fArr7[1] * f5) + (fArr7[0] * f3);
        float[] fArr8 = fArr5[2];
        float f9 = (f6 * fArr8[2]) + (f5 * fArr8[1]) + (f3 * fArr8[0]);
        float[] fArr9 = lVar.g;
        float f10 = lVar.f8831i;
        float f11 = lVar.d;
        float f12 = lVar.f8825a;
        float f13 = fArr9[0] * f7;
        float f14 = fArr9[1] * f8;
        float f15 = fArr9[2] * f9;
        float f16 = lVar.f8830h;
        float fPow = (float) Math.pow(((double) (Math.abs(f13) * f16)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f14) * f16)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f15) * f16)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f13) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f14) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f15) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f17 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d)) / 11.0f;
        float f18 = ((float) (((double) (fSignum + fSignum2)) - (d * 2.0d))) / 9.0f;
        float f19 = fSignum2 * 20.0f;
        float f20 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f19)) / 20.0f;
        float f21 = (((fSignum * 40.0f) + f19) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f18, f17)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f22 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f21 * lVar.f8826b) / f12, lVar.f8832j * f11)) * 100.0f;
        Math.sqrt(fPow4 / 100.0f);
        float f23 = f12 + 4.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, lVar.f8829f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * lVar.f8828e) * lVar.f8827c) * ((float) Math.sqrt((f18 * f18) + (f17 * f17)))) / (f20 + 0.305f), 0.9d));
        float fSqrt = fPow5 * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        Math.sqrt((fPow5 * f11) / f23);
        float f24 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f10 * fSqrt * 0.0228f) + 1.0f)) * 43.85965f;
        double d5 = f22;
        return new a(fAtan2, fSqrt, fPow4, f24, fLog * ((float) Math.cos(d5)), fLog * ((float) Math.sin(d5)));
    }

    public static a b(float f3, float f5, float f6) {
        l lVar = l.f8824k;
        float f7 = lVar.d;
        double d = ((double) f3) / 100.0d;
        Math.sqrt(d);
        float f8 = lVar.f8825a + 4.0f;
        float f9 = lVar.f8831i * f5;
        Math.sqrt(((f5 / ((float) Math.sqrt(d))) * lVar.d) / f8);
        float f10 = (1.7f * f3) / ((0.007f * f3) + 1.0f);
        float fLog = ((float) Math.log((((double) f9) * 0.0228d) + 1.0d)) * 43.85965f;
        double d5 = (3.1415927f * f6) / 180.0f;
        return new a(f6, f5, f3, f10, fLog * ((float) Math.cos(d5)), fLog * ((float) Math.sin(d5)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    public final int c(l lVar) {
        float fSqrt;
        float f3 = this.f8797b;
        double d = f3;
        float f5 = this.f8798c;
        if (d != 0.0d) {
            double d5 = f5;
            if (d5 == 0.0d) {
                fSqrt = 0.0f;
            } else {
                fSqrt = f3 / ((float) Math.sqrt(d5 / 100.0d));
            }
        } else {
            fSqrt = 0.0f;
        }
        float f6 = lVar.f8829f;
        float f7 = lVar.f8830h;
        float fPow = (float) Math.pow(((double) fSqrt) / Math.pow(1.64d - Math.pow(0.29d, f6), 0.73d), 1.1111111111111112d);
        double d6 = (this.f8796a * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d6) + 3.8d)) * 0.25f;
        float fPow2 = lVar.f8825a * ((float) Math.pow(((double) f5) / 100.0d, (1.0d / ((double) lVar.d)) / ((double) lVar.f8832j)));
        float f8 = fCos * 3846.1538f * lVar.f8828e * lVar.f8827c;
        float f9 = fPow2 / lVar.f8826b;
        float fSin = (float) Math.sin(d6);
        float fCos2 = (float) Math.cos(d6);
        float f10 = (((0.305f + f9) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (f8 * 23.0f)));
        float f11 = fCos2 * f10;
        float f12 = f10 * fSin;
        float f13 = f9 * 460.0f;
        float f14 = ((288.0f * f12) + ((451.0f * f11) + f13)) / 1403.0f;
        float f15 = ((f13 - (891.0f * f11)) - (261.0f * f12)) / 1403.0f;
        float f16 = ((f13 - (f11 * 220.0f)) - (f12 * 6300.0f)) / 1403.0f;
        float f17 = 100.0f / f7;
        float fSignum = Math.signum(f14) * f17 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f14)) * 27.13d) / (400.0d - ((double) Math.abs(f14)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f15) * f17 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f15)) * 27.13d) / (400.0d - ((double) Math.abs(f15)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f16) * f17 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f16)) * 27.13d) / (400.0d - ((double) Math.abs(f16)))), 2.380952380952381d));
        float[] fArr = lVar.g;
        float f18 = fSignum / fArr[0];
        float f19 = fSignum2 / fArr[1];
        float f20 = fSignum3 / fArr[2];
        float[][] fArr2 = b.f8802b;
        float[] fArr3 = fArr2[0];
        float f21 = (fArr3[2] * f20) + (fArr3[1] * f19) + (fArr3[0] * f18);
        float[] fArr4 = fArr2[1];
        float f22 = (fArr4[2] * f20) + (fArr4[1] * f19) + (fArr4[0] * f18);
        float[] fArr5 = fArr2[2];
        return p093w.a.a(f21, f22, (f20 * fArr5[2]) + (f19 * fArr5[1]) + (f18 * fArr5[0]));
    }
}
