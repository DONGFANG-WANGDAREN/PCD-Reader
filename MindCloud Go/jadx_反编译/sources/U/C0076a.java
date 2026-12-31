package U;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: renamed from: U.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0076a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri[] f2166c;
    public final A[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f2167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f2168f;
    public final String[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AbstractC0077b[] f2169h;

    static {
        A2.j.m(0, 1, 2, 3, 4);
        A2.j.m(5, 6, 7, 8, 9);
        X.G.G(10);
        X.G.G(11);
    }

    public C0076a(int i4, int i5, int[] iArr, A[] aArr, long[] jArr, String[] strArr, AbstractC0077b[] abstractC0077bArr) {
        Uri uri;
        int i6 = 0;
        p000a.a.i(iArr.length == aArr.length);
        p000a.a.i(iArr.length == abstractC0077bArr.length);
        this.f2164a = i4;
        this.f2165b = i5;
        this.f2167e = iArr;
        this.d = aArr;
        this.f2168f = jArr;
        this.f2166c = new Uri[aArr.length];
        while (true) {
            Uri[] uriArr = this.f2166c;
            if (i6 >= uriArr.length) {
                this.g = strArr;
                this.f2169h = abstractC0077bArr;
                return;
            }
            A a4 = aArr[i6];
            if (a4 == null) {
                uri = null;
            } else {
                C0098x c0098x = a4.f2026b;
                c0098x.getClass();
                uri = c0098x.f2288a;
            }
            uriArr[i6] = uri;
            i6++;
        }
    }

    public final int a(int i4) {
        int i5;
        int i6 = i4 + 1;
        while (true) {
            int[] iArr = this.f2167e;
            if (i6 >= iArr.length || (i5 = iArr[i6]) == 0 || i5 == 1) {
                break;
            }
            i6++;
        }
        return i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0076a.class != obj.getClass()) {
            return false;
        }
        C0076a c0076a = (C0076a) obj;
        return this.f2164a == c0076a.f2164a && this.f2165b == c0076a.f2165b && Arrays.equals(this.d, c0076a.d) && Arrays.equals(this.f2167e, c0076a.f2167e) && Arrays.equals(this.f2168f, c0076a.f2168f) && Arrays.equals(this.g, c0076a.g) && Arrays.equals(this.f2169h, c0076a.f2169h);
    }

    public final int hashCode() {
        int i4 = ((this.f2164a * 31) + this.f2165b) * 31;
        int i5 = (int) 0;
        return (Arrays.hashCode(this.f2169h) + ((((((Arrays.hashCode(this.f2168f) + ((Arrays.hashCode(this.f2167e) + ((Arrays.hashCode(this.d) + ((i4 + i5) * 31)) * 31)) * 31)) * 31) + i5) * 961) + Arrays.hashCode(this.g)) * 31)) * 31;
    }
}
