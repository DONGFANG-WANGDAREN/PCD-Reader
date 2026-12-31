package M0;

import U.C;
import U.E;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f1202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1204c;

    public c(byte[] bArr, String str, String str2) {
        this.f1202a = bArr;
        this.f1203b = str;
        this.f1204c = str2;
    }

    @Override // U.E
    public final void c(C c5) {
        String str = this.f1203b;
        if (str != null) {
            c5.f2032a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f1202a, ((c) obj).f1202a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f1202a);
    }

    public final String toString() {
        int length = this.f1202a.length;
        StringBuilder sb = new StringBuilder("ICY: title=\"");
        sb.append(this.f1203b);
        sb.append("\", url=\"");
        sb.append(this.f1204c);
        sb.append("\", rawMetadata.length=\"");
        return p066q.a.e(sb, length, "\"");
    }
}
