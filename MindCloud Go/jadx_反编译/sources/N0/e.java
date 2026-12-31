package N0;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1269c;
    public final String d;

    public e(String str, String str2, String str3) {
        super("COMM");
        this.f1268b = str;
        this.f1269c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (Objects.equals(this.f1269c, eVar.f1269c) && Objects.equals(this.f1268b, eVar.f1268b) && Objects.equals(this.d, eVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f1268b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f1269c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // N0.i
    public final String toString() {
        return this.f1278a + ": language=" + this.f1268b + ", description=" + this.f1269c + ", text=" + this.d;
    }
}
