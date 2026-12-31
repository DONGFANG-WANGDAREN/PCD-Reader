package p021e2;

import H.f;
import android.os.Parcel;
import android.os.Parcelable;
import p026f2.a;

/* JADX INFO: renamed from: e2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0206c extends a {
    public static final Parcelable.Creator<C0206c> CREATOR = new f(6);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5157k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f5158l;

    public C0206c(int i4, String str) {
        this.f5157k = i4;
        this.f5158l = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0206c)) {
            return false;
        }
        C0206c c0206c = (C0206c) obj;
        return c0206c.f5157k == this.f5157k && s.f(c0206c.f5158l, this.f5158l);
    }

    public final int hashCode() {
        return this.f5157k;
    }

    public final String toString() {
        return this.f5157k + ":" + this.f5158l;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(this.f5157k);
        k2.a.a0(parcel, 2, this.f5158l);
        k2.a.f0(parcel, iD0);
    }
}
