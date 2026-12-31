package Z3;

import U3.AbstractC0121v;
import U3.C0115o;
import U3.C0116p;
import U3.C0118s;
import U3.H;
import U3.O;
import U3.X;
import U3.e0;
import U3.f0;
import U3.h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y.a f3280a = new Y.a("CLOSED", 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Y.a f3281b = new Y.a("UNDEFINED", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Y.a f3282c = new Y.a("REUSABLE_CLAIMED", 1);
    public static final Y.a d = new Y.a("NO_THREAD_ELEMENTS", 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0116p f3283e = new C0116p(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0116p f3284f = new C0116p(5);
    public static final C0116p g = new C0116p(6);

    public static final void a(int i4) {
        if (i4 < 1) {
            throw new IllegalArgumentException(A2.j.i(i4, "Expected positive parallelism level, but got ").toString());
        }
    }

    public static final Object b(r rVar, long j4, Function2 function2) {
        while (true) {
            if (rVar.f3310c >= j4 && !rVar.c()) {
                return rVar;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b.f3285a;
            Object obj = atomicReferenceFieldUpdater.get(rVar);
            Y.a aVar = f3280a;
            if (obj == aVar) {
                return aVar;
            }
            r rVar2 = (r) ((b) obj);
            if (rVar2 == null) {
                rVar2 = (r) function2.invoke(Long.valueOf(rVar.f3310c + 1), rVar);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(rVar, null, rVar2)) {
                        if (rVar.c()) {
                            rVar.d();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(rVar) == null);
            }
            rVar = rVar2;
        }
    }

    public static final r c(Object obj) {
        if (obj != f3280a) {
            return (r) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final void d(Throwable th, p106z3.h hVar) {
        Throwable runtimeException;
        Iterator it = d.f3288a.iterator();
        while (it.hasNext()) {
            try {
                ((V3.b) it.next()).d(th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    p093w.j.a(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            p093w.j.a(th, new e(hVar));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static final boolean e(Object obj) {
        return obj == f3280a;
    }

    public static final Object f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void g(p106z3.h hVar, Object obj) {
        if (obj == d) {
            return;
        }
        if (!(obj instanceof v)) {
            Object objI = hVar.i(null, f3284f);
            K3.i.c(objI, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            A2.j.r(objI);
            throw null;
        }
        v vVar = (v) obj;
        e0[] e0VarArr = vVar.f3315b;
        int length = e0VarArr.length - 1;
        if (length < 0) {
            return;
        }
        e0 e0Var = e0VarArr[length];
        K3.i.b(null);
        Object obj2 = vVar.f3314a[length];
        throw null;
    }

    public static final void h(Object obj, p106z3.c cVar) {
        if (!(cVar instanceof f)) {
            cVar.resumeWith(obj);
            return;
        }
        f fVar = (f) cVar;
        U3.r rVar = fVar.n;
        Throwable thA = p097w3.e.a(obj);
        Object c0115o = thA == null ? obj : new C0115o(thA, false);
        B3.c cVar2 = fVar.f3291o;
        if (rVar.e(cVar2.getContext())) {
            fVar.f3292p = c0115o;
            fVar.f2341m = 1;
            rVar.d(cVar2.getContext(), fVar);
            return;
        }
        H hA = f0.a();
        if (hA.f2349m >= 4294967296L) {
            fVar.f3292p = c0115o;
            fVar.f2341m = 1;
            p100x3.e eVar = hA.f2350o;
            if (eVar == null) {
                eVar = new p100x3.e();
                hA.f2350o = eVar;
            }
            eVar.addLast(fVar);
            return;
        }
        hA.k(true);
        try {
            O o4 = (O) cVar2.getContext().c(C0118s.f2397l);
            if (o4 == null || o4.a()) {
                Object obj2 = fVar.f3293q;
                p106z3.h context = cVar2.getContext();
                Object objL = l(context, obj2);
                h0 h0VarM = objL != d ? AbstractC0121v.m(cVar2, context, objL) : null;
                try {
                    cVar2.resumeWith(obj);
                    if (h0VarM == null || h0VarM.U()) {
                        g(context, objL);
                    }
                } catch (Throwable th) {
                    if (h0VarM == null || h0VarM.U()) {
                        g(context, objL);
                    }
                    throw th;
                }
            } else {
                fVar.resumeWith(p095w1.g.e(((X) o4).w()));
            }
            while (hA.n()) {
            }
        } catch (Throwable th2) {
            try {
                fVar.g(th2);
            } finally {
                hA.h(true);
            }
        }
    }

    public static final long i(String str, long j4, long j5, long j6) {
        String property;
        int i4 = t.f3312a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j4;
        }
        Long lM0 = T3.o.m0(property);
        if (lM0 == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lM0.longValue();
        if (j5 <= jLongValue && jLongValue <= j6) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j5 + ".." + j6 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int j(int i4, int i5, String str) {
        return (int) i(str, i4, 1, (i5 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    public static final Object k(p106z3.h hVar) {
        Object objI = hVar.i(0, f3283e);
        K3.i.b(objI);
        return objI;
    }

    public static final Object l(p106z3.h hVar, Object obj) {
        if (obj == null) {
            obj = k(hVar);
        }
        if (obj == 0) {
            return d;
        }
        if (obj instanceof Integer) {
            return hVar.i(new v(((Number) obj).intValue(), hVar), g);
        }
        A2.j.r(obj);
        throw null;
    }
}
