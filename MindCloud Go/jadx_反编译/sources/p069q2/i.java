package p069q2;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import d4.a;
import java.util.ArrayList;
import p021e2.o;
import p079s2.b;
import p079s2.e;
import p079s2.f;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8042a;

    public /* synthetic */ i(int i4) {
        this.f8042a = i4;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f8042a) {
            case 0:
                int iV = a.V(parcel);
                long jI = -1;
                long jI2 = -1;
                int iH = 1;
                int iH2 = 1;
                while (parcel.dataPosition() < iV) {
                    int i4 = parcel.readInt();
                    char c5 = (char) i4;
                    if (c5 == 1) {
                        iH = a.H(parcel, i4);
                    } else if (c5 == 2) {
                        iH2 = a.H(parcel, i4);
                    } else if (c5 == 3) {
                        jI = a.I(parcel, i4);
                    } else if (c5 != 4) {
                        a.R(parcel, i4);
                    } else {
                        jI2 = a.I(parcel, i4);
                    }
                }
                a.o(parcel, iV);
                return new h(iH, iH2, jI, jI2);
            case 1:
                return new ParcelImpl(parcel);
            case 2:
                int iV2 = a.V(parcel);
                Intent intent = null;
                int iH3 = 0;
                int iH4 = 0;
                while (parcel.dataPosition() < iV2) {
                    int i5 = parcel.readInt();
                    char c6 = (char) i5;
                    if (c6 == 1) {
                        iH3 = a.H(parcel, i5);
                    } else if (c6 == 2) {
                        iH4 = a.H(parcel, i5);
                    } else if (c6 != 3) {
                        a.R(parcel, i5);
                    } else {
                        intent = (Intent) a.e(parcel, i5, Intent.CREATOR);
                    }
                }
                a.o(parcel, iV2);
                return new b(iH3, iH4, intent);
            case 3:
                int iV3 = a.V(parcel);
                ArrayList<String> arrayList = null;
                String strF = null;
                while (parcel.dataPosition() < iV3) {
                    int i6 = parcel.readInt();
                    char c7 = (char) i6;
                    if (c7 == 1) {
                        int iJ = a.J(parcel, i6);
                        int iDataPosition = parcel.dataPosition();
                        if (iJ == 0) {
                            arrayList = null;
                        } else {
                            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                            parcel.setDataPosition(iDataPosition + iJ);
                            arrayList = arrayListCreateStringArrayList;
                        }
                    } else if (c7 != 2) {
                        a.R(parcel, i6);
                    } else {
                        strF = a.f(parcel, i6);
                    }
                }
                a.o(parcel, iV3);
                return new e(strF, arrayList);
            default:
                int iV4 = a.V(parcel);
                p008b2.a aVar = null;
                int iH5 = 0;
                o oVar = null;
                while (parcel.dataPosition() < iV4) {
                    int i7 = parcel.readInt();
                    char c8 = (char) i7;
                    if (c8 == 1) {
                        iH5 = a.H(parcel, i7);
                    } else if (c8 == 2) {
                        aVar = (p008b2.a) a.e(parcel, i7, p008b2.a.CREATOR);
                    } else if (c8 != 3) {
                        a.R(parcel, i7);
                    } else {
                        oVar = (o) a.e(parcel, i7, o.CREATOR);
                    }
                }
                a.o(parcel, iV4);
                return new f(iH5, aVar, oVar);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        switch (this.f8042a) {
            case 0:
                return new h[i4];
            case 1:
                return new ParcelImpl[i4];
            case 2:
                return new b[i4];
            case 3:
                return new e[i4];
            default:
                return new f[i4];
        }
    }
}
