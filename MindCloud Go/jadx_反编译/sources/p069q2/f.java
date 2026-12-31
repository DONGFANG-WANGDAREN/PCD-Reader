package p069q2;

import android.os.Parcel;
import android.os.Parcelable;
import p026f2.a;

/* JADX INFO: loaded from: classes.dex */
public final class f extends a {
    public static final Parcelable.Creator<f> CREATOR = new H.f(29);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f8032k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f8033l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f8034m;
    public final boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f8035o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f8036p;

    public f(boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.f8032k = z4;
        this.f8033l = z5;
        this.f8034m = z6;
        this.n = z7;
        this.f8035o = z8;
        this.f8036p = z9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(this.f8032k ? 1 : 0);
        k2.a.g0(parcel, 2, 4);
        parcel.writeInt(this.f8033l ? 1 : 0);
        k2.a.g0(parcel, 3, 4);
        parcel.writeInt(this.f8034m ? 1 : 0);
        k2.a.g0(parcel, 4, 4);
        parcel.writeInt(this.n ? 1 : 0);
        k2.a.g0(parcel, 5, 4);
        parcel.writeInt(this.f8035o ? 1 : 0);
        k2.a.g0(parcel, 6, 4);
        parcel.writeInt(this.f8036p ? 1 : 0);
        k2.a.f0(parcel, iD0);
    }
}
