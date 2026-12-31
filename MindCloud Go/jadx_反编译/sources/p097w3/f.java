package p097w3;

import J3.a;
import K3.i;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class f implements a, Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f9084k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile Object f9085l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f9086m;

    public f(a aVar) {
        i.e(aVar, "initializer");
        this.f9084k = aVar;
        this.f9085l = g.f9087a;
        this.f9086m = this;
    }

    @Override // p097w3.a
    public final boolean a() {
        return this.f9085l != g.f9087a;
    }

    @Override // p097w3.a
    public final Object getValue() {
        Object objInvoke;
        Object obj = this.f9085l;
        g gVar = g.f9087a;
        if (obj != gVar) {
            return obj;
        }
        synchronized (this.f9086m) {
            objInvoke = this.f9085l;
            if (objInvoke == gVar) {
                a aVar = this.f9084k;
                i.b(aVar);
                objInvoke = aVar.invoke();
                this.f9085l = objInvoke;
                this.f9084k = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
