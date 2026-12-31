package p017d2;

import T2.d;
import java.util.Arrays;
import p021e2.s;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f4942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p013c2.b f4943c;
    public final String d;

    public b(d dVar, p013c2.b bVar, String str) {
        this.f4942b = dVar;
        this.f4943c = bVar;
        this.d = str;
        this.f4941a = Arrays.hashCode(new Object[]{dVar, bVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return s.f(this.f4942b, bVar.f4942b) && s.f(this.f4943c, bVar.f4943c) && s.f(this.d, bVar.d);
    }

    public final int hashCode() {
        return this.f4941a;
    }
}
