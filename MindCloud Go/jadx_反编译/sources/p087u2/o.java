package p087u2;

import p006b0.C0177l;

/* JADX INFO: loaded from: classes.dex */
public final class o implements m {
    public static final C0177l n = new C0177l(2);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f8672k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile m f8673l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f8674m;

    public o(m mVar) {
        this.f8673l = mVar;
    }

    @Override // p087u2.m
    public final Object get() {
        m mVar = this.f8673l;
        C0177l c0177l = n;
        if (mVar != c0177l) {
            synchronized (this.f8672k) {
                try {
                    if (this.f8673l != c0177l) {
                        Object obj = this.f8673l.get();
                        this.f8674m = obj;
                        this.f8673l = c0177l;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f8674m;
    }

    public final String toString() {
        Object obj = this.f8673l;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == n) {
            obj = "<supplier that returned " + this.f8674m + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
