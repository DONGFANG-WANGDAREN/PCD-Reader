package J1;

import A2.j;
import L1.o;
import android.location.Location;
import com.baseflow.geolocator.GeolocatorLocationService;
import h3.g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements o, K1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f636b;

    public /* synthetic */ a(g gVar, int i4) {
        this.f635a = i4;
        this.f636b = gVar;
    }

    @Override // L1.o
    public void a(Location location) {
        int i4 = this.f635a;
        g gVar = this.f636b;
        switch (i4) {
            case 0:
                int i5 = GeolocatorLocationService.u;
                gVar.c(d4.a.U(location));
                break;
            default:
                gVar.c(d4.a.U(location));
                break;
        }
    }

    @Override // K1.a
    public void onError(int i4) {
        int i5 = this.f635a;
        g gVar = this.f636b;
        switch (i5) {
            case 1:
                int i6 = GeolocatorLocationService.u;
                gVar.b(j.e(i4), j.d(i4), null);
                break;
            default:
                gVar.b(j.e(i4), j.d(i4), null);
                break;
        }
    }
}
