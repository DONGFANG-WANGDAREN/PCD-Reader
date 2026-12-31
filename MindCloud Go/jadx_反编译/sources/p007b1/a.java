package p007b1;

import W.b;
import W0.k;
import W0.l;
import X.AbstractC0126a;
import X.InterfaceC0132g;
import X.s;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p091v2.I;

/* JADX INFO: loaded from: classes.dex */
public final class a implements l {
    public static final Pattern n = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Pattern f4323o = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final StringBuilder f4324k = new StringBuilder();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f4325l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final s f4326m = new s();

    public static b d(Spanned spanned, String str) {
        byte b5;
        int i4;
        byte b6;
        int i5;
        float f3;
        float f5;
        if (str == null) {
            return new b(spanned, null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
        }
        switch (str) {
            case "{\an1}":
                b5 = 0;
                break;
            case "{\an2}":
                b5 = 6;
                break;
            case "{\an3}":
                b5 = 3;
                break;
            case "{\an4}":
                b5 = 1;
                break;
            case "{\an5}":
                b5 = 7;
                break;
            case "{\an6}":
                b5 = 4;
                break;
            case "{\an7}":
                b5 = 2;
                break;
            case "{\an8}":
                b5 = 8;
                break;
            case "{\an9}":
                b5 = 5;
                break;
            default:
                b5 = -1;
                break;
        }
        if (b5 == 0 || b5 == 1 || b5 == 2) {
            i4 = 0;
        } else {
            i4 = (b5 == 3 || b5 == 4 || b5 == 5) ? 2 : 1;
        }
        switch (str) {
            case "{\an1}":
                b6 = 0;
                break;
            case "{\an2}":
                b6 = 1;
                break;
            case "{\an3}":
                b6 = 2;
                break;
            case "{\an4}":
                b6 = 6;
                break;
            case "{\an5}":
                b6 = 7;
                break;
            case "{\an6}":
                b6 = 8;
                break;
            case "{\an7}":
                b6 = 3;
                break;
            case "{\an8}":
                b6 = 4;
                break;
            case "{\an9}":
                b6 = 5;
                break;
            default:
                b6 = -1;
                break;
        }
        if (b6 == 0 || b6 == 1 || b6 == 2) {
            i5 = 2;
        } else {
            i5 = (b6 == 3 || b6 == 4 || b6 == 5) ? 0 : 1;
        }
        if (i4 == 0) {
            f3 = 0.08f;
        } else if (i4 == 1) {
            f3 = 0.5f;
        } else {
            if (i4 != 2) {
                throw new IllegalArgumentException();
            }
            f3 = 0.92f;
        }
        if (i5 == 0) {
            f5 = 0.08f;
        } else if (i5 == 1) {
            f5 = 0.5f;
        } else {
            if (i5 != 2) {
                throw new IllegalArgumentException();
            }
            f5 = 0.92f;
        }
        return new b(spanned, null, null, null, f5, 0, i5, f3, i4, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
    }

    public static long e(Matcher matcher, int i4) {
        String strGroup = matcher.group(i4 + 1);
        long j4 = strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L;
        String strGroup2 = matcher.group(i4 + 2);
        strGroup2.getClass();
        long j5 = (Long.parseLong(strGroup2) * 60000) + j4;
        String strGroup3 = matcher.group(i4 + 3);
        strGroup3.getClass();
        long j6 = (Long.parseLong(strGroup3) * 1000) + j5;
        String strGroup4 = matcher.group(i4 + 4);
        if (strGroup4 != null) {
            j6 += Long.parseLong(strGroup4);
        }
        return j6 * 1000;
    }

    @Override // W0.l
    public final void a(byte[] bArr, int i4, int i5, k kVar, InterfaceC0132g interfaceC0132g) {
        String str;
        a aVar = this;
        long j4 = kVar.f2585a;
        s sVar = aVar.f4326m;
        sVar.K(bArr, i4 + i5);
        sVar.M(i4);
        Charset charsetI = sVar.I();
        if (charsetI == null) {
            charsetI = StandardCharsets.UTF_8;
        }
        long j5 = -9223372036854775807L;
        ArrayList arrayList = (j4 == -9223372036854775807L || !kVar.f2586b) ? null : new ArrayList();
        while (true) {
            String strN = sVar.n(charsetI);
            if (strN == null) {
                break;
            }
            if (!strN.isEmpty()) {
                try {
                    Integer.parseInt(strN);
                    String strN2 = sVar.n(charsetI);
                    if (strN2 == null) {
                        AbstractC0126a.s("SubripParser", "Unexpected end");
                        break;
                    }
                    Matcher matcher = n.matcher(strN2);
                    if (matcher.matches()) {
                        long jE = e(matcher, 1);
                        long jE2 = e(matcher, 6);
                        StringBuilder sb = aVar.f4324k;
                        long j6 = j5;
                        sb.setLength(0);
                        ArrayList arrayList2 = aVar.f4325l;
                        arrayList2.clear();
                        for (String strN3 = sVar.n(charsetI); !TextUtils.isEmpty(strN3); strN3 = sVar.n(charsetI)) {
                            if (sb.length() > 0) {
                                sb.append("<br>");
                            }
                            String strTrim = strN3.trim();
                            StringBuilder sb2 = new StringBuilder(strTrim);
                            Matcher matcher2 = f4323o.matcher(strTrim);
                            int i6 = 0;
                            while (matcher2.find()) {
                                Matcher matcher3 = matcher2;
                                String strGroup = matcher3.group();
                                arrayList2.add(strGroup);
                                int iStart = matcher3.start() - i6;
                                int length = strGroup.length();
                                sb2.replace(iStart, iStart + length, "");
                                i6 += length;
                                matcher2 = matcher3;
                                j4 = j4;
                            }
                            sb.append(sb2.toString());
                        }
                        long j7 = j4;
                        Spanned spannedFromHtml = Html.fromHtml(sb.toString());
                        int i7 = 0;
                        while (true) {
                            if (i7 >= arrayList2.size()) {
                                str = null;
                                break;
                            }
                            str = (String) arrayList2.get(i7);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            } else {
                                i7++;
                            }
                        }
                        if (j7 == j6 || jE2 >= j7) {
                            interfaceC0132g.accept(new W0.a(jE, jE2 - jE, I.n(d(spannedFromHtml, str))));
                        } else if (arrayList != null) {
                            arrayList.add(new W0.a(jE, jE2 - jE, I.n(d(spannedFromHtml, str))));
                        }
                        aVar = this;
                        j5 = j6;
                        j4 = j7;
                    } else {
                        AbstractC0126a.s("SubripParser", "Skipping invalid timing: ".concat(strN2));
                        aVar = this;
                    }
                } catch (NumberFormatException unused) {
                    AbstractC0126a.s("SubripParser", "Skipping invalid index: ".concat(strN));
                }
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                interfaceC0132g.accept((W0.a) it.next());
            }
        }
    }

    @Override // W0.l
    public final int c() {
        return 1;
    }
}
