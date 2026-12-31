package p016d1;

import W.b;
import W0.k;
import W0.l;
import X.AbstractC0126a;
import X.G;
import X.InterfaceC0132g;
import X.s;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class a implements l {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final s f4935k = new s();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f4936l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f4937m;
    public final int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f4938o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f4939p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f4940q;

    public a(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f4937m = 0;
            this.n = -1;
            this.f4938o = "sans-serif";
            this.f4936l = false;
            this.f4939p = 0.85f;
            this.f4940q = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f4937m = bArr[24];
        this.n = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f4938o = "Serif".equals(new String(bArr, 43, bArr.length - 43, StandardCharsets.UTF_8)) ? "serif" : "sans-serif";
        int i4 = bArr[25] * 20;
        this.f4940q = i4;
        boolean z4 = (bArr[0] & 32) != 0;
        this.f4936l = z4;
        if (z4) {
            this.f4939p = G.i(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i4, 0.0f, 0.95f);
        } else {
            this.f4939p = 0.85f;
        }
    }

    public static void d(SpannableStringBuilder spannableStringBuilder, int i4, int i5, int i6, int i7, int i8) {
        if (i4 != i5) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i4 >>> 8) | ((i4 & 255) << 24)), i6, i7, i8 | 33);
        }
    }

    public static void e(SpannableStringBuilder spannableStringBuilder, int i4, int i5, int i6, int i7, int i8) {
        if (i4 != i5) {
            int i9 = i8 | 33;
            boolean z4 = (i4 & 1) != 0;
            boolean z5 = (i4 & 2) != 0;
            if (z4) {
                if (z5) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i6, i7, i9);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i6, i7, i9);
                }
            } else if (z5) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i6, i7, i9);
            }
            boolean z6 = (i4 & 4) != 0;
            if (z6) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i6, i7, i9);
            }
            if (z6 || z4 || z5) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i6, i7, i9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // W0.l
    public final void a(byte[] bArr, int i4, int i5, k kVar, InterfaceC0132g interfaceC0132g) {
        String strX;
        int i6;
        s sVar = this.f4935k;
        sVar.K(bArr, i4 + i5);
        sVar.M(i4);
        int i7 = 1;
        int i8 = 0;
        int i9 = 2;
        p000a.a.i(sVar.a() >= 2);
        int iG = sVar.G();
        if (iG == 0) {
            strX = "";
        } else {
            int i10 = sVar.f2799b;
            Charset charsetI = sVar.I();
            int i11 = iG - (sVar.f2799b - i10);
            if (charsetI == null) {
                charsetI = StandardCharsets.UTF_8;
            }
            strX = sVar.x(i11, charsetI);
        }
        if (strX.isEmpty()) {
            p091v2.G g = I.f8912l;
            interfaceC0132g.accept(new W0.a(-9223372036854775807L, -9223372036854775807L, a0.f8942o));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strX);
        e(spannableStringBuilder, this.f4937m, 0, 0, spannableStringBuilder.length(), 16711680);
        d(spannableStringBuilder, this.n, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        String str = this.f4938o;
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float fI = this.f4939p;
        while (sVar.a() >= 8) {
            int i12 = sVar.f2799b;
            int iM = sVar.m();
            int iM2 = sVar.m();
            if (iM2 == 1937013100) {
                p000a.a.i(sVar.a() >= i9 ? i7 : i8);
                int iG2 = sVar.G();
                int i13 = i8;
                while (i13 < iG2) {
                    p000a.a.i(sVar.a() >= 12 ? i7 : i8);
                    int iG3 = sVar.G();
                    int iG4 = sVar.G();
                    sVar.N(i9);
                    int i14 = i13;
                    int iZ = sVar.z();
                    sVar.N(i7);
                    int iM3 = sVar.m();
                    if (iG4 > spannableStringBuilder.length()) {
                        AbstractC0126a.s("Tx3gParser", "Truncating styl end (" + iG4 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
                        iG4 = spannableStringBuilder.length();
                    }
                    if (iG3 >= iG4) {
                        AbstractC0126a.s("Tx3gParser", "Ignoring styl with start (" + iG3 + ") >= end (" + iG4 + ").");
                    } else {
                        int i15 = iG4;
                        e(spannableStringBuilder, iZ, this.f4937m, iG3, i15, 0);
                        d(spannableStringBuilder, iM3, this.n, iG3, i15, 0);
                    }
                    i13 = i14 + 1;
                    i7 = 1;
                    i8 = 0;
                    i9 = 2;
                }
                i6 = i9;
            } else if (iM2 == 1952608120 && this.f4936l) {
                i6 = 2;
                p000a.a.i(sVar.a() >= 2);
                fI = G.i(sVar.G() / this.f4940q, 0.0f, 0.95f);
            } else {
                i6 = 2;
            }
            sVar.M(i12 + iM);
            i9 = i6;
            i7 = 1;
            i8 = 0;
        }
        interfaceC0132g.accept(new W0.a(-9223372036854775807L, -9223372036854775807L, I.n(new b(spannableStringBuilder, null, null, null, fI, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0))));
    }

    @Override // W0.l
    public final int c() {
        return 2;
    }
}
