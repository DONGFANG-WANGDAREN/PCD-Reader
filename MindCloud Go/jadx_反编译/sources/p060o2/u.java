package p060o2;

import android.os.Parcel;
import p052m2.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class u extends b implements v {
    public u() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", 2);
    }

    @Override // p052m2.b
    public final boolean h(Parcel parcel, int i4) {
        if (i4 != 1) {
            if (i4 != 2) {
                return false;
            }
            e();
            return true;
        }
        s sVar = (s) b.a(parcel, s.CREATOR);
        b.c(parcel);
        c(sVar);
        return true;
    }
}
