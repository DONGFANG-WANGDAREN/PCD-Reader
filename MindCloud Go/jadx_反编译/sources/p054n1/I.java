package p054n1;

import H.f;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class I implements Parcelable {
    public static final Parcelable.Creator<I> CREATOR = new f(17);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7520k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7521l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7522m;
    public int[] n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7523o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int[] f7524p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f7525q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f7526r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f7527s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f7528t;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f7520k);
        parcel.writeInt(this.f7521l);
        parcel.writeInt(this.f7522m);
        if (this.f7522m > 0) {
            parcel.writeIntArray(this.n);
        }
        parcel.writeInt(this.f7523o);
        if (this.f7523o > 0) {
            parcel.writeIntArray(this.f7524p);
        }
        parcel.writeInt(this.f7526r ? 1 : 0);
        parcel.writeInt(this.f7527s ? 1 : 0);
        parcel.writeInt(this.f7528t ? 1 : 0);
        parcel.writeList(this.f7525q);
    }
}
