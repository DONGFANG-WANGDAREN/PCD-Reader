package X;

import U.C0082g;
import U.C0091p;
import android.util.Pair;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: X.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0129d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f2757a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f2758b = {"", "A", "B", "C"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f2759c = Pattern.compile("^\\D?(\\d+)$");

    public static String a(int i4, int i5, int i6) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
    }

    public static String b(int i4, boolean z4, int i5, int i6, int[] iArr, int i7) {
        Object[] objArr = {f2758b[i4], Integer.valueOf(i5), Integer.valueOf(i6), Character.valueOf(z4 ? 'H' : 'L'), Integer.valueOf(i7)};
        String str = G.f2730a;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i8 = 0; i8 < length; i8++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i8])));
        }
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x019e  */
    /* JADX WARN: Code duplicated, block: B:102:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:109:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:110:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:113:0x01be  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:117:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:118:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:121:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:122:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:125:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:126:0x01df  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:130:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:133:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:134:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:137:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:138:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:141:0x0206  */
    /* JADX WARN: Code duplicated, block: B:144:0x020d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0212  */
    /* JADX WARN: Code duplicated, block: B:146:0x0217  */
    /* JADX WARN: Code duplicated, block: B:147:0x021a  */
    /* JADX WARN: Code duplicated, block: B:148:0x021d  */
    /* JADX WARN: Code duplicated, block: B:149:0x0220  */
    /* JADX WARN: Code duplicated, block: B:150:0x0223  */
    /* JADX WARN: Code duplicated, block: B:151:0x0226  */
    /* JADX WARN: Code duplicated, block: B:152:0x0228  */
    /* JADX WARN: Code duplicated, block: B:153:0x022b  */
    /* JADX WARN: Code duplicated, block: B:154:0x022e  */
    /* JADX WARN: Code duplicated, block: B:155:0x0231  */
    /* JADX WARN: Code duplicated, block: B:157:0x0235  */
    /* JADX WARN: Code duplicated, block: B:159:0x023b  */
    /* JADX WARN: Code duplicated, block: B:163:0x0253  */
    /* JADX WARN: Code duplicated, block: B:324:0x0431  */
    /* JADX WARN: Code duplicated, block: B:527:0x0704  */
    /* JADX WARN: Code duplicated, block: B:81:0x0161  */
    /* JADX WARN: Code duplicated, block: B:83:0x0167  */
    /* JADX WARN: Code duplicated, block: B:85:0x016b  */
    /* JADX WARN: Code duplicated, block: B:86:0x016f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0176  */
    /* JADX WARN: Code duplicated, block: B:89:0x017a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0183  */
    /* JADX WARN: Code duplicated, block: B:93:0x0186  */
    /* JADX WARN: Code duplicated, block: B:96:0x018f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0195  */
    public static Pair c(C0091p c0091p) {
        byte b5;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        Integer num;
        byte b6;
        Integer num2;
        String str;
        byte b7;
        byte b8;
        Integer num3 = 1;
        String str2 = c0091p.f2263k;
        String str3 = c0091p.f2263k;
        if (str2 == null) {
            return null;
        }
        String[] strArrSplit = str2.split("\\.");
        if ("video/dolby-vision".equals(c0091p.n)) {
            if (strArrSplit.length < 3) {
                A2.j.t("Ignoring malformed Dolby Vision codec string: ", str3, "CodecSpecificDataUtil");
                return null;
            }
            Matcher matcher = f2759c.matcher(strArrSplit[1]);
            if (!matcher.matches()) {
                A2.j.t("Ignoring malformed Dolby Vision codec string: ", str3, "CodecSpecificDataUtil");
                return null;
            }
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                switch (strGroup.hashCode()) {
                    case 1536:
                        num = 16;
                        b6 = !strGroup.equals("00") ? (byte) -1 : (byte) 0;
                        break;
                    case 1537:
                        if (!strGroup.equals("01")) {
                            num = 16;
                        } else {
                            num = 16;
                            b6 = 1;
                        }
                        break;
                    case 1538:
                        if (!strGroup.equals("02")) {
                            num = 16;
                        } else {
                            num = 16;
                            b6 = 2;
                        }
                        break;
                    case 1539:
                        if (!strGroup.equals("03")) {
                            num = 16;
                        } else {
                            num = 16;
                            b6 = 3;
                        }
                        break;
                    case 1540:
                        if (!strGroup.equals("04")) {
                            num = 16;
                        } else {
                            num = 16;
                            b6 = 4;
                        }
                        break;
                    case 1541:
                        if (!strGroup.equals("05")) {
                            num = 16;
                        } else {
                            num = 16;
                            b6 = 5;
                        }
                        break;
                    case 1542:
                        if (!strGroup.equals("06")) {
                            num = 16;
                        } else {
                            num = 16;
                            b6 = 6;
                        }
                        break;
                    case 1543:
                        if (!strGroup.equals("07")) {
                            num = 16;
                        } else {
                            num = 16;
                            b6 = 7;
                        }
                        break;
                    case 1544:
                        if (!strGroup.equals("08")) {
                            num = 16;
                        } else {
                            num = 16;
                            b6 = 8;
                        }
                        break;
                    case 1545:
                        if (!strGroup.equals("09")) {
                            num = 16;
                        } else {
                            num = 16;
                            b6 = 9;
                        }
                        break;
                    case 1567:
                        if (!strGroup.equals("10")) {
                            num = 16;
                        } else {
                            num = 16;
                            b6 = 10;
                        }
                        break;
                    default:
                        num = 16;
                        break;
                }
                switch (b6) {
                    case 0:
                        num2 = num3;
                        break;
                    case 1:
                        num2 = 2;
                        break;
                    case 2:
                        num2 = 4;
                        break;
                    case 3:
                        num2 = 8;
                        break;
                    case 4:
                        num2 = num;
                        break;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        num2 = 32;
                        break;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        num2 = 64;
                        break;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        num2 = 128;
                        break;
                    case 8:
                        num2 = 256;
                        break;
                    case 9:
                        num2 = 512;
                        break;
                    case 10:
                        num2 = 1024;
                        break;
                }
                if (num2 == null) {
                    A2.j.t("Unknown Dolby Vision profile string: ", strGroup, "CodecSpecificDataUtil");
                    return null;
                }
                str = strArrSplit[2];
                if (str == null) {
                    switch (str.hashCode()) {
                        case 1537:
                            if (str.equals("01")) {
                                b7 = -1;
                            } else {
                                b7 = 0;
                            }
                            break;
                        case 1538:
                            if (str.equals("02")) {
                                b7 = -1;
                            } else {
                                b7 = 1;
                            }
                            break;
                        case 1539:
                            if (str.equals("03")) {
                                b7 = -1;
                            } else {
                                b7 = 2;
                            }
                            break;
                        case 1540:
                            if (str.equals("04")) {
                                b7 = -1;
                            } else {
                                b7 = 3;
                            }
                            break;
                        case 1541:
                            if (str.equals("05")) {
                                b7 = -1;
                            } else {
                                b7 = 4;
                            }
                            break;
                        case 1542:
                            if (str.equals("06")) {
                                b7 = -1;
                            } else {
                                b7 = 5;
                            }
                            break;
                        case 1543:
                            if (str.equals("07")) {
                                b7 = -1;
                            } else {
                                b7 = 6;
                            }
                            break;
                        case 1544:
                            if (str.equals("08")) {
                                b7 = -1;
                            } else {
                                b7 = 7;
                            }
                            break;
                        case 1545:
                            if (str.equals("09")) {
                                b7 = -1;
                            } else {
                                b7 = 8;
                            }
                            break;
                        case 1567:
                            if (str.equals("10")) {
                                b7 = -1;
                            } else {
                                b7 = 9;
                            }
                            break;
                        case 1568:
                            if (str.equals("11")) {
                                b7 = -1;
                            } else {
                                b7 = 10;
                            }
                            break;
                        case 1569:
                            if (str.equals("12")) {
                                b7 = -1;
                            } else {
                                b8 = 11;
                                b7 = b8;
                            }
                            break;
                        case 1570:
                            if (str.equals("13")) {
                                b7 = -1;
                            } else {
                                b8 = 12;
                                b7 = b8;
                            }
                            break;
                        default:
                            b7 = -1;
                            break;
                    }
                    switch (b7) {
                        case 0:
                            break;
                        case 1:
                            num3 = 2;
                            break;
                        case 2:
                            num3 = 4;
                            break;
                        case 3:
                            num3 = 8;
                            break;
                        case 4:
                            num3 = num;
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            num3 = 32;
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            num3 = 64;
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            num3 = 128;
                            break;
                        case 8:
                            num3 = 256;
                            break;
                        case 9:
                            num3 = 512;
                            break;
                        case 10:
                            num3 = 1024;
                            break;
                        case 11:
                            num3 = 2048;
                            break;
                        case 12:
                            num3 = 4096;
                            break;
                        default:
                            num3 = null;
                            break;
                    }
                } else {
                    num3 = null;
                }
                if (num3 == null) {
                    return new Pair(num2, num3);
                }
                A2.j.t("Unknown Dolby Vision level string: ", str, "CodecSpecificDataUtil");
                return null;
            }
            num = 16;
            num2 = null;
            if (num2 == null) {
                A2.j.t("Unknown Dolby Vision profile string: ", strGroup, "CodecSpecificDataUtil");
                return null;
            }
            str = strArrSplit[2];
            if (str == null) {
                switch (str.hashCode()) {
                    case 1537:
                        if (str.equals("01")) {
                            b7 = 0;
                        } else {
                            b7 = -1;
                        }
                        break;
                    case 1538:
                        if (str.equals("02")) {
                            b7 = 1;
                        } else {
                            b7 = -1;
                        }
                        break;
                    case 1539:
                        if (str.equals("03")) {
                            b7 = 2;
                        } else {
                            b7 = -1;
                        }
                        break;
                    case 1540:
                        if (str.equals("04")) {
                            b7 = 3;
                        } else {
                            b7 = -1;
                        }
                        break;
                    case 1541:
                        if (str.equals("05")) {
                            b7 = 4;
                        } else {
                            b7 = -1;
                        }
                        break;
                    case 1542:
                        if (str.equals("06")) {
                            b7 = 5;
                        } else {
                            b7 = -1;
                        }
                        break;
                    case 1543:
                        if (str.equals("07")) {
                            b7 = 6;
                        } else {
                            b7 = -1;
                        }
                        break;
                    case 1544:
                        if (str.equals("08")) {
                            b7 = 7;
                        } else {
                            b7 = -1;
                        }
                        break;
                    case 1545:
                        if (str.equals("09")) {
                            b7 = 8;
                        } else {
                            b7 = -1;
                        }
                        break;
                    case 1567:
                        if (str.equals("10")) {
                            b7 = 9;
                        } else {
                            b7 = -1;
                        }
                        break;
                    case 1568:
                        if (str.equals("11")) {
                            b7 = 10;
                        } else {
                            b7 = -1;
                        }
                        break;
                    case 1569:
                        if (str.equals("12")) {
                            b8 = 11;
                            b7 = b8;
                        } else {
                            b7 = -1;
                        }
                        break;
                    case 1570:
                        if (str.equals("13")) {
                            b8 = 12;
                            b7 = b8;
                        } else {
                            b7 = -1;
                        }
                        break;
                    default:
                        b7 = -1;
                        break;
                }
                switch (b7) {
                    case 0:
                        break;
                    case 1:
                        num3 = 2;
                        break;
                    case 2:
                        num3 = 4;
                        break;
                    case 3:
                        num3 = 8;
                        break;
                    case 4:
                        num3 = num;
                        break;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        num3 = 32;
                        break;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        num3 = 64;
                        break;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        num3 = 128;
                        break;
                    case 8:
                        num3 = 256;
                        break;
                    case 9:
                        num3 = 512;
                        break;
                    case 10:
                        num3 = 1024;
                        break;
                    case 11:
                        num3 = 2048;
                        break;
                    case 12:
                        num3 = 4096;
                        break;
                    default:
                        num3 = null;
                        break;
                }
            } else {
                num3 = null;
            }
            if (num3 == null) {
                return new Pair(num2, num3);
            }
            A2.j.t("Unknown Dolby Vision level string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        String str4 = strArrSplit[0];
        str4.getClass();
        switch (str4) {
            case "ac-4":
                b5 = 0;
                break;
            case "apv1":
                b5 = 1;
                break;
            case "av01":
                b5 = 2;
                break;
            case "avc1":
                b5 = 3;
                break;
            case "avc2":
                b5 = 4;
                break;
            case "hev1":
                b5 = 5;
                break;
            case "hvc1":
                b5 = 6;
                break;
            case "iamf":
                b5 = 7;
                break;
            case "mp4a":
                b5 = 8;
                break;
            case "s263":
                b5 = 9;
                break;
            case "vp09":
                b5 = 10;
                break;
            default:
                b5 = -1;
                break;
        }
        int i16 = 8192;
        switch (b5) {
            case 0:
                if (strArrSplit.length != 4) {
                    A2.j.t("Ignoring malformed AC-4 codec string: ", str3, "CodecSpecificDataUtil");
                    return null;
                }
                try {
                    int i17 = Integer.parseInt(strArrSplit[1]);
                    int i18 = Integer.parseInt(strArrSplit[2]);
                    int i19 = Integer.parseInt(strArrSplit[3]);
                    if (i17 != 0) {
                        if (i17 != 1) {
                            if (i17 != 2) {
                                i4 = -1;
                            } else if (i18 == 1) {
                                i4 = 1026;
                            } else if (i18 == 2) {
                                i4 = 1028;
                            } else {
                                i4 = -1;
                            }
                        } else if (i18 == 0) {
                            i4 = 513;
                        } else if (i18 == 1) {
                            i4 = 514;
                        } else {
                            i4 = -1;
                        }
                    } else if (i18 == 0) {
                        i4 = 257;
                    } else {
                        i4 = -1;
                    }
                    if (i4 == -1) {
                        AbstractC0126a.s("CodecSpecificDataUtil", "Unknown AC-4 profile: " + i17 + "." + i18);
                        return null;
                    }
                    if (i19 == 0) {
                        i5 = 1;
                    } else if (i19 == 1) {
                        i5 = 2;
                    } else if (i19 == 2) {
                        i5 = 4;
                    } else if (i19 != 3) {
                        i5 = i19 != 4 ? -1 : 16;
                    } else {
                        i5 = 8;
                    }
                    if (i5 != -1) {
                        return new Pair(Integer.valueOf(i4), Integer.valueOf(i5));
                    }
                    A2.j.s("Unknown AC-4 level: ", i19, "CodecSpecificDataUtil");
                    return null;
                } catch (NumberFormatException unused) {
                    A2.j.t("Ignoring malformed AC-4 codec string: ", str3, "CodecSpecificDataUtil");
                    return null;
                }
            case 1:
                if (strArrSplit.length < 4) {
                    A2.j.t("Ignoring malformed APV codec string: ", str3, "CodecSpecificDataUtil");
                    return null;
                }
                try {
                    int i20 = Integer.parseInt(strArrSplit[1].substring(4));
                    int i21 = Integer.parseInt(strArrSplit[2].substring(4));
                    int i22 = Integer.parseInt(strArrSplit[3].substring(4));
                    if (i20 == 33) {
                        i16 = 1;
                    } else if (i20 != 44) {
                        A2.j.s("Ignoring invalid APV profile: ", i20, "CodecSpecificDataUtil");
                        return null;
                    }
                    int i23 = (i21 / 30) * 2;
                    if (i21 % 30 == 0) {
                        i23--;
                    }
                    return new Pair(Integer.valueOf(i16), Integer.valueOf((256 << (i23 - 1)) | (1 << i22)));
                } catch (NumberFormatException e5) {
                    AbstractC0126a.t("CodecSpecificDataUtil", "Ignoring malformed APV codec string: " + str3, e5);
                    return null;
                }
            case 2:
                C0082g c0082g = c0091p.f2243D;
                if (strArrSplit.length < 4) {
                    A2.j.t("Ignoring malformed AV1 codec string: ", str3, "CodecSpecificDataUtil");
                    return null;
                }
                try {
                    int i24 = Integer.parseInt(strArrSplit[1]);
                    int i25 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                    int i26 = Integer.parseInt(strArrSplit[3]);
                    if (i24 != 0) {
                        A2.j.s("Unknown AV1 profile: ", i24, "CodecSpecificDataUtil");
                        return null;
                    }
                    if (i26 != 8 && i26 != 10) {
                        A2.j.s("Unknown AV1 bit depth: ", i26, "CodecSpecificDataUtil");
                        return null;
                    }
                    int i27 = i26 == 8 ? 1 : (c0082g == null || !(c0082g.d != null || (i6 = c0082g.f2190c) == 7 || i6 == 6)) ? 2 : 4096;
                    switch (i25) {
                        case 0:
                            i7 = -1;
                            i8 = 1;
                            break;
                        case 1:
                            i7 = -1;
                            i8 = 2;
                            break;
                        case 2:
                            i7 = -1;
                            i8 = 4;
                            break;
                        case 3:
                            i8 = 8;
                            i7 = -1;
                            break;
                        case 4:
                            i8 = 16;
                            i7 = -1;
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            i8 = 32;
                            i7 = -1;
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            i8 = 64;
                            i7 = -1;
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            i8 = 128;
                            i7 = -1;
                            break;
                        case 8:
                            i8 = 256;
                            i7 = -1;
                            break;
                        case 9:
                            i8 = 512;
                            i7 = -1;
                            break;
                        case 10:
                            i8 = 1024;
                            i7 = -1;
                            break;
                        case 11:
                            i8 = 2048;
                            i7 = -1;
                            break;
                        case 12:
                            i8 = 4096;
                            i7 = -1;
                            break;
                        case 13:
                            i8 = 8192;
                            i7 = -1;
                            break;
                        case 14:
                            i8 = 16384;
                            i7 = -1;
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            i8 = 32768;
                            i7 = -1;
                            break;
                        case 16:
                            i8 = 65536;
                            i7 = -1;
                            break;
                        case 17:
                            i8 = 131072;
                            i7 = -1;
                            break;
                        case 18:
                            i8 = 262144;
                            i7 = -1;
                            break;
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            i8 = 524288;
                            i7 = -1;
                            break;
                        case 20:
                            i8 = 1048576;
                            i7 = -1;
                            break;
                        case 21:
                            i8 = 2097152;
                            i7 = -1;
                            break;
                        case 22:
                            i8 = 4194304;
                            i7 = -1;
                            break;
                        case 23:
                            i8 = 8388608;
                            i7 = -1;
                            break;
                        default:
                            i7 = -1;
                            i8 = -1;
                            break;
                    }
                    if (i8 != i7) {
                        return new Pair(Integer.valueOf(i27), Integer.valueOf(i8));
                    }
                    A2.j.s("Unknown AV1 level: ", i25, "CodecSpecificDataUtil");
                    return null;
                } catch (NumberFormatException unused2) {
                    A2.j.t("Ignoring malformed AV1 codec string: ", str3, "CodecSpecificDataUtil");
                    return null;
                }
            case 3:
            case 4:
                if (strArrSplit.length < 2) {
                    A2.j.t("Ignoring malformed AVC codec string: ", str3, "CodecSpecificDataUtil");
                    return null;
                }
                try {
                    if (strArrSplit[1].length() == 6) {
                        i9 = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                        i10 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                    } else {
                        if (strArrSplit.length < 3) {
                            AbstractC0126a.s("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str3);
                            return null;
                        }
                        i9 = Integer.parseInt(strArrSplit[1]);
                        i10 = Integer.parseInt(strArrSplit[2]);
                    }
                    if (i9 == 66) {
                        i11 = -1;
                        i12 = 1;
                    } else if (i9 == 77) {
                        i11 = -1;
                        i12 = 2;
                    } else if (i9 != 88) {
                        if (i9 == 100) {
                            i12 = 8;
                        } else if (i9 == 110) {
                            i12 = 16;
                        } else if (i9 == 122) {
                            i12 = 32;
                        } else if (i9 != 244) {
                            i11 = -1;
                            i12 = -1;
                        } else {
                            i12 = 64;
                        }
                        i11 = -1;
                    } else {
                        i11 = -1;
                        i12 = 4;
                    }
                    if (i12 == i11) {
                        A2.j.s("Unknown AVC profile: ", i9, "CodecSpecificDataUtil");
                        return null;
                    }
                    switch (i10) {
                        case 10:
                            i13 = 1;
                            break;
                        case 11:
                            i13 = 4;
                            break;
                        case 12:
                            i13 = 8;
                            break;
                        case 13:
                            i13 = 16;
                            break;
                        default:
                            switch (i10) {
                                case 20:
                                    i13 = 32;
                                    break;
                                case 21:
                                    i13 = 64;
                                    break;
                                case 22:
                                    i13 = 128;
                                    break;
                                default:
                                    switch (i10) {
                                        case 30:
                                            i13 = 256;
                                            break;
                                        case 31:
                                            i13 = 512;
                                            break;
                                        case 32:
                                            i13 = 1024;
                                            break;
                                        default:
                                            switch (i10) {
                                                case 40:
                                                    i13 = 2048;
                                                    break;
                                                case 41:
                                                    i13 = 4096;
                                                    break;
                                                case 42:
                                                    i13 = 8192;
                                                    break;
                                                default:
                                                    switch (i10) {
                                                        case 50:
                                                            i13 = 16384;
                                                            break;
                                                        case 51:
                                                            i13 = 32768;
                                                            break;
                                                        case 52:
                                                            i13 = 65536;
                                                            break;
                                                        default:
                                                            i13 = -1;
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    if (i13 != -1) {
                        return new Pair(Integer.valueOf(i12), Integer.valueOf(i13));
                    }
                    A2.j.s("Unknown AVC level: ", i10, "CodecSpecificDataUtil");
                    return null;
                } catch (NumberFormatException unused3) {
                    A2.j.t("Ignoring malformed AVC codec string: ", str3, "CodecSpecificDataUtil");
                    return null;
                }
            case M.j.STRING_FIELD_NUMBER /* 5 */:
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return d(str3, strArrSplit, c0091p.f2243D);
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                if (strArrSplit.length < 4) {
                    A2.j.t("Ignoring malformed IAMF codec string: ", str3, "CodecSpecificDataUtil");
                    return null;
                }
                try {
                    int i28 = 1 << (Integer.parseInt(strArrSplit[1]) + 16);
                    String str5 = strArrSplit[3];
                    str5.getClass();
                    switch (str5) {
                        case "Opus":
                            i14 = 1;
                            break;
                        case "fLaC":
                            i14 = 4;
                            break;
                        case "ipcm":
                            i14 = 8;
                            break;
                        case "mp4a":
                            i14 = 2;
                            break;
                        default:
                            AbstractC0126a.s("CodecSpecificDataUtil", "Ignoring unknown codec identifier for IAMF auxiliary profile: " + strArrSplit[3]);
                            return null;
                    }
                    return new Pair(Integer.valueOf(i28 | 16777216 | i14), 0);
                } catch (NumberFormatException e6) {
                    AbstractC0126a.t("CodecSpecificDataUtil", "Ignoring malformed primary profile in IAMF codec string: " + strArrSplit[1], e6);
                    return null;
                }
            case 8:
                if (strArrSplit.length != 3) {
                    A2.j.t("Ignoring malformed MP4A codec string: ", str3, "CodecSpecificDataUtil");
                    return null;
                }
                try {
                    if ("audio/mp4a-latm".equals(U.G.e(Integer.parseInt(strArrSplit[1], 16)))) {
                        int i29 = Integer.parseInt(strArrSplit[2]);
                        int i30 = 17;
                        if (i29 != 17) {
                            i30 = 20;
                            if (i29 != 20) {
                                i30 = 23;
                                if (i29 != 23) {
                                    i30 = 29;
                                    if (i29 != 29) {
                                        i30 = 39;
                                        if (i29 != 39) {
                                            i30 = 42;
                                            if (i29 != 42) {
                                                switch (i29) {
                                                    case 1:
                                                        i30 = 1;
                                                        break;
                                                    case 2:
                                                        i30 = 2;
                                                        break;
                                                    case 3:
                                                        i30 = 3;
                                                        break;
                                                    case 4:
                                                        i30 = 4;
                                                        break;
                                                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                                                        i30 = 5;
                                                        break;
                                                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                                        i30 = 6;
                                                        break;
                                                    default:
                                                        i30 = -1;
                                                        break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (i30 != -1) {
                            return new Pair(Integer.valueOf(i30), 0);
                        }
                    }
                } catch (NumberFormatException unused4) {
                    A2.j.t("Ignoring malformed MP4A codec string: ", str3, "CodecSpecificDataUtil");
                }
                return null;
            case 9:
                Pair pair = new Pair(num3, num3);
                if (strArrSplit.length < 3) {
                    A2.j.t("Ignoring malformed H263 codec string: ", str3, "CodecSpecificDataUtil");
                    return pair;
                }
                try {
                    return new Pair(Integer.valueOf(Integer.parseInt(strArrSplit[1])), Integer.valueOf(Integer.parseInt(strArrSplit[2])));
                } catch (NumberFormatException unused5) {
                    A2.j.t("Ignoring malformed H263 codec string: ", str3, "CodecSpecificDataUtil");
                    return pair;
                }
            case 10:
                if (strArrSplit.length < 3) {
                    A2.j.t("Ignoring malformed VP9 codec string: ", str3, "CodecSpecificDataUtil");
                    return null;
                }
                try {
                    int i31 = Integer.parseInt(strArrSplit[1]);
                    int i32 = Integer.parseInt(strArrSplit[2]);
                    if (i31 == 0) {
                        i15 = 1;
                    } else if (i31 == 1) {
                        i15 = 2;
                    } else if (i31 != 2) {
                        i15 = i31 != 3 ? -1 : 8;
                    } else {
                        i15 = 4;
                    }
                    if (i15 == -1) {
                        A2.j.s("Unknown VP9 profile: ", i31, "CodecSpecificDataUtil");
                        return null;
                    }
                    if (i32 == 10) {
                        i16 = 1;
                    } else if (i32 == 11) {
                        i16 = 2;
                    } else if (i32 == 20) {
                        i16 = 4;
                    } else if (i32 == 21) {
                        i16 = 8;
                    } else if (i32 == 30) {
                        i16 = 16;
                    } else if (i32 == 31) {
                        i16 = 32;
                    } else if (i32 == 40) {
                        i16 = 64;
                    } else if (i32 == 41) {
                        i16 = 128;
                    } else if (i32 == 50) {
                        i16 = 256;
                    } else if (i32 != 51) {
                        switch (i32) {
                            case 60:
                                i16 = 2048;
                                break;
                            case 61:
                                i16 = 4096;
                                break;
                            case 62:
                                break;
                            default:
                                i16 = -1;
                                break;
                        }
                    } else {
                        i16 = 512;
                    }
                    if (i16 != -1) {
                        return new Pair(Integer.valueOf(i15), Integer.valueOf(i16));
                    }
                    A2.j.s("Unknown VP9 level: ", i32, "CodecSpecificDataUtil");
                    return null;
                } catch (NumberFormatException unused6) {
                    A2.j.t("Ignoring malformed VP9 codec string: ", str3, "CodecSpecificDataUtil");
                    return null;
                }
            default:
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    public static Pair d(String str, String[] strArr, C0082g c0082g) {
        int i4;
        Integer num;
        if (strArr.length < 4) {
            A2.j.t("Ignoring malformed HEVC codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        Matcher matcher = f2759c.matcher(strArr[1]);
        if (!matcher.matches()) {
            A2.j.t("Ignoring malformed HEVC codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        String strGroup = matcher.group(1);
        if ("1".equals(strGroup)) {
            i4 = 1;
        } else if ("2".equals(strGroup)) {
            i4 = (c0082g == null || c0082g.f2190c != 6) ? 2 : 4096;
        } else {
            if (!"6".equals(strGroup)) {
                A2.j.t("Unknown HEVC profile string: ", strGroup, "CodecSpecificDataUtil");
                return null;
            }
            i4 = 6;
        }
        String str2 = strArr[3];
        if (str2 != null) {
            switch (str2) {
                case "H30":
                    num = 2;
                    break;
                case "H60":
                    num = 8;
                    break;
                case "H63":
                    num = 32;
                    break;
                case "H90":
                    num = 128;
                    break;
                case "H93":
                    num = 512;
                    break;
                case "L30":
                    num = 1;
                    break;
                case "L60":
                    num = 4;
                    break;
                case "L63":
                    num = 16;
                    break;
                case "L90":
                    num = 64;
                    break;
                case "L93":
                    num = 256;
                    break;
                case "H120":
                    num = 2048;
                    break;
                case "H123":
                    num = 8192;
                    break;
                case "H150":
                    num = 32768;
                    break;
                case "H153":
                    num = 131072;
                    break;
                case "H156":
                    num = 524288;
                    break;
                case "H180":
                    num = 2097152;
                    break;
                case "H183":
                    num = 8388608;
                    break;
                case "H186":
                    num = 33554432;
                    break;
                case "L120":
                    num = 1024;
                    break;
                case "L123":
                    num = 4096;
                    break;
                case "L150":
                    num = 16384;
                    break;
                case "L153":
                    num = 65536;
                    break;
                case "L156":
                    num = 262144;
                    break;
                case "L180":
                    num = 1048576;
                    break;
                case "L183":
                    num = 4194304;
                    break;
                case "L186":
                    num = 16777216;
                    break;
                default:
                    num = null;
                    break;
            }
        } else {
            num = null;
        }
        if (num != null) {
            return new Pair(Integer.valueOf(i4), num);
        }
        A2.j.t("Unknown HEVC level string: ", str2, "CodecSpecificDataUtil");
        return null;
    }
}
