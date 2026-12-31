package p025f1;

import U.H;
import V.i;
import W0.k;
import W0.l;
import X.AbstractC0126a;
import X.AbstractC0130e;
import X.G;
import X.InterfaceC0132g;
import X.s;
import android.text.TextUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class j implements l {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final s f5352k = new s();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f5353l = new b();

    /* JADX WARN: Code duplicated, block: B:121:0x0229  */
    /* JADX WARN: Code duplicated, block: B:130:0x024a  */
    /* JADX WARN: Code duplicated, block: B:131:0x0255  */
    /* JADX WARN: Code duplicated, block: B:133:0x025e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0268  */
    /* JADX WARN: Code duplicated, block: B:136:0x0270  */
    /* JADX WARN: Code duplicated, block: B:138:0x0278  */
    /* JADX WARN: Code duplicated, block: B:139:0x027c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0284  */
    /* JADX WARN: Code duplicated, block: B:142:0x028b  */
    /* JADX WARN: Code duplicated, block: B:144:0x0293  */
    /* JADX WARN: Code duplicated, block: B:150:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:152:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:154:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:156:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:157:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:159:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:160:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:162:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:164:0x02df  */
    /* JADX WARN: Code duplicated, block: B:165:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:167:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:169:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:171:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:173:0x0301  */
    /* JADX WARN: Code duplicated, block: B:175:0x0311  */
    /* JADX WARN: Code duplicated, block: B:176:0x032b  */
    /* JADX WARN: Code duplicated, block: B:179:0x033c  */
    /* JADX WARN: Code duplicated, block: B:182:0x0345  */
    /* JADX WARN: Code duplicated, block: B:183:0x0347  */
    /* JADX WARN: Code duplicated, block: B:186:0x0350  */
    /* JADX WARN: Code duplicated, block: B:187:0x0352  */
    /* JADX WARN: Code duplicated, block: B:190:0x035b  */
    /* JADX WARN: Code duplicated, block: B:194:0x0365  */
    /* JADX WARN: Code duplicated, block: B:195:0x036a  */
    /* JADX WARN: Code duplicated, block: B:196:0x036f  */
    /* JADX WARN: Code duplicated, block: B:198:0x0382  */
    /* JADX WARN: Code duplicated, block: B:239:0x035f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:175:0x0311, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v25 */
    @Override // W0.l
    public final void a(byte[] bArr, int i4, int i5, k kVar, InterfaceC0132g interfaceC0132g) {
        d dVarD;
        String strTrim;
        int i6;
        String string;
        int i7;
        Matcher matcher;
        String strGroup;
        byte b5;
        boolean z4;
        j jVar = this;
        s sVar = jVar.f5352k;
        sVar.K(bArr, i4 + i5);
        sVar.M(i4);
        ArrayList arrayList = new ArrayList();
        try {
            k.d(sVar);
            while (!TextUtils.isEmpty(sVar.n(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z5 = false;
                int i8 = -1;
                int i9 = 0;
                byte b6 = -1;
                while (true) {
                    int i10 = 1;
                    if (b6 == -1) {
                        i9 = sVar.f2799b;
                        String strN = sVar.n(StandardCharsets.UTF_8);
                        if (strN == null) {
                            b6 = 0;
                        } else if ("STYLE".equals(strN)) {
                            b6 = 2;
                        } else {
                            b6 = strN.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                        }
                    } else {
                        sVar.M(i9);
                        if (b6 == 0) {
                            i.K(new C1.i(arrayList2), kVar, interfaceC0132g);
                            return;
                        }
                        if (b6 == 1) {
                            while (!TextUtils.isEmpty(sVar.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str = null;
                            if (b6 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    throw new IllegalArgumentException("A style block was found after the first cue.");
                                }
                                sVar.n(StandardCharsets.UTF_8);
                                b bVar = jVar.f5353l;
                                s sVar2 = bVar.f5313a;
                                StringBuilder sb = bVar.f5314b;
                                sb.setLength(0);
                                int i11 = sVar.f2799b;
                                while (!TextUtils.isEmpty(sVar.n(StandardCharsets.UTF_8))) {
                                }
                                sVar2.K(sVar.f2798a, sVar.f2799b);
                                sVar2.M(i11);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    b.c(sVar2);
                                    if (sVar2.a() >= 5 && "::cue".equals(sVar2.x(5, StandardCharsets.UTF_8))) {
                                        int i12 = sVar2.f2799b;
                                        String strB = b.b(sVar2, sb);
                                        if (strB == null) {
                                            strTrim = str;
                                        } else if ("{".equals(strB)) {
                                            sVar2.M(i12);
                                            strTrim = "";
                                        } else {
                                            if ("(".equals(strB)) {
                                                int i13 = sVar2.f2799b;
                                                int i14 = sVar2.f2800c;
                                                int i15 = z5 ? 1 : 0;
                                                while (i13 < i14 && i15 == 0) {
                                                    int i16 = i13 + 1;
                                                    i15 = ((char) sVar2.f2798a[i13]) == ')' ? i10 : z5 ? 1 : 0;
                                                    i13 = i16;
                                                }
                                                strTrim = sVar2.x((i13 - 1) - sVar2.f2799b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                strTrim = str;
                                            }
                                            if (!")".equals(b.b(sVar2, sb))) {
                                                strTrim = str;
                                            }
                                        }
                                    } else {
                                        strTrim = str;
                                    }
                                    if (strTrim != null && "{".equals(b.b(sVar2, sb))) {
                                        c cVar = new c();
                                        cVar.f5315a = "";
                                        cVar.f5316b = "";
                                        cVar.f5317c = Collections.EMPTY_SET;
                                        cVar.d = "";
                                        cVar.f5318e = str;
                                        cVar.g = z5;
                                        cVar.f5321i = z5;
                                        cVar.f5322j = i8;
                                        cVar.f5323k = i8;
                                        cVar.f5324l = i8;
                                        cVar.f5325m = i8;
                                        cVar.n = i8;
                                        cVar.f5327p = i8;
                                        cVar.f5328q = z5;
                                        if (!strTrim.isEmpty()) {
                                            int iIndexOf = strTrim.indexOf(91);
                                            if (iIndexOf != i8) {
                                                Matcher matcher2 = b.f5312c.matcher(strTrim.substring(iIndexOf));
                                                if (matcher2.matches()) {
                                                    String strGroup2 = matcher2.group(i10);
                                                    strGroup2.getClass();
                                                    cVar.d = strGroup2;
                                                }
                                                strTrim = strTrim.substring(z5 ? 1 : 0, iIndexOf);
                                            }
                                            String str2 = G.f2730a;
                                            String[] strArrSplit = strTrim.split("\\.", i8);
                                            String str3 = strArrSplit[z5 ? 1 : 0];
                                            int iIndexOf2 = str3.indexOf(35);
                                            if (iIndexOf2 != i8) {
                                                cVar.f5316b = str3.substring(z5 ? 1 : 0, iIndexOf2);
                                                cVar.f5315a = str3.substring(iIndexOf2 + 1);
                                            } else {
                                                cVar.f5316b = str3;
                                            }
                                            if (strArrSplit.length > i10) {
                                                int length = strArrSplit.length;
                                                a.i(length <= strArrSplit.length ? i10 : z5 ? 1 : 0);
                                                cVar.f5317c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(strArrSplit, i10, length)));
                                            }
                                        }
                                        ?? r8 = z5 ? 1 : 0;
                                        String strB2 = str;
                                        while (r8 == 0) {
                                            int i17 = sVar2.f2799b;
                                            strB2 = b.b(sVar2, sb);
                                            ?? r15 = (strB2 == null || "}".equals(strB2)) ? i10 : z5;
                                            if (r15 == 0) {
                                                sVar2.M(i17);
                                                b.c(sVar2);
                                                String strA = b.a(sVar2, sb);
                                                if (!strA.isEmpty() && ":".equals(b.b(sVar2, sb))) {
                                                    b.c(sVar2);
                                                    StringBuilder sb2 = new StringBuilder();
                                                    boolean z6 = false;
                                                    while (true) {
                                                        if (z6) {
                                                            string = sb2.toString();
                                                        } else {
                                                            int i18 = sVar2.f2799b;
                                                            String strB3 = b.b(sVar2, sb);
                                                            if (strB3 == null) {
                                                                string = null;
                                                            } else if ("}".equals(strB3) || ";".equals(strB3)) {
                                                                sVar2.M(i18);
                                                                z6 = true;
                                                            } else {
                                                                sb2.append(strB3);
                                                            }
                                                        }
                                                    }
                                                    if (string == null || string.isEmpty()) {
                                                        i6 = 1;
                                                    } else {
                                                        int i19 = sVar2.f2799b;
                                                        String strB4 = b.b(sVar2, sb);
                                                        if (";".equals(strB4)) {
                                                            if ("color".equals(strA)) {
                                                                i7 = 1;
                                                                cVar.f5319f = AbstractC0130e.a(string, true);
                                                                cVar.g = true;
                                                            } else {
                                                                i7 = 1;
                                                                if ("background-color".equals(strA)) {
                                                                    cVar.f5320h = AbstractC0130e.a(string, true);
                                                                    cVar.f5321i = true;
                                                                } else if ("ruby-position".equals(strA)) {
                                                                    if ("text-combine-upright".equals(strA)) {
                                                                        if ("all".equals(string)) {
                                                                            z4 = true;
                                                                        } else {
                                                                            z4 = true;
                                                                        }
                                                                        cVar.f5328q = z4;
                                                                    } else if ("text-decoration".equals(strA)) {
                                                                        if ("underline".equals(string)) {
                                                                            i7 = 1;
                                                                            cVar.f5323k = 1;
                                                                        }
                                                                    } else if ("font-family".equals(strA)) {
                                                                        cVar.f5318e = k2.a.R(string);
                                                                    } else if ("font-weight".equals(strA)) {
                                                                        i7 = 1;
                                                                        if ("font-style".equals(strA)) {
                                                                            if ("italic".equals(string)) {
                                                                                cVar.f5325m = 1;
                                                                            }
                                                                        } else if ("font-size".equals(strA)) {
                                                                            matcher = b.d.matcher(k2.a.R(string));
                                                                            if (matcher.matches()) {
                                                                                strGroup = matcher.group(2);
                                                                                strGroup.getClass();
                                                                                switch (strGroup.hashCode()) {
                                                                                    case 37:
                                                                                        if (!strGroup.equals("%")) {
                                                                                            b5 = 0;
                                                                                        }
                                                                                        switch (b5) {
                                                                                            case 0:
                                                                                                i6 = 1;
                                                                                                cVar.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i6 = 1;
                                                                                                cVar.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i6 = 1;
                                                                                                cVar.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                throw new IllegalStateException();
                                                                                        }
                                                                                        String strGroup3 = matcher.group(i6);
                                                                                        strGroup3.getClass();
                                                                                        cVar.f5326o = Float.parseFloat(strGroup3);
                                                                                        break;
                                                                                    case 3240:
                                                                                        if (!strGroup.equals("em")) {
                                                                                            b5 = 1;
                                                                                        }
                                                                                        switch (b5) {
                                                                                            case 0:
                                                                                                i6 = 1;
                                                                                                cVar.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i6 = 1;
                                                                                                cVar.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i6 = 1;
                                                                                                cVar.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                throw new IllegalStateException();
                                                                                        }
                                                                                        String strGroup4 = matcher.group(i6);
                                                                                        strGroup4.getClass();
                                                                                        cVar.f5326o = Float.parseFloat(strGroup4);
                                                                                        break;
                                                                                    case 3592:
                                                                                        if (!strGroup.equals("px")) {
                                                                                            b5 = 2;
                                                                                        }
                                                                                        switch (b5) {
                                                                                            case 0:
                                                                                                i6 = 1;
                                                                                                cVar.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i6 = 1;
                                                                                                cVar.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i6 = 1;
                                                                                                cVar.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                throw new IllegalStateException();
                                                                                        }
                                                                                        String strGroup5 = matcher.group(i6);
                                                                                        strGroup5.getClass();
                                                                                        cVar.f5326o = Float.parseFloat(strGroup5);
                                                                                        break;
                                                                                }
                                                                                b5 = -1;
                                                                                switch (b5) {
                                                                                    case 0:
                                                                                        i6 = 1;
                                                                                        cVar.n = 3;
                                                                                        break;
                                                                                    case 1:
                                                                                        i6 = 1;
                                                                                        cVar.n = 2;
                                                                                        break;
                                                                                    case 2:
                                                                                        i6 = 1;
                                                                                        cVar.n = 1;
                                                                                        break;
                                                                                    default:
                                                                                        throw new IllegalStateException();
                                                                                }
                                                                                String strGroup6 = matcher.group(i6);
                                                                                strGroup6.getClass();
                                                                                cVar.f5326o = Float.parseFloat(strGroup6);
                                                                            } else {
                                                                                AbstractC0126a.s("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                                                            }
                                                                        }
                                                                    } else if ("bold".equals(string)) {
                                                                        i7 = 1;
                                                                        cVar.f5324l = 1;
                                                                    }
                                                                    i6 = 1;
                                                                } else if ("over".equals(string)) {
                                                                    cVar.f5327p = 1;
                                                                } else if ("under".equals(string)) {
                                                                    cVar.f5327p = 2;
                                                                    i6 = 1;
                                                                } else {
                                                                    i6 = 1;
                                                                }
                                                            }
                                                            i6 = i7;
                                                        } else if ("}".equals(strB4)) {
                                                            sVar2.M(i19);
                                                            if ("color".equals(strA)) {
                                                                i7 = 1;
                                                                cVar.f5319f = AbstractC0130e.a(string, true);
                                                                cVar.g = true;
                                                            } else {
                                                                i7 = 1;
                                                                if ("background-color".equals(strA)) {
                                                                    cVar.f5320h = AbstractC0130e.a(string, true);
                                                                    cVar.f5321i = true;
                                                                } else if ("ruby-position".equals(strA)) {
                                                                    if ("text-combine-upright".equals(strA)) {
                                                                        if ("all".equals(string) || string.startsWith("digits")) {
                                                                            z4 = true;
                                                                        } else {
                                                                            z4 = false;
                                                                        }
                                                                        cVar.f5328q = z4;
                                                                    } else if ("text-decoration".equals(strA)) {
                                                                        if ("underline".equals(string)) {
                                                                            i7 = 1;
                                                                            cVar.f5323k = 1;
                                                                        }
                                                                    } else if ("font-family".equals(strA)) {
                                                                        cVar.f5318e = k2.a.R(string);
                                                                    } else if ("font-weight".equals(strA)) {
                                                                        i7 = 1;
                                                                        if ("font-style".equals(strA)) {
                                                                            if ("italic".equals(string)) {
                                                                                cVar.f5325m = 1;
                                                                            }
                                                                        } else if ("font-size".equals(strA)) {
                                                                            matcher = b.d.matcher(k2.a.R(string));
                                                                            if (matcher.matches()) {
                                                                                AbstractC0126a.s("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                                                            } else {
                                                                                strGroup = matcher.group(2);
                                                                                strGroup.getClass();
                                                                                switch (strGroup.hashCode()) {
                                                                                    case 37:
                                                                                        if (!strGroup.equals("%")) {
                                                                                            b5 = 0;
                                                                                        }
                                                                                        switch (b5) {
                                                                                            case 0:
                                                                                                i6 = 1;
                                                                                                cVar.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i6 = 1;
                                                                                                cVar.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i6 = 1;
                                                                                                cVar.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                throw new IllegalStateException();
                                                                                        }
                                                                                        String strGroup7 = matcher.group(i6);
                                                                                        strGroup7.getClass();
                                                                                        cVar.f5326o = Float.parseFloat(strGroup7);
                                                                                        break;
                                                                                    case 3240:
                                                                                        if (!strGroup.equals("em")) {
                                                                                            b5 = 1;
                                                                                        }
                                                                                        switch (b5) {
                                                                                            case 0:
                                                                                                i6 = 1;
                                                                                                cVar.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i6 = 1;
                                                                                                cVar.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i6 = 1;
                                                                                                cVar.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                throw new IllegalStateException();
                                                                                        }
                                                                                        String strGroup8 = matcher.group(i6);
                                                                                        strGroup8.getClass();
                                                                                        cVar.f5326o = Float.parseFloat(strGroup8);
                                                                                        break;
                                                                                    case 3592:
                                                                                        if (!strGroup.equals("px")) {
                                                                                            b5 = 2;
                                                                                        }
                                                                                        switch (b5) {
                                                                                            case 0:
                                                                                                i6 = 1;
                                                                                                cVar.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i6 = 1;
                                                                                                cVar.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i6 = 1;
                                                                                                cVar.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                throw new IllegalStateException();
                                                                                        }
                                                                                        String strGroup9 = matcher.group(i6);
                                                                                        strGroup9.getClass();
                                                                                        cVar.f5326o = Float.parseFloat(strGroup9);
                                                                                        break;
                                                                                }
                                                                                b5 = -1;
                                                                                switch (b5) {
                                                                                    case 0:
                                                                                        i6 = 1;
                                                                                        cVar.n = 3;
                                                                                        break;
                                                                                    case 1:
                                                                                        i6 = 1;
                                                                                        cVar.n = 2;
                                                                                        break;
                                                                                    case 2:
                                                                                        i6 = 1;
                                                                                        cVar.n = 1;
                                                                                        break;
                                                                                    default:
                                                                                        throw new IllegalStateException();
                                                                                }
                                                                                String strGroup10 = matcher.group(i6);
                                                                                strGroup10.getClass();
                                                                                cVar.f5326o = Float.parseFloat(strGroup10);
                                                                            }
                                                                        }
                                                                    } else if ("bold".equals(string)) {
                                                                        i7 = 1;
                                                                        cVar.f5324l = 1;
                                                                    }
                                                                    i6 = 1;
                                                                } else if ("over".equals(string)) {
                                                                    cVar.f5327p = 1;
                                                                } else if ("under".equals(string)) {
                                                                    cVar.f5327p = 2;
                                                                    i6 = 1;
                                                                } else {
                                                                    i6 = 1;
                                                                }
                                                            }
                                                            i6 = i7;
                                                        } else {
                                                            i6 = 1;
                                                        }
                                                    }
                                                } else {
                                                    i6 = i10;
                                                }
                                            } else {
                                                i6 = i10;
                                            }
                                            i10 = i6;
                                            r8 = r15;
                                            z5 = false;
                                        }
                                        int i20 = i10;
                                        if ("}".equals(strB2)) {
                                            arrayList3.add(cVar);
                                        }
                                        i10 = i20;
                                        z5 = false;
                                        i8 = -1;
                                        str = null;
                                    }
                                }
                                arrayList.addAll(arrayList3);
                            } else if (b6 == 3) {
                                Pattern pattern = i.f5349a;
                                Charset charset = StandardCharsets.UTF_8;
                                String strN2 = sVar.n(charset);
                                if (strN2 == null) {
                                    dVarD = null;
                                } else {
                                    Pattern pattern2 = i.f5349a;
                                    Matcher matcher3 = pattern2.matcher(strN2);
                                    if (matcher3.matches()) {
                                        dVarD = i.d(null, matcher3, sVar, arrayList);
                                    } else {
                                        dVarD = null;
                                        String strN3 = sVar.n(charset);
                                        if (strN3 != null) {
                                            Matcher matcher4 = pattern2.matcher(strN3);
                                            if (matcher4.matches()) {
                                                dVarD = i.d(strN2.trim(), matcher4, sVar, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (dVarD != null) {
                                    arrayList2.add(dVarD);
                                }
                            }
                            jVar = this;
                        }
                    }
                }
            }
        } catch (H e5) {
            throw new IllegalArgumentException(e5);
        }
    }

    @Override // W0.l
    public final int c() {
        return 1;
    }
}
