package W3;

import U3.AbstractC0101a;
import U3.AbstractC0121v;
import U3.C0115o;
import U3.P;
import U3.W;
import U3.X;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class p extends AbstractC0101a implements q, g {
    public final c n;

    public p(p106z3.h hVar, c cVar) {
        super(hVar, true);
        this.n = cVar;
    }

    @Override // U3.AbstractC0101a
    public final void R(Throwable th, boolean z4) {
        if (this.n.f(th, false) || z4) {
            return;
        }
        AbstractC0121v.e(th, this.f2368m);
    }

    @Override // U3.AbstractC0101a
    public final void S(Object obj) {
        this.n.f(null, false);
    }

    public final void U(o oVar) {
        c cVar = this.n;
        cVar.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f2691t;
        while (!atomicReferenceFieldUpdater.compareAndSet(cVar, null, oVar)) {
            if (atomicReferenceFieldUpdater.get(cVar) != null) {
                while (true) {
                    Object obj = atomicReferenceFieldUpdater.get(cVar);
                    Y.a aVar = e.f2707q;
                    if (obj != aVar) {
                        if (obj == e.f2708r) {
                            throw new IllegalStateException("Another handler was already registered and successfully invoked");
                        }
                        throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
                    }
                    Y.a aVar2 = e.f2708r;
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(cVar, aVar, aVar2)) {
                            oVar.invoke(cVar.m());
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(cVar) == aVar);
                }
            }
        }
    }

    @Override // U3.X, U3.O
    public final void b(CancellationException cancellationException) {
        Object obj = X.f2365k.get(this);
        if (obj instanceof C0115o) {
            return;
        }
        if ((obj instanceof W) && ((W) obj).e()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new P(r(), null, this);
        }
        p(cancellationException);
    }

    @Override // W3.s
    public final Object g(Object obj, p106z3.c cVar) {
        return this.n.g(obj, cVar);
    }

    @Override // W3.s
    public final Object j(Object obj) {
        return this.n.j(obj);
    }

    @Override // U3.X
    public final void p(CancellationException cancellationException) {
        this.n.f(cancellationException, true);
        o(cancellationException);
    }
}
