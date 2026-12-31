package p060o2;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import p030g3.n;
import p032h0.f;
import p052m2.b;
import p069q2.l;

/* JADX INFO: loaded from: classes.dex */
public final class g extends b implements l {
    public static final /* synthetic */ int d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f7759c;

    public g(f fVar) {
        super("com.google.android.gms.location.ILocationCallback", 2);
        this.f7759c = fVar;
    }

    @Override // p052m2.b
    public final boolean h(Parcel parcel, int i4) {
        f fVar = this.f7759c;
        if (i4 == 1) {
            LocationResult locationResult = (LocationResult) b.a(parcel, LocationResult.CREATOR);
            b.c(parcel);
            fVar.e().a(new n(21, locationResult));
            return true;
        }
        if (i4 != 2) {
            if (i4 != 3) {
                return false;
            }
            i();
            return true;
        }
        LocationAvailability locationAvailability = (LocationAvailability) b.a(parcel, LocationAvailability.CREATOR);
        b.c(parcel);
        fVar.e().a(new n(22, locationAvailability));
        return true;
    }

    public final void i() {
        this.f7759c.e().a(new n(23, this));
    }
}
