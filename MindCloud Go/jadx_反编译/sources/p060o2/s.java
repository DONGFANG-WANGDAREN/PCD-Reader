package p060o2;

import H.f;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import p026f2.a;

/* JADX INFO: loaded from: classes.dex */
public final class s extends a {
    public static final Parcelable.Creator<s> CREATOR = new f(22);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Status f7790k;

    public s(Status status) {
        this.f7790k = status;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.Z(parcel, 1, this.f7790k, i4);
        k2.a.f0(parcel, iD0);
    }
}
