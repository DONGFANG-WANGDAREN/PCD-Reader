package R1;

import android.util.SparseBooleanArray;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.PdfiumCore;
import com.shockwave.pdfium.util.Size;
import com.shockwave.pdfium.util.SizeF;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Object f1696s = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PdfDocument f1697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PdfiumCore f1698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1699c;
    public final Size g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Size f1702h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f1705k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f1706l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f1707m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Y1.a f1710q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f1711r;
    public final ArrayList d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f1700e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SparseBooleanArray f1701f = new SparseBooleanArray();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SizeF f1703i = new SizeF(0.0f, 0.0f);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SizeF f1704j = new SizeF(0.0f, 0.0f);
    public final ArrayList n = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f1708o = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f1709p = 0.0f;

    public k(PdfiumCore pdfiumCore, PdfDocument pdfDocument, Y1.a aVar, Size size, boolean z4, int i4, boolean z5, boolean z6) {
        this.f1699c = 0;
        this.g = new Size(0, 0);
        this.f1702h = new Size(0, 0);
        this.f1698b = pdfiumCore;
        this.f1697a = pdfDocument;
        this.f1710q = aVar;
        this.f1705k = z4;
        this.f1706l = i4;
        this.f1707m = z5;
        this.f1711r = z6;
        this.f1699c = pdfiumCore.c(pdfDocument);
        for (int i5 = 0; i5 < this.f1699c; i5++) {
            Size sizeE = pdfiumCore.e(this.f1697a, a(i5));
            if (sizeE.f4698a > this.g.f4698a) {
                this.g = sizeE;
            }
            if (sizeE.f4699b > this.f1702h.f4699b) {
                this.f1702h = sizeE;
            }
            this.d.add(sizeE);
        }
        i(size);
    }

    public final int a(int i4) {
        if (i4 < 0 || i4 >= this.f1699c) {
            return -1;
        }
        return i4;
    }

    public final SizeF b() {
        return this.f1705k ? this.f1704j : this.f1703i;
    }

    public final int c(float f3, float f5) {
        int i4 = 0;
        for (int i5 = 0; i5 < this.f1699c; i5++) {
            if ((((Float) this.n.get(i5)).floatValue() * f5) - (((this.f1707m ? ((Float) this.f1708o.get(i5)).floatValue() : this.f1706l) * f5) / 2.0f) >= f3) {
                break;
            }
            i4++;
        }
        int i6 = i4 - 1;
        if (i6 >= 0) {
            return i6;
        }
        return 0;
    }

    public final float d(float f3, int i4) {
        SizeF sizeFF = f(i4);
        return (this.f1705k ? sizeFF.f4701b : sizeFF.f4700a) * f3;
    }

    public final float e(float f3, int i4) {
        if (a(i4) < 0) {
            return 0.0f;
        }
        return ((Float) this.n.get(i4)).floatValue() * f3;
    }

    public final SizeF f(int i4) {
        return a(i4) < 0 ? new SizeF(0.0f, 0.0f) : (SizeF) this.f1700e.get(i4);
    }

    public final SizeF g(float f3, int i4) {
        SizeF sizeFF = f(i4);
        return new SizeF(sizeFF.f4700a * f3, sizeFF.f4701b * f3);
    }

    public final float h(float f3, int i4) {
        float f5;
        float f6;
        SizeF sizeFF = f(i4);
        if (this.f1705k) {
            f5 = b().f4700a;
            f6 = sizeFF.f4700a;
        } else {
            f5 = b().f4701b;
            f6 = sizeFF.f4701b;
        }
        return ((f5 - f6) * f3) / 2.0f;
    }

    public final void i(Size size) {
        float fFloatValue;
        float f3;
        float f5;
        SizeF sizeF;
        int i4;
        ArrayList arrayList = this.f1700e;
        arrayList.clear();
        Y1.b bVar = new Y1.b(this.f1710q, this.g, this.f1702h, size, this.f1711r);
        this.f1704j = bVar.f3127c;
        this.f1703i = bVar.d;
        Iterator it = this.d.iterator();
        while (true) {
            fFloatValue = 0.0f;
            if (!it.hasNext()) {
                break;
            }
            Size size2 = (Size) it.next();
            int i5 = size2.f4698a;
            if (i5 <= 0 || (i4 = size2.f4699b) <= 0) {
                sizeF = new SizeF(0.0f, 0.0f);
            } else {
                Size size3 = bVar.f3126b;
                boolean z4 = bVar.g;
                float f6 = z4 ? size3.f4698a : i5 * bVar.f3128e;
                float f7 = z4 ? size3.f4699b : i4 * bVar.f3129f;
                int iOrdinal = bVar.f3125a.ordinal();
                sizeF = iOrdinal != 1 ? iOrdinal != 2 ? Y1.b.c(size2, f6) : Y1.b.a(size2, f6, f7) : Y1.b.b(size2, f7);
            }
            arrayList.add(sizeF);
        }
        int i6 = this.f1706l;
        boolean z5 = this.f1705k;
        ArrayList arrayList2 = this.f1708o;
        boolean z6 = this.f1707m;
        if (z6) {
            arrayList2.clear();
            for (int i7 = 0; i7 < this.f1699c; i7++) {
                SizeF sizeF2 = (SizeF) arrayList.get(i7);
                if (z5) {
                    f3 = size.f4699b;
                    f5 = sizeF2.f4701b;
                } else {
                    f3 = size.f4698a;
                    f5 = sizeF2.f4700a;
                }
                float fMax = Math.max(0.0f, f3 - f5);
                if (i7 < this.f1699c - 1) {
                    fMax += i6;
                }
                arrayList2.add(Float.valueOf(fMax));
            }
        }
        float fFloatValue2 = 0.0f;
        for (int i8 = 0; i8 < this.f1699c; i8++) {
            SizeF sizeF3 = (SizeF) arrayList.get(i8);
            fFloatValue2 += z5 ? sizeF3.f4701b : sizeF3.f4700a;
            if (z6) {
                fFloatValue2 = ((Float) arrayList2.get(i8)).floatValue() + fFloatValue2;
            } else if (i8 < this.f1699c - 1) {
                fFloatValue2 += i6;
            }
        }
        this.f1709p = fFloatValue2;
        ArrayList arrayList3 = this.n;
        arrayList3.clear();
        for (int i9 = 0; i9 < this.f1699c; i9++) {
            SizeF sizeF4 = (SizeF) arrayList.get(i9);
            float f8 = z5 ? sizeF4.f4701b : sizeF4.f4700a;
            if (z6) {
                float fFloatValue3 = (((Float) arrayList2.get(i9)).floatValue() / 2.0f) + fFloatValue;
                if (i9 == 0) {
                    fFloatValue3 -= i6 / 2.0f;
                } else if (i9 == this.f1699c - 1) {
                    fFloatValue3 += i6 / 2.0f;
                }
                arrayList3.add(Float.valueOf(fFloatValue3));
                fFloatValue = (((Float) arrayList2.get(i9)).floatValue() / 2.0f) + f8 + fFloatValue3;
            } else {
                arrayList3.add(Float.valueOf(fFloatValue));
                fFloatValue = f8 + i6 + fFloatValue;
            }
        }
    }
}
