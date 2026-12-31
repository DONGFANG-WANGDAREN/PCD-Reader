package u1;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.webkit.WebView;
import java.lang.reflect.InvocationTargetException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class h extends c {
    public final Pattern d;

    public h() {
        super("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
        this.d = Pattern.compile("\\A\\d+");
    }

    @Override // u1.c
    public final boolean a() {
        return Build.VERSION.SDK_INT >= 33;
    }

    @Override // u1.c
    public final boolean b() {
        int i4;
        PackageInfo packageInfoA;
        boolean zB = super.b();
        if (!zB || (i4 = Build.VERSION.SDK_INT) >= 29) {
            return zB;
        }
        int i5 = p083t1.a.f8524a;
        if (i4 >= 26) {
            packageInfoA = WebView.getCurrentWebViewPackage();
        } else {
            try {
                packageInfoA = p083t1.a.a();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                packageInfoA = null;
            }
        }
        if (packageInfoA != null) {
            Matcher matcher = this.d.matcher(packageInfoA.versionName);
            if (matcher.find() && Integer.parseInt(packageInfoA.versionName.substring(matcher.start(), matcher.end())) >= 105) {
                return true;
            }
        }
        return false;
    }
}
