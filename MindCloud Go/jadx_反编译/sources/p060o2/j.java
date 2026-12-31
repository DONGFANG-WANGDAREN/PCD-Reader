package p060o2;

import H.f;
import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p026f2.a;

/* JADX INFO: loaded from: classes.dex */
public final class j extends a {
    public static final Parcelable.Creator<j> CREATOR = new f(18);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f7768k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final IBinder f7769l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final IBinder f7770m;
    public final PendingIntent n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f7771o;

    public j(int i4, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, String str) {
        this.f7768k = i4;
        this.f7769l = iBinder;
        this.f7770m = iBinder2;
        this.n = pendingIntent;
        this.f7771o = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(this.f7768k);
        k2.a.X(parcel, 2, this.f7769l);
        k2.a.X(parcel, 3, this.f7770m);
        k2.a.Z(parcel, 4, this.n, i4);
        k2.a.a0(parcel, 6, this.f7771o);
        k2.a.f0(parcel, iD0);
    }
}
