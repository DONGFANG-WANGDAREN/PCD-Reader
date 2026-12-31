package p060o2;

import H.f;
import T3.o;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import p026f2.a;

/* JADX INFO: loaded from: classes.dex */
public final class i extends a {
    public static final Parcelable.Creator<i> CREATOR = new f(21);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f7763k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f7764l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f7765m;
    public final String n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final q f7766o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final i f7767p;

    static {
        Process.myUid();
        Process.myPid();
    }

    public i(int i4, String str, String str2, String str3, ArrayList arrayList, i iVar) {
        K3.i.e(str, "packageName");
        if (iVar != null && iVar.f7767p != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f7763k = i4;
        this.f7764l = str;
        this.f7765m = str2;
        this.n = str3 == null ? iVar != null ? iVar.n : null : str3;
        Collection collection = arrayList;
        if (arrayList == null) {
            q qVar = iVar != null ? iVar.f7766o : null;
            collection = qVar;
            if (qVar == null) {
                o oVar = q.f7787l;
                r rVar = r.f7788o;
                K3.i.d(rVar, "of(...)");
                collection = rVar;
            }
        }
        o oVar2 = q.f7787l;
        Object[] array = collection.toArray();
        int length = array.length;
        for (int i5 = 0; i5 < length; i5++) {
            if (array[i5] == null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 9);
                sb.append("at index ");
                sb.append(i5);
                throw new NullPointerException(sb.toString());
            }
        }
        r rVar2 = length == 0 ? r.f7788o : new r(length, array);
        K3.i.d(rVar2, "copyOf(...)");
        this.f7766o = rVar2;
        this.f7767p = iVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f7763k == iVar.f7763k && K3.i.a(this.f7764l, iVar.f7764l) && K3.i.a(this.f7765m, iVar.f7765m) && K3.i.a(this.n, iVar.n) && K3.i.a(this.f7767p, iVar.f7767p) && K3.i.a(this.f7766o, iVar.f7766o);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7763k), this.f7764l, this.f7765m, this.n, this.f7767p});
    }

    public final String toString() {
        String str = this.f7764l;
        int length = str.length() + 18;
        String str2 = this.f7765m;
        StringBuilder sb = new StringBuilder(length + (str2 != null ? str2.length() : 0));
        sb.append(this.f7763k);
        sb.append("/");
        sb.append(str);
        if (str2 != null) {
            sb.append("[");
            if (o.i0(str2, str)) {
                sb.append((CharSequence) str2, str.length(), str2.length());
            } else {
                sb.append(str2);
            }
            sb.append("]");
        }
        String str3 = this.n;
        if (str3 != null) {
            sb.append("/");
            sb.append(Integer.toHexString(str3.hashCode()));
        }
        String string = sb.toString();
        K3.i.d(string, "toString(...)");
        return string;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        K3.i.e(parcel, "dest");
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(this.f7763k);
        k2.a.a0(parcel, 3, this.f7764l);
        k2.a.a0(parcel, 4, this.f7765m);
        k2.a.a0(parcel, 6, this.n);
        k2.a.Z(parcel, 7, this.f7767p, i4);
        k2.a.c0(parcel, 8, this.f7766o);
        k2.a.f0(parcel, iD0);
    }
}
