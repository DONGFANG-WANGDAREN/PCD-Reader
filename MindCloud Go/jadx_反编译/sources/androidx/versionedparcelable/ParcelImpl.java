package androidx.versionedparcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import p069q2.i;
import p078s1.b;
import p078s1.c;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new i(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f3936k;

    public ParcelImpl(Parcel parcel) {
        this.f3936k = new b(parcel).g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        new b(parcel).i(this.f3936k);
    }
}
