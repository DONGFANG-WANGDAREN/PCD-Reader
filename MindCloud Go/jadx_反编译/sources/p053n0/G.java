package p053n0;

import M.j;
import U.H;
import X.AbstractC0126a;
import android.net.Uri;
import io.sentry.logger.LoggerBatchProcessor;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000a.a;
import p091v2.F;

/* JADX INFO: loaded from: classes.dex */
public abstract class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f7371a = Pattern.compile("([a-z])=\\s?((?:.|\f)++)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f7372b = Pattern.compile("^([a-z])=$");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f7373c = Pattern.compile("([\\x21\\x23-\\x27\\x2a\\x2b\\x2d\\x2e\\x30-\\x39\\x41-\\x5a\\x5e-\\x7e]+)(?::((?:.|\f)*+))?");
    public static final Pattern d = Pattern.compile("(\\S+)\\s(\\S+)\\s(\\S+)\\s(\\S+)");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:69:0x011c  */
    public static F a(String str) throws H {
        byte b5;
        byte b6;
        E e5 = new E();
        String str2 = A.f7341h;
        if (!str.contains(str2)) {
            str2 = A.g;
        }
        String str3 = X.G.f2730a;
        byte b7 = -1;
        String[] strArrSplit = str.split(str2, -1);
        int length = strArrSplit.length;
        C0280a c0280a = null;
        int i4 = 0;
        boolean z4 = false;
        while (true) {
            F f3 = e5.f7352b;
            if (i4 >= length) {
                if (c0280a != null) {
                    try {
                        f3.b(c0280a.a());
                    } catch (IllegalArgumentException | IllegalStateException e6) {
                        throw H.b(null, e6);
                    }
                }
                try {
                    return new F(e5);
                } catch (IllegalArgumentException | IllegalStateException e7) {
                    throw H.b(null, e7);
                }
            }
            String strTrim = strArrSplit[i4].trim();
            if (strTrim.isEmpty()) {
                b6 = b7;
            } else {
                Matcher matcher = f7371a.matcher(strTrim);
                if (matcher.matches()) {
                    String strGroup = matcher.group(1);
                    strGroup.getClass();
                    String strGroup2 = matcher.group(2);
                    strGroup2.getClass();
                    switch (strGroup.hashCode()) {
                        case 97:
                            if (!strGroup.equals("a")) {
                                b5 = -1;
                            } else {
                                b5 = 11;
                            }
                            break;
                        case 98:
                            if (!strGroup.equals("b")) {
                                b5 = -1;
                            } else {
                                b5 = 8;
                            }
                            break;
                        case 99:
                            if (!strGroup.equals("c")) {
                                b5 = -1;
                            } else {
                                b5 = 7;
                            }
                            break;
                        case LoggerBatchProcessor.MAX_BATCH_SIZE /* 100 */:
                        case 102:
                        case 103:
                        case 104:
                        case 106:
                        case 108:
                        case 110:
                        case 113:
                        case 119:
                        case 120:
                        case 121:
                        default:
                            b5 = -1;
                            break;
                        case 101:
                            if (!strGroup.equals("e")) {
                                b5 = -1;
                            } else {
                                b5 = 5;
                            }
                            break;
                        case 105:
                            if (!strGroup.equals("i")) {
                                b5 = -1;
                            } else {
                                b5 = 3;
                            }
                            break;
                        case 107:
                            if (!strGroup.equals("k")) {
                                b5 = -1;
                            } else {
                                b5 = 10;
                            }
                            break;
                        case 109:
                            if (!strGroup.equals("m")) {
                                b5 = -1;
                            } else {
                                b5 = 12;
                            }
                            break;
                        case 111:
                            if (!strGroup.equals("o")) {
                                b5 = -1;
                            } else {
                                b5 = 1;
                            }
                            break;
                        case 112:
                            if (!strGroup.equals("p")) {
                                b5 = -1;
                            } else {
                                b5 = 6;
                            }
                            break;
                        case 114:
                            if (!strGroup.equals("r")) {
                                b5 = -1;
                            } else {
                                b5 = 13;
                            }
                            break;
                        case 115:
                            if (!strGroup.equals("s")) {
                                b5 = -1;
                            } else {
                                b5 = 2;
                            }
                            break;
                        case 116:
                            if (!strGroup.equals("t")) {
                                b5 = -1;
                            } else {
                                b5 = 9;
                            }
                            break;
                        case 117:
                            if (!strGroup.equals("u")) {
                                b5 = -1;
                            } else {
                                b5 = 4;
                            }
                            break;
                        case 118:
                            if (!strGroup.equals("v")) {
                                b5 = -1;
                            } else {
                                b5 = 0;
                            }
                            break;
                        case 122:
                            if (!strGroup.equals("z")) {
                                b5 = -1;
                            } else {
                                b5 = 14;
                            }
                            break;
                    }
                    switch (b5) {
                        case 0:
                            b6 = -1;
                            if (!"0".equals(strGroup2)) {
                                throw H.b("SDP version " + strGroup2 + " is not supported.", null);
                            }
                            continue;
                            break;
                        case 1:
                            b6 = -1;
                            e5.f7354e = strGroup2;
                            continue;
                        case 2:
                            b6 = -1;
                            e5.d = strGroup2;
                            continue;
                        case 3:
                            b6 = -1;
                            if (!z4) {
                                if (c0280a != null) {
                                    c0280a.g = strGroup2;
                                } else {
                                    e5.f7358j = strGroup2;
                                    continue;
                                }
                            }
                            break;
                        case 4:
                            b6 = -1;
                            e5.g = Uri.parse(strGroup2);
                            continue;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            b6 = -1;
                            e5.f7359k = strGroup2;
                            continue;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            b6 = -1;
                            e5.f7360l = strGroup2;
                            continue;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            b6 = -1;
                            if (!z4) {
                                if (c0280a != null) {
                                    c0280a.f7386h = strGroup2;
                                } else {
                                    e5.f7356h = strGroup2;
                                    continue;
                                }
                            }
                            break;
                        case 8:
                            if (!z4) {
                                b6 = -1;
                                String[] strArrSplit2 = strGroup2.split(":\\s?", -1);
                                a.i(strArrSplit2.length == 2);
                                int i5 = Integer.parseInt(strArrSplit2[1]);
                                if (c0280a != null) {
                                    c0280a.f7385f = i5 * 1000;
                                } else {
                                    e5.f7353c = i5 * 1000;
                                    continue;
                                }
                                break;
                            }
                            break;
                        case 9:
                            e5.f7355f = strGroup2;
                            break;
                        case 10:
                            if (!z4) {
                                if (c0280a != null) {
                                    c0280a.f7387i = strGroup2;
                                } else {
                                    e5.f7357i = strGroup2;
                                }
                            }
                            break;
                        case 11:
                            if (!z4) {
                                Matcher matcher2 = f7373c.matcher(strGroup2);
                                if (!matcher2.matches()) {
                                    throw H.b("Malformed Attribute line: ".concat(strTrim), null);
                                }
                                String strGroup3 = matcher2.group(1);
                                strGroup3.getClass();
                                String strGroup4 = matcher2.group(2);
                                if (strGroup4 == null) {
                                    strGroup4 = "";
                                }
                                if (c0280a != null) {
                                    c0280a.f7384e.put(strGroup3, strGroup4);
                                } else {
                                    e5.f7351a.put(strGroup3, strGroup4);
                                }
                            }
                            break;
                        case 12:
                            if (c0280a != null) {
                                try {
                                    f3.b(c0280a.a());
                                } catch (IllegalArgumentException | IllegalStateException e8) {
                                    throw H.b(null, e8);
                                }
                            }
                            Matcher matcher3 = d.matcher(strGroup2);
                            if (!matcher3.matches()) {
                                throw H.b("Malformed SDP media description line: ".concat(strGroup2), null);
                            }
                            String strGroup5 = matcher3.group(1);
                            strGroup5.getClass();
                            String strGroup6 = matcher3.group(2);
                            strGroup6.getClass();
                            String strGroup7 = matcher3.group(3);
                            strGroup7.getClass();
                            String strGroup8 = matcher3.group(4);
                            strGroup8.getClass();
                            try {
                                c0280a = new C0280a(Integer.parseInt(strGroup6), Integer.parseInt(strGroup8), strGroup5, strGroup7);
                            } catch (NumberFormatException e9) {
                                AbstractC0126a.t("SDPParser", "Malformed SDP media description line: ".concat(strGroup2), e9);
                                c0280a = null;
                            }
                            z4 = c0280a == null;
                            break;
                            break;
                    }
                    b6 = -1;
                } else {
                    Matcher matcher4 = f7372b.matcher(strTrim);
                    if (!matcher4.matches() || !Objects.equals(matcher4.group(1), "i")) {
                        throw H.b("Malformed SDP line: ".concat(strTrim), null);
                    }
                    b6 = b7;
                }
            }
            i4++;
            b7 = b6;
        }
    }
}
