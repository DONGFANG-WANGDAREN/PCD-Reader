package H;

import M.j;
import android.accounts.Account;
import android.app.PendingIntent;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.util.ArrayList;
import java.util.List;
import p021e2.C0206c;
import p021e2.C0207d;
import p021e2.i;
import p021e2.n;
import p021e2.o;
import p021e2.y;
import p054n1.H;
import p054n1.I;
import p054n1.l;
import p060o2.k;
import p060o2.s;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f522a;

    public /* synthetic */ f(int i4) {
        this.f522a = i4;
    }

    public static void a(p021e2.e eVar, Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        int i5 = eVar.f5165k;
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(i5);
        int i6 = eVar.f5166l;
        k2.a.g0(parcel, 2, 4);
        parcel.writeInt(i6);
        int i7 = eVar.f5167m;
        k2.a.g0(parcel, 3, 4);
        parcel.writeInt(i7);
        k2.a.a0(parcel, 4, eVar.n);
        k2.a.X(parcel, 5, eVar.f5168o);
        k2.a.b0(parcel, 6, eVar.f5169p, i4);
        Bundle bundle = eVar.f5170q;
        if (bundle != null) {
            int iD1 = k2.a.d0(parcel, 7);
            parcel.writeBundle(bundle);
            k2.a.f0(parcel, iD1);
        }
        k2.a.Z(parcel, 8, eVar.f5171r, i4);
        k2.a.b0(parcel, 10, eVar.f5172s, i4);
        k2.a.b0(parcel, 11, eVar.f5173t, i4);
        boolean z4 = eVar.u;
        k2.a.g0(parcel, 12, 4);
        parcel.writeInt(z4 ? 1 : 0);
        int i8 = eVar.f5174v;
        k2.a.g0(parcel, 13, 4);
        parcel.writeInt(i8);
        boolean z5 = eVar.f5175w;
        k2.a.g0(parcel, 14, 4);
        parcel.writeInt(z5 ? 1 : 0);
        k2.a.a0(parcel, 15, eVar.x);
        k2.a.f0(parcel, iD0);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f522a) {
            case 0:
                g gVar = new g(parcel);
                gVar.f523k = parcel.readInt();
                return gVar;
            case 1:
                int iV = d4.a.V(parcel);
                String strF = null;
                String strF2 = null;
                String strF3 = null;
                String strF4 = null;
                Uri uri = null;
                String strF5 = null;
                String strF6 = null;
                ArrayList arrayListH = null;
                String strF7 = null;
                String strF8 = null;
                long jI = 0;
                int iH = 0;
                while (parcel.dataPosition() < iV) {
                    int i4 = parcel.readInt();
                    switch ((char) i4) {
                        case 1:
                            iH = d4.a.H(parcel, i4);
                            break;
                        case 2:
                            strF = d4.a.f(parcel, i4);
                            break;
                        case 3:
                            strF2 = d4.a.f(parcel, i4);
                            break;
                        case 4:
                            strF3 = d4.a.f(parcel, i4);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            strF4 = d4.a.f(parcel, i4);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            uri = (Uri) d4.a.e(parcel, i4, Uri.CREATOR);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            strF5 = d4.a.f(parcel, i4);
                            break;
                        case '\b':
                            jI = d4.a.I(parcel, i4);
                            break;
                        case '\t':
                            strF6 = d4.a.f(parcel, i4);
                            break;
                        case '\n':
                            arrayListH = d4.a.h(parcel, i4, Scope.CREATOR);
                            break;
                        case 11:
                            strF7 = d4.a.f(parcel, i4);
                            break;
                        case '\f':
                            strF8 = d4.a.f(parcel, i4);
                            break;
                        default:
                            d4.a.R(parcel, i4);
                            break;
                    }
                }
                d4.a.o(parcel, iV);
                return new GoogleSignInAccount(iH, strF, strF2, strF3, strF4, uri, strF5, jI, strF6, arrayListH, strF7, strF8);
            case 2:
                int iV2 = d4.a.V(parcel);
                PendingIntent pendingIntent = null;
                int iH2 = 0;
                int iH3 = 0;
                String strF9 = null;
                while (parcel.dataPosition() < iV2) {
                    int i5 = parcel.readInt();
                    char c5 = (char) i5;
                    if (c5 == 1) {
                        iH2 = d4.a.H(parcel, i5);
                    } else if (c5 == 2) {
                        iH3 = d4.a.H(parcel, i5);
                    } else if (c5 == 3) {
                        pendingIntent = (PendingIntent) d4.a.e(parcel, i5, PendingIntent.CREATOR);
                    } else if (c5 != 4) {
                        d4.a.R(parcel, i5);
                    } else {
                        strF9 = d4.a.f(parcel, i5);
                    }
                }
                d4.a.o(parcel, iV2);
                return new p008b2.a(iH2, iH3, pendingIntent, strF9);
            case 3:
                int iV3 = d4.a.V(parcel);
                long jI2 = -1;
                int iH4 = 0;
                String strF10 = null;
                while (parcel.dataPosition() < iV3) {
                    int i6 = parcel.readInt();
                    char c6 = (char) i6;
                    if (c6 == 1) {
                        strF10 = d4.a.f(parcel, i6);
                    } else if (c6 == 2) {
                        iH4 = d4.a.H(parcel, i6);
                    } else if (c6 != 3) {
                        d4.a.R(parcel, i6);
                    } else {
                        jI2 = d4.a.I(parcel, i6);
                    }
                }
                d4.a.o(parcel, iV3);
                return new p008b2.c(jI2, strF10, iH4);
            case 4:
                int iV4 = d4.a.V(parcel);
                String strF11 = null;
                int iH5 = 0;
                while (parcel.dataPosition() < iV4) {
                    int i7 = parcel.readInt();
                    char c7 = (char) i7;
                    if (c7 == 1) {
                        iH5 = d4.a.H(parcel, i7);
                    } else if (c7 != 2) {
                        d4.a.R(parcel, i7);
                    } else {
                        strF11 = d4.a.f(parcel, i7);
                    }
                }
                d4.a.o(parcel, iV4);
                return new Scope(iH5, strF11);
            case j.STRING_FIELD_NUMBER /* 5 */:
                int iV5 = d4.a.V(parcel);
                String strF12 = null;
                p008b2.a aVar = null;
                int iH6 = 0;
                PendingIntent pendingIntent2 = null;
                while (parcel.dataPosition() < iV5) {
                    int i8 = parcel.readInt();
                    char c8 = (char) i8;
                    if (c8 == 1) {
                        iH6 = d4.a.H(parcel, i8);
                    } else if (c8 == 2) {
                        strF12 = d4.a.f(parcel, i8);
                    } else if (c8 == 3) {
                        pendingIntent2 = (PendingIntent) d4.a.e(parcel, i8, PendingIntent.CREATOR);
                    } else if (c8 != 4) {
                        d4.a.R(parcel, i8);
                    } else {
                        aVar = (p008b2.a) d4.a.e(parcel, i8, p008b2.a.CREATOR);
                    }
                }
                d4.a.o(parcel, iV5);
                return new Status(iH6, strF12, pendingIntent2, aVar);
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                int iV6 = d4.a.V(parcel);
                String strF13 = null;
                int iH7 = 0;
                while (parcel.dataPosition() < iV6) {
                    int i9 = parcel.readInt();
                    char c9 = (char) i9;
                    if (c9 == 1) {
                        iH7 = d4.a.H(parcel, i9);
                    } else if (c9 != 2) {
                        d4.a.R(parcel, i9);
                    } else {
                        strF13 = d4.a.f(parcel, i9);
                    }
                }
                d4.a.o(parcel, iV6);
                return new C0206c(iH7, strF13);
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                int iV7 = d4.a.V(parcel);
                ArrayList arrayListH2 = null;
                int iH8 = 0;
                while (parcel.dataPosition() < iV7) {
                    int i10 = parcel.readInt();
                    char c10 = (char) i10;
                    if (c10 == 1) {
                        iH8 = d4.a.H(parcel, i10);
                    } else if (c10 != 2) {
                        d4.a.R(parcel, i10);
                    } else {
                        arrayListH2 = d4.a.h(parcel, i10, p021e2.g.CREATOR);
                    }
                }
                d4.a.o(parcel, iV7);
                return new p021e2.j(iH8, arrayListH2);
            case 8:
                int iV8 = d4.a.V(parcel);
                int iH9 = -1;
                int iH10 = 0;
                int iH11 = 0;
                int iH12 = 0;
                int iH13 = 0;
                String strF14 = null;
                String strF15 = null;
                long jI3 = 0;
                long jI4 = 0;
                while (parcel.dataPosition() < iV8) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case 1:
                            iH10 = d4.a.H(parcel, i11);
                            break;
                        case 2:
                            iH11 = d4.a.H(parcel, i11);
                            break;
                        case 3:
                            iH12 = d4.a.H(parcel, i11);
                            break;
                        case 4:
                            jI3 = d4.a.I(parcel, i11);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            jI4 = d4.a.I(parcel, i11);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            strF14 = d4.a.f(parcel, i11);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            strF15 = d4.a.f(parcel, i11);
                            break;
                        case '\b':
                            iH13 = d4.a.H(parcel, i11);
                            break;
                        case '\t':
                            iH9 = d4.a.H(parcel, i11);
                            break;
                        default:
                            d4.a.R(parcel, i11);
                            break;
                    }
                }
                d4.a.o(parcel, iV8);
                return new p021e2.g(iH10, iH11, iH12, jI3, jI4, strF14, strF15, iH13, iH9);
            case 9:
                int iV9 = d4.a.V(parcel);
                Account account = null;
                int iH14 = 0;
                int iH15 = 0;
                GoogleSignInAccount googleSignInAccount = null;
                while (parcel.dataPosition() < iV9) {
                    int i12 = parcel.readInt();
                    char c11 = (char) i12;
                    if (c11 == 1) {
                        iH14 = d4.a.H(parcel, i12);
                    } else if (c11 == 2) {
                        account = (Account) d4.a.e(parcel, i12, Account.CREATOR);
                    } else if (c11 == 3) {
                        iH15 = d4.a.H(parcel, i12);
                    } else if (c11 != 4) {
                        d4.a.R(parcel, i12);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) d4.a.e(parcel, i12, GoogleSignInAccount.CREATOR);
                    }
                }
                d4.a.o(parcel, iV9);
                return new n(iH14, account, iH15, googleSignInAccount);
            case 10:
                int iV10 = d4.a.V(parcel);
                int iH16 = 0;
                boolean zF = false;
                boolean zF2 = false;
                IBinder iBinderG = null;
                p008b2.a aVar2 = null;
                while (parcel.dataPosition() < iV10) {
                    int i13 = parcel.readInt();
                    char c12 = (char) i13;
                    if (c12 == 1) {
                        iH16 = d4.a.H(parcel, i13);
                    } else if (c12 == 2) {
                        iBinderG = d4.a.G(parcel, i13);
                    } else if (c12 == 3) {
                        aVar2 = (p008b2.a) d4.a.e(parcel, i13, p008b2.a.CREATOR);
                    } else if (c12 == 4) {
                        zF = d4.a.F(parcel, i13);
                    } else if (c12 != 5) {
                        d4.a.R(parcel, i13);
                    } else {
                        zF2 = d4.a.F(parcel, i13);
                    }
                }
                d4.a.o(parcel, iV10);
                return new o(iH16, iBinderG, aVar2, zF, zF2);
            case 11:
                int iV11 = d4.a.V(parcel);
                int iH17 = 0;
                boolean zF3 = false;
                boolean zF4 = false;
                int iH18 = 0;
                int iH19 = 0;
                while (parcel.dataPosition() < iV11) {
                    int i14 = parcel.readInt();
                    char c13 = (char) i14;
                    if (c13 == 1) {
                        iH17 = d4.a.H(parcel, i14);
                    } else if (c13 == 2) {
                        zF3 = d4.a.F(parcel, i14);
                    } else if (c13 == 3) {
                        zF4 = d4.a.F(parcel, i14);
                    } else if (c13 == 4) {
                        iH18 = d4.a.H(parcel, i14);
                    } else if (c13 != 5) {
                        d4.a.R(parcel, i14);
                    } else {
                        iH19 = d4.a.H(parcel, i14);
                    }
                }
                d4.a.o(parcel, iV11);
                return new i(iH17, zF3, zF4, iH18, iH19);
            case 12:
                int iV12 = d4.a.V(parcel);
                int iH20 = 0;
                Bundle bundle = null;
                p008b2.c[] cVarArr = null;
                C0207d c0207d = null;
                while (parcel.dataPosition() < iV12) {
                    int i15 = parcel.readInt();
                    char c14 = (char) i15;
                    if (c14 == 1) {
                        int iJ = d4.a.J(parcel, i15);
                        int iDataPosition = parcel.dataPosition();
                        if (iJ == 0) {
                            bundle = null;
                        } else {
                            Bundle bundle2 = parcel.readBundle();
                            parcel.setDataPosition(iDataPosition + iJ);
                            bundle = bundle2;
                        }
                    } else if (c14 == 2) {
                        cVarArr = (p008b2.c[]) d4.a.g(parcel, i15, p008b2.c.CREATOR);
                    } else if (c14 == 3) {
                        iH20 = d4.a.H(parcel, i15);
                    } else if (c14 != 4) {
                        d4.a.R(parcel, i15);
                    } else {
                        c0207d = (C0207d) d4.a.e(parcel, i15, C0207d.CREATOR);
                    }
                }
                d4.a.o(parcel, iV12);
                y yVar = new y();
                yVar.f5220k = bundle;
                yVar.f5221l = cVarArr;
                yVar.f5222m = iH20;
                yVar.n = c0207d;
                return yVar;
            case 13:
                int iV13 = d4.a.V(parcel);
                i iVar = null;
                int[] iArrCreateIntArray = null;
                int[] iArrCreateIntArray2 = null;
                boolean zF5 = false;
                boolean zF6 = false;
                int iH21 = 0;
                while (parcel.dataPosition() < iV13) {
                    int i16 = parcel.readInt();
                    switch ((char) i16) {
                        case 1:
                            iVar = (i) d4.a.e(parcel, i16, i.CREATOR);
                            break;
                        case 2:
                            zF5 = d4.a.F(parcel, i16);
                            break;
                        case 3:
                            zF6 = d4.a.F(parcel, i16);
                            break;
                        case 4:
                            int iJ2 = d4.a.J(parcel, i16);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iJ2 != 0) {
                                iArrCreateIntArray = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition2 + iJ2);
                            } else {
                                iArrCreateIntArray = null;
                            }
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            iH21 = d4.a.H(parcel, i16);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            int iJ3 = d4.a.J(parcel, i16);
                            int iDataPosition3 = parcel.dataPosition();
                            if (iJ3 != 0) {
                                iArrCreateIntArray2 = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition3 + iJ3);
                            } else {
                                iArrCreateIntArray2 = null;
                            }
                            break;
                        default:
                            d4.a.R(parcel, i16);
                            break;
                    }
                }
                d4.a.o(parcel, iV13);
                return new C0207d(iVar, zF5, zF6, iArrCreateIntArray, iH21, iArrCreateIntArray2);
            case 14:
                int iV14 = d4.a.V(parcel);
                Bundle bundle3 = new Bundle();
                Scope[] scopeArr = p021e2.e.y;
                String strF16 = null;
                IBinder iBinderG2 = null;
                Account account2 = null;
                String strF17 = null;
                int iH22 = 0;
                int iH23 = 0;
                int iH24 = 0;
                boolean zF7 = false;
                int iH25 = 0;
                boolean zF8 = false;
                p008b2.c[] cVarArr2 = p021e2.e.f5164z;
                p008b2.c[] cVarArr3 = cVarArr2;
                while (parcel.dataPosition() < iV14) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 1:
                            iH22 = d4.a.H(parcel, i17);
                            break;
                        case 2:
                            iH23 = d4.a.H(parcel, i17);
                            break;
                        case 3:
                            iH24 = d4.a.H(parcel, i17);
                            break;
                        case 4:
                            strF16 = d4.a.f(parcel, i17);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            iBinderG2 = d4.a.G(parcel, i17);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            scopeArr = (Scope[]) d4.a.g(parcel, i17, Scope.CREATOR);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            int iJ4 = d4.a.J(parcel, i17);
                            int iDataPosition4 = parcel.dataPosition();
                            if (iJ4 != 0) {
                                Bundle bundle4 = parcel.readBundle();
                                parcel.setDataPosition(iDataPosition4 + iJ4);
                                bundle3 = bundle4;
                            } else {
                                bundle3 = null;
                            }
                            break;
                        case '\b':
                            account2 = (Account) d4.a.e(parcel, i17, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            d4.a.R(parcel, i17);
                            break;
                        case '\n':
                            cVarArr2 = (p008b2.c[]) d4.a.g(parcel, i17, p008b2.c.CREATOR);
                            break;
                        case 11:
                            cVarArr3 = (p008b2.c[]) d4.a.g(parcel, i17, p008b2.c.CREATOR);
                            break;
                        case '\f':
                            zF7 = d4.a.F(parcel, i17);
                            break;
                        case '\r':
                            iH25 = d4.a.H(parcel, i17);
                            break;
                        case 14:
                            zF8 = d4.a.F(parcel, i17);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            strF17 = d4.a.f(parcel, i17);
                            break;
                    }
                }
                d4.a.o(parcel, iV14);
                return new p021e2.e(iH22, iH23, iH24, strF16, iBinderG2, scopeArr, bundle3, account2, cVarArr2, cVarArr3, zF7, iH25, zF8, strF17);
            case SentryLockReason.ANY /* 15 */:
                l lVar = new l();
                lVar.f7574k = parcel.readInt();
                lVar.f7575l = parcel.readInt();
                lVar.f7576m = parcel.readInt() == 1;
                return lVar;
            case 16:
                H h5 = new H();
                h5.f7517k = parcel.readInt();
                h5.f7518l = parcel.readInt();
                h5.n = parcel.readInt() == 1;
                int i18 = parcel.readInt();
                if (i18 > 0) {
                    int[] iArr = new int[i18];
                    h5.f7519m = iArr;
                    parcel.readIntArray(iArr);
                }
                return h5;
            case 17:
                I i19 = new I();
                i19.f7520k = parcel.readInt();
                i19.f7521l = parcel.readInt();
                int i20 = parcel.readInt();
                i19.f7522m = i20;
                if (i20 > 0) {
                    int[] iArr2 = new int[i20];
                    i19.n = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i21 = parcel.readInt();
                i19.f7523o = i21;
                if (i21 > 0) {
                    int[] iArr3 = new int[i21];
                    i19.f7524p = iArr3;
                    parcel.readIntArray(iArr3);
                }
                i19.f7526r = parcel.readInt() == 1;
                i19.f7527s = parcel.readInt() == 1;
                i19.f7528t = parcel.readInt() == 1;
                i19.f7525q = parcel.readArrayList(H.class.getClassLoader());
                return i19;
            case 18:
                int iV15 = d4.a.V(parcel);
                IBinder iBinderG3 = null;
                IBinder iBinderG4 = null;
                PendingIntent pendingIntent3 = null;
                String strF18 = null;
                int iH26 = 0;
                while (parcel.dataPosition() < iV15) {
                    int i22 = parcel.readInt();
                    char c15 = (char) i22;
                    if (c15 == 1) {
                        iH26 = d4.a.H(parcel, i22);
                    } else if (c15 == 2) {
                        iBinderG3 = d4.a.G(parcel, i22);
                    } else if (c15 == 3) {
                        iBinderG4 = d4.a.G(parcel, i22);
                    } else if (c15 == 4) {
                        pendingIntent3 = (PendingIntent) d4.a.e(parcel, i22, PendingIntent.CREATOR);
                    } else if (c15 != 6) {
                        d4.a.R(parcel, i22);
                    } else {
                        strF18 = d4.a.f(parcel, i22);
                    }
                }
                d4.a.o(parcel, iV15);
                return new p060o2.j(iH26, iBinderG3, iBinderG4, pendingIntent3, strF18);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                int iV16 = d4.a.V(parcel);
                long jI5 = Long.MAX_VALUE;
                LocationRequest locationRequest = null;
                ArrayList arrayListH3 = null;
                boolean zF9 = false;
                boolean zF10 = false;
                boolean zF11 = false;
                boolean zF12 = false;
                while (parcel.dataPosition() < iV16) {
                    int i23 = parcel.readInt();
                    char c16 = (char) i23;
                    if (c16 == 1) {
                        locationRequest = (LocationRequest) d4.a.e(parcel, i23, LocationRequest.CREATOR);
                    } else if (c16 == 5) {
                        arrayListH3 = d4.a.h(parcel, i23, C0206c.CREATOR);
                    } else if (c16 == '\b') {
                        zF9 = d4.a.F(parcel, i23);
                    } else if (c16 != '\t') {
                        switch (c16) {
                            case 11:
                                zF11 = d4.a.F(parcel, i23);
                                break;
                            case '\f':
                                zF12 = d4.a.F(parcel, i23);
                                break;
                            case '\r':
                                d4.a.f(parcel, i23);
                                break;
                            case 14:
                                jI5 = d4.a.I(parcel, i23);
                                break;
                            default:
                                d4.a.R(parcel, i23);
                                break;
                        }
                    } else {
                        zF10 = d4.a.F(parcel, i23);
                    }
                }
                d4.a.o(parcel, iV16);
                return new k(locationRequest, arrayListH3, zF9, zF10, zF11, zF12, jI5);
            case 20:
                int iV17 = d4.a.V(parcel);
                k kVar = null;
                IBinder iBinderG5 = null;
                IBinder iBinderG6 = null;
                PendingIntent pendingIntent4 = null;
                IBinder iBinderG7 = null;
                String strF19 = null;
                int iH27 = 1;
                while (parcel.dataPosition() < iV17) {
                    int i24 = parcel.readInt();
                    switch ((char) i24) {
                        case 1:
                            iH27 = d4.a.H(parcel, i24);
                            break;
                        case 2:
                            kVar = (k) d4.a.e(parcel, i24, k.CREATOR);
                            break;
                        case 3:
                            iBinderG5 = d4.a.G(parcel, i24);
                            break;
                        case 4:
                            pendingIntent4 = (PendingIntent) d4.a.e(parcel, i24, PendingIntent.CREATOR);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            iBinderG6 = d4.a.G(parcel, i24);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            iBinderG7 = d4.a.G(parcel, i24);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                        default:
                            d4.a.R(parcel, i24);
                            break;
                        case '\b':
                            strF19 = d4.a.f(parcel, i24);
                            break;
                    }
                }
                d4.a.o(parcel, iV17);
                return new p060o2.l(iH27, kVar, iBinderG5, iBinderG6, pendingIntent4, iBinderG7, strF19);
            case 21:
                int iV18 = d4.a.V(parcel);
                String strF20 = null;
                String strF21 = null;
                String strF22 = null;
                ArrayList arrayListH4 = null;
                p060o2.i iVar2 = null;
                int iH28 = 0;
                while (parcel.dataPosition() < iV18) {
                    int i25 = parcel.readInt();
                    char c17 = (char) i25;
                    if (c17 == 1) {
                        iH28 = d4.a.H(parcel, i25);
                    } else if (c17 == 3) {
                        strF20 = d4.a.f(parcel, i25);
                    } else if (c17 == 4) {
                        strF21 = d4.a.f(parcel, i25);
                    } else if (c17 == 6) {
                        strF22 = d4.a.f(parcel, i25);
                    } else if (c17 == 7) {
                        iVar2 = (p060o2.i) d4.a.e(parcel, i25, p060o2.i.CREATOR);
                    } else if (c17 != '\b') {
                        d4.a.R(parcel, i25);
                    } else {
                        arrayListH4 = d4.a.h(parcel, i25, p008b2.c.CREATOR);
                    }
                }
                d4.a.o(parcel, iV18);
                return new p060o2.i(iH28, strF20, strF21, strF22, arrayListH4, iVar2);
            case 22:
                int iV19 = d4.a.V(parcel);
                Status status = null;
                while (parcel.dataPosition() < iV19) {
                    int i26 = parcel.readInt();
                    if (((char) i26) != 1) {
                        d4.a.R(parcel, i26);
                    } else {
                        status = (Status) d4.a.e(parcel, i26, Status.CREATOR);
                    }
                }
                d4.a.o(parcel, iV19);
                return new s(status);
            case 23:
                int iV20 = d4.a.V(parcel);
                p060o2.i iVar3 = null;
                int iH29 = 0;
                boolean zF13 = false;
                long jI6 = Long.MAX_VALUE;
                while (parcel.dataPosition() < iV20) {
                    int i27 = parcel.readInt();
                    char c18 = (char) i27;
                    if (c18 == 1) {
                        jI6 = d4.a.I(parcel, i27);
                    } else if (c18 == 2) {
                        iH29 = d4.a.H(parcel, i27);
                    } else if (c18 == 3) {
                        zF13 = d4.a.F(parcel, i27);
                    } else if (c18 != 5) {
                        d4.a.R(parcel, i27);
                    } else {
                        iVar3 = (p060o2.i) d4.a.e(parcel, i27, p060o2.i.CREATOR);
                    }
                }
                d4.a.o(parcel, iV20);
                return new p069q2.a(jI6, iH29, zF13, iVar3);
            case 24:
                int iV21 = d4.a.V(parcel);
                p069q2.h[] hVarArr = null;
                long jI7 = 0;
                int iH30 = 1;
                int iH31 = 1;
                int iH32 = 1000;
                while (parcel.dataPosition() < iV21) {
                    int i28 = parcel.readInt();
                    switch ((char) i28) {
                        case 1:
                            iH30 = d4.a.H(parcel, i28);
                            break;
                        case 2:
                            iH31 = d4.a.H(parcel, i28);
                            break;
                        case 3:
                            jI7 = d4.a.I(parcel, i28);
                            break;
                        case 4:
                            iH32 = d4.a.H(parcel, i28);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            hVarArr = (p069q2.h[]) d4.a.g(parcel, i28, p069q2.h.CREATOR);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            d4.a.F(parcel, i28);
                            break;
                        default:
                            d4.a.R(parcel, i28);
                            break;
                    }
                }
                d4.a.o(parcel, iV21);
                return new LocationAvailability(iH32, iH30, iH31, jI7, hVarArr);
            case 25:
                int iV22 = d4.a.V(parcel);
                WorkSource workSource = new WorkSource();
                p060o2.i iVar4 = null;
                boolean zF14 = false;
                int iH33 = 0;
                int iH34 = 0;
                boolean zF15 = false;
                long jI8 = -1;
                float f3 = 0.0f;
                int iH35 = Integer.MAX_VALUE;
                long jI9 = Long.MAX_VALUE;
                long jI10 = Long.MAX_VALUE;
                long jI11 = 0;
                long jI12 = 600000;
                long jI13 = 3600000;
                int iH36 = 102;
                while (parcel.dataPosition() < iV22) {
                    int i29 = parcel.readInt();
                    switch ((char) i29) {
                        case 1:
                            iH36 = d4.a.H(parcel, i29);
                            break;
                        case 2:
                            jI13 = d4.a.I(parcel, i29);
                            break;
                        case 3:
                            jI12 = d4.a.I(parcel, i29);
                            break;
                        case 4:
                        case 14:
                        default:
                            d4.a.R(parcel, i29);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            jI9 = d4.a.I(parcel, i29);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            iH35 = d4.a.H(parcel, i29);
                            break;
                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            d4.a.Y(parcel, i29, 4);
                            f3 = parcel.readFloat();
                            break;
                        case '\b':
                            jI11 = d4.a.I(parcel, i29);
                            break;
                        case '\t':
                            zF14 = d4.a.F(parcel, i29);
                            break;
                        case '\n':
                            jI10 = d4.a.I(parcel, i29);
                            break;
                        case 11:
                            jI8 = d4.a.I(parcel, i29);
                            break;
                        case '\f':
                            iH33 = d4.a.H(parcel, i29);
                            break;
                        case '\r':
                            iH34 = d4.a.H(parcel, i29);
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            zF15 = d4.a.F(parcel, i29);
                            break;
                        case 16:
                            workSource = (WorkSource) d4.a.e(parcel, i29, WorkSource.CREATOR);
                            break;
                        case 17:
                            iVar4 = (p060o2.i) d4.a.e(parcel, i29, p060o2.i.CREATOR);
                            break;
                    }
                }
                d4.a.o(parcel, iV22);
                return new LocationRequest(iH36, jI13, jI12, jI11, jI9, jI10, iH35, f3, zF14, jI8, iH33, iH34, zF15, workSource, iVar4);
            case 26:
                int iV23 = d4.a.V(parcel);
                List listH = LocationResult.f4621l;
                while (parcel.dataPosition() < iV23) {
                    int i30 = parcel.readInt();
                    if (((char) i30) != 1) {
                        d4.a.R(parcel, i30);
                    } else {
                        listH = d4.a.h(parcel, i30, Location.CREATOR);
                    }
                }
                d4.a.o(parcel, iV23);
                return new LocationResult(listH);
            case 27:
                int iV24 = d4.a.V(parcel);
                boolean zF16 = false;
                ArrayList arrayListH5 = null;
                boolean zF17 = false;
                while (parcel.dataPosition() < iV24) {
                    int i31 = parcel.readInt();
                    char c19 = (char) i31;
                    if (c19 == 1) {
                        arrayListH5 = d4.a.h(parcel, i31, LocationRequest.CREATOR);
                    } else if (c19 == 2) {
                        zF16 = d4.a.F(parcel, i31);
                    } else if (c19 != 3) {
                        d4.a.R(parcel, i31);
                    } else {
                        zF17 = d4.a.F(parcel, i31);
                    }
                }
                d4.a.o(parcel, iV24);
                return new p069q2.c(arrayListH5, zF16, zF17);
            case 28:
                int iV25 = d4.a.V(parcel);
                Status status2 = null;
                p069q2.f fVar = null;
                while (parcel.dataPosition() < iV25) {
                    int i32 = parcel.readInt();
                    char c20 = (char) i32;
                    if (c20 == 1) {
                        status2 = (Status) d4.a.e(parcel, i32, Status.CREATOR);
                    } else if (c20 != 2) {
                        d4.a.R(parcel, i32);
                    } else {
                        fVar = (p069q2.f) d4.a.e(parcel, i32, p069q2.f.CREATOR);
                    }
                }
                d4.a.o(parcel, iV25);
                return new p069q2.e(status2, fVar);
            default:
                int iV26 = d4.a.V(parcel);
                boolean zF18 = false;
                boolean zF19 = false;
                boolean zF20 = false;
                boolean zF21 = false;
                boolean zF22 = false;
                boolean zF23 = false;
                while (parcel.dataPosition() < iV26) {
                    int i33 = parcel.readInt();
                    switch ((char) i33) {
                        case 1:
                            zF18 = d4.a.F(parcel, i33);
                            break;
                        case 2:
                            zF19 = d4.a.F(parcel, i33);
                            break;
                        case 3:
                            zF20 = d4.a.F(parcel, i33);
                            break;
                        case 4:
                            zF21 = d4.a.F(parcel, i33);
                            break;
                        case j.STRING_FIELD_NUMBER /* 5 */:
                            zF22 = d4.a.F(parcel, i33);
                            break;
                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            zF23 = d4.a.F(parcel, i33);
                            break;
                        default:
                            d4.a.R(parcel, i33);
                            break;
                    }
                }
                d4.a.o(parcel, iV26);
                return new p069q2.f(zF18, zF19, zF20, zF21, zF22, zF23);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i4) {
        switch (this.f522a) {
            case 0:
                return new g[i4];
            case 1:
                return new GoogleSignInAccount[i4];
            case 2:
                return new p008b2.a[i4];
            case 3:
                return new p008b2.c[i4];
            case 4:
                return new Scope[i4];
            case j.STRING_FIELD_NUMBER /* 5 */:
                return new Status[i4];
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0206c[i4];
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                return new p021e2.j[i4];
            case 8:
                return new p021e2.g[i4];
            case 9:
                return new n[i4];
            case 10:
                return new o[i4];
            case 11:
                return new i[i4];
            case 12:
                return new y[i4];
            case 13:
                return new C0207d[i4];
            case 14:
                return new p021e2.e[i4];
            case SentryLockReason.ANY /* 15 */:
                return new l[i4];
            case 16:
                return new H[i4];
            case 17:
                return new I[i4];
            case 18:
                return new p060o2.j[i4];
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new k[i4];
            case 20:
                return new p060o2.l[i4];
            case 21:
                return new p060o2.i[i4];
            case 22:
                return new s[i4];
            case 23:
                return new p069q2.a[i4];
            case 24:
                return new LocationAvailability[i4];
            case 25:
                return new LocationRequest[i4];
            case 26:
                return new LocationResult[i4];
            case 27:
                return new p069q2.c[i4];
            case 28:
                return new p069q2.e[i4];
            default:
                return new p069q2.f[i4];
        }
    }
}
