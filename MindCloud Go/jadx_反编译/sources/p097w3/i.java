package p097w3;

import J3.a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class i implements a, Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f9089k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f9090l;

    @Override // p097w3.a
    public final boolean a() {
        return this.f9090l != g.f9087a;
    }

    @Override // p097w3.a
    public final Object getValue() {
        if (this.f9090l == g.f9087a) {
            a aVar = this.f9089k;
            K3.i.b(aVar);
            this.f9090l = aVar.invoke();
            this.f9089k = null;
        }
        return this.f9090l;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
