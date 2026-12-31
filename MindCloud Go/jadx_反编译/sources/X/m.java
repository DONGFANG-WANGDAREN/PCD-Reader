package X;

import U.C0088m;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0088m f2774b = new C0088m();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2775c;
    public boolean d;

    public m(Object obj) {
        this.f2773a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        return this.f2773a.equals(((m) obj).f2773a);
    }

    public final int hashCode() {
        return this.f2773a.hashCode();
    }
}
