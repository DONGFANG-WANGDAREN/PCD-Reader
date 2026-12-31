package p069q2;

import H.f;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p021e2.s;
import p060o2.i;
import p060o2.m;

/* JADX INFO: loaded from: classes.dex */
public final class a extends p026f2.a {
    public static final Parcelable.Creator<a> CREATOR = new f(23);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f8022k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f8023l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f8024m;
    public final i n;

    public a(long j4, int i4, boolean z4, i iVar) {
        this.f8022k = j4;
        this.f8023l = i4;
        this.f8024m = z4;
        this.n = iVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f8022k == aVar.f8022k && this.f8023l == aVar.f8023l && this.f8024m == aVar.f8024m && s.f(this.n, aVar.n);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f8022k), Integer.valueOf(this.f8023l), Boolean.valueOf(this.f8024m)});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("LastLocationRequest[");
        long j4 = this.f8022k;
        if (j4 != Long.MAX_VALUE) {
            sb.append("maxAge=");
            m.a(j4, sb);
        }
        int i4 = this.f8023l;
        if (i4 != 0) {
            sb.append(", ");
            if (i4 == 0) {
                str = "GRANULARITY_PERMISSION_LEVEL";
            } else if (i4 == 1) {
                str = "GRANULARITY_COARSE";
            } else {
                if (i4 != 2) {
                    throw new IllegalArgumentException();
                }
                str = "GRANULARITY_FINE";
            }
            sb.append(str);
        }
        if (this.f8024m) {
            sb.append(", bypass");
        }
        i iVar = this.n;
        if (iVar != null) {
            sb.append(", impersonation=");
            sb.append(iVar);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.g0(parcel, 1, 8);
        parcel.writeLong(this.f8022k);
        k2.a.g0(parcel, 2, 4);
        parcel.writeInt(this.f8023l);
        k2.a.g0(parcel, 3, 4);
        parcel.writeInt(this.f8024m ? 1 : 0);
        k2.a.Z(parcel, 5, this.n, i4);
        k2.a.f0(parcel, iD0);
    }
}
