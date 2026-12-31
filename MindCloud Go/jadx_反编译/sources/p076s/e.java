package p076s;

import A.d;
import L1.i;
import android.app.Notification;
import android.location.Location;
import android.location.LocationManager;
import android.location.LocationRequest;
import p103z.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static boolean a(Location location) {
        return location.isMock();
    }

    public static void b(LocationManager locationManager, String str, LocationRequest locationRequest, d dVar, i iVar) {
        locationManager.requestLocationUpdates(str, locationRequest, dVar, iVar);
    }

    public static void c(Notification.Action.Builder builder) {
        builder.setAuthenticationRequired(false);
    }

    public static LocationRequest d(b bVar) {
        long j4 = bVar.f9273b;
        LocationRequest.Builder quality = new LocationRequest.Builder(j4).setQuality(bVar.f9272a);
        long j5 = bVar.f9274c;
        if (j5 != -1) {
            j4 = j5;
        }
        return quality.setMinUpdateIntervalMillis(j4).setDurationMillis(Long.MAX_VALUE).setMaxUpdates(Integer.MAX_VALUE).setMinUpdateDistanceMeters(bVar.d).setMaxUpdateDelayMillis(0L).build();
    }
}
