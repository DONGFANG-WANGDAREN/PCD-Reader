package p021e2;

import H.f;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p026f2.a;

/* JADX INFO: loaded from: classes.dex */
public final class j extends a {
    public static final Parcelable.Creator<j> CREATOR = new f(7);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5191k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List f5192l;

    public j(int i4, List list) {
        this.f5191k = i4;
        this.f5192l = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(this.f5191k);
        k2.a.c0(parcel, 2, this.f5192l);
        k2.a.f0(parcel, iD0);
    }
}
