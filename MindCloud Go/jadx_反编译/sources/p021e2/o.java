package p021e2;

import H.f;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import p026f2.a;

/* JADX INFO: loaded from: classes.dex */
public final class o extends a {
    public static final Parcelable.Creator<o> CREATOR = new f(10);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5202k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final IBinder f5203l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p008b2.a f5204m;
    public final boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f5205o;

    public o(int i4, IBinder iBinder, p008b2.a aVar, boolean z4, boolean z5) {
        this.f5202k = i4;
        this.f5203l = iBinder;
        this.f5204m = aVar;
        this.n = z4;
        this.f5205o = z5;
    }

    public final boolean equals(Object obj) {
        Object d;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (!this.f5204m.equals(oVar.f5204m)) {
            return false;
        }
        Object d5 = null;
        IBinder iBinder = this.f5203l;
        if (iBinder == null) {
            d = null;
        } else {
            int i4 = AbstractBinderC0204a.f5156c;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            d = iInterfaceQueryLocalInterface instanceof f ? (f) iInterfaceQueryLocalInterface : new D(iBinder);
        }
        IBinder iBinder2 = oVar.f5203l;
        if (iBinder2 != null) {
            int i5 = AbstractBinderC0204a.f5156c;
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            d5 = iInterfaceQueryLocalInterface2 instanceof f ? (f) iInterfaceQueryLocalInterface2 : new D(iBinder2);
        }
        return s.f(d, d5);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(this.f5202k);
        k2.a.X(parcel, 2, this.f5203l);
        k2.a.Z(parcel, 3, this.f5204m, i4);
        k2.a.g0(parcel, 4, 4);
        parcel.writeInt(this.n ? 1 : 0);
        k2.a.g0(parcel, 5, 4);
        parcel.writeInt(this.f5205o ? 1 : 0);
        k2.a.f0(parcel, iD0);
    }
}
