package p053n0;

import U.H;
import X.G;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C f7345c = new C(0, -9223372036854775807L);
    public static final Pattern d = Pattern.compile("npt[:=]([.\\d]+|now)\\s?-\\s?([.\\d]+)?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7347b;

    public C(long j4, long j5) {
        this.f7346a = j4;
        this.f7347b = j5;
    }

    public static C a(String str) {
        long j4;
        Matcher matcher = d.matcher(str);
        boolean zMatches = matcher.matches();
        Pattern pattern = A.f7336a;
        if (!zMatches) {
            throw H.b(str, null);
        }
        String strGroup = matcher.group(1);
        if (strGroup == null) {
            throw H.b(str, null);
        }
        String str2 = G.f2730a;
        long j5 = strGroup.equals("now") ? 0L : (long) (Float.parseFloat(strGroup) * 1000.0f);
        String strGroup2 = matcher.group(2);
        if (strGroup2 != null) {
            try {
                j4 = (long) (Float.parseFloat(strGroup2) * 1000.0f);
                if (j4 < j5) {
                    throw H.b(str, null);
                }
            } catch (NumberFormatException e5) {
                throw H.b(strGroup2, e5);
            }
        } else {
            j4 = -9223372036854775807L;
        }
        return new C(j5, j4);
    }
}
