package p021e2;

import H.f;
import android.os.Parcel;
import android.os.Parcelable;
import p026f2.a;

/* JADX INFO: loaded from: classes.dex */
public final class i extends a {
    public static final Parcelable.Creator<i> CREATOR = new f(11);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5187k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f5188l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f5189m;
    public final int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f5190o;

    public i(int i4, boolean z4, boolean z5, int i5, int i6) {
        this.f5187k = i4;
        this.f5188l = z4;
        this.f5189m = z5;
        this.n = i5;
        this.f5190o = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(this.f5187k);
        k2.a.g0(parcel, 2, 4);
        parcel.writeInt(this.f5188l ? 1 : 0);
        k2.a.g0(parcel, 3, 4);
        parcel.writeInt(this.f5189m ? 1 : 0);
        k2.a.g0(parcel, 4, 4);
        parcel.writeInt(this.n);
        k2.a.g0(parcel, 5, 4);
        parcel.writeInt(this.f5190o);
        k2.a.f0(parcel, iD0);
    }
}
