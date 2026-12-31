package N0;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class m extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f1287c;

    public m(byte[] bArr, String str) {
        super("PRIV");
        this.f1286b = str;
        this.f1287c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            if (Objects.equals(this.f1286b, mVar.f1286b) && Arrays.equals(this.f1287c, mVar.f1287c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f1286b;
        return Arrays.hashCode(this.f1287c) + ((527 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // N0.i
    public final String toString() {
        return this.f1278a + ": owner=" + this.f1286b;
    }
}
