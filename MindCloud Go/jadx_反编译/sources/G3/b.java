package G3;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f479b;

    public b(File file, List list) {
        this.f478a = file;
        this.f479b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f478a.equals(bVar.f478a) && this.f479b.equals(bVar.f479b);
    }

    public final int hashCode() {
        return this.f479b.hashCode() + (this.f478a.hashCode() * 31);
    }

    public final String toString() {
        return "FilePathComponents(root=" + this.f478a + ", segments=" + this.f479b + ')';
    }
}
