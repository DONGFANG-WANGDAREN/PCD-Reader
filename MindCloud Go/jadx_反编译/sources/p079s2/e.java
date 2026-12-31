package p079s2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p026f2.a;
import p069q2.i;

/* JADX INFO: loaded from: classes.dex */
public final class e extends a {
    public static final Parcelable.Creator<e> CREATOR = new i(3);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f8487k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f8488l;

    public e(String str, ArrayList arrayList) {
        this.f8487k = arrayList;
        this.f8488l = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        List<String> list = this.f8487k;
        if (list != null) {
            int iD1 = k2.a.d0(parcel, 1);
            parcel.writeStringList(list);
            k2.a.f0(parcel, iD1);
        }
        k2.a.a0(parcel, 2, this.f8488l);
        k2.a.f0(parcel, iD0);
    }
}
