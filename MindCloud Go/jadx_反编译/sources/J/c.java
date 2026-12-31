package J;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements Parcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Parcelable f631k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f630l = new a();
    public static final Parcelable.Creator<c> CREATOR = new b(0);

    public c() {
        this.f631k = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeParcelable(this.f631k, i4);
    }

    public c(Parcelable parcelable) {
        if (parcelable != null) {
            this.f631k = parcelable == f630l ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public c(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f631k = parcelable == null ? f630l : parcelable;
    }
}
