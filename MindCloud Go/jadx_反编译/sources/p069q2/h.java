package p069q2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p026f2.a;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a {
    public static final Parcelable.Creator<h> CREATOR = new i(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8039k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f8040l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f8041m;
    public final long n;

    public h(int i4, int i5, long j4, long j5) {
        this.f8039k = i4;
        this.f8040l = i5;
        this.f8041m = j4;
        this.n = j5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f8039k == hVar.f8039k && this.f8040l == hVar.f8040l && this.f8041m == hVar.f8041m && this.n == hVar.n) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f8040l), Integer.valueOf(this.f8039k), Long.valueOf(this.n), Long.valueOf(this.f8041m)});
    }

    public final String toString() {
        int i4 = this.f8039k;
        int length = String.valueOf(i4).length();
        int i5 = this.f8040l;
        int length2 = String.valueOf(i5).length();
        long j4 = this.n;
        int length3 = String.valueOf(j4).length();
        long j5 = this.f8041m;
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 18 + length3 + 17 + String.valueOf(j5).length());
        sb.append("NetworkLocationStatus: Wifi status: ");
        sb.append(i4);
        sb.append(" Cell status: ");
        sb.append(i5);
        sb.append(" elapsed time NS: ");
        sb.append(j4);
        sb.append(" system time ms: ");
        sb.append(j5);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(this.f8039k);
        k2.a.g0(parcel, 2, 4);
        parcel.writeInt(this.f8040l);
        k2.a.g0(parcel, 3, 8);
        parcel.writeLong(this.f8041m);
        k2.a.g0(parcel, 4, 8);
        parcel.writeLong(this.n);
        k2.a.f0(parcel, iD0);
    }
}
