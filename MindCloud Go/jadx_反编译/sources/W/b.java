package W;

import X.G;
import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final String f2515A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final String f2516B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final String f2517C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final String f2518D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final String f2519E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final String f2520F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final String f2521G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final String f2522H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final String f2523I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final String f2524J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final String f2525K;
    public static final String L;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f2526s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f2527t;
    public static final String u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f2528v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f2529w;
    public static final String x;
    public static final String y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f2530z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f2531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f2532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f2533c;
    public final Bitmap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f2534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2535f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2537i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f2538j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f2539k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f2540l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f2541m;
    public final int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f2542o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f2543p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f2544q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f2545r;

    static {
        new b("", null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
        String str = G.f2730a;
        f2526s = Integer.toString(0, 36);
        f2527t = Integer.toString(17, 36);
        u = Integer.toString(1, 36);
        f2528v = Integer.toString(2, 36);
        f2529w = Integer.toString(3, 36);
        x = Integer.toString(18, 36);
        y = Integer.toString(4, 36);
        f2530z = Integer.toString(5, 36);
        f2515A = Integer.toString(6, 36);
        f2516B = Integer.toString(7, 36);
        f2517C = Integer.toString(8, 36);
        f2518D = Integer.toString(9, 36);
        f2519E = Integer.toString(10, 36);
        f2520F = Integer.toString(11, 36);
        f2521G = Integer.toString(12, 36);
        f2522H = Integer.toString(13, 36);
        f2523I = Integer.toString(14, 36);
        f2524J = Integer.toString(15, 36);
        f2525K = Integer.toString(16, 36);
        L = Integer.toString(19, 36);
    }

    public b(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f3, int i4, int i5, float f5, int i6, int i7, float f6, float f7, float f8, boolean z4, int i8, int i9, float f9, int i10) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            p000a.a.i(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f2531a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f2531a = charSequence.toString();
        } else {
            this.f2531a = null;
        }
        this.f2532b = alignment;
        this.f2533c = alignment2;
        this.d = bitmap;
        this.f2534e = f3;
        this.f2535f = i4;
        this.g = i5;
        this.f2536h = f5;
        this.f2537i = i6;
        this.f2538j = f7;
        this.f2539k = f8;
        this.f2540l = z4;
        this.f2541m = i8;
        this.n = i7;
        this.f2542o = f6;
        this.f2543p = i9;
        this.f2544q = f9;
        this.f2545r = i10;
    }

    public final boolean equals(Object obj) {
        Bitmap bitmap;
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            Bitmap bitmap2 = bVar.d;
            if (TextUtils.equals(this.f2531a, bVar.f2531a) && this.f2532b == bVar.f2532b && this.f2533c == bVar.f2533c && ((bitmap = this.d) != null ? !(bitmap2 == null || !bitmap.sameAs(bitmap2)) : bitmap2 == null) && this.f2534e == bVar.f2534e && this.f2535f == bVar.f2535f && this.g == bVar.g && this.f2536h == bVar.f2536h && this.f2537i == bVar.f2537i && this.f2538j == bVar.f2538j && this.f2539k == bVar.f2539k && this.f2540l == bVar.f2540l && this.f2541m == bVar.f2541m && this.n == bVar.n && this.f2542o == bVar.f2542o && this.f2543p == bVar.f2543p && this.f2544q == bVar.f2544q && this.f2545r == bVar.f2545r) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f2531a, this.f2532b, this.f2533c, this.d, Float.valueOf(this.f2534e), Integer.valueOf(this.f2535f), Integer.valueOf(this.g), Float.valueOf(this.f2536h), Integer.valueOf(this.f2537i), Float.valueOf(this.f2538j), Float.valueOf(this.f2539k), Boolean.valueOf(this.f2540l), Integer.valueOf(this.f2541m), Integer.valueOf(this.n), Float.valueOf(this.f2542o), Integer.valueOf(this.f2543p), Float.valueOf(this.f2544q), Integer.valueOf(this.f2545r));
    }
}
