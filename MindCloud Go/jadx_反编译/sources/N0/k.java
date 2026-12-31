package N0;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class k extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1281c;
    public final String d;

    public k(String str, String str2, String str3) {
        super("----");
        this.f1280b = str;
        this.f1281c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (Objects.equals(this.f1281c, kVar.f1281c) && Objects.equals(this.f1280b, kVar.f1280b) && Objects.equals(this.d, kVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f1280b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f1281c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // N0.i
    public final String toString() {
        return this.f1278a + ": domain=" + this.f1280b + ", description=" + this.f1281c;
    }
}
