package p025f1;

import U.H;
import X.G;
import X.s;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f5354a = Pattern.compile("^NOTE([ \t].*)?$");

    public static boolean a(s sVar) {
        sVar.getClass();
        String strN = sVar.n(StandardCharsets.UTF_8);
        return strN != null && strN.startsWith("WEBVTT");
    }

    public static float b(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long c(String str) {
        String str2 = G.f2730a;
        String[] strArrSplit = str.split("\\.", 2);
        long j4 = 0;
        for (String str3 : strArrSplit[0].split(":", -1)) {
            j4 = (j4 * 60) + Long.parseLong(str3);
        }
        long j5 = j4 * 1000;
        if (strArrSplit.length == 2) {
            String strTrim = strArrSplit[1].trim();
            if (strTrim.length() != 3) {
                throw new IllegalArgumentException("Expected 3 decimal places, got: ".concat(strTrim));
            }
            j5 += Long.parseLong(strTrim);
        }
        return j5 * 1000;
    }

    public static void d(s sVar) throws H {
        int i4 = sVar.f2799b;
        if (a(sVar)) {
            return;
        }
        sVar.M(i4);
        throw H.a(null, "Expected WEBVTT. Got " + sVar.n(StandardCharsets.UTF_8));
    }
}
