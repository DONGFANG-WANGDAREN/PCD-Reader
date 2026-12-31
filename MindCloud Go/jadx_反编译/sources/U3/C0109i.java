package U3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: U3.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0109i extends T {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f2383f;

    public /* synthetic */ C0109i(int i4, Object obj) {
        this.f2382e = i4;
        this.f2383f = obj;
    }

    @Override // U3.T
    public final boolean k() {
        switch (this.f2382e) {
            case 0:
                return true;
            case 1:
                return false;
            default:
                return false;
        }
    }

    @Override // U3.T
    public final void l(Throwable th) {
        switch (this.f2382e) {
            case 0:
                C0107g c0107g = (C0107g) this.f2383f;
                Throwable thQ = c0107g.q(j());
                if (c0107g.v()) {
                    Z3.f fVar = (Z3.f) c0107g.n;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Z3.f.f3290r;
                    while (true) {
                        Object obj = atomicReferenceFieldUpdater.get(fVar);
                        Y.a aVar = Z3.a.f3282c;
                        if (K3.i.a(obj, aVar)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(fVar, aVar, thQ)) {
                                if (atomicReferenceFieldUpdater.get(fVar) != aVar) {
                                }
                            }
                            break;
                        } else if (obj instanceof Throwable) {
                            break;
                        } else {
                            while (true) {
                                if (!atomicReferenceFieldUpdater.compareAndSet(fVar, obj, null)) {
                                    if (atomicReferenceFieldUpdater.get(fVar) != obj) {
                                    }
                                }
                            }
                        }
                    }
                }
                c0107g.n(thQ);
                if (!c0107g.v()) {
                    c0107g.o();
                }
                break;
            case 1:
                ((Function1) this.f2383f).invoke(th);
                break;
            default:
                U u = (U) this.f2383f;
                Object obj2 = X.f2365k.get(j());
                if (!(obj2 instanceof C0115o)) {
                    u.resumeWith(AbstractC0121v.l(obj2));
                } else {
                    u.resumeWith(p095w1.g.e(((C0115o) obj2).f2391a));
                }
                break;
        }
    }
}
