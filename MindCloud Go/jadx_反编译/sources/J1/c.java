package J1;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.baseflow.geolocator.GeolocatorLocationService;
import p042k.W0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements ServiceConnection {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ d f638k;

    public c(d dVar) {
        this.f638k = dVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder instanceof b) {
            GeolocatorLocationService geolocatorLocationService = ((b) iBinder).f637b;
            d dVar = this.f638k;
            dVar.n = geolocatorLocationService;
            geolocatorLocationService.f4562p = dVar.f640l;
            geolocatorLocationService.f4560m++;
            Log.d("FlutterGeolocator", "Flutter engine connected. Connected engine count " + geolocatorLocationService.f4560m);
            W0 w4 = dVar.f643p;
            if (w4 != null) {
                w4.f7006o = geolocatorLocationService;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        d dVar = this.f638k;
        GeolocatorLocationService geolocatorLocationService = dVar.n;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.f4561o = null;
            dVar.n = null;
        }
    }
}
