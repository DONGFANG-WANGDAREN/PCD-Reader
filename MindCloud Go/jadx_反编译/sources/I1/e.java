package I1;

import android.net.wifi.WifiManager;
import android.net.wifi.WifiManager$LocalOnlyHotspotCallback;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class e extends WifiManager$LocalOnlyHotspotCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M2.f f574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f575b;

    public e(j jVar, M2.f fVar) {
        this.f575b = jVar;
        this.f574a = fVar;
    }

    public final void onFailed(int i4) {
        super.onFailed(i4);
        WifiManager.LocalOnlyHotspotReservation localOnlyHotspotReservation = this.f575b.f596s;
        if (localOnlyHotspotReservation != null) {
            localOnlyHotspotReservation.close();
        }
        j jVar = this.f575b;
        jVar.f596s = null;
        jVar.f597t = T2.b.f1999o;
        Log.d(j.class.getSimpleName(), "LocalHotspot failed with code: " + String.valueOf(i4));
        this.f574a.c(Boolean.FALSE);
    }

    public final void onStarted(WifiManager.LocalOnlyHotspotReservation localOnlyHotspotReservation) {
        super.onStarted(localOnlyHotspotReservation);
        j jVar = this.f575b;
        jVar.f596s = localOnlyHotspotReservation;
        jVar.f597t = T2.b.n;
        this.f574a.c(Boolean.TRUE);
    }

    public final void onStopped() {
        super.onStopped();
        WifiManager.LocalOnlyHotspotReservation localOnlyHotspotReservation = this.f575b.f596s;
        if (localOnlyHotspotReservation != null) {
            localOnlyHotspotReservation.close();
        }
        j jVar = this.f575b;
        jVar.f596s = null;
        jVar.f597t = T2.b.f1997l;
        Log.d(j.class.getSimpleName(), "LocalHotspot Stopped.");
    }
}
