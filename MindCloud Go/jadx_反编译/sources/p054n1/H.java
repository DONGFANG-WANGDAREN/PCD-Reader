package p054n1;

import H.f;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class H implements Parcelable {
    public static final Parcelable.Creator<H> CREATOR = new f(16);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7517k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7518l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f7519m;
    public boolean n;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f7517k + ", mGapDir=" + this.f7518l + ", mHasUnwantedGapAfter=" + this.n + ", mGapPerSpan=" + Arrays.toString(this.f7519m) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f7517k);
        parcel.writeInt(this.f7518l);
        parcel.writeInt(this.n ? 1 : 0);
        int[] iArr = this.f7519m;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f7519m);
        }
    }
}
