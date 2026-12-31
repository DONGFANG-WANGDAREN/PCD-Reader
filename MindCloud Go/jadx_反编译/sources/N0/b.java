package N0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f1259b;

    public b(byte[] bArr, String str) {
        super(str);
        this.f1259b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f1278a.equals(bVar.f1278a) && Arrays.equals(this.f1259b, bVar.f1259b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f1259b) + ((this.f1278a.hashCode() + 527) * 31);
    }
}
