package e1;

import X.r;
import android.graphics.Rect;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5136c;
    public int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5138f;
    public Rect g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f5134a = new int[4];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5139h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5140i = -1;

    public static int a(int[] iArr, int i4) {
        return (i4 < 0 || i4 >= iArr.length) ? iArr[0] : iArr[i4];
    }

    public static int c(int i4, int i5) {
        return (i4 & 16777215) | ((i5 * 17) << 24);
    }

    public final void b(r rVar, boolean z4, Rect rect, int[] iArr) {
        int i4;
        int i5;
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i6 = !z4 ? 1 : 0;
        int i7 = i6 * iWidth;
        while (true) {
            int i8 = 0;
            do {
                int i9 = 1;
                int i10 = 0;
                while (true) {
                    if (i10 >= i9 || i9 > 64) {
                        i4 = i10 & 3;
                        if (i10 >= 4) {
                            i5 = i10 >> 2;
                            break;
                        } else {
                            i5 = iWidth;
                            break;
                        }
                    }
                    if (rVar.b() < 4) {
                        i4 = -1;
                        i5 = 0;
                        break;
                    } else {
                        i10 = (i10 << 4) | rVar.i(4);
                        i9 <<= 2;
                    }
                }
                int iMin = Math.min(i5, iWidth - i8);
                if (iMin > 0) {
                    int i11 = i7 + iMin;
                    Arrays.fill(iArr, i7, i11, this.f5134a[i4]);
                    i8 += iMin;
                    i7 = i11;
                }
            } while (i8 < iWidth);
            i6 += 2;
            if (i6 >= iHeight) {
                return;
            }
            i7 = i6 * iWidth;
            rVar.c();
        }
    }
}
