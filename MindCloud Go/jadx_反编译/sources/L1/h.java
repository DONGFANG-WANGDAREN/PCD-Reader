package L1;

import android.app.Activity;
import android.content.Context;
import android.location.LocationManager;

/* JADX INFO: loaded from: classes.dex */
public interface h {
    static boolean b(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }

    boolean a(int i4, int i5);

    void c(J1.f fVar, J1.f fVar2);

    void d();

    void e(C1.l lVar);

    void f(Activity activity, o oVar, K1.a aVar);
}
