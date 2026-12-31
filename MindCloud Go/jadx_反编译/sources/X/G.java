package X;

import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;
import io.sentry.MeasurementUnit;
import io.sentry.SentryLockReason;
import io.sentry.protocol.User;
import io.sentry.rrweb.RRWebVideoEvent;
import io.sentry.vendor.Base64;
import java.io.Closeable;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Objects;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: loaded from: classes.dex */
public abstract class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f2730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f2731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long[] f2732c;
    public static final Pattern d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f2733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f2734f;
    public static HashMap g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f2735h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f2736i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f2737j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f2738k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f2739l;

    static {
        int i4 = Build.VERSION.SDK_INT;
        String str = Build.DEVICE;
        String str2 = Build.MANUFACTURER;
        f2730a = str + ", " + Build.MODEL + ", " + str2 + ", " + i4;
        f2731b = new byte[0];
        f2732c = new long[0];
        d = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt ](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)?))?");
        f2733e = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        Pattern.compile("%([A-Fa-f0-9]{2})");
        f2734f = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f2735h = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", User.JsonKeys.GEO, "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f2736i = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f2737j = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f2738k = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        f2739l = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243};
    }

    public static long A(long j4) {
        return j4 == -9223372036854775807L ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j4;
    }

    public static int B(int i4, ByteOrder byteOrder) {
        if (i4 == 8) {
            return 3;
        }
        if (i4 == 16) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 2 : 268435456;
        }
        if (i4 == 24) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 21 : 1342177280;
        }
        if (i4 != 32) {
            return 0;
        }
        return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 22 : 1610612736;
    }

    public static long C(long j4, float f3) {
        return f3 == 1.0f ? j4 : Math.round(j4 / ((double) f3));
    }

    public static String D(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e5) {
            AbstractC0126a.f("Util", "Failed to read system property ".concat(str), e5);
            return null;
        }
    }

    public static String E(int i4) {
        switch (i4) {
            case -2:
                return MeasurementUnit.NONE;
            case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                return "unknown";
            case 0:
                return "default";
            case 1:
                return "audio";
            case 2:
                return RRWebVideoEvent.EVENT_TAG;
            case 3:
                return "text";
            case 4:
                return "image";
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                return "metadata";
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return "camera motion";
            default:
                return i4 >= 10000 ? A2.j.j("custom (", i4, ")") : "?";
        }
    }

    /* JADX WARN: Code duplicated, block: B:76:0x00e1 A[RETURN] */
    public static int F(Uri uri, String str) {
        int i4;
        if (str != null) {
            switch (str) {
                case "application/x-mpegURL":
                    return 2;
                case "application/vnd.ms-sstr+xml":
                    return 1;
                case "application/dash+xml":
                    return 0;
                case "application/x-rtsp":
                    return 3;
                default:
                    return 4;
            }
        }
        String scheme = uri.getScheme();
        if (scheme == null || (!k2.a.p("rtsp", scheme) && !k2.a.p("rtspt", scheme))) {
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment != null) {
                int iLastIndexOf = lastPathSegment.lastIndexOf(46);
                if (iLastIndexOf >= 0) {
                    String strR = k2.a.R(lastPathSegment.substring(iLastIndexOf + 1));
                    strR.getClass();
                    switch (strR.hashCode()) {
                        case 104579:
                            if (strR.equals("ism")) {
                            }
                            break;
                        case 108321:
                            if (strR.equals("mpd")) {
                            }
                            break;
                        case 3242057:
                            if (strR.equals("isml")) {
                            }
                            break;
                        case 3299913:
                            if (strR.equals("m3u8")) {
                            }
                            break;
                    }
                    /*  JADX ERROR: Method code generation error
                        java.lang.NullPointerException: Switch insn not found in header
                        	at java.base/java.util.Objects.requireNonNull(Unknown Source)
                        	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                        	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                        	at java.base/java.util.ArrayList.forEach(Unknown Source)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                        */
                    /*
                        Method dump skipped, instruction units count: 286
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.G.F(android.net.Uri, java.lang.String):int");
                }

                public static void G(int i4) {
                    Integer.toString(i4, 36);
                }

                public static boolean H(int i4) {
                    return i4 == 3 || i4 == 2 || i4 == 268435456 || i4 == 21 || i4 == 1342177280 || i4 == 22 || i4 == 1610612736 || i4 == 4;
                }

                public static boolean I(Context context) {
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 < 29 || context.getApplicationInfo().targetSdkVersion < 29) {
                        return true;
                    }
                    if (i4 == 30) {
                        String str = Build.MODEL;
                        if (k2.a.p(str, "moto g(20)") || k2.a.p(str, "rmx3231")) {
                            return true;
                        }
                    }
                    return i4 == 34 && k2.a.p(Build.MODEL, "sm-x200");
                }

                public static boolean J(int i4) {
                    return i4 == 10 || i4 == 13;
                }

                public static boolean K(Context context) {
                    UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
                    return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
                }

                public static boolean L(s sVar, s sVar2, Inflater inflater) {
                    if (sVar.a() > 0 && sVar.j() == 120 && sVar.a() != 0) {
                        if (sVar2.f2798a.length < sVar.a()) {
                            sVar2.c(sVar.a() * 2);
                        }
                        if (inflater == null) {
                            inflater = new Inflater();
                        }
                        inflater.setInput(sVar.f2798a, sVar.f2799b, sVar.a());
                        int iInflate = 0;
                        while (true) {
                            try {
                                byte[] bArr = sVar2.f2798a;
                                iInflate += inflater.inflate(bArr, iInflate, bArr.length - iInflate);
                                if (inflater.finished()) {
                                    sVar2.L(iInflate);
                                    inflater.reset();
                                    return true;
                                }
                                if (!inflater.needsDictionary() && !inflater.needsInput()) {
                                    byte[] bArr2 = sVar2.f2798a;
                                    if (iInflate == bArr2.length) {
                                        sVar2.c(bArr2.length * 2);
                                    }
                                }
                            } catch (DataFormatException unused) {
                            } catch (Throwable th) {
                                inflater.reset();
                                throw th;
                            }
                            inflater.reset();
                        }
                    }
                    return false;
                }

                public static long M(long j4) {
                    return (j4 == -9223372036854775807L || j4 == Long.MIN_VALUE) ? j4 : j4 * 1000;
                }

                public static String N(String str) {
                    if (str == null) {
                        return null;
                    }
                    String strReplace = str.replace('_', '-');
                    if (!strReplace.isEmpty() && !strReplace.equals("und")) {
                        str = strReplace;
                    }
                    String strR = k2.a.R(str);
                    int i4 = 0;
                    String str2 = strR.split("-", 2)[0];
                    if (g == null) {
                        String[] iSOLanguages = Locale.getISOLanguages();
                        int length = iSOLanguages.length;
                        String[] strArr = f2735h;
                        HashMap map = new HashMap(length + strArr.length);
                        for (String str3 : iSOLanguages) {
                            try {
                                String iSO3Language = new Locale(str3).getISO3Language();
                                if (!TextUtils.isEmpty(iSO3Language)) {
                                    map.put(iSO3Language, str3);
                                }
                            } catch (MissingResourceException unused) {
                            }
                        }
                        for (int i5 = 0; i5 < strArr.length; i5 += 2) {
                            map.put(strArr[i5], strArr[i5 + 1]);
                        }
                        g = map;
                    }
                    String str4 = (String) g.get(str2);
                    if (str4 != null) {
                        strR = str4 + strR.substring(str2.length());
                        str2 = str4;
                    }
                    if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
                        return strR;
                    }
                    while (true) {
                        String[] strArr2 = f2736i;
                        if (i4 >= strArr2.length) {
                            return strR;
                        }
                        if (strR.startsWith(strArr2[i4])) {
                            return strArr2[i4 + 1] + strR.substring(strArr2[i4].length());
                        }
                        i4 += 2;
                    }
                }

                public static Object[] O(int i4, Object[] objArr) {
                    p000a.a.i(i4 <= objArr.length);
                    return Arrays.copyOf(objArr, i4);
                }

                public static long P(String str) throws U.H {
                    Matcher matcher = d.matcher(str);
                    if (!matcher.matches()) {
                        throw U.H.a(null, "Invalid date/time format: " + str);
                    }
                    int i4 = 0;
                    if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
                        int i5 = Integer.parseInt(matcher.group(12)) * 60;
                        String strGroup = matcher.group(13);
                        i4 = strGroup != null ? Integer.parseInt(strGroup) + i5 : i5;
                        if ("-".equals(matcher.group(11))) {
                            i4 *= -1;
                        }
                    }
                    GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
                    gregorianCalendar.clear();
                    gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
                    if (!TextUtils.isEmpty(matcher.group(8))) {
                        gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
                    }
                    long timeInMillis = gregorianCalendar.getTimeInMillis();
                    return i4 != 0 ? timeInMillis - (((long) i4) * 60000) : timeInMillis;
                }

                public static void Q(Handler handler, Runnable runnable) {
                    Looper looper = handler.getLooper();
                    if (looper.getThread().isAlive()) {
                        if (looper == Looper.myLooper()) {
                            runnable.run();
                        } else {
                            handler.post(runnable);
                        }
                    }
                }

                public static void R(ArrayList arrayList, int i4, int i5) {
                    if (i4 < 0 || i5 > arrayList.size() || i4 > i5) {
                        throw new IllegalArgumentException();
                    }
                    if (i4 != i5) {
                        arrayList.subList(i4, i5).clear();
                    }
                }

                public static long S(long j4, int i4) {
                    return U(j4, 1000000L, i4, RoundingMode.DOWN);
                }

                public static void T(long[] jArr, long j4) {
                    long j5;
                    RoundingMode roundingMode = RoundingMode.DOWN;
                    int i4 = 0;
                    if (j4 >= 1000000 && j4 % 1000000 == 0) {
                        long jD = p092v3.d.d(j4, 1000000L, RoundingMode.UNNECESSARY);
                        while (i4 < jArr.length) {
                            jArr[i4] = p092v3.d.d(jArr[i4], jD, roundingMode);
                            i4++;
                        }
                        return;
                    }
                    if (j4 < 1000000 && 1000000 % j4 == 0) {
                        long jD2 = p092v3.d.d(1000000L, j4, RoundingMode.UNNECESSARY);
                        while (i4 < jArr.length) {
                            jArr[i4] = p092v3.d.j(jArr[i4], jD2);
                            i4++;
                        }
                        return;
                    }
                    int i5 = 0;
                    while (i5 < jArr.length) {
                        long j6 = jArr[i5];
                        if (j6 != 0) {
                            if (j4 >= j6 && j4 % j6 == 0) {
                                jArr[i5] = p092v3.d.d(1000000L, p092v3.d.d(j4, j6, RoundingMode.UNNECESSARY), roundingMode);
                            } else if (j4 >= j6 || j6 % j4 != 0) {
                                j5 = j4;
                                jArr[i5] = V(j6, 1000000L, j5, roundingMode);
                            } else {
                                jArr[i5] = p092v3.d.j(1000000L, p092v3.d.d(j6, j4, RoundingMode.UNNECESSARY));
                            }
                            j5 = j4;
                        } else {
                            j5 = j4;
                        }
                        i5++;
                        j4 = j5;
                    }
                }

                public static long U(long j4, long j5, long j6, RoundingMode roundingMode) {
                    if (j4 == 0 || j5 == 0) {
                        return 0L;
                    }
                    if (j6 >= j5 && j6 % j5 == 0) {
                        return p092v3.d.d(j4, p092v3.d.d(j6, j5, RoundingMode.UNNECESSARY), roundingMode);
                    }
                    if (j6 < j5 && j5 % j6 == 0) {
                        return p092v3.d.j(j4, p092v3.d.d(j5, j6, RoundingMode.UNNECESSARY));
                    }
                    if (j6 < j4 || j6 % j4 != 0) {
                        return (j6 >= j4 || j4 % j6 != 0) ? V(j4, j5, j6, roundingMode) : p092v3.d.j(j5, p092v3.d.d(j4, j6, RoundingMode.UNNECESSARY));
                    }
                    return p092v3.d.d(j5, p092v3.d.d(j6, j4, RoundingMode.UNNECESSARY), roundingMode);
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:54:0x00de  */
                /* JADX WARN: Code duplicated, block: B:58:0x00f0  */
                /* JADX WARN: Code duplicated, block: B:59:0x00f2  */
                /* JADX WARN: Code duplicated, block: B:63:0x00f8  */
                /* JADX WARN: Code duplicated, block: B:66:0x00fd  */
                /* JADX WARN: Code duplicated, block: B:68:0x00ff  */
                /* JADX WARN: Instruction removed from duplicated block: B:68:0x00ff, please report this as an issue */
                public static long V(long j4, long j5, long j6, RoundingMode roundingMode) {
                    double dRint;
                    long j7;
                    boolean z4;
                    long j8 = p092v3.d.j(j4, j5);
                    if (j8 != Long.MAX_VALUE && j8 != Long.MIN_VALUE) {
                        return p092v3.d.d(j8, j6, roundingMode);
                    }
                    long jE = p092v3.d.e(Math.abs(j5), Math.abs(j6));
                    RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
                    long jD = p092v3.d.d(j5, jE, roundingMode2);
                    long jD2 = p092v3.d.d(j6, jE, roundingMode2);
                    long jE2 = p092v3.d.e(Math.abs(j4), Math.abs(jD2));
                    long jD3 = p092v3.d.d(j4, jE2, roundingMode2);
                    long jD4 = p092v3.d.d(jD2, jE2, roundingMode2);
                    long j9 = p092v3.d.j(jD3, jD);
                    if (j9 != Long.MAX_VALUE && j9 != Long.MIN_VALUE) {
                        return p092v3.d.d(j9, jD4, roundingMode);
                    }
                    double d5 = jD3 * (jD / jD4);
                    if (d5 > 9.223372036854776E18d) {
                        return Long.MAX_VALUE;
                    }
                    if (d5 < -9.223372036854776E18d) {
                        return Long.MIN_VALUE;
                    }
                    int i4 = p099x2.c.f9245a;
                    if (!p093w.k.f(d5)) {
                        throw new ArithmeticException("input is infinite or NaN");
                    }
                    switch (p099x2.b.f9244a[roundingMode.ordinal()]) {
                        case 1:
                            p093w.j.c(p099x2.c.a(d5));
                            dRint = d5;
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4 && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            throw new ArithmeticException("rounded value is out of range for input " + d5 + " and rounding mode " + roundingMode);
                        case 2:
                            if (d5 >= 0.0d || p099x2.c.a(d5)) {
                                dRint = d5;
                            } else {
                                j7 = ((long) d5) - 1;
                                dRint = j7;
                            }
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4 && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            throw new ArithmeticException("rounded value is out of range for input " + d5 + " and rounding mode " + roundingMode);
                        case 3:
                            if (d5 <= 0.0d || p099x2.c.a(d5)) {
                                dRint = d5;
                            } else {
                                j7 = ((long) d5) + 1;
                                dRint = j7;
                            }
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4 && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            throw new ArithmeticException("rounded value is out of range for input " + d5 + " and rounding mode " + roundingMode);
                        case 4:
                            dRint = d5;
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4 && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            throw new ArithmeticException("rounded value is out of range for input " + d5 + " and rounding mode " + roundingMode);
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            if (p099x2.c.a(d5)) {
                                dRint = d5;
                            } else {
                                dRint = ((long) d5) + ((long) (d5 > 0.0d ? 1 : -1));
                            }
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4 && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            throw new ArithmeticException("rounded value is out of range for input " + d5 + " and rounding mode " + roundingMode);
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            dRint = Math.rint(d5);
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4 && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            throw new ArithmeticException("rounded value is out of range for input " + d5 + " and rounding mode " + roundingMode);
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            dRint = Math.rint(d5);
                            if (Math.abs(d5 - dRint) == 0.5d) {
                                dRint = Math.copySign(0.5d, d5) + d5;
                            }
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4 && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            throw new ArithmeticException("rounded value is out of range for input " + d5 + " and rounding mode " + roundingMode);
                        case 8:
                            dRint = Math.rint(d5);
                            if (Math.abs(d5 - dRint) == 0.5d) {
                                dRint = d5;
                            }
                            if ((-9.223372036854776E18d) - dRint < 1.0d) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4 && (dRint < 9.223372036854776E18d)) {
                                return (long) dRint;
                            }
                            throw new ArithmeticException("rounded value is out of range for input " + d5 + " and rounding mode " + roundingMode);
                        default:
                            throw new AssertionError();
                    }
                }

                public static String[] W(String str) {
                    return TextUtils.isEmpty(str) ? new String[0] : str.trim().split("(\\s*,\\s*)", -1);
                }

                public static String X(int i4) {
                    return new String(new byte[]{(byte) (i4 >> 24), (byte) (i4 >> 16), (byte) (i4 >> 8), (byte) i4}, StandardCharsets.US_ASCII);
                }

                public static String Y(byte[] bArr) {
                    boolean z4;
                    p096w2.b bVar = p096w2.e.f9075e;
                    p096w2.e bVar2 = bVar.f9078c;
                    if (bVar2 == null) {
                        p096w2.a aVarB = bVar.f9076a;
                        char[] cArr = aVarB.f9068b;
                        for (char c5 : cArr) {
                            if (k2.a.v(c5)) {
                                int length = cArr.length;
                                int i4 = 0;
                                while (true) {
                                    if (i4 >= length) {
                                        z4 = false;
                                        break;
                                    }
                                    char c6 = cArr[i4];
                                    if (c6 >= 'a' && c6 <= 'z') {
                                        z4 = true;
                                        break;
                                    }
                                    i4++;
                                }
                                p000a.a.t("Cannot call lowerCase() on a mixed-case alphabet", !z4);
                                char[] cArr2 = new char[cArr.length];
                                for (int i5 = 0; i5 < cArr.length; i5++) {
                                    char c7 = cArr[i5];
                                    if (k2.a.v(c7)) {
                                        c7 = (char) (c7 ^ ' ');
                                    }
                                    cArr2[i5] = c7;
                                }
                                p096w2.a aVar = new p096w2.a(p066q.a.f(new StringBuilder(), aVarB.f9067a, ".lowerCase()"), cArr2);
                                if (!aVarB.f9073i) {
                                    aVarB = aVar;
                                    break;
                                }
                                aVarB = aVar.b();
                                break;
                            }
                        }
                        bVar2 = aVarB == bVar.f9076a ? bVar : new p096w2.b(aVarB);
                        bVar.f9078c = bVar2;
                    }
                    int length2 = bArr.length;
                    p000a.a.s(0, length2, bArr.length);
                    p096w2.a aVar2 = bVar2.f9076a;
                    int i6 = aVar2.f9070e;
                    int i7 = aVar2.f9071f;
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    StringBuilder sb = new StringBuilder(p095w1.g.g(length2, i7) * i6);
                    try {
                        bVar2.c(sb, bArr, length2);
                        return sb.toString();
                    } catch (IOException e5) {
                        throw new AssertionError(e5);
                    }
                }

                public static long Z(long j4) {
                    return (j4 == -9223372036854775807L || j4 == Long.MIN_VALUE) ? j4 : j4 / 1000;
                }

                public static long a(long j4, long j5) {
                    long j6 = j4 + j5;
                    long j7 = (((j5 ^ j4) > 0L ? 1 : ((j5 ^ j4) == 0L ? 0 : -1)) < 0) | ((j4 ^ j6) >= 0) ? j6 : ((j6 >>> 63) ^ 1) + Long.MAX_VALUE;
                    if ((j7 != Long.MIN_VALUE || j6 == Long.MIN_VALUE) && (j7 != Long.MAX_VALUE || j6 == Long.MAX_VALUE)) {
                        return j7;
                    }
                    return Long.MAX_VALUE;
                }

                public static int b(long[] jArr, long j4, boolean z4) {
                    int i4;
                    int iBinarySearch = Arrays.binarySearch(jArr, j4);
                    if (iBinarySearch < 0) {
                        return ~iBinarySearch;
                    }
                    while (true) {
                        i4 = iBinarySearch + 1;
                        if (i4 >= jArr.length || jArr[i4] != j4) {
                            break;
                        }
                        iBinarySearch = i4;
                    }
                    return z4 ? iBinarySearch : i4;
                }

                public static int c(D.b bVar, long j4) {
                    int i4 = bVar.f226l - 1;
                    int i5 = 0;
                    while (i5 <= i4) {
                        int i6 = (i5 + i4) >>> 1;
                        if (bVar.d(i6) < j4) {
                            i5 = i6 + 1;
                        } else {
                            i4 = i6 - 1;
                        }
                    }
                    int i7 = i4 + 1;
                    if (i7 < bVar.f226l && bVar.d(i7) == j4) {
                        return i7;
                    }
                    if (i4 == -1) {
                        return 0;
                    }
                    return i4;
                }

                public static int d(List list, Long l3, boolean z4) {
                    int i4;
                    int iBinarySearch = Collections.binarySearch(list, l3);
                    if (iBinarySearch < 0) {
                        i4 = -(iBinarySearch + 2);
                    } else {
                        while (true) {
                            int i5 = iBinarySearch - 1;
                            if (i5 < 0 || ((Comparable) list.get(i5)).compareTo(l3) != 0) {
                                break;
                            }
                            iBinarySearch = i5;
                        }
                        i4 = iBinarySearch;
                    }
                    return z4 ? Math.max(0, i4) : i4;
                }

                public static int e(int[] iArr, int i4, boolean z4, boolean z5) {
                    int i5;
                    int i6;
                    int iBinarySearch = Arrays.binarySearch(iArr, i4);
                    if (iBinarySearch < 0) {
                        i6 = -(iBinarySearch + 2);
                    } else {
                        while (true) {
                            i5 = iBinarySearch - 1;
                            if (i5 < 0 || iArr[i5] != i4) {
                                break;
                            }
                            iBinarySearch = i5;
                        }
                        i6 = z4 ? iBinarySearch : i5;
                    }
                    return z5 ? Math.max(0, i6) : i6;
                }

                public static int f(long[] jArr, long j4, boolean z4) {
                    int i4;
                    int iBinarySearch = Arrays.binarySearch(jArr, j4);
                    if (iBinarySearch < 0) {
                        i4 = -(iBinarySearch + 2);
                    } else {
                        while (true) {
                            int i5 = iBinarySearch - 1;
                            if (i5 < 0 || jArr[i5] != j4) {
                                break;
                            }
                            iBinarySearch = i5;
                        }
                        i4 = iBinarySearch;
                    }
                    return z4 ? Math.max(0, i4) : i4;
                }

                public static int g(int i4, int i5) {
                    return ((i4 + i5) - 1) / i5;
                }

                public static void h(Closeable closeable) {
                    if (closeable != null) {
                        try {
                            closeable.close();
                        } catch (IOException unused) {
                        }
                    }
                }

                public static float i(float f3, float f5, float f6) {
                    return Math.max(f5, Math.min(f3, f6));
                }

                public static int j(int i4, int i5, int i6) {
                    return Math.max(i5, Math.min(i4, i6));
                }

                public static long k(long j4, long j5, long j6) {
                    return Math.max(j5, Math.min(j4, j6));
                }

                public static boolean l(SparseArray sparseArray, int i4) {
                    return sparseArray.indexOfKey(i4) >= 0;
                }

                public static boolean m(Object[] objArr, Object obj) {
                    for (Object obj2 : objArr) {
                        if (Objects.equals(obj2, obj)) {
                            return true;
                        }
                    }
                    return false;
                }

                public static int n(byte[] bArr, int i4, int i5, int i6) {
                    while (i4 < i5) {
                        i6 = f2737j[((i6 >>> 24) ^ (bArr[i4] & 255)) & 255] ^ (i6 << 8);
                        i4++;
                    }
                    return i6;
                }

                public static Handler o(Handler.Callback callback) {
                    Looper looperMyLooper = Looper.myLooper();
                    looperMyLooper.getClass();
                    return new Handler(looperMyLooper, callback);
                }

                public static String p(byte[] bArr) {
                    return new String(bArr, StandardCharsets.UTF_8);
                }

                public static int q(int i4) {
                    if (i4 == 30) {
                        return 34;
                    }
                    switch (i4) {
                        case 2:
                        case 3:
                            return 3;
                        case 4:
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            return 21;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        case 8:
                            return 23;
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                            return 28;
                        default:
                            switch (i4) {
                                case 14:
                                    return 25;
                                case SentryLockReason.ANY /* 15 */:
                                case 16:
                                case 17:
                                case 18:
                                    return 28;
                                default:
                                    switch (i4) {
                                        case 20:
                                            return 30;
                                        case 21:
                                        case 22:
                                            return 31;
                                        default:
                                            return Integer.MAX_VALUE;
                                    }
                            }
                    }
                }

                public static int r(int i4) {
                    if (i4 == 10) {
                        return Build.VERSION.SDK_INT >= 32 ? 737532 : 6396;
                    }
                    if (i4 == 16) {
                        return Build.VERSION.SDK_INT >= 32 ? 205215996 : 0;
                    }
                    if (i4 == 24) {
                        return Build.VERSION.SDK_INT >= 32 ? 67108860 : 0;
                    }
                    switch (i4) {
                        case 1:
                            return 4;
                        case 2:
                            return 12;
                        case 3:
                            return 28;
                        case 4:
                            return 204;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            return 220;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            return 252;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            return 1276;
                        case 8:
                            return 6396;
                        default:
                            switch (i4) {
                                case 12:
                                    return 743676;
                                case 13:
                                    return Build.VERSION.SDK_INT >= 32 ? 30136348 : 0;
                                case 14:
                                    return Build.VERSION.SDK_INT >= 32 ? 202070268 : 0;
                                default:
                                    return 0;
                            }
                    }
                }

                public static int s(int i4) {
                    if (i4 != 2) {
                        if (i4 == 3) {
                            return 1;
                        }
                        if (i4 != 4) {
                            if (i4 != 21) {
                                if (i4 != 22) {
                                    if (i4 != 268435456) {
                                        if (i4 != 1342177280) {
                                            if (i4 != 1610612736) {
                                                throw new IllegalArgumentException();
                                            }
                                        }
                                    }
                                }
                            }
                            return 3;
                        }
                        return 4;
                    }
                    return 2;
                }

                public static byte[] t(String str) {
                    p096w2.b bVar = p096w2.e.f9075e;
                    p096w2.e bVar2 = bVar.d;
                    if (bVar2 == null) {
                        p096w2.a aVarB = bVar.f9076a.b();
                        bVar2 = aVarB == bVar.f9076a ? bVar : new p096w2.b(aVarB);
                        bVar.d = bVar2;
                    }
                    try {
                        CharSequence charSequenceD = bVar2.d(str);
                        int length = (int) (((((long) bVar2.f9076a.d) * ((long) charSequenceD.length())) + 7) / 8);
                        byte[] bArr = new byte[length];
                        int iA = bVar2.a(bArr, charSequenceD);
                        if (iA == length) {
                            return bArr;
                        }
                        byte[] bArr2 = new byte[iA];
                        System.arraycopy(bArr, 0, bArr2, 0, iA);
                        return bArr2;
                    } catch (p096w2.d e5) {
                        throw new IllegalArgumentException(e5);
                    }
                }

                public static int u(int i4, String str) {
                    int i5 = 0;
                    for (String str2 : W(str)) {
                        if (i4 == U.G.h(U.G.d(str2))) {
                            i5++;
                        }
                    }
                    return i5;
                }

                public static String v(int i4, String str) {
                    String[] strArrW = W(str);
                    if (strArrW.length == 0) {
                        return null;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (String str2 : strArrW) {
                        if (i4 == U.G.h(U.G.d(str2))) {
                            if (sb.length() > 0) {
                                sb.append(",");
                            }
                            sb.append(str2);
                        }
                    }
                    if (sb.length() > 0) {
                        return sb.toString();
                    }
                    return null;
                }

                public static Point w(Context context) {
                    DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
                    Display display = displayManager != null ? displayManager.getDisplay(0) : null;
                    if (display == null) {
                        WindowManager windowManager = (WindowManager) context.getSystemService("window");
                        windowManager.getClass();
                        display = windowManager.getDefaultDisplay();
                    }
                    if (display.getDisplayId() == 0 && K(context)) {
                        String strD = Build.VERSION.SDK_INT < 28 ? D("sys.display-size") : D("vendor.display-size");
                        if (!TextUtils.isEmpty(strD)) {
                            try {
                                String[] strArrSplit = strD.trim().split("x", -1);
                                if (strArrSplit.length == 2) {
                                    int i4 = Integer.parseInt(strArrSplit[0]);
                                    int i5 = Integer.parseInt(strArrSplit[1]);
                                    if (i4 > 0 && i5 > 0) {
                                        return new Point(i4, i5);
                                    }
                                }
                            } catch (NumberFormatException unused) {
                            }
                            AbstractC0126a.e("Util", "Invalid display size: " + strD);
                        }
                        if ("Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                            return new Point(3840, 2160);
                        }
                    }
                    Point point = new Point();
                    Display.Mode mode = display.getMode();
                    point.x = mode.getPhysicalWidth();
                    point.y = mode.getPhysicalHeight();
                    return point;
                }

                public static int x(int i4) {
                    if (i4 == 2 || i4 == 4) {
                        return 6005;
                    }
                    if (i4 == 10) {
                        return 6004;
                    }
                    if (i4 == 7) {
                        return 6005;
                    }
                    if (i4 == 8) {
                        return 6003;
                    }
                    switch (i4) {
                        case SentryLockReason.ANY /* 15 */:
                            return 6003;
                        case 16:
                        case 18:
                            return 6005;
                        case 17:
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                        case 20:
                        case 21:
                        case 22:
                            return 6004;
                        default:
                            switch (i4) {
                                case 24:
                                case 25:
                                case 26:
                                case 27:
                                case 28:
                                    return 6002;
                                default:
                                    return 6006;
                            }
                    }
                }

                public static int y(String str) {
                    String[] strArrSplit;
                    int length;
                    int i4 = 0;
                    if (str == null || (length = (strArrSplit = str.split("_", -1)).length) < 2) {
                        return 0;
                    }
                    String str2 = strArrSplit[length - 1];
                    boolean z4 = length >= 3 && "neg".equals(strArrSplit[length - 2]);
                    try {
                        str2.getClass();
                        i4 = Integer.parseInt(str2);
                        if (z4) {
                            return -i4;
                        }
                    } catch (NumberFormatException unused) {
                    }
                    return i4;
                }

                public static long z(long j4, float f3) {
                    return f3 == 1.0f ? j4 : Math.round(j4 * ((double) f3));
                }
            }
