package p017d2;

import java.util.Arrays;
import p008b2.c;
import p021e2.s;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f4978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4979b;

    public /* synthetic */ n(b bVar, c cVar) {
        this.f4978a = bVar;
        this.f4979b = cVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof n)) {
            n nVar = (n) obj;
            if (s.f(this.f4978a, nVar.f4978a) && s.f(this.f4979b, nVar.f4979b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4978a, this.f4979b});
    }

    public final String toString() {
        j jVar = new j(this);
        jVar.f0(this.f4978a, "key");
        jVar.f0(this.f4979b, "feature");
        return jVar.toString();
    }
}
