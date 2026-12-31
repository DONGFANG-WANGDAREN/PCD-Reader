package V1;

import android.graphics.Bitmap;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bitmap f2495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f2496c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2497e;

    public b(int i4, Bitmap bitmap, RectF rectF, boolean z4, int i5) {
        this.f2494a = i4;
        this.f2495b = bitmap;
        this.f2496c = rectF;
        this.d = z4;
        this.f2497e = i5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (bVar.f2494a == this.f2494a) {
            RectF rectF = bVar.f2496c;
            float f3 = rectF.left;
            RectF rectF2 = this.f2496c;
            if (f3 == rectF2.left && rectF.right == rectF2.right && rectF.top == rectF2.top && rectF.bottom == rectF2.bottom) {
                return true;
            }
        }
        return false;
    }
}
