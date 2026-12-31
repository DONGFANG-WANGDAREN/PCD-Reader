package p069q2;

import H.f;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p026f2.a;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {
    public static final Parcelable.Creator<c> CREATOR = new f(27);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f8026k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f8027l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f8028m;

    public c(ArrayList arrayList, boolean z4, boolean z5) {
        this.f8026k = arrayList;
        this.f8027l = z4;
        this.f8028m = z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.c0(parcel, 1, Collections.unmodifiableList(this.f8026k));
        k2.a.g0(parcel, 2, 4);
        parcel.writeInt(this.f8027l ? 1 : 0);
        k2.a.g0(parcel, 3, 4);
        parcel.writeInt(this.f8028m ? 1 : 0);
        k2.a.f0(parcel, iD0);
    }
}
