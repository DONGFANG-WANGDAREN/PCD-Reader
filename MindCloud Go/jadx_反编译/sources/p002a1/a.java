package p002a1;

import A2.j;
import W0.k;
import W0.l;
import X.AbstractC0126a;
import X.G;
import X.InterfaceC0132g;
import X.s;
import Y0.b;
import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;
import p095w1.g;

/* JADX INFO: loaded from: classes.dex */
public final class a implements l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Pattern f3345q = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f3346k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f3347l;
    public LinkedHashMap n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f3349o = -3.4028235E38f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f3350p = -3.4028235E38f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final s f3348m = new s();

    public a(List list) {
        if (list == null || list.isEmpty()) {
            this.f3346k = false;
            this.f3347l = null;
            return;
        }
        this.f3346k = true;
        String strP = G.p((byte[]) list.get(0));
        p000a.a.i(strP.startsWith("Format:"));
        b bVarA = b.a(strP);
        bVarA.getClass();
        this.f3347l = bVarA;
        e(new s((byte[]) list.get(1)), StandardCharsets.UTF_8);
    }

    public static int d(long j4, ArrayList arrayList, ArrayList arrayList2) {
        int i4;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i4 = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j4) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j4) {
                i4 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i4, Long.valueOf(j4));
        arrayList2.add(i4, i4 == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i4 - 1)));
        return i4;
    }

    public static long f(String str) {
        Matcher matcher = f3345q.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String strGroup = matcher.group(1);
        String str2 = G.f2730a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(strGroup) * 3600000000L);
    }

    @Override // W0.l
    public final void a(byte[] bArr, int i4, int i5, k kVar, InterfaceC0132g interfaceC0132g) {
        Charset charset;
        s sVar;
        long j4;
        int i6;
        int i7;
        float f3;
        int i8;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        int i9;
        int i10;
        int i11;
        float f5;
        float f6;
        float f7;
        int i12;
        int i13;
        float f8;
        int i14;
        int i15;
        float f9;
        int i16;
        int iA;
        int i17;
        a aVar = this;
        long j5 = kVar.f2585a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        s sVar2 = aVar.f3348m;
        sVar2.K(bArr, i4 + i5);
        sVar2.M(i4);
        Charset charsetI = sVar2.I();
        if (charsetI == null) {
            charsetI = StandardCharsets.UTF_8;
        }
        boolean z4 = aVar.f3346k;
        if (!z4) {
            aVar.e(sVar2, charsetI);
        }
        b bVarA = z4 ? aVar.f3347l : null;
        while (true) {
            String strN = sVar2.n(charsetI);
            if (strN == null) {
                long j6 = j5;
                ArrayList arrayList3 = (j6 == -9223372036854775807L || !kVar.f2586b) ? null : new ArrayList();
                for (int i18 = 0; i18 < arrayList.size(); i18++) {
                    List list = (List) arrayList.get(i18);
                    if (!list.isEmpty() || i18 == 0) {
                        if (i18 == arrayList.size() - 1) {
                            throw new IllegalStateException();
                        }
                        long jLongValue = ((Long) arrayList2.get(i18)).longValue();
                        long jLongValue2 = ((Long) arrayList2.get(i18 + 1)).longValue();
                        W0.a aVar2 = new W0.a(jLongValue, jLongValue2 - jLongValue, list);
                        if (j6 == -9223372036854775807L || jLongValue2 >= j6) {
                            interfaceC0132g.accept(aVar2);
                        } else if (arrayList3 != null) {
                            arrayList3.add(aVar2);
                        }
                    }
                }
                if (arrayList3 != null) {
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        interfaceC0132g.accept((W0.a) it.next());
                    }
                    return;
                }
                return;
            }
            if (strN.startsWith("Format:")) {
                bVarA = b.a(strN);
            } else {
                if (strN.startsWith("Dialogue:")) {
                    if (bVarA == null) {
                        AbstractC0126a.s("SsaParser", "Skipping dialogue line before complete format: ".concat(strN));
                    } else {
                        int i19 = bVarA.f3090f;
                        p000a.a.i(strN.startsWith("Dialogue:"));
                        String strSubstring = strN.substring(9);
                        int i20 = bVarA.f3086a;
                        String[] strArrSplit = strSubstring.split(",", i19);
                        if (strArrSplit.length != i19) {
                            AbstractC0126a.s("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(strN));
                        } else {
                            if (i20 != -1) {
                                try {
                                    i6 = Integer.parseInt(strArrSplit[i20].trim());
                                } catch (RuntimeException unused) {
                                    AbstractC0126a.s("SsaParser", "Fail to parse layer: " + strArrSplit[i20]);
                                    i6 = 0;
                                }
                            } else {
                                i6 = 0;
                            }
                            long jF = f(strArrSplit[bVarA.f3087b]);
                            charset = charsetI;
                            if (jF == -9223372036854775807L) {
                                AbstractC0126a.s("SsaParser", "Skipping invalid timing: ".concat(strN));
                                j4 = j5;
                                sVar = sVar2;
                            } else {
                                j4 = j5;
                                long jF2 = f(strArrSplit[bVarA.f3088c]);
                                if (jF2 == -9223372036854775807L || jF2 <= jF) {
                                    sVar = sVar2;
                                    AbstractC0126a.s("SsaParser", "Skipping invalid timing: ".concat(strN));
                                } else {
                                    LinkedHashMap linkedHashMap = aVar.n;
                                    d dVar = (linkedHashMap == null || (i17 = bVarA.d) == -1) ? null : (d) linkedHashMap.get(strArrSplit[i17].trim());
                                    String str = strArrSplit[bVarA.f3089e];
                                    Matcher matcher = c.f3360a.matcher(str);
                                    PointF pointF = null;
                                    int i21 = -1;
                                    while (matcher.find()) {
                                        s sVar3 = sVar2;
                                        String strGroup = matcher.group(1);
                                        strGroup.getClass();
                                        try {
                                            PointF pointFA = c.a(strGroup);
                                            if (pointFA != null) {
                                                pointF = pointFA;
                                            }
                                        } catch (RuntimeException unused2) {
                                        }
                                        try {
                                            Matcher matcher2 = c.d.matcher(strGroup);
                                            if (matcher2.find()) {
                                                String strGroup2 = matcher2.group(1);
                                                strGroup2.getClass();
                                                iA = d.a(strGroup2);
                                            } else {
                                                iA = -1;
                                            }
                                            if (iA != -1) {
                                                i21 = iA;
                                            }
                                        } catch (RuntimeException unused3) {
                                        }
                                        sVar2 = sVar3;
                                    }
                                    sVar = sVar2;
                                    String strReplace = c.f3360a.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f10 = aVar.f3349o;
                                    float f11 = aVar.f3350p;
                                    SpannableString spannableString = new SpannableString(strReplace);
                                    if (dVar != null) {
                                        boolean z5 = dVar.g;
                                        Integer num = dVar.d;
                                        Integer num2 = dVar.f3365c;
                                        if (num2 != null) {
                                            i12 = 33;
                                            i13 = 0;
                                            spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                        } else {
                                            i12 = 33;
                                            i13 = 0;
                                        }
                                        if (dVar.f3370j == 3 && num != null) {
                                            spannableString.setSpan(new BackgroundColorSpan(num.intValue()), i13, spannableString.length(), i12);
                                        }
                                        float f12 = dVar.f3366e;
                                        if (f12 == -3.4028235E38f || f11 == -3.4028235E38f) {
                                            f8 = -3.4028235E38f;
                                            i14 = Integer.MIN_VALUE;
                                        } else {
                                            f8 = f12 / f11;
                                            i14 = 1;
                                        }
                                        boolean z6 = dVar.f3367f;
                                        if (z6 && z5) {
                                            i15 = i14;
                                            f9 = f8;
                                            i16 = 33;
                                            i7 = 0;
                                            spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                        } else {
                                            i15 = i14;
                                            f9 = f8;
                                            i16 = 33;
                                            i7 = 0;
                                            if (z6) {
                                                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                            } else if (z5 != 0) {
                                                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                            }
                                        }
                                        if (dVar.f3368h) {
                                            spannableString.setSpan(new UnderlineSpan(), i7, spannableString.length(), i16);
                                        }
                                        if (dVar.f3369i) {
                                            spannableString.setSpan(new StrikethroughSpan(), i7, spannableString.length(), i16);
                                        }
                                        i8 = i15;
                                        f3 = f9;
                                    } else {
                                        f10 = f10;
                                        f11 = f11;
                                        i7 = 0;
                                        f3 = -3.4028235E38f;
                                        i8 = Integer.MIN_VALUE;
                                    }
                                    if (i21 == -1) {
                                        i21 = dVar != null ? dVar.f3364b : -1;
                                    }
                                    switch (i21) {
                                        case 0:
                                        default:
                                            j.s("Unknown alignment: ", i21, "SsaParser");
                                        case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                                            alignment2 = null;
                                            break;
                                        case 1:
                                        case 4:
                                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                            alignment2 = alignment;
                                            break;
                                        case 2:
                                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                                        case 8:
                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                            alignment2 = alignment;
                                            break;
                                        case 3:
                                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                        case 9:
                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                            alignment2 = alignment;
                                            break;
                                    }
                                    int i22 = Integer.MIN_VALUE;
                                    switch (i21) {
                                        case 0:
                                        default:
                                            j.s("Unknown alignment: ", i21, "SsaParser");
                                        case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                                            i9 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 4:
                                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                            i9 = i7;
                                            break;
                                        case 2:
                                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                                        case 8:
                                            i9 = 1;
                                            break;
                                        case 3:
                                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                        case 9:
                                            i9 = 2;
                                            break;
                                    }
                                    switch (i21) {
                                        case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                                            break;
                                        case 0:
                                        default:
                                            j.s("Unknown alignment: ", i21, "SsaParser");
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                            i22 = 2;
                                            break;
                                        case 4:
                                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                            i22 = 1;
                                            break;
                                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                        case 8:
                                        case 9:
                                            i22 = i7;
                                            break;
                                    }
                                    if (pointF == null || f11 == -3.4028235E38f || f10 == -3.4028235E38f) {
                                        float f13 = 0.95f;
                                        if (i9 != 0) {
                                            i10 = 1;
                                            if (i9 != 1) {
                                                i11 = 2;
                                                f5 = i9 != 2 ? -3.4028235E38f : 0.95f;
                                            } else {
                                                i11 = 2;
                                                f5 = 0.5f;
                                            }
                                        } else {
                                            i10 = 1;
                                            i11 = 2;
                                            f5 = 0.05f;
                                        }
                                        if (i22 == 0) {
                                            f13 = 0.05f;
                                        } else if (i22 == i10) {
                                            f13 = 0.5f;
                                        } else if (i22 != i11) {
                                            f13 = -3.4028235E38f;
                                        }
                                        f6 = f13;
                                        f7 = f5;
                                    } else {
                                        f7 = pointF.x / f10;
                                        f6 = pointF.y / f11;
                                    }
                                    W.b bVar = new W.b(spannableString, alignment2, null, null, f6, i7, i22, f7, i9, i8, f3, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, i6);
                                    int iD = d(jF2, arrayList2, arrayList);
                                    for (int iD2 = d(jF, arrayList2, arrayList); iD2 < iD; iD2++) {
                                        ((List) arrayList.get(iD2)).add(bVar);
                                    }
                                }
                            }
                        }
                    }
                    charset = charsetI;
                    j4 = j5;
                    sVar = sVar2;
                } else {
                    charset = charsetI;
                    j4 = j5;
                    sVar = sVar2;
                }
                aVar = this;
                charsetI = charset;
                j5 = j4;
                bVarA = bVarA;
                sVar2 = sVar;
            }
        }
    }

    @Override // W0.l
    public final int c() {
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:170:0x02f5  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void e(s sVar, Charset charset) {
        int i4;
        d dVar;
        while (true) {
            String strN = sVar.n(charset);
            if (strN == null) {
                return;
            }
            int i5 = 0;
            int i6 = 91;
            if ("[Script Info]".equalsIgnoreCase(strN)) {
                while (true) {
                    String strN2 = sVar.n(charset);
                    if (strN2 == null) {
                        break;
                    }
                    if (sVar.a() != 0) {
                        int iH = sVar.h(charset);
                        if ((iH != 0 ? g.c(iH >>> 8) : 1114112) == 91) {
                            break;
                        }
                    }
                    String[] strArrSplit = strN2.split(":");
                    if (strArrSplit.length == 2) {
                        String strR = k2.a.R(strArrSplit[0].trim());
                        strR.getClass();
                        if (strR.equals("playresx")) {
                            this.f3349o = Float.parseFloat(strArrSplit[1].trim());
                        } else if (strR.equals("playresy")) {
                            try {
                                this.f3350p = Float.parseFloat(strArrSplit[1].trim());
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(strN)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                b bVar = null;
                while (true) {
                    String strN3 = sVar.n(charset);
                    if (strN3 != null) {
                        if (sVar.a() != 0) {
                            int iH2 = sVar.h(charset);
                            if ((iH2 != 0 ? g.c(iH2 >>> 8) : 1114112) == i6) {
                            }
                        }
                        int i7 = -1;
                        if (strN3.startsWith("Format:")) {
                            String[] strArrSplit2 = TextUtils.split(strN3.substring(7), ",");
                            int i8 = -1;
                            int i9 = -1;
                            int i10 = -1;
                            int i11 = -1;
                            int i12 = -1;
                            int i13 = -1;
                            int i14 = -1;
                            int i15 = -1;
                            int i16 = -1;
                            int i17 = -1;
                            for (int i18 = i5; i18 < strArrSplit2.length; i18++) {
                                String strR2 = k2.a.R(strArrSplit2[i18].trim());
                                strR2.getClass();
                                switch (strR2.hashCode()) {
                                    case -1178781136:
                                        i4 = strR2.equals("italic") ? i5 : -1;
                                        break;
                                    case -1026963764:
                                        i4 = strR2.equals("underline") ? 1 : -1;
                                        break;
                                    case -192095652:
                                        i4 = strR2.equals("strikeout") ? 2 : -1;
                                        break;
                                    case -70925746:
                                        i4 = strR2.equals("primarycolour") ? 3 : -1;
                                        break;
                                    case 3029637:
                                        i4 = strR2.equals("bold") ? 4 : -1;
                                        break;
                                    case 3373707:
                                        i4 = strR2.equals("name") ? 5 : -1;
                                        break;
                                    case 366554320:
                                        i4 = strR2.equals("fontsize") ? 6 : -1;
                                        break;
                                    case 767321349:
                                        i4 = strR2.equals("borderstyle") ? 7 : -1;
                                        break;
                                    case 1767875043:
                                        i4 = strR2.equals("alignment") ? 8 : -1;
                                        break;
                                    case 1988365454:
                                        i4 = strR2.equals("outlinecolour") ? 9 : -1;
                                        break;
                                    default:
                                        i4 = -1;
                                        break;
                                }
                                switch (i4) {
                                    case 0:
                                        i14 = i18;
                                        break;
                                    case 1:
                                        i15 = i18;
                                        break;
                                    case 2:
                                        i16 = i18;
                                        break;
                                    case 3:
                                        i10 = i18;
                                        break;
                                    case 4:
                                        i13 = i18;
                                        break;
                                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                                        i8 = i18;
                                        break;
                                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                        i12 = i18;
                                        break;
                                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                        i17 = i18;
                                        break;
                                    case 8:
                                        i9 = i18;
                                        break;
                                    case 9:
                                        i11 = i18;
                                        break;
                                }
                            }
                            bVar = i8 != -1 ? new b(i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, strArrSplit2.length) : null;
                        } else {
                            if (strN3.startsWith("Style:")) {
                                if (bVar == null) {
                                    AbstractC0126a.s("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(strN3));
                                } else {
                                    p000a.a.i(strN3.startsWith("Style:"));
                                    String[] strArrSplit3 = TextUtils.split(strN3.substring(6), ",");
                                    int length = strArrSplit3.length;
                                    int i19 = bVar.f3359k;
                                    if (length != i19) {
                                        int length2 = strArrSplit3.length;
                                        String str = G.f2730a;
                                        Locale locale = Locale.US;
                                        AbstractC0126a.s("SsaStyle", "Skipping malformed 'Style:' line (expected " + i19 + " values, found " + length2 + "): '" + strN3 + "'");
                                    } else {
                                        try {
                                            String strTrim = strArrSplit3[bVar.f3351a].trim();
                                            int i20 = bVar.f3352b;
                                            int iA = i20 != -1 ? d.a(strArrSplit3[i20].trim()) : -1;
                                            int i21 = bVar.f3353c;
                                            Integer numC = i21 != -1 ? d.c(strArrSplit3[i21].trim()) : null;
                                            int i22 = bVar.d;
                                            Integer numC2 = i22 != -1 ? d.c(strArrSplit3[i22].trim()) : null;
                                            int i23 = bVar.f3354e;
                                            float f3 = -3.4028235E38f;
                                            if (i23 != -1) {
                                                String strTrim2 = strArrSplit3[i23].trim();
                                                try {
                                                    f3 = Float.parseFloat(strTrim2);
                                                } catch (NumberFormatException e5) {
                                                    AbstractC0126a.t("SsaStyle", "Failed to parse font size: '" + strTrim2 + "'", e5);
                                                }
                                            }
                                            float f5 = f3;
                                            int i24 = bVar.f3355f;
                                            boolean z4 = i24 != -1 && d.b(strArrSplit3[i24].trim());
                                            int i25 = bVar.g;
                                            boolean z5 = i25 != -1 && d.b(strArrSplit3[i25].trim());
                                            int i26 = bVar.f3356h;
                                            boolean z6 = i26 != -1 && d.b(strArrSplit3[i26].trim());
                                            int i27 = bVar.f3357i;
                                            boolean z7 = i27 != -1 && d.b(strArrSplit3[i27].trim());
                                            int i28 = bVar.f3358j;
                                            if (i28 != -1) {
                                                String strTrim3 = strArrSplit3[i28].trim();
                                                try {
                                                    int i29 = Integer.parseInt(strTrim3.trim());
                                                    if (i29 == 1 || i29 == 3) {
                                                        i7 = i29;
                                                    } else {
                                                        AbstractC0126a.s("SsaStyle", "Ignoring unknown BorderStyle: " + strTrim3);
                                                    }
                                                } catch (NumberFormatException unused2) {
                                                }
                                            }
                                            dVar = new d(strTrim, iA, numC, numC2, f5, z4, z5, z6, z7, i7);
                                        } catch (RuntimeException e6) {
                                            AbstractC0126a.t("SsaStyle", "Skipping malformed 'Style:' line: '" + strN3 + "'", e6);
                                            dVar = null;
                                        }
                                        if (dVar != null) {
                                            linkedHashMap.put(dVar.f3363a, dVar);
                                        }
                                    }
                                    dVar = null;
                                    if (dVar != null) {
                                        linkedHashMap.put(dVar.f3363a, dVar);
                                    }
                                }
                            }
                            i5 = 0;
                            i6 = 91;
                        }
                    }
                }
                this.n = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(strN)) {
                AbstractC0126a.j("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strN)) {
                return;
            }
        }
    }
}
