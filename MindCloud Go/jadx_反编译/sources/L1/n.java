package L1;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.location.OnNmeaMessageListener;
import android.os.Bundle;
import android.os.Handler;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocationManager f948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f949c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f951f;
    public double g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f952h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Calendar f953i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f954j = false;
    public final l d = new OnNmeaMessageListener() { // from class: L1.l
        @Override // android.location.OnNmeaMessageListener
        public final void onNmeaMessage(String str, long j4) {
            n nVar = this.f945a;
            nVar.getClass();
            if (str.trim().matches("^\\$..GGA.*$")) {
                nVar.f951f = str;
                nVar.f953i = Calendar.getInstance();
            }
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f950e = new m(this);

    /* JADX WARN: Type inference failed for: r2v3, types: [L1.l] */
    public n(Context context, j jVar) {
        this.f947a = context;
        this.f949c = jVar;
        this.f948b = (LocationManager) context.getSystemService("location");
    }

    public final void a(Location location) {
        j jVar;
        if (location == null) {
            return;
        }
        if (location.getExtras() == null) {
            location.setExtras(Bundle.EMPTY);
        }
        location.getExtras().putDouble("geolocator_mslSatelliteCount", this.g);
        location.getExtras().putDouble("geolocator_mslSatellitesUsedInFix", this.f952h);
        if (this.f951f == null || (jVar = this.f949c) == null || !this.f954j) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.add(13, -5);
        Calendar calendar2 = this.f953i;
        if ((calendar2 == null || !calendar2.before(calendar)) && jVar.d) {
            String[] strArrSplit = this.f951f.split(",");
            String str = strArrSplit[0];
            if (!this.f951f.trim().matches("^\\$..GGA.*$") || strArrSplit.length <= 9 || strArrSplit[9].isEmpty()) {
                return;
            }
            double d = Double.parseDouble(strArrSplit[9]);
            if (location.getExtras() == null) {
                location.setExtras(Bundle.EMPTY);
            }
            location.getExtras().putDouble("geolocator_mslAltitude", d);
        }
    }

    public final void b() {
        LocationManager locationManager;
        if (this.f954j || this.f949c == null || (locationManager = this.f948b) == null || this.f947a.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
            return;
        }
        locationManager.addNmeaListener(this.d, (Handler) null);
        locationManager.registerGnssStatusCallback(this.f950e, (Handler) null);
        this.f954j = true;
    }
}
