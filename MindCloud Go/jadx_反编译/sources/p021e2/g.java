package p021e2;

import H.f;
import android.os.Parcel;
import android.os.Parcelable;
import p026f2.a;

/* JADX INFO: loaded from: classes.dex */
public final class g extends a {
    public static final Parcelable.Creator<g> CREATOR = new f(8);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5176k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5177l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f5178m;
    public final long n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f5179o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f5180p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f5181q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f5182r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f5183s;

    public g(int i4, int i5, int i6, long j4, long j5, String str, String str2, int i7, int i8) {
        this.f5176k = i4;
        this.f5177l = i5;
        this.f5178m = i6;
        this.n = j4;
        this.f5179o = j5;
        this.f5180p = str;
        this.f5181q = str2;
        this.f5182r = i7;
        this.f5183s = i8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(this.f5176k);
        k2.a.g0(parcel, 2, 4);
        parcel.writeInt(this.f5177l);
        k2.a.g0(parcel, 3, 4);
        parcel.writeInt(this.f5178m);
        k2.a.g0(parcel, 4, 8);
        parcel.writeLong(this.n);
        k2.a.g0(parcel, 5, 8);
        parcel.writeLong(this.f5179o);
        k2.a.a0(parcel, 6, this.f5180p);
        k2.a.a0(parcel, 7, this.f5181q);
        k2.a.g0(parcel, 8, 4);
        parcel.writeInt(this.f5182r);
        k2.a.g0(parcel, 9, 4);
        parcel.writeInt(this.f5183s);
        k2.a.f0(parcel, iD0);
    }
}
