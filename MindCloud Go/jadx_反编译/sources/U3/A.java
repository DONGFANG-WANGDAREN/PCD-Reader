package U3;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class A extends b4.i {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2341m;

    public A(int i4) {
        super(0L, false);
        this.f2341m = i4;
    }

    public abstract p106z3.c c();

    public Throwable e(Object obj) {
        C0115o c0115o = obj instanceof C0115o ? (C0115o) obj : null;
        if (c0115o != null) {
            return c0115o.f2391a;
        }
        return null;
    }

    public final void g(Throwable th) {
        AbstractC0121v.e(new I3.a("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th), c().getContext());
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            p106z3.c cVarC = c();
            K3.i.c(cVarC, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            Z3.f fVar = (Z3.f) cVarC;
            B3.c cVar = fVar.f3291o;
            Object obj = fVar.f3293q;
            p106z3.h context = cVar.getContext();
            Object objL = Z3.a.l(context, obj);
            O o4 = null;
            h0 h0VarM = objL != Z3.a.d ? AbstractC0121v.m(cVar, context, objL) : null;
            try {
                p106z3.h context2 = cVar.getContext();
                Object objI = i();
                Throwable thE = e(objI);
                if (thE == null) {
                    int i4 = this.f2341m;
                    boolean z4 = true;
                    if (i4 != 1 && i4 != 2) {
                        z4 = false;
                    }
                    if (z4) {
                        o4 = (O) context2.c(C0118s.f2397l);
                    }
                }
                if (o4 != null && !o4.a()) {
                    CancellationException cancellationExceptionW = ((X) o4).w();
                    b(cancellationExceptionW);
                    cVar.resumeWith(p095w1.g.e(cancellationExceptionW));
                } else if (thE != null) {
                    cVar.resumeWith(p095w1.g.e(thE));
                } else {
                    cVar.resumeWith(f(objI));
                }
            } finally {
                if (h0VarM == null || h0VarM.U()) {
                    Z3.a.g(context, objL);
                }
            }
        } catch (Throwable th) {
            g(th);
        }
    }

    public void b(CancellationException cancellationException) {
    }

    public Object f(Object obj) {
        return obj;
    }
}
