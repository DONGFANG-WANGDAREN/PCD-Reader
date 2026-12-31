package N0;

import U.C;
import X.G;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.util.ArrayList;
import java.util.Objects;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class n extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I f1289c;

    public n(String str, String str2, a0 a0Var) {
        super(str);
        p000a.a.i(!a0Var.isEmpty());
        this.f1288b = str2;
        I iJ = I.j(a0Var);
        this.f1289c = iJ;
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    @Override // U.E
    public final void c(C c5) {
        byte b5;
        switch (this.f1278a) {
            case "TAL":
                b5 = 0;
                break;
            case "TCM":
                b5 = 1;
                break;
            case "TDA":
                b5 = 2;
                break;
            case "TP1":
                b5 = 3;
                break;
            case "TP2":
                b5 = 4;
                break;
            case "TP3":
                b5 = 5;
                break;
            case "TRK":
                b5 = 6;
                break;
            case "TT2":
                b5 = 7;
                break;
            case "TXT":
                b5 = 8;
                break;
            case "TYE":
                b5 = 9;
                break;
            case "TALB":
                b5 = 10;
                break;
            case "TCOM":
                b5 = 11;
                break;
            case "TCON":
                b5 = 12;
                break;
            case "TDAT":
                b5 = 13;
                break;
            case "TDRC":
                b5 = 14;
                break;
            case "TDRL":
                b5 = 15;
                break;
            case "TEXT":
                b5 = 16;
                break;
            case "TIT2":
                b5 = 17;
                break;
            case "TPE1":
                b5 = 18;
                break;
            case "TPE2":
                b5 = 19;
                break;
            case "TPE3":
                b5 = 20;
                break;
            case "TRCK":
                b5 = 21;
                break;
            case "TYER":
                b5 = 22;
                break;
            default:
                b5 = -1;
                break;
        }
        I i4 = this.f1289c;
        try {
            switch (b5) {
                case 0:
                case 10:
                    c5.f2034c = (CharSequence) i4.get(0);
                    break;
                case 1:
                case 11:
                    c5.f2047s = (CharSequence) i4.get(0);
                    break;
                case 2:
                case 13:
                    String str = (String) i4.get(0);
                    int i5 = Integer.parseInt(str.substring(2, 4));
                    int i6 = Integer.parseInt(str.substring(0, 2));
                    c5.f2042m = Integer.valueOf(i5);
                    c5.n = Integer.valueOf(i6);
                    break;
                case 3:
                case 18:
                    c5.f2033b = (CharSequence) i4.get(0);
                    break;
                case 4:
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    c5.d = (CharSequence) i4.get(0);
                    break;
                case M.j.STRING_FIELD_NUMBER /* 5 */:
                case 20:
                    c5.f2048t = (CharSequence) i4.get(0);
                    break;
                case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                case 21:
                    String str2 = (String) i4.get(0);
                    String str3 = G.f2730a;
                    String[] strArrSplit = str2.split("/", -1);
                    int i7 = Integer.parseInt(strArrSplit[0]);
                    Integer numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    c5.f2037h = Integer.valueOf(i7);
                    c5.f2038i = numValueOf;
                    break;
                case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                case 17:
                    c5.f2032a = (CharSequence) i4.get(0);
                    break;
                case 8:
                case 16:
                    c5.f2046r = (CharSequence) i4.get(0);
                    break;
                case 9:
                case 22:
                    c5.f2041l = Integer.valueOf(Integer.parseInt((String) i4.get(0)));
                    break;
                case 12:
                    Integer numP = p095w1.g.p((String) i4.get(0));
                    if (numP != null) {
                        String strA = j.a(numP.intValue());
                        if (strA != null) {
                            c5.f2050w = strA;
                        }
                    } else {
                        c5.f2050w = (CharSequence) i4.get(0);
                    }
                    break;
                case 14:
                    ArrayList arrayListD = d((String) i4.get(0));
                    int size = arrayListD.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                c5.n = (Integer) arrayListD.get(2);
                            }
                        }
                        c5.f2042m = (Integer) arrayListD.get(1);
                    }
                    c5.f2041l = (Integer) arrayListD.get(0);
                    break;
                case SentryLockReason.ANY /* 15 */:
                    ArrayList arrayListD2 = d((String) i4.get(0));
                    int size2 = arrayListD2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                c5.f2045q = (Integer) arrayListD2.get(2);
                            }
                        }
                        c5.f2044p = (Integer) arrayListD2.get(1);
                    }
                    c5.f2043o = (Integer) arrayListD2.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (Objects.equals(this.f1278a, nVar.f1278a) && Objects.equals(this.f1288b, nVar.f1288b) && this.f1289c.equals(nVar.f1289c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f1278a.hashCode() + 527) * 31;
        String str = this.f1288b;
        return this.f1289c.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // N0.i
    public final String toString() {
        return this.f1278a + ": description=" + this.f1288b + ": values=" + this.f1289c;
    }
}
