package p087u2;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class n implements m, Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final transient Object f8669k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final m f8670l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile transient boolean f8671m;
    public transient Object n;

    public n(m mVar) {
        this.f8670l = mVar;
    }

    @Override // p087u2.m
    public final Object get() {
        if (!this.f8671m) {
            synchronized (this.f8669k) {
                try {
                    if (!this.f8671m) {
                        Object obj = this.f8670l.get();
                        this.n = obj;
                        this.f8671m = true;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.n;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.f8671m) {
            obj = "<supplier that returned " + this.n + ">";
        } else {
            obj = this.f8670l;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
