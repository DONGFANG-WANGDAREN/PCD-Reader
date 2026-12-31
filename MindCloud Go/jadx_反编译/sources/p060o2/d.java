package p060o2;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import d4.a;
import p052m2.b;
import p069q2.e;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7756c;
    public final /* synthetic */ p084t2.d d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(int i4, p084t2.d dVar) {
        super("com.google.android.gms.location.internal.ISettingsCallbacks", 2);
        this.f7756c = i4;
        switch (i4) {
            case 1:
                this.d = dVar;
                super("com.google.android.gms.location.internal.ILocationStatusCallback", 2);
                break;
            default:
                this.d = dVar;
                break;
        }
    }

    @Override // p052m2.b
    public final boolean h(Parcel parcel, int i4) {
        switch (this.f7756c) {
            case 0:
                if (i4 != 1) {
                    return false;
                }
                e eVar = (e) b.a(parcel, e.CREATOR);
                b.c(parcel);
                Status status = eVar.f8030k;
                p069q2.d dVar = new p069q2.d();
                dVar.f8029a = eVar;
                a.N(status, dVar, this.d);
                return true;
            default:
                if (i4 != 1) {
                    return false;
                }
                Status status2 = (Status) b.a(parcel, Status.CREATOR);
                Location location = (Location) b.a(parcel, Location.CREATOR);
                b.c(parcel);
                a.N(status2, location, this.d);
                return true;
        }
    }
}
