package p084t2;

import p021e2.s;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f8525a = new i();

    public final void a(Object obj) {
        this.f8525a.d(obj);
    }

    public final void b(Exception exc) {
        i iVar = this.f8525a;
        iVar.getClass();
        s.e(exc, "Exception must not be null");
        synchronized (iVar.f8531a) {
            try {
                if (iVar.f8533c) {
                    return;
                }
                iVar.f8533c = true;
                iVar.f8535f = exc;
                iVar.f8532b.g(iVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
