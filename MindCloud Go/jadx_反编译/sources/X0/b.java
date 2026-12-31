package X0;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f2839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StringBuilder f2840c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2842f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2843h;

    public b(int i4, int i5) {
        ArrayList arrayList = new ArrayList();
        this.f2838a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f2839b = arrayList2;
        StringBuilder sb = new StringBuilder();
        this.f2840c = sb;
        this.g = i4;
        arrayList.clear();
        arrayList2.clear();
        sb.setLength(0);
        this.d = 15;
        this.f2841e = 0;
        this.f2842f = 0;
        this.f2843h = i5;
    }

    public final void a(char c5) {
        StringBuilder sb = this.f2840c;
        if (sb.length() < 32) {
            sb.append(c5);
        }
    }

    public final void b() {
        StringBuilder sb = this.f2840c;
        int length = sb.length();
        if (length > 0) {
            sb.delete(length - 1, length);
            ArrayList arrayList = this.f2838a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                a aVar = (a) arrayList.get(size);
                int i4 = aVar.f2837c;
                if (i4 != length) {
                    return;
                }
                aVar.f2837c = i4 - 1;
            }
        }
    }

    public final W.b c(int i4) {
        int i5;
        float f3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f2839b;
            if (i6 >= arrayList.size()) {
                break;
            }
            spannableStringBuilder.append((CharSequence) arrayList.get(i6));
            spannableStringBuilder.append('\n');
            i6++;
        }
        spannableStringBuilder.append((CharSequence) d());
        if (spannableStringBuilder.length() == 0) {
            return null;
        }
        int i7 = this.f2841e + this.f2842f;
        int length = (32 - i7) - spannableStringBuilder.length();
        int i8 = i7 - length;
        if (i4 != Integer.MIN_VALUE) {
            i5 = i4;
        } else if (this.g != 2 || (Math.abs(i8) >= 3 && length >= 0)) {
            i5 = (this.g != 2 || i8 <= 0) ? 0 : 2;
        } else {
            i5 = 1;
        }
        if (i5 != 1) {
            if (i5 == 2) {
                i7 = 32 - length;
            }
            f3 = ((i7 / 32.0f) * 0.8f) + 0.1f;
        } else {
            f3 = 0.5f;
        }
        float f5 = f3;
        int i9 = this.d;
        if (i9 > 7) {
            i9 -= 17;
        } else if (this.g == 1) {
            i9 -= this.f2843h - 1;
        }
        return new W.b(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, null, null, i9, 1, Integer.MIN_VALUE, f5, i5, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
    }

    public final SpannableString d() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f2840c);
        int length = spannableStringBuilder.length();
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = 0;
        int i9 = 0;
        boolean z4 = false;
        while (true) {
            ArrayList arrayList = this.f2838a;
            if (i8 >= arrayList.size()) {
                break;
            }
            a aVar = (a) arrayList.get(i8);
            boolean z5 = aVar.f2836b;
            int i10 = aVar.f2835a;
            if (i10 != 8) {
                boolean z6 = i10 == 7;
                if (i10 != 7) {
                    i7 = c.f2845B[i10];
                }
                z4 = z6;
            }
            int i11 = aVar.f2837c;
            i8++;
            if (i11 != (i8 < arrayList.size() ? ((a) arrayList.get(i8)).f2837c : length)) {
                if (i4 != -1 && !z5) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i4, i11, 33);
                    i4 = -1;
                } else if (i4 == -1 && z5) {
                    i4 = i11;
                }
                if (i5 != -1 && !z4) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), i5, i11, 33);
                    i5 = -1;
                } else if (i5 == -1 && z4) {
                    i5 = i11;
                }
                if (i7 != i6) {
                    if (i6 != -1) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(i6), i9, i11, 33);
                    }
                    i6 = i7;
                    i9 = i11;
                }
            }
        }
        if (i4 != -1 && i4 != length) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i4, length, 33);
        }
        if (i5 != -1 && i5 != length) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i5, length, 33);
        }
        if (i9 != length && i6 != -1) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i6), i9, length, 33);
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final boolean e() {
        return this.f2838a.isEmpty() && this.f2839b.isEmpty() && this.f2840c.length() == 0;
    }
}
