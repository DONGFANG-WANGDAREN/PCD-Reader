package p069q2;

import H.f;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import p026f2.a;

/* JADX INFO: loaded from: classes.dex */
public final class e extends a {
    public static final Parcelable.Creator<e> CREATOR = new f(28);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Status f8030k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f f8031l;

    public e(Status status, f fVar) {
        this.f8030k = status;
        this.f8031l = fVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.Z(parcel, 1, this.f8030k, i4);
        k2.a.Z(parcel, 2, this.f8031l, i4);
        k2.a.f0(parcel, iD0);
    }
}
