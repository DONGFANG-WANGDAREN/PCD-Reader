package R1;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class m extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f1718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RectF f1719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f1720c;
    public Matrix d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1721e;

    public final void a(int i4, float f3, float f5, RectF rectF, boolean z4, int i5, boolean z5, boolean z6) {
        l lVar = new l();
        lVar.d = i4;
        lVar.f1712a = f3;
        lVar.f1713b = f5;
        lVar.f1714c = rectF;
        lVar.f1715e = z4;
        lVar.f1716f = i5;
        lVar.g = z5;
        lVar.f1717h = z6;
        sendMessage(obtainMessage(1, lVar));
    }

    public final V1.b b(l lVar) {
        k kVar = this.f1718a.f1678q;
        int i4 = lVar.d;
        int iA = kVar.a(i4);
        if (iA >= 0) {
            synchronized (k.f1696s) {
                try {
                    if (kVar.f1701f.indexOfKey(iA) < 0) {
                        try {
                            kVar.f1698b.j(kVar.f1697a, iA);
                            kVar.f1701f.put(iA, true);
                        } catch (Exception e5) {
                            kVar.f1701f.put(iA, false);
                            throw new S1.a(i4, e5);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int iRound = Math.round(lVar.f1712a);
        int iRound2 = Math.round(lVar.f1713b);
        if (iRound != 0 && iRound2 != 0) {
            if (kVar.f1701f.get(kVar.a(lVar.d), false)) {
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iRound, iRound2, lVar.g ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
                    RectF rectF = lVar.f1714c;
                    Matrix matrix = this.d;
                    matrix.reset();
                    float f3 = iRound;
                    float f5 = iRound2;
                    matrix.postTranslate((-rectF.left) * f3, (-rectF.top) * f5);
                    matrix.postScale(1.0f / rectF.width(), 1.0f / rectF.height());
                    RectF rectF2 = this.f1719b;
                    rectF2.set(0.0f, 0.0f, f3, f5);
                    matrix.mapRect(rectF2);
                    rectF2.round(this.f1720c);
                    int i5 = lVar.d;
                    Rect rect = this.f1720c;
                    kVar.f1698b.l(kVar.f1697a, bitmapCreateBitmap, kVar.a(i5), rect.left, rect.top, rect.width(), rect.height(), lVar.f1717h);
                    return new V1.b(lVar.d, bitmapCreateBitmap, lVar.f1714c, lVar.f1715e, lVar.f1716f);
                } catch (IllegalArgumentException e6) {
                    Log.e("R1.m", "Cannot create bitmap", e6);
                }
            }
        }
        return null;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        h hVar = this.f1718a;
        try {
            V1.b bVarB = b((l) message.obj);
            if (bVarB != null) {
                if (this.f1721e) {
                    hVar.post(new B.a(this, bVarB, 4, false));
                } else {
                    bVarB.f2495b.recycle();
                }
            }
        } catch (S1.a e5) {
            hVar.post(new B.a(this, e5, 5, false));
        }
    }
}
