package p079s2;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import p026f2.a;
import p069q2.i;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {
    public static final Parcelable.Creator<b> CREATOR = new i(2);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8484k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f8485l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Intent f8486m;

    public b(int i4, int i5, Intent intent) {
        this.f8484k = i4;
        this.f8485l = i5;
        this.f8486m = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(this.f8484k);
        k2.a.g0(parcel, 2, 4);
        parcel.writeInt(this.f8485l);
        k2.a.Z(parcel, 3, this.f8486m, i4);
        k2.a.f0(parcel, iD0);
    }
}
