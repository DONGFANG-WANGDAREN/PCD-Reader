package L1;

import android.location.GnssStatus;

/* JADX INFO: loaded from: classes.dex */
public final class m extends GnssStatus.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f946a;

    public m(n nVar) {
        this.f946a = nVar;
    }

    @Override // android.location.GnssStatus.Callback
    public final void onSatelliteStatusChanged(GnssStatus gnssStatus) {
        double satelliteCount = gnssStatus.getSatelliteCount();
        n nVar = this.f946a;
        nVar.g = satelliteCount;
        nVar.f952h = 0.0d;
        for (int i4 = 0; i4 < nVar.g; i4++) {
            if (gnssStatus.usedInFix(i4)) {
                nVar.f952h += 1.0d;
            }
        }
    }
}
