package U;

import E.C0013n;
import android.text.TextUtils;
import io.sentry.logger.LoggerBatchProcessor;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f2076a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f2077b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    public static boolean a(String str, String str2) {
        C0013n c0013nF;
        int iA;
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/eac3-joc":
            case "audio/mpeg-L1":
            case "audio/mpeg-L2":
            case "audio/ac3":
            case "audio/raw":
            case "audio/eac3":
            case "audio/flac":
            case "audio/mpeg":
            case "audio/g711-alaw":
            case "audio/g711-mlaw":
                return true;
            case "audio/mp4a-latm":
                return (str2 == null || (c0013nF = f(str2)) == null || (iA = c0013nF.a()) == 0 || iA == 16) ? false : true;
            default:
                return false;
        }
    }

    public static String b(String str, String str2) {
        if (str != null && str2 != null) {
            String[] strArrW = X.G.W(str);
            StringBuilder sb = new StringBuilder();
            for (String str3 : strArrW) {
                if (str2.equals(d(str3))) {
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    sb.append(str3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
        }
        return null;
    }

    public static int c(String str, String str2) {
        C0013n c0013nF;
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts.hd;profile=lbr":
                return 8;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (c0013nF = f(str2)) == null) {
                    return 0;
                }
                return c0013nF.a();
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/vnd.dts.uhd;profile=p2":
                return 30;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/opus":
                return 20;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    public static String d(String str) {
        C0013n c0013nF;
        String strE = null;
        if (str != null) {
            String strR = k2.a.R(str.trim());
            if (strR.startsWith("avc1") || strR.startsWith("avc3")) {
                return "video/avc";
            }
            if (strR.startsWith("hev1") || strR.startsWith("hvc1")) {
                return "video/hevc";
            }
            if (strR.startsWith("dvav") || strR.startsWith("dva1") || strR.startsWith("dvhe") || strR.startsWith("dvh1")) {
                return "video/dolby-vision";
            }
            if (strR.startsWith("av01")) {
                return "video/av01";
            }
            if (strR.startsWith("vp9") || strR.startsWith("vp09")) {
                return "video/x-vnd.on2.vp9";
            }
            if (strR.startsWith("vp8") || strR.startsWith("vp08")) {
                return "video/x-vnd.on2.vp8";
            }
            if (strR.startsWith("mp4a")) {
                if (strR.startsWith("mp4a.") && (c0013nF = f(strR)) != null) {
                    strE = e(c0013nF.f308b);
                }
                return strE == null ? "audio/mp4a-latm" : strE;
            }
            if (strR.startsWith("mha1")) {
                return "audio/mha1";
            }
            if (strR.startsWith("mhm1")) {
                return "audio/mhm1";
            }
            if (strR.startsWith("ac-3") || strR.startsWith("dac3")) {
                return "audio/ac3";
            }
            if (strR.startsWith("ec-3") || strR.startsWith("dec3")) {
                return "audio/eac3";
            }
            if (strR.startsWith("ec+3")) {
                return "audio/eac3-joc";
            }
            if (strR.startsWith("ac-4") || strR.startsWith("dac4")) {
                return "audio/ac4";
            }
            if (strR.startsWith("dtsc")) {
                return "audio/vnd.dts";
            }
            if (strR.startsWith("dtse")) {
                return "audio/vnd.dts.hd;profile=lbr";
            }
            if (strR.startsWith("dtsh") || strR.startsWith("dtsl")) {
                return "audio/vnd.dts.hd";
            }
            if (strR.startsWith("dtsx")) {
                return "audio/vnd.dts.uhd;profile=p2";
            }
            if (strR.startsWith("opus")) {
                return "audio/opus";
            }
            if (strR.startsWith("vorbis")) {
                return "audio/vorbis";
            }
            if (strR.startsWith("flac")) {
                return "audio/flac";
            }
            if (strR.startsWith("stpp")) {
                return "application/ttml+xml";
            }
            if (strR.startsWith("wvtt")) {
                return "text/vtt";
            }
            if (strR.contains("cea708")) {
                return "application/cea-708";
            }
            if (strR.contains("eia608") || strR.contains("cea608")) {
                return "application/cea-608";
            }
            ArrayList arrayList = f2076a;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
        }
        return null;
    }

    public static String e(int i4) {
        if (i4 == 32) {
            return "video/mp4v-es";
        }
        if (i4 == 33) {
            return "video/avc";
        }
        if (i4 == 35) {
            return "video/hevc";
        }
        if (i4 == 64) {
            return "audio/mp4a-latm";
        }
        if (i4 == 163) {
            return "video/wvc1";
        }
        if (i4 == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i4 == 221) {
            return "audio/vorbis";
        }
        if (i4 == 165) {
            return "audio/ac3";
        }
        if (i4 == 166) {
            return "audio/eac3";
        }
        switch (i4) {
            case 96:
            case 97:
            case 98:
            case 99:
            case LoggerBatchProcessor.MAX_BATCH_SIZE /* 100 */:
            case 101:
                return "video/mpeg2";
            case 102:
            case 103:
            case 104:
                return "audio/mp4a-latm";
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            case 108:
                return "image/jpeg";
            default:
                switch (i4) {
                    case 169:
                    case 172:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    public static C0013n f(String str) {
        Matcher matcher = f2077b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        String strGroup2 = matcher.group(2);
        try {
            return new C0013n(Integer.parseInt(strGroup, 16), strGroup2 != null ? Integer.parseInt(strGroup2) : 0, 3);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static String g(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    public static int h(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (i(str)) {
            return 1;
        }
        if (m(str)) {
            return 2;
        }
        if (l(str)) {
            return 3;
        }
        if (k(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str) || "application/meta".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        ArrayList arrayList = f2076a;
        if (arrayList.size() <= 0) {
            return -1;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    public static boolean i(String str) {
        return "audio".equals(g(str));
    }

    public static boolean j(String str, String str2) {
        if (str == null) {
            return false;
        }
        if (str.startsWith("dvhe") || str.startsWith("dvh1")) {
            return true;
        }
        if (str2 == null) {
            return false;
        }
        return (str2.startsWith("dvhe") && str.startsWith("hev1")) || (str2.startsWith("dvh1") && str.startsWith("hvc1")) || ((str2.startsWith("dvav") && str.startsWith("avc3")) || ((str2.startsWith("dva1") && str.startsWith("avc1")) || (str2.startsWith("dav1") && str.startsWith("av01"))));
    }

    public static boolean k(String str) {
        return "image".equals(g(str)) || "application/x-image-uri".equals(str);
    }

    public static boolean l(String str) {
        return "text".equals(g(str)) || "application/x-media3-cues".equals(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    public static boolean m(String str) {
        return RRWebVideoEvent.EVENT_TAG.equals(g(str));
    }

    public static String n(String str) {
        if (str == null) {
            return null;
        }
        String strR = k2.a.R(str);
        strR.getClass();
        switch (strR) {
            case "video/x-mvhevc":
                return "video/mv-hevc";
            case "audio/x-flac":
                return "audio/flac";
            case "application/x-mpegurl":
                return "application/x-mpegURL";
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mpeg-l1":
                return "audio/mpeg-L1";
            case "audio/mpeg-l2":
                return "audio/mpeg-L2";
            case "audio/mp3":
                return "audio/mpeg";
            default:
                return strR;
        }
    }
}
