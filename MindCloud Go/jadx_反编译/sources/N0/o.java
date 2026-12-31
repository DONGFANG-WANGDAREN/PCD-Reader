package N0;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class o extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1291c;

    public o(String str, String str2, String str3) {
        super(str);
        this.f1290b = str2;
        this.f1291c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o.class == obj.getClass()) {
            o oVar = (o) obj;
            if (this.f1278a.equals(oVar.f1278a) && Objects.equals(this.f1290b, oVar.f1290b) && Objects.equals(this.f1291c, oVar.f1291c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f1278a.hashCode() + 527) * 31;
        String str = this.f1290b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f1291c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // N0.i
    public final String toString() {
        return this.f1278a + ": url=" + this.f1291c;
    }
}
