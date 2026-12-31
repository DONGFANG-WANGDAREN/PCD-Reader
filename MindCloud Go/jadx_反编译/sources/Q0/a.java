package Q0;

import M.j;
import U.C;
import U.E;
import p095w1.g;

/* JADX INFO: loaded from: classes.dex */
public final class a implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1398b;

    public a(String str, String str2) {
        this.f1397a = k2.a.S(str);
        this.f1398b = str2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // U.E
    public final void c(C c5) {
        String str = this.f1397a;
        str.getClass();
        byte b5 = -1;
        switch (str.hashCode()) {
            case -1935137620:
                if (str.equals("TOTALTRACKS")) {
                    b5 = 0;
                }
                break;
            case -215998278:
                if (str.equals("TOTALDISCS")) {
                    b5 = 1;
                }
                break;
            case -113312716:
                if (str.equals("TRACKNUMBER")) {
                    b5 = 2;
                }
                break;
            case 62359119:
                if (str.equals("ALBUM")) {
                    b5 = 3;
                }
                break;
            case 67703139:
                if (str.equals("GENRE")) {
                    b5 = 4;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    b5 = 5;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    b5 = 6;
                }
                break;
            case 993300766:
                if (str.equals("DISCNUMBER")) {
                    b5 = 7;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    b5 = 8;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    b5 = 9;
                }
                break;
        }
        String str2 = this.f1398b;
        switch (b5) {
            case 0:
                Integer numP = g.p(str2);
                if (numP != null) {
                    c5.f2038i = numP;
                }
                break;
            case 1:
                Integer numP2 = g.p(str2);
                if (numP2 != null) {
                    c5.f2049v = numP2;
                }
                break;
            case 2:
                Integer numP3 = g.p(str2);
                if (numP3 != null) {
                    c5.f2037h = numP3;
                }
                break;
            case 3:
                c5.f2034c = str2;
                break;
            case 4:
                c5.f2050w = str2;
                break;
            case j.STRING_FIELD_NUMBER /* 5 */:
                c5.f2032a = str2;
                break;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                c5.f2035e = str2;
                break;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                Integer numP4 = g.p(str2);
                if (numP4 != null) {
                    c5.u = numP4;
                }
                break;
            case 8:
                c5.d = str2;
                break;
            case 9:
                c5.f2033b = str2;
                break;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f1397a.equals(aVar.f1397a) && this.f1398b.equals(aVar.f1398b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f1398b.hashCode() + ((this.f1397a.hashCode() + 527) * 31);
    }

    public final String toString() {
        return "VC: " + this.f1397a + "=" + this.f1398b;
    }
}
