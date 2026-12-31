package u1;

import E.AbstractC0004e;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.webkit.WebView;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class i extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8651e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(String str, int i4, String str2) {
        super(str, 2, str2);
        this.f8651e = i4;
    }

    @Override // u1.c
    public final boolean b() {
        PackageInfo packageInfoA;
        switch (this.f8651e) {
            case 0:
                if (!super.b()) {
                    return false;
                }
                int i4 = p083t1.a.f8524a;
                if (Build.VERSION.SDK_INT < 26) {
                    try {
                        packageInfoA = p083t1.a.a();
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                        packageInfoA = null;
                    }
                    break;
                } else {
                    packageInfoA = WebView.getCurrentWebViewPackage();
                }
                if (packageInfoA == null) {
                    return false;
                }
                return (Build.VERSION.SDK_INT >= 28 ? AbstractC0004e.b(packageInfoA) : (long) packageInfoA.versionCode) >= 636700000;
            case 1:
                if (!super.b() || !V.i.u("MULTI_PROCESS")) {
                    return false;
                }
                int i5 = p083t1.a.f8524a;
                if (j.f8652a.b()) {
                    return l.f8655a.getStatics().isMultiProcessEnabled();
                }
                throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
            default:
                if (V.i.u("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
