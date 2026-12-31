package N0;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1271c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f1272e;

    public f(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f1270b = str;
        this.f1271c = str2;
        this.d = str3;
        this.f1272e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (Objects.equals(this.f1270b, fVar.f1270b) && Objects.equals(this.f1271c, fVar.f1271c) && Objects.equals(this.d, fVar.d) && Arrays.equals(this.f1272e, fVar.f1272e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f1270b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f1271c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.d;
        return Arrays.hashCode(this.f1272e) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // N0.i
    public final String toString() {
        return this.f1278a + ": mimeType=" + this.f1270b + ", filename=" + this.f1271c + ", description=" + this.d;
    }
}
