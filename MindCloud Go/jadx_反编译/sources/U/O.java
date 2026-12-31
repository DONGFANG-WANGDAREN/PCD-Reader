package U;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class O implements Comparable, Parcelable {
    public static final Parcelable.Creator<O> CREATOR = new C0085j(2);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f2093k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f2094l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f2095m;

    static {
        X.G.G(0);
        X.G.G(1);
        X.G.G(2);
    }

    public O() {
        this.f2093k = -1;
        this.f2094l = -1;
        this.f2095m = -1;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        O o4 = (O) obj;
        int i4 = this.f2093k - o4.f2093k;
        if (i4 != 0) {
            return i4;
        }
        int i5 = this.f2094l - o4.f2094l;
        return i5 == 0 ? this.f2095m - o4.f2095m : i5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && O.class == obj.getClass()) {
            O o4 = (O) obj;
            if (this.f2093k == o4.f2093k && this.f2094l == o4.f2094l && this.f2095m == o4.f2095m) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f2093k * 31) + this.f2094l) * 31) + this.f2095m;
    }

    public final String toString() {
        return this.f2093k + "." + this.f2094l + "." + this.f2095m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f2093k);
        parcel.writeInt(this.f2094l);
        parcel.writeInt(this.f2095m);
    }

    public O(Parcel parcel) {
        this.f2093k = parcel.readInt();
        this.f2094l = parcel.readInt();
        this.f2095m = parcel.readInt();
    }
}
