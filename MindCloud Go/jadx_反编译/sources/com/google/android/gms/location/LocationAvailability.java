package com.google.android.gms.location;

import H.f;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import p026f2.a;
import p069q2.h;

/* JADX INFO: loaded from: classes.dex */
public final class LocationAvailability extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new f(24);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4606k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4607l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f4608m;
    public final int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final h[] f4609o;

    public LocationAvailability(int i4, int i5, int i6, long j4, h[] hVarArr) {
        this.n = i4 < 1000 ? 0 : 1000;
        this.f4606k = i5;
        this.f4607l = i6;
        this.f4608m = j4;
        this.f4609o = hVarArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f4606k == locationAvailability.f4606k && this.f4607l == locationAvailability.f4607l && this.f4608m == locationAvailability.f4608m && this.n == locationAvailability.n && Arrays.equals(this.f4609o, locationAvailability.f4609o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.n)});
    }

    public final String toString() {
        boolean z4 = this.n < 1000;
        StringBuilder sb = new StringBuilder(String.valueOf(z4).length() + 22);
        sb.append("LocationAvailability[");
        sb.append(z4);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(this.f4606k);
        k2.a.g0(parcel, 2, 4);
        parcel.writeInt(this.f4607l);
        k2.a.g0(parcel, 3, 8);
        parcel.writeLong(this.f4608m);
        k2.a.g0(parcel, 4, 4);
        int i5 = this.n;
        parcel.writeInt(i5);
        k2.a.b0(parcel, 5, this.f4609o, i4);
        int i6 = i5 >= 1000 ? 0 : 1;
        k2.a.g0(parcel, 6, 4);
        parcel.writeInt(i6);
        k2.a.f0(parcel, iD0);
    }
}
