package J;

import android.os.Parcel;
import android.os.Parcelable;
import p042k.A0;
import p042k.R0;
import p054n1.A;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.ClassLoaderCreator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f629a;

    public /* synthetic */ b(int i4) {
        this.f629a = i4;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f629a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return c.f630l;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new A0(parcel, classLoader);
            case 2:
                return new R0(parcel, classLoader);
            default:
                return new A(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        switch (this.f629a) {
            case 0:
                return new c[i4];
            case 1:
                return new A0[i4];
            case 2:
                return new R0[i4];
            default:
                return new A[i4];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f629a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return c.f630l;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new A0(parcel, null);
            case 2:
                return new R0(parcel, null);
            default:
                return new A(parcel, null);
        }
    }
}
