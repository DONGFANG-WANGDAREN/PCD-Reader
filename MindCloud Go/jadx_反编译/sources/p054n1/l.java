package p054n1;

import H.f;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Parcelable {
    public static final Parcelable.Creator<l> CREATOR = new f(15);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7574k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7575l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7576m;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f7574k);
        parcel.writeInt(this.f7575l);
        parcel.writeInt(this.f7576m ? 1 : 0);
    }
}
