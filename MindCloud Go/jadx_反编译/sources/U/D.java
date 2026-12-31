package U;

import android.text.TextUtils;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final D f2052B;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final p091v2.I f2053A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f2054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f2055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f2056c;
    public final CharSequence d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f2057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f2058f;
    public final Integer g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f2059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f2060i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f2061j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f2062k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Integer f2063l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Integer f2064m;
    public final Integer n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Integer f2065o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Integer f2066p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Integer f2067q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Integer f2068r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final CharSequence f2069s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final CharSequence f2070t;
    public final CharSequence u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Integer f2071v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Integer f2072w;
    public final CharSequence x;
    public final CharSequence y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Integer f2073z;

    static {
        C c5 = new C();
        p091v2.G g = p091v2.I.f8912l;
        c5.f2051z = p091v2.a0.f8942o;
        f2052B = new D(c5);
        A2.j.m(0, 1, 2, 3, 4);
        A2.j.m(5, 6, 8, 9, 10);
        A2.j.m(11, 12, 13, 14, 15);
        A2.j.m(16, 17, 18, 19, 20);
        A2.j.m(21, 22, 23, 24, 25);
        A2.j.m(26, 27, 28, 29, 30);
        A2.j.m(31, 32, 33, 34, 1000);
    }

    public D(C c5) {
        Boolean boolValueOf = c5.f2040k;
        Integer numValueOf = c5.f2039j;
        Integer numValueOf2 = c5.y;
        int i4 = 1;
        int i5 = 0;
        int i6 = 0;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                if (numValueOf2 != null) {
                    switch (numValueOf2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case SentryLockReason.ANY /* 15 */:
                        case 16:
                        case 17:
                        case 18:
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                            break;
                        case 20:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        default:
                            i4 = 0;
                            break;
                        case 21:
                            i4 = 2;
                            break;
                        case 22:
                            i4 = 3;
                            break;
                        case 23:
                            i4 = 4;
                            break;
                        case 24:
                            i4 = 5;
                            break;
                        case 25:
                            i4 = 6;
                            break;
                    }
                    i6 = i4;
                }
                numValueOf = Integer.valueOf(i6);
            }
        } else if (numValueOf != null) {
            boolean z4 = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z4);
            if (z4 && numValueOf2 == null) {
                switch (numValueOf.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i5 = 21;
                        break;
                    case 3:
                        i5 = 22;
                        break;
                    case 4:
                        i5 = 23;
                        break;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        i5 = 24;
                        break;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        i5 = 25;
                        break;
                    default:
                        i5 = 20;
                        break;
                }
                numValueOf2 = Integer.valueOf(i5);
            }
        }
        this.f2054a = c5.f2032a;
        this.f2055b = c5.f2033b;
        this.f2056c = c5.f2034c;
        this.d = c5.d;
        this.f2057e = c5.f2035e;
        this.f2058f = c5.f2036f;
        this.g = c5.g;
        this.f2059h = c5.f2037h;
        this.f2060i = c5.f2038i;
        this.f2061j = numValueOf;
        this.f2062k = boolValueOf;
        Integer num = c5.f2041l;
        this.f2063l = num;
        this.f2064m = num;
        this.n = c5.f2042m;
        this.f2065o = c5.n;
        this.f2066p = c5.f2043o;
        this.f2067q = c5.f2044p;
        this.f2068r = c5.f2045q;
        this.f2069s = c5.f2046r;
        this.f2070t = c5.f2047s;
        this.u = c5.f2048t;
        this.f2071v = c5.u;
        this.f2072w = c5.f2049v;
        this.x = c5.f2050w;
        this.y = c5.x;
        this.f2073z = numValueOf2;
        this.f2053A = c5.f2051z;
    }

    public final C a() {
        C c5 = new C();
        c5.f2032a = this.f2054a;
        c5.f2033b = this.f2055b;
        c5.f2034c = this.f2056c;
        c5.d = this.d;
        c5.f2035e = this.f2057e;
        c5.f2036f = this.f2058f;
        c5.g = this.g;
        c5.f2037h = this.f2059h;
        c5.f2038i = this.f2060i;
        c5.f2039j = this.f2061j;
        c5.f2040k = this.f2062k;
        c5.f2041l = this.f2064m;
        c5.f2042m = this.n;
        c5.n = this.f2065o;
        c5.f2043o = this.f2066p;
        c5.f2044p = this.f2067q;
        c5.f2045q = this.f2068r;
        c5.f2046r = this.f2069s;
        c5.f2047s = this.f2070t;
        c5.f2048t = this.u;
        c5.u = this.f2071v;
        c5.f2049v = this.f2072w;
        c5.f2050w = this.x;
        c5.x = this.y;
        c5.y = this.f2073z;
        c5.f2051z = this.f2053A;
        return c5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || D.class != obj.getClass()) {
            return false;
        }
        D d = (D) obj;
        return TextUtils.equals(this.f2054a, d.f2054a) && TextUtils.equals(this.f2055b, d.f2055b) && TextUtils.equals(this.f2056c, d.f2056c) && TextUtils.equals(this.d, d.d) && TextUtils.equals(null, null) && TextUtils.equals(null, null) && TextUtils.equals(this.f2057e, d.f2057e) && Arrays.equals(this.f2058f, d.f2058f) && Objects.equals(this.g, d.g) && Objects.equals(this.f2059h, d.f2059h) && Objects.equals(this.f2060i, d.f2060i) && Objects.equals(this.f2061j, d.f2061j) && Objects.equals(this.f2062k, d.f2062k) && Objects.equals(this.f2064m, d.f2064m) && Objects.equals(this.n, d.n) && Objects.equals(this.f2065o, d.f2065o) && Objects.equals(this.f2066p, d.f2066p) && Objects.equals(this.f2067q, d.f2067q) && Objects.equals(this.f2068r, d.f2068r) && TextUtils.equals(this.f2069s, d.f2069s) && TextUtils.equals(this.f2070t, d.f2070t) && TextUtils.equals(this.u, d.u) && Objects.equals(this.f2071v, d.f2071v) && Objects.equals(this.f2072w, d.f2072w) && TextUtils.equals(this.x, d.x) && TextUtils.equals(null, null) && TextUtils.equals(this.y, d.y) && Objects.equals(this.f2073z, d.f2073z) && Objects.equals(this.f2053A, d.f2053A);
    }

    public final int hashCode() {
        return Objects.hash(this.f2054a, this.f2055b, this.f2056c, this.d, null, null, this.f2057e, null, null, null, Integer.valueOf(Arrays.hashCode(this.f2058f)), this.g, null, this.f2059h, this.f2060i, this.f2061j, this.f2062k, null, this.f2064m, this.n, this.f2065o, this.f2066p, this.f2067q, this.f2068r, this.f2069s, this.f2070t, this.u, this.f2071v, this.f2072w, this.x, null, this.y, this.f2073z, true, this.f2053A);
    }
}
