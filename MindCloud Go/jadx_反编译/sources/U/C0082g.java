package U;

import java.util.Arrays;

/* JADX INFO: renamed from: U.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0082g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0082g f2187h = new C0082g(1, 2, 3, null, -1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2190c;
    public final byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2192f;
    public int g;

    static {
        A2.j.m(0, 1, 2, 3, 4);
        X.G.G(5);
    }

    public C0082g(int i4, int i5, int i6, byte[] bArr, int i7, int i8) {
        this.f2188a = i4;
        this.f2189b = i5;
        this.f2190c = i6;
        this.d = bArr;
        this.f2191e = i7;
        this.f2192f = i8;
    }

    public static String a(int i4) {
        if (i4 == -1) {
            return "Unset color range";
        }
        if (i4 != 1) {
            return i4 != 2 ? A2.j.i(i4, "Undefined color range ") : "Limited range";
        }
        return "Full range";
    }

    public static String b(int i4) {
        if (i4 == -1) {
            return "Unset color space";
        }
        if (i4 == 6) {
            return "BT2020";
        }
        if (i4 != 1) {
            return i4 != 2 ? A2.j.i(i4, "Undefined color space ") : "BT601";
        }
        return "BT709";
    }

    public static String c(int i4) {
        if (i4 == -1) {
            return "Unset color transfer";
        }
        if (i4 == 10) {
            return "Gamma 2.2";
        }
        if (i4 == 1) {
            return "Linear";
        }
        if (i4 == 2) {
            return "sRGB";
        }
        if (i4 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i4 != 6) {
            return i4 != 7 ? A2.j.i(i4, "Undefined color transfer ") : "HLG";
        }
        return "ST2084 PQ";
    }

    public static boolean e(C0082g c0082g) {
        if (c0082g == null) {
            return true;
        }
        int i4 = c0082g.f2188a;
        if (i4 != -1 && i4 != 1 && i4 != 2) {
            return false;
        }
        int i5 = c0082g.f2189b;
        if (i5 != -1 && i5 != 2) {
            return false;
        }
        int i6 = c0082g.f2190c;
        if ((i6 != -1 && i6 != 3) || c0082g.d != null) {
            return false;
        }
        int i7 = c0082g.f2192f;
        if (i7 != -1 && i7 != 8) {
            return false;
        }
        int i8 = c0082g.f2191e;
        return i8 == -1 || i8 == 8;
    }

    public static int f(int i4) {
        if (i4 == 1) {
            return 1;
        }
        if (i4 != 9) {
            return (i4 == 4 || i4 == 5 || i4 == 6 || i4 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int g(int i4) {
        if (i4 == 1) {
            return 3;
        }
        if (i4 == 4) {
            return 10;
        }
        if (i4 == 13) {
            return 2;
        }
        if (i4 == 16) {
            return 6;
        }
        if (i4 != 18) {
            return (i4 == 6 || i4 == 7) ? 3 : -1;
        }
        return 7;
    }

    public final boolean d() {
        return (this.f2188a == -1 || this.f2189b == -1 || this.f2190c == -1) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0082g.class == obj.getClass()) {
            C0082g c0082g = (C0082g) obj;
            if (this.f2188a == c0082g.f2188a && this.f2189b == c0082g.f2189b && this.f2190c == c0082g.f2190c && Arrays.equals(this.d, c0082g.d) && this.f2191e == c0082g.f2191e && this.f2192f == c0082g.f2192f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.g == 0) {
            this.g = ((((Arrays.hashCode(this.d) + ((((((527 + this.f2188a) * 31) + this.f2189b) * 31) + this.f2190c) * 31)) * 31) + this.f2191e) * 31) + this.f2192f;
        }
        return this.g;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ColorInfo(");
        sb.append(b(this.f2188a));
        sb.append(", ");
        sb.append(a(this.f2189b));
        sb.append(", ");
        sb.append(c(this.f2190c));
        sb.append(", ");
        sb.append(this.d != null);
        sb.append(", ");
        String str2 = "NA";
        int i4 = this.f2191e;
        if (i4 != -1) {
            str = i4 + "bit Luma";
        } else {
            str = "NA";
        }
        sb.append(str);
        sb.append(", ");
        int i5 = this.f2192f;
        if (i5 != -1) {
            str2 = i5 + "bit Chroma";
        }
        return p066q.a.f(sb, str2, ")");
    }
}
