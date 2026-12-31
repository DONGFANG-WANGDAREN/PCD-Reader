package Z3;

import U3.A;
import U3.AbstractC0121v;
import U3.C0115o;
import U3.H;
import U3.f0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class f extends A implements B3.d, p106z3.c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3290r = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final U3.r n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final B3.c f3291o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Object f3292p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Object f3293q;

    public f(U3.r rVar, B3.c cVar) {
        super(-1);
        this.n = rVar;
        this.f3291o = cVar;
        this.f3292p = a.f3281b;
        this.f3293q = a.k(cVar.getContext());
    }

    @Override // B3.d
    public final B3.d d() {
        return this.f3291o;
    }

    @Override // p106z3.c
    public final p106z3.h getContext() {
        return this.f3291o.getContext();
    }

    @Override // U3.A
    public final Object i() {
        Object obj = this.f3292p;
        this.f3292p = a.f3281b;
        return obj;
    }

    @Override // p106z3.c
    public final void resumeWith(Object obj) {
        Throwable thA = p097w3.e.a(obj);
        Object c0115o = thA == null ? obj : new C0115o(thA, false);
        B3.c cVar = this.f3291o;
        p106z3.h context = cVar.getContext();
        U3.r rVar = this.n;
        if (rVar.e(context)) {
            this.f3292p = c0115o;
            this.f2341m = 0;
            rVar.d(cVar.getContext(), this);
            return;
        }
        H hA = f0.a();
        if (hA.f2349m >= 4294967296L) {
            this.f3292p = c0115o;
            this.f2341m = 0;
            p100x3.e eVar = hA.f2350o;
            if (eVar == null) {
                eVar = new p100x3.e();
                hA.f2350o = eVar;
            }
            eVar.addLast(this);
            return;
        }
        hA.k(true);
        try {
            p106z3.h context2 = cVar.getContext();
            Object objL = a.l(context2, this.f3293q);
            try {
                cVar.resumeWith(obj);
                a.g(context2, objL);
                while (hA.n()) {
                }
            } catch (Throwable th) {
                a.g(context2, objL);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                g(th2);
            } finally {
                hA.h(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.n + ", " + AbstractC0121v.k(this.f3291o) + ']';
    }

    @Override // U3.A
    public final p106z3.c c() {
        return this;
    }
}
