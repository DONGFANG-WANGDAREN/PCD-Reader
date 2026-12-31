package L2;

import java.io.File;

/* JADX INFO: renamed from: L2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0054e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f1072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1074c;
    public final long d;

    public C0054e(File file, String str, String str2, long j4) {
        this.f1072a = file;
        this.f1073b = str;
        this.f1074c = str2;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0054e)) {
            return false;
        }
        C0054e c0054e = (C0054e) obj;
        return K3.i.a(this.f1072a, c0054e.f1072a) && K3.i.a(this.f1073b, c0054e.f1073b) && K3.i.a(this.f1074c, c0054e.f1074c) && this.d == c0054e.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.f1074c.hashCode() + ((this.f1073b.hashCode() + (this.f1072a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "MultipartFilePart(file=" + this.f1072a + ", fileName=" + this.f1073b + ", contentType=" + this.f1074c + ", length=" + this.d + ")";
    }
}
