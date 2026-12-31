package U;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: U.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0085j implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2196a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f2196a) {
            case 0:
                return new C0087l(parcel);
            case 1:
                return new C0086k(parcel);
            default:
                return new O(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        switch (this.f2196a) {
            case 0:
                return new C0087l[i4];
            case 1:
                return new C0086k[i4];
            default:
                return new O[i4];
        }
    }
}
