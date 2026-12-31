package p008b2;

import H.f;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p017d2.j;
import p026f2.a;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {
    public static final Parcelable.Creator<c> CREATOR = new f(3);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f4334k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4335l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f4336m;

    public c(long j4, String str) {
        this.f4334k = str;
        this.f4336m = j4;
        this.f4335l = -1;
    }

    public final long a() {
        long j4 = this.f4336m;
        return j4 == -1 ? this.f4335l : j4;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            String str = this.f4334k;
            if (((str != null && str.equals(cVar.f4334k)) || (str == null && cVar.f4334k == null)) && a() == cVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4334k, Long.valueOf(a())});
    }

    public final String toString() {
        j jVar = new j(this);
        jVar.f0(this.f4334k, "name");
        jVar.f0(Long.valueOf(a()), "version");
        return jVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.a0(parcel, 1, this.f4334k);
        k2.a.g0(parcel, 2, 4);
        parcel.writeInt(this.f4335l);
        long jA = a();
        k2.a.g0(parcel, 3, 8);
        parcel.writeLong(jA);
        k2.a.f0(parcel, iD0);
    }

    public c(long j4, String str, int i4) {
        this.f4334k = str;
        this.f4335l = i4;
        this.f4336m = j4;
    }
}
