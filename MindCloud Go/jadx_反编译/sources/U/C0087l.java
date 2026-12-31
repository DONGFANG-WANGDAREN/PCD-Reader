package U;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: renamed from: U.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0087l implements Comparator, Parcelable {
    public static final Parcelable.Creator<C0087l> CREATOR = new C0085j(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0086k[] f2201k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2202l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f2203m;
    public final int n;

    public C0087l(String str, ArrayList arrayList) {
        this(str, false, (C0086k[]) arrayList.toArray(new C0086k[0]));
    }

    public final C0087l a(String str) {
        return Objects.equals(this.f2203m, str) ? this : new C0087l(str, false, this.f2201k);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C0086k c0086k = (C0086k) obj;
        C0086k c0086k2 = (C0086k) obj2;
        UUID uuid = AbstractC0081f.f2183a;
        if (uuid.equals(c0086k.f2198l)) {
            return uuid.equals(c0086k2.f2198l) ? 0 : 1;
        }
        return c0086k.f2198l.compareTo(c0086k2.f2198l);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0087l.class == obj.getClass()) {
            C0087l c0087l = (C0087l) obj;
            if (Objects.equals(this.f2203m, c0087l.f2203m) && Arrays.equals(this.f2201k, c0087l.f2201k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f2202l == 0) {
            String str = this.f2203m;
            this.f2202l = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f2201k);
        }
        return this.f2202l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f2203m);
        parcel.writeTypedArray(this.f2201k, 0);
    }

    public C0087l(C0086k... c0086kArr) {
        this(null, true, c0086kArr);
    }

    public C0087l(String str, boolean z4, C0086k... c0086kArr) {
        this.f2203m = str;
        c0086kArr = z4 ? (C0086k[]) c0086kArr.clone() : c0086kArr;
        this.f2201k = c0086kArr;
        this.n = c0086kArr.length;
        Arrays.sort(c0086kArr, this);
    }

    public C0087l(Parcel parcel) {
        this.f2203m = parcel.readString();
        C0086k[] c0086kArr = (C0086k[]) parcel.createTypedArray(C0086k.CREATOR);
        String str = X.G.f2730a;
        this.f2201k = c0086kArr;
        this.n = c0086kArr.length;
    }
}
