package Y1;

import com.shockwave.pdfium.util.Size;
import com.shockwave.pdfium.util.SizeF;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f3125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Size f3126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SizeF f3127c;
    public final SizeF d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f3129f;
    public final boolean g;

    public b(a aVar, Size size, Size size2, Size size3, boolean z4) {
        int i4 = size3.f4699b;
        int i5 = size3.f4698a;
        this.f3125a = aVar;
        this.f3126b = size3;
        this.g = z4;
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 1) {
            SizeF sizeFB = b(size2, i4);
            this.d = sizeFB;
            float f3 = sizeFB.f4701b / size2.f4699b;
            this.f3129f = f3;
            this.f3127c = b(size, size.f4699b * f3);
            return;
        }
        if (iOrdinal != 2) {
            SizeF sizeFC = c(size, i5);
            this.f3127c = sizeFC;
            float f5 = sizeFC.f4700a / size.f4698a;
            this.f3128e = f5;
            this.d = c(size2, size2.f4698a * f5);
            return;
        }
        float f6 = i4;
        SizeF sizeFA = a(size, i5, f6);
        float f7 = size.f4698a;
        SizeF sizeFA2 = a(size2, size2.f4698a * (sizeFA.f4700a / f7), f6);
        this.d = sizeFA2;
        float f8 = sizeFA2.f4701b / size2.f4699b;
        this.f3129f = f8;
        SizeF sizeFA3 = a(size, i5, size.f4699b * f8);
        this.f3127c = sizeFA3;
        this.f3128e = sizeFA3.f4700a / f7;
    }

    public static SizeF a(Size size, float f3, float f5) {
        float f6 = size.f4698a / size.f4699b;
        float fFloor = (float) Math.floor(f3 / f6);
        if (fFloor > f5) {
            f3 = (float) Math.floor(f6 * f5);
        } else {
            f5 = fFloor;
        }
        return new SizeF(f3, f5);
    }

    public static SizeF b(Size size, float f3) {
        return new SizeF((float) Math.floor(f3 / (size.f4699b / size.f4698a)), f3);
    }

    public static SizeF c(Size size, float f3) {
        return new SizeF(f3, (float) Math.floor(f3 / (size.f4698a / size.f4699b)));
    }
}
