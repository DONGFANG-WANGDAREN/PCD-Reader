package p021e2;

import H.f;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p008b2.c;
import p026f2.a;

/* JADX INFO: loaded from: classes.dex */
public final class y extends a {
    public static final Parcelable.Creator<y> CREATOR = new f(12);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Bundle f5220k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c[] f5221l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5222m;
    public C0207d n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        Bundle bundle = this.f5220k;
        if (bundle != null) {
            int iD1 = k2.a.d0(parcel, 1);
            parcel.writeBundle(bundle);
            k2.a.f0(parcel, iD1);
        }
        k2.a.b0(parcel, 2, this.f5221l, i4);
        int i5 = this.f5222m;
        k2.a.g0(parcel, 3, 4);
        parcel.writeInt(i5);
        k2.a.Z(parcel, 4, this.n, i4);
        k2.a.f0(parcel, iD0);
    }
}
