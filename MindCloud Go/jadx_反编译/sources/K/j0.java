package K;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c4.c f818a = new c4.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1.l f819b = new C1.l(4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1.l f820c = new C1.l(new i0(2, null));

    public j0(String str) {
    }

    public final Integer a() {
        return new Integer(((AtomicInteger) this.f819b.f215l).get());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Function1 function1, B3.c cVar) {
        g0 g0Var;
        c4.c cVar2;
        Throwable th;
        c4.a aVar;
        if (cVar instanceof g0) {
            g0Var = (g0) cVar;
            int i4 = g0Var.f804r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                g0Var.f804r = i4 - Integer.MIN_VALUE;
            } else {
                g0Var = new g0(this, cVar);
            }
        } else {
            g0Var = new g0(this, cVar);
        }
        Object obj = g0Var.f802p;
        A3.a aVar2 = A3.a.f67k;
        int i5 = g0Var.f804r;
        try {
            if (i5 == 0) {
                p095w1.g.n(obj);
                g0Var.n = function1;
                cVar2 = this.f818a;
                g0Var.f801o = cVar2;
                g0Var.f804r = 1;
                if (cVar2.c(g0Var) != aVar2) {
                }
                return aVar2;
            }
            if (i5 != 1) {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (c4.a) g0Var.n;
                try {
                    p095w1.g.n(obj);
                    ((c4.c) aVar).e(null);
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    ((c4.c) aVar).e(null);
                    throw th;
                }
            }
            c4.c cVar3 = g0Var.f801o;
            Function1 function2 = (Function1) g0Var.n;
            p095w1.g.n(obj);
            cVar2 = cVar3;
            function1 = function2;
            g0Var.n = cVar2;
            g0Var.f801o = null;
            g0Var.f804r = 2;
            Object objInvoke = function1.invoke(g0Var);
            if (objInvoke != aVar2) {
                c4.c cVar4 = cVar2;
                obj = objInvoke;
                aVar = cVar4;
                ((c4.c) aVar).e(null);
                return obj;
            }
            return aVar2;
        } catch (Throwable th3) {
            c4.c cVar5 = cVar2;
            th = th3;
            aVar = cVar5;
            ((c4.c) aVar).e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Function2 function2, B3.c cVar) throws Throwable {
        h0 h0Var;
        c4.c cVar2;
        Throwable th;
        boolean z4;
        if (cVar instanceof h0) {
            h0Var = (h0) cVar;
            int i4 = h0Var.f808r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                h0Var.f808r = i4 - Integer.MIN_VALUE;
            } else {
                h0Var = new h0(this, cVar);
            }
        } else {
            h0Var = new h0(this, cVar);
        }
        Object obj = h0Var.f806p;
        Object obj2 = A3.a.f67k;
        int i5 = h0Var.f808r;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z4 = h0Var.f805o;
            cVar2 = h0Var.n;
            try {
                p095w1.g.n(obj);
                if (z4) {
                    cVar2.e(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z4) {
                    cVar2.e(null);
                }
                throw th;
            }
        }
        p095w1.g.n(obj);
        c4.c cVar3 = this.f818a;
        boolean zD = cVar3.d();
        try {
            Object objValueOf = Boolean.valueOf(zD);
            h0Var.n = cVar3;
            h0Var.f805o = zD;
            h0Var.f808r = 1;
            Object objInvoke = function2.invoke(objValueOf, h0Var);
            if (objInvoke == obj2) {
                return obj2;
            }
            cVar2 = cVar3;
            obj = objInvoke;
            z4 = zD;
            if (z4) {
                cVar2.e(null);
            }
            return obj;
        } catch (Throwable th3) {
            cVar2 = cVar3;
            th = th3;
            z4 = zD;
            if (z4) {
                cVar2.e(null);
            }
            throw th;
        }
    }
}
