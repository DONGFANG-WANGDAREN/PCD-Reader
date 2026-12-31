package N0;

import U.C;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1257c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f1258e;

    public a(String str, String str2, int i4, byte[] bArr) {
        super("APIC");
        this.f1256b = str;
        this.f1257c = str2;
        this.d = i4;
        this.f1258e = bArr;
    }

    @Override // U.E
    public final void c(C c5) {
        c5.a(this.f1258e, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.d == aVar.d && Objects.equals(this.f1256b, aVar.f1256b) && Objects.equals(this.f1257c, aVar.f1257c) && Arrays.equals(this.f1258e, aVar.f1258e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i4 = (527 + this.d) * 31;
        String str = this.f1256b;
        int iHashCode = (i4 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f1257c;
        return Arrays.hashCode(this.f1258e) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // N0.i
    public final String toString() {
        return this.f1278a + ": mimeType=" + this.f1256b + ", description=" + this.f1257c;
    }
}
