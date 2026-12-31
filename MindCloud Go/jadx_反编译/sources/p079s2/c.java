package p079s2;

import B.a;
import M.j;
import android.os.Parcel;
import p017d2.w;
import p052m2.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends b {
    @Override // p052m2.b
    public final boolean f(int i4, Parcel parcel, Parcel parcel2) {
        switch (i4) {
            case 3:
                p052m2.c.b(parcel);
                break;
            case 4:
                p052m2.c.b(parcel);
                break;
            case j.STRING_FIELD_NUMBER /* 5 */:
            default:
                return false;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                p052m2.c.b(parcel);
                break;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                p052m2.c.b(parcel);
                break;
            case 8:
                f fVar = (f) p052m2.c.a(parcel, f.CREATOR);
                p052m2.c.b(parcel);
                w wVar = (w) this;
                wVar.d.post(new a(wVar, fVar, 10, false));
                break;
            case 9:
                p052m2.c.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
