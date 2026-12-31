package p053n0;

import H0.c;
import L1.a;
import M.j;
import U.H;
import android.net.Uri;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p006b0.f0;
import p091v2.C;
import p091v2.F;
import p091v2.G;
import p091v2.I;
import p091v2.J;
import p091v2.a0;
import p091v2.p0;
import p091v2.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f7336a = Pattern.compile("([A-Z_]+) (.*) RTSP/1\\.0");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f7337b = Pattern.compile("RTSP/1\\.0 (\\d+) (.+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f7338c = Pattern.compile("Content-Length:\\s?(\\d+)", 2);
    public static final Pattern d = Pattern.compile("([\\w$\\-_.+]+)(?:;\\s?timeout=(\\d+))?");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f7339e = Pattern.compile("Digest realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\",\\s?(?:domain=\"(.+)\",\\s?)?nonce=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"(?:,\\s?opaque=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\")?");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f7340f = Pattern.compile("Basic realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"");
    public static final String g = new String(new byte[]{10});

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f7341h = new String(new byte[]{13, 10});

    public static int a(String str) {
        str.getClass();
        switch (str) {
            case "RECORD":
                return 8;
            case "TEARDOWN":
                return 12;
            case "GET_PARAMETER":
                return 3;
            case "OPTIONS":
                return 4;
            case "PLAY_NOTIFY":
                return 7;
            case "PLAY":
                return 6;
            case "REDIRECT":
                return 9;
            case "SET_PARAMETER":
                return 11;
            case "PAUSE":
                return 5;
            case "SETUP":
                return 10;
            case "ANNOUNCE":
                return 1;
            case "DESCRIBE":
                return 2;
            default:
                return 0;
        }
    }

    public static a0 b(String str) {
        if (str == null) {
            G g5 = I.f8912l;
            return a0.f8942o;
        }
        r.d(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        String str2 = X.G.f2730a;
        int i4 = 0;
        for (String str3 : str.split(",\\s?", -1)) {
            int iA = a(str3);
            if (iA != 0) {
                Integer numValueOf = Integer.valueOf(iA);
                int i5 = i4 + 1;
                int iE = C.e(objArrCopyOf.length, i5);
                if (iE > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iE);
                }
                objArrCopyOf[i4] = numValueOf;
                i4 = i5;
            }
        }
        return I.h(i4, objArrCopyOf);
    }

    public static c c(String str) {
        long j4;
        Matcher matcher = d.matcher(str);
        if (!matcher.matches()) {
            throw H.b(str, null);
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        String strGroup2 = matcher.group(2);
        if (strGroup2 != null) {
            try {
                j4 = ((long) Integer.parseInt(strGroup2)) * 1000;
            } catch (NumberFormatException e5) {
                throw H.b(str, e5);
            }
        } else {
            j4 = 60000;
        }
        return new c(strGroup, j4, 2);
    }

    public static a d(Uri uri) {
        String userInfo = uri.getUserInfo();
        if (userInfo == null || !userInfo.contains(":")) {
            return null;
        }
        String str = X.G.f2730a;
        String[] strArrSplit = userInfo.split(":", 2);
        return new a(strArrSplit[0], 2, strArrSplit[1]);
    }

    public static f0 e(String str) {
        Matcher matcher = f7339e.matcher(str);
        if (matcher.find()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            String strGroup2 = matcher.group(3);
            strGroup2.getClass();
            String strGroup3 = matcher.group(4);
            return new f0(2, strGroup, strGroup2, strGroup3 != null ? strGroup3 : "");
        }
        Matcher matcher2 = f7340f.matcher(str);
        if (matcher2.matches()) {
            String strGroup4 = matcher2.group(1);
            strGroup4.getClass();
            return new f0(1, strGroup4, "", "");
        }
        throw H.b("Invalid WWW-Authenticate header " + str, null);
    }

    public static a0 f(B b5) {
        p000a.a.i(b5.f7344c.b("CSeq") != null);
        F f3 = new F(4);
        Object[] objArr = {g(b5.f7343b), b5.f7342a, "RTSP/1.0"};
        String str = X.G.f2730a;
        f3.b(String.format(Locale.US, "%s %s %s", objArr));
        J j4 = b5.f7344c.f7456a;
        p0 it = j4.n.keySet().iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            I iG = j4.g(str2);
            for (int i4 = 0; i4 < iG.size(); i4++) {
                f3.b(String.format(Locale.US, "%s: %s", str2, iG.get(i4)));
            }
        }
        f3.b("");
        f3.b(b5.d);
        return f3.f();
    }

    public static String g(int i4) {
        switch (i4) {
            case 1:
                return "ANNOUNCE";
            case 2:
                return "DESCRIBE";
            case 3:
                return "GET_PARAMETER";
            case 4:
                return "OPTIONS";
            case j.STRING_FIELD_NUMBER /* 5 */:
                return "PAUSE";
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                return "PLAY";
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                return "PLAY_NOTIFY";
            case 8:
                return "RECORD";
            case 9:
                return "REDIRECT";
            case 10:
                return "SETUP";
            case 11:
                return "SET_PARAMETER";
            case 12:
                return "TEARDOWN";
            default:
                throw new IllegalStateException();
        }
    }
}
