package L1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;

/* JADX INFO: loaded from: classes.dex */
public final class k extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h3.g f943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f944b;

    public k(h3.g gVar) {
        this.f943a = gVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.location.PROVIDERS_CHANGED".equals(intent.getAction())) {
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            boolean zIsProviderEnabled = locationManager.isProviderEnabled("gps");
            boolean zIsProviderEnabled2 = locationManager.isProviderEnabled("network");
            h3.g gVar = this.f943a;
            if (zIsProviderEnabled || zIsProviderEnabled2) {
                int i4 = this.f944b;
                if (i4 == 0 || i4 == 1) {
                    this.f944b = 2;
                    gVar.c(1);
                    return;
                }
                return;
            }
            int i5 = this.f944b;
            if (i5 == 0 || i5 == 2) {
                this.f944b = 1;
                gVar.c(0);
            }
        }
    }
}
