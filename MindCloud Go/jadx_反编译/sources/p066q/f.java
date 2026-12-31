package p066q;

import k2.a;

/* JADX INFO: loaded from: classes.dex */
public final class f extends a {
    @Override // k2.a
    public final boolean d(h hVar, d dVar, d dVar2) {
        synchronized (hVar) {
            try {
                if (hVar.f7972l != dVar) {
                    return false;
                }
                hVar.f7972l = dVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // k2.a
    public final boolean e(h hVar, Object obj, Object obj2) {
        synchronized (hVar) {
            try {
                if (hVar.f7971k != obj) {
                    return false;
                }
                hVar.f7971k = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // k2.a
    public final boolean f(h hVar, g gVar, g gVar2) {
        synchronized (hVar) {
            try {
                if (hVar.f7973m != gVar) {
                    return false;
                }
                hVar.f7973m = gVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // k2.a
    public final void y(g gVar, g gVar2) {
        gVar.f7967b = gVar2;
    }

    @Override // k2.a
    public final void z(g gVar, Thread thread) {
        gVar.f7966a = thread;
    }
}
