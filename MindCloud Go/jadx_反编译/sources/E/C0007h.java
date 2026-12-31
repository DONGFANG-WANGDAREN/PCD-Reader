package E;

import java.util.Objects;

/* JADX INFO: renamed from: E.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0007h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0006g f296a;

    static {
        new C0007h("", 0, 0);
    }

    public C0007h(String str, int i4, int i5) {
        this.f296a = new C0006g(str, i4, i5);
    }

    public static C0007h a(int i4, int i5, boolean z4, int i6, int i7, int i8, int i9) {
        String string;
        if (z4) {
            int i10 = i4 / 2;
            int i11 = i5 / 2;
            string = "M0," + i11 + " A" + i10 + "," + i11 + " 0 1,1 " + i4 + "," + i11 + " A" + i10 + "," + i11 + " 0 1,1 0," + i11 + " Z";
        } else {
            StringBuilder sb = new StringBuilder("M ");
            int iMin = Math.min(i4 / 2, i5 / 2);
            int iMin2 = Math.min(iMin, i6);
            int iMin3 = Math.min(iMin, i7);
            int iMin4 = Math.min(iMin, i8);
            int iMin5 = Math.min(iMin, i9);
            sb.append(iMin2);
            sb.append(",0 L ");
            sb.append(i4 - iMin3);
            sb.append(",0");
            if (iMin3 > 0) {
                sb.append(" A ");
                sb.append(iMin3);
                sb.append(",");
                sb.append(iMin3);
                sb.append(" 0 0,1 ");
                sb.append(i4);
                sb.append(",");
                sb.append(iMin3);
            }
            sb.append(" L ");
            sb.append(i4);
            sb.append(",");
            sb.append(i5 - iMin4);
            if (iMin4 > 0) {
                sb.append(" A ");
                sb.append(iMin4);
                sb.append(",");
                sb.append(iMin4);
                sb.append(" 0 0,1 ");
                sb.append(i4 - iMin4);
                sb.append(",");
                sb.append(i5);
            }
            sb.append(" L ");
            sb.append(iMin5);
            sb.append(",");
            sb.append(i5);
            if (iMin5 > 0) {
                sb.append(" A ");
                sb.append(iMin5);
                sb.append(",");
                sb.append(iMin5);
                sb.append(" 0 0,1 0,");
                sb.append(i5 - iMin5);
            }
            if (iMin2 > 0) {
                sb.append(" L 0,");
                sb.append(iMin2);
                sb.append(" A ");
                sb.append(iMin2);
                sb.append(",");
                sb.append(iMin2);
                sb.append(" 0 0,1 ");
                sb.append(iMin2);
                sb.append(",0");
            }
            sb.append(" Z");
            string = sb.toString();
        }
        return new C0007h(string, i4, i5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0007h) {
            return Objects.equals(this.f296a, ((C0007h) obj).f296a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f296a);
    }

    public final String toString() {
        return this.f296a.toString();
    }
}
