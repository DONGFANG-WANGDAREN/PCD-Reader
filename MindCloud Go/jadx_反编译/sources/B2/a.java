package B2;

import K3.h;
import h3.o;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M2.f f160a;

    public a(M2.f fVar) {
        this.f160a = fVar;
    }

    public final h a() {
        return new h(1, this.f160a, o.class, "success", "success(Ljava/lang/Object;)V", 0, 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a) || obj == null) {
            return false;
        }
        return a().equals(((a) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }
}
