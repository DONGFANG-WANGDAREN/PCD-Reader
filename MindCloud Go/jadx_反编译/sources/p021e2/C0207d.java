package p021e2;

import H.f;
import android.os.Parcel;
import android.os.Parcelable;
import p026f2.a;

/* JADX INFO: renamed from: e2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0207d extends a {
    public static final Parcelable.Creator<C0207d> CREATOR = new f(13);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f5159k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f5160l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f5161m;
    public final int[] n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f5162o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int[] f5163p;

    public C0207d(i iVar, boolean z4, boolean z5, int[] iArr, int i4, int[] iArr2) {
        this.f5159k = iVar;
        this.f5160l = z4;
        this.f5161m = z5;
        this.n = iArr;
        this.f5162o = i4;
        this.f5163p = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.Z(parcel, 1, this.f5159k, i4);
        k2.a.g0(parcel, 2, 4);
        parcel.writeInt(this.f5160l ? 1 : 0);
        k2.a.g0(parcel, 3, 4);
        parcel.writeInt(this.f5161m ? 1 : 0);
        int[] iArr = this.n;
        if (iArr != null) {
            int iD1 = k2.a.d0(parcel, 4);
            parcel.writeIntArray(iArr);
            k2.a.f0(parcel, iD1);
        }
        k2.a.g0(parcel, 5, 4);
        parcel.writeInt(this.f5162o);
        int[] iArr2 = this.f5163p;
        if (iArr2 != null) {
            int iD2 = k2.a.d0(parcel, 6);
            parcel.writeIntArray(iArr2);
            k2.a.f0(parcel, iD2);
        }
        k2.a.f0(parcel, iD0);
    }
}
