package X0;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final boolean[] f2869A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int[] f2870B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f2871C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int[] f2872D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int[] f2873E;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f2874v = c(2, 2, 2, 0);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f2875w;
    public static final int[] x;
    public static final int[] y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f2876z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2877a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SpannableStringBuilder f2878b = new SpannableStringBuilder();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2879c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2881f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2882h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2883i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2884j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2885k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2886l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2887m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2888o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2889p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2890q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2891r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2892s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2893t;
    public int u;

    static {
        int iC = c(0, 0, 0, 0);
        f2875w = iC;
        int iC2 = c(0, 0, 0, 3);
        x = new int[]{0, 0, 0, 0, 0, 2, 0};
        y = new int[]{0, 0, 0, 0, 0, 0, 2};
        f2876z = new int[]{3, 3, 3, 3, 3, 3, 1};
        f2869A = new boolean[]{false, false, false, true, true, true, false};
        f2870B = new int[]{iC, iC2, iC, iC, iC2, iC, iC};
        f2871C = new int[]{0, 1, 2, 3, 4, 3, 4};
        f2872D = new int[]{0, 0, 0, 0, 0, 3, 3};
        f2873E = new int[]{iC, iC, iC, iC, iC, iC2, iC2};
    }

    public e() {
        d();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    public static int c(int i4, int i5, int i6, int i7) {
        int i8;
        p000a.a.o(i4, 4);
        p000a.a.o(i5, 4);
        p000a.a.o(i6, 4);
        p000a.a.o(i7, 4);
        if (i7 == 0 || i7 == 1) {
            i8 = 255;
        } else if (i7 == 2) {
            i8 = 127;
        } else if (i7 != 3) {
            i8 = 255;
        } else {
            i8 = 0;
        }
        return Color.argb(i8, i4 > 1 ? 255 : 0, i5 > 1 ? 255 : 0, i6 > 1 ? 255 : 0);
    }

    public final void a(char c5) {
        SpannableStringBuilder spannableStringBuilder = this.f2878b;
        if (c5 != '\n') {
            spannableStringBuilder.append(c5);
            return;
        }
        SpannableString spannableStringB = b();
        ArrayList arrayList = this.f2877a;
        arrayList.add(spannableStringB);
        spannableStringBuilder.clear();
        if (this.f2888o != -1) {
            this.f2888o = 0;
        }
        if (this.f2889p != -1) {
            this.f2889p = 0;
        }
        if (this.f2890q != -1) {
            this.f2890q = 0;
        }
        if (this.f2892s != -1) {
            this.f2892s = 0;
        }
        while (true) {
            if (arrayList.size() < this.f2884j && arrayList.size() < 15) {
                this.u = arrayList.size();
                return;
            }
            arrayList.remove(0);
        }
    }

    public final SpannableString b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f2878b);
        int length = spannableStringBuilder.length();
        if (length > 0) {
            if (this.f2888o != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f2888o, length, 33);
            }
            if (this.f2889p != -1) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), this.f2889p, length, 33);
            }
            if (this.f2890q != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f2891r), this.f2890q, length, 33);
            }
            if (this.f2892s != -1) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f2893t), this.f2892s, length, 33);
            }
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final void d() {
        this.f2877a.clear();
        this.f2878b.clear();
        this.f2888o = -1;
        this.f2889p = -1;
        this.f2890q = -1;
        this.f2892s = -1;
        this.u = 0;
        this.f2879c = false;
        this.d = false;
        this.f2880e = 4;
        this.f2881f = false;
        this.g = 0;
        this.f2882h = 0;
        this.f2883i = 0;
        this.f2884j = 15;
        this.f2885k = 0;
        this.f2886l = 0;
        this.f2887m = 0;
        int i4 = f2875w;
        this.n = i4;
        this.f2891r = f2874v;
        this.f2893t = i4;
    }

    public final void e(boolean z4, boolean z5) {
        int i4 = this.f2888o;
        SpannableStringBuilder spannableStringBuilder = this.f2878b;
        if (i4 != -1) {
            if (!z4) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f2888o, spannableStringBuilder.length(), 33);
                this.f2888o = -1;
            }
        } else if (z4) {
            this.f2888o = spannableStringBuilder.length();
        }
        if (this.f2889p == -1) {
            if (z5) {
                this.f2889p = spannableStringBuilder.length();
            }
        } else {
            if (z5) {
                return;
            }
            spannableStringBuilder.setSpan(new UnderlineSpan(), this.f2889p, spannableStringBuilder.length(), 33);
            this.f2889p = -1;
        }
    }

    public final void f(int i4, int i5) {
        int i6 = this.f2890q;
        SpannableStringBuilder spannableStringBuilder = this.f2878b;
        if (i6 != -1 && this.f2891r != i4) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f2891r), this.f2890q, spannableStringBuilder.length(), 33);
        }
        if (i4 != f2874v) {
            this.f2890q = spannableStringBuilder.length();
            this.f2891r = i4;
        }
        if (this.f2892s != -1 && this.f2893t != i5) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f2893t), this.f2892s, spannableStringBuilder.length(), 33);
        }
        if (i5 != f2875w) {
            this.f2892s = spannableStringBuilder.length();
            this.f2893t = i5;
        }
    }
}
