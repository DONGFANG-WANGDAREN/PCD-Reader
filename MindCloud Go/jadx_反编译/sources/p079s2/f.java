package p079s2;

import android.os.Parcel;
import android.os.Parcelable;
import p021e2.o;
import p026f2.a;
import p069q2.i;

/* JADX INFO: loaded from: classes.dex */
public final class f extends a {
    public static final Parcelable.Creator<f> CREATOR = new i(4);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8489k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p008b2.a f8490l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final o f8491m;

    public f(int i4, p008b2.a aVar, o oVar) {
        this.f8489k = i4;
        this.f8490l = aVar;
        this.f8491m = oVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(this.f8489k);
        k2.a.Z(parcel, 2, this.f8490l, i4);
        k2.a.Z(parcel, 3, this.f8491m, i4);
        k2.a.f0(parcel, iD0);
    }
}
