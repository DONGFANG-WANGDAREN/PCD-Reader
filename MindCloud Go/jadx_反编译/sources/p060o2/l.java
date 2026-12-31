package p060o2;

import H.f;
import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import p026f2.a;
import p069q2.k;
import p069q2.m;
import p069q2.n;
import p069q2.o;

/* JADX INFO: loaded from: classes.dex */
public final class l extends a {
    public static final Parcelable.Creator<l> CREATOR = new f(20);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f7773k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k f7774l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final o f7775m;
    public final p069q2.l n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final PendingIntent f7776o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final v f7777p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f7778q;

    public l(int i4, k kVar, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        o mVar;
        p069q2.l kVar2;
        this.f7773k = i4;
        this.f7774l = kVar;
        v tVar = null;
        if (iBinder != null) {
            int i5 = n.f8044c;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
            mVar = iInterfaceQueryLocalInterface instanceof o ? (o) iInterfaceQueryLocalInterface : new m(iBinder, "com.google.android.gms.location.ILocationListener", 1);
        } else {
            mVar = null;
        }
        this.f7775m = mVar;
        this.f7776o = pendingIntent;
        if (iBinder2 != null) {
            int i6 = g.d;
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
            kVar2 = iInterfaceQueryLocalInterface2 instanceof p069q2.l ? (p069q2.l) iInterfaceQueryLocalInterface2 : new k(iBinder2, "com.google.android.gms.location.ILocationCallback", 1);
        } else {
            kVar2 = null;
        }
        this.n = kVar2;
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface3 = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            tVar = iInterfaceQueryLocalInterface3 instanceof v ? (v) iInterfaceQueryLocalInterface3 : new t(iBinder3, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", 1);
        }
        this.f7777p = tVar;
        this.f7778q = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(this.f7773k);
        k2.a.Z(parcel, 2, this.f7774l, i4);
        IInterface iInterface = this.f7775m;
        k2.a.X(parcel, 3, iInterface == null ? null : ((p052m2.a) iInterface).f7330c);
        k2.a.Z(parcel, 4, this.f7776o, i4);
        p069q2.l lVar = this.n;
        k2.a.X(parcel, 5, lVar == null ? null : lVar.asBinder());
        v vVar = this.f7777p;
        k2.a.X(parcel, 6, vVar != null ? vVar.asBinder() : null);
        k2.a.a0(parcel, 8, this.f7778q);
        k2.a.f0(parcel, iD0);
    }
}
