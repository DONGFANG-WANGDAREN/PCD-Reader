package M0;

import A2.j;
import U.C;
import U.E;
import X.AbstractC0126a;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1199c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1201f;

    public b(int i4, String str, String str2, String str3, boolean z4, int i5) {
        p000a.a.i(i5 == -1 || i5 > 0);
        this.f1197a = i4;
        this.f1198b = str;
        this.f1199c = str2;
        this.d = str3;
        this.f1200e = z4;
        this.f1201f = i5;
    }

    public static b d(Map map) {
        boolean z4;
        int i4;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i5;
        List list = (List) map.get("icy-br");
        boolean z5 = true;
        int i6 = -1;
        if (list != null) {
            String str4 = (String) list.get(0);
            try {
                i5 = Integer.parseInt(str4) * 1000;
                if (i5 > 0) {
                    z4 = true;
                } else {
                    try {
                        AbstractC0126a.s("IcyHeaders", "Invalid bitrate: " + str4);
                        z4 = false;
                        i5 = -1;
                    } catch (NumberFormatException unused) {
                        j.t("Invalid bitrate header: ", str4, "IcyHeaders");
                        z4 = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i5 = -1;
            }
            i4 = i5;
        } else {
            z4 = false;
            i4 = -1;
        }
        List list2 = (List) map.get("icy-genre");
        if (list2 != null) {
            str = (String) list2.get(0);
            z4 = true;
        } else {
            str = null;
        }
        List list3 = (List) map.get("icy-name");
        if (list3 != null) {
            str2 = (String) list3.get(0);
            z4 = true;
        } else {
            str2 = null;
        }
        List list4 = (List) map.get("icy-url");
        if (list4 != null) {
            str3 = (String) list4.get(0);
            z4 = true;
        } else {
            str3 = null;
        }
        List list5 = (List) map.get("icy-pub");
        if (list5 != null) {
            zEquals = ((String) list5.get(0)).equals("1");
            z4 = true;
        } else {
            zEquals = false;
        }
        List list6 = (List) map.get("icy-metaint");
        if (list6 != null) {
            String str5 = (String) list6.get(0);
            try {
                int i7 = Integer.parseInt(str5);
                if (i7 > 0) {
                    i6 = i7;
                } else {
                    try {
                        AbstractC0126a.s("IcyHeaders", "Invalid metadata interval: " + str5);
                        z5 = z4;
                    } catch (NumberFormatException unused3) {
                        i6 = i7;
                        j.t("Invalid metadata interval: ", str5, "IcyHeaders");
                    }
                }
                z4 = z5;
            } catch (NumberFormatException unused4) {
            }
        }
        int i8 = i6;
        if (z4) {
            return new b(i4, str, str2, str3, zEquals, i8);
        }
        return null;
    }

    @Override // U.E
    public final void c(C c5) {
        String str = this.f1199c;
        if (str != null) {
            c5.x = str;
        }
        String str2 = this.f1198b;
        if (str2 != null) {
            c5.f2050w = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f1197a == bVar.f1197a && Objects.equals(this.f1198b, bVar.f1198b) && Objects.equals(this.f1199c, bVar.f1199c) && Objects.equals(this.d, bVar.d) && this.f1200e == bVar.f1200e && this.f1201f == bVar.f1201f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i4 = (527 + this.f1197a) * 31;
        String str = this.f1198b;
        int iHashCode = (i4 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f1199c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f1200e ? 1 : 0)) * 31) + this.f1201f;
    }

    public final String toString() {
        return "IcyHeaders: name=\"" + this.f1199c + "\", genre=\"" + this.f1198b + "\", bitrate=" + this.f1197a + ", metadataInterval=" + this.f1201f;
    }
}
