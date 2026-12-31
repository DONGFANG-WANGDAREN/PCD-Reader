package A;

import K3.i;
import android.os.Build;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f0a = 0;

    static {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            b.b(30);
        }
        if (i4 >= 30) {
            b.b(31);
        }
        if (i4 >= 30) {
            b.b(33);
        }
        if (i4 >= 30) {
            b.b(1000000);
        }
    }

    public static final boolean a() {
        Integer num = 0;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 33) {
            return true;
        }
        if (i4 >= 32) {
            String str = Build.VERSION.CODENAME;
            i.d(str, "CODENAME");
            if (!"REL".equals(str)) {
                Locale locale = Locale.ROOT;
                String upperCase = str.toUpperCase(locale);
                i.d(upperCase, "toUpperCase(...)");
                Integer num2 = upperCase.equals("BAKLAVA") ? num : null;
                String upperCase2 = "Tiramisu".toUpperCase(locale);
                i.d(upperCase2, "toUpperCase(...)");
                num = upperCase2.equals("BAKLAVA") ? 0 : null;
                if (num2 == null || num == null) {
                    if (num2 == null && num == null) {
                        String upperCase3 = str.toUpperCase(locale);
                        i.d(upperCase3, "toUpperCase(...)");
                        String upperCase4 = "Tiramisu".toUpperCase(locale);
                        i.d(upperCase4, "toUpperCase(...)");
                        if (upperCase3.compareTo(upperCase4) >= 0) {
                            return true;
                        }
                    } else if (num2 != null) {
                        return true;
                    }
                } else if (num2.intValue() >= num.intValue()) {
                    return true;
                }
            }
        }
        return false;
    }
}
