package p006b0;

import java.util.Objects;
import p004a3.b;
import p091v2.M;

/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n0 f4290b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M f4291a;

    static {
        b bVar = new b(2);
        bVar.f3376l = M.i(2, 1, 5);
        f4290b = new n0(bVar);
    }

    public n0(b bVar) {
        this.f4291a = (M) bVar.f3376l;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof n0) && this.f4291a.equals(((n0) obj).f4291a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.f4291a, null, null, bool, bool, bool, bool, bool);
    }
}
