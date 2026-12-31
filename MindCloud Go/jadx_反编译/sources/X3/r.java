package X3;

import K.C0041q;
import K.C0048y;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y.a f3010a = new Y.a("NONE", 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Y.a f3011b = new Y.a("PENDING", 1);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(t tVar, C0041q c0041q, Throwable th, B3.c cVar) {
        g gVar;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i4 = gVar.f2974p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                gVar.f2974p = i4 - Integer.MIN_VALUE;
            } else {
                gVar = new g(cVar);
            }
        } else {
            gVar = new g(cVar);
        }
        Object obj = gVar.f2973o;
        Object obj2 = A3.a.f67k;
        int i5 = gVar.f2974p;
        try {
            if (i5 == 0) {
                p095w1.g.n(obj);
                gVar.n = th;
                gVar.f2974p = 1;
                if (c0041q.invoke(tVar, th, gVar) == obj2) {
                    return obj2;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = gVar.n;
                p095w1.g.n(obj);
            }
            return p097w3.h.f9088a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                p093w.j.a(th2, th);
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    /* JADX WARN: Code duplicated, block: B:31:0x007a A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x002f, B:25:0x005e, B:29:0x0072, B:31:0x007a, B:33:0x0080, B:35:0x0086, B:38:0x0097, B:39:0x009f, B:40:0x00a0, B:41:0x00a7, B:20:0x0049, B:24:0x0054), top: B:60:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0080 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x002f, B:25:0x005e, B:29:0x0072, B:31:0x007a, B:33:0x0080, B:35:0x0086, B:38:0x0097, B:39:0x009f, B:40:0x00a0, B:41:0x00a7, B:20:0x0049, B:24:0x0054), top: B:60:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0086 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x002f, B:25:0x005e, B:29:0x0072, B:31:0x007a, B:33:0x0080, B:35:0x0086, B:38:0x0097, B:39:0x009f, B:40:0x00a0, B:41:0x00a7, B:20:0x0049, B:24:0x0054), top: B:60:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0097 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x002f, B:25:0x005e, B:29:0x0072, B:31:0x007a, B:33:0x0080, B:35:0x0086, B:38:0x0097, B:39:0x009f, B:40:0x00a0, B:41:0x00a7, B:20:0x0049, B:24:0x0054), top: B:60:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a0 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x002f, B:25:0x005e, B:29:0x0072, B:31:0x007a, B:33:0x0080, B:35:0x0086, B:38:0x0097, B:39:0x009f, B:40:0x00a0, B:41:0x00a7, B:20:0x0049, B:24:0x0054), top: B:60:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0094, code lost:
    
        if (r2.b(r11, r0) == r1) goto L37;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0094 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(e eVar, W3.p pVar, boolean z4, B3.c cVar) throws Throwable {
        f fVar;
        W3.b bVar;
        W3.r rVar;
        W3.b bVar2;
        e eVar2;
        Object obj;
        Y.a aVar;
        W3.r rVar2;
        W3.r rVar3;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i4 = fVar.f2972s;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                fVar.f2972s = i4 - Integer.MIN_VALUE;
            } else {
                fVar = new f(cVar);
            }
        } else {
            fVar = new f(cVar);
        }
        Object objB = fVar.f2971r;
        A3.a aVar2 = A3.a.f67k;
        int i5 = fVar.f2972s;
        try {
            if (i5 == 0) {
                p095w1.g.n(objB);
                if (eVar instanceof t) {
                    throw ((t) eVar).f3013k;
                }
                W3.c cVar2 = pVar.n;
                cVar2.getClass();
                bVar = new W3.b(cVar2);
                rVar2 = pVar;
                fVar.n = eVar;
                fVar.f2968o = rVar2;
                fVar.f2969p = bVar;
                fVar.f2970q = z4;
                fVar.f2972s = 1;
                objB = bVar.b(fVar);
                if (objB == aVar2) {
                    W3.b bVar3 = bVar;
                    eVar2 = eVar;
                    bVar2 = bVar3;
                    rVar = rVar2;
                    if (!((Boolean) objB).booleanValue()) {
                        if (z4) {
                            rVar.b(null);
                        }
                        return p097w3.h.f9088a;
                    }
                    obj = bVar2.f2681k;
                    aVar = W3.e.f2706p;
                    if (obj == aVar) {
                        throw new IllegalStateException("`hasNext()` has not been invoked");
                    }
                    bVar2.f2681k = aVar;
                    if (obj == W3.e.f2703l) {
                        Throwable thN = bVar2.f2683m.n();
                        int i6 = Z3.s.f3311a;
                        throw thN;
                    }
                    fVar.n = eVar2;
                    fVar.f2968o = rVar;
                    fVar.f2969p = bVar2;
                    fVar.f2970q = z4;
                    fVar.f2972s = 2;
                    rVar3 = rVar;
                }
                return aVar2;
            }
            if (i5 == 1) {
                z4 = fVar.f2970q;
                bVar2 = fVar.f2969p;
                W3.r rVar4 = fVar.f2968o;
                eVar2 = fVar.n;
                p095w1.g.n(objB);
                rVar = rVar4;
                if (!((Boolean) objB).booleanValue()) {
                    if (z4) {
                        rVar.b(null);
                    }
                    return p097w3.h.f9088a;
                }
                obj = bVar2.f2681k;
                aVar = W3.e.f2706p;
                if (obj == aVar) {
                    throw new IllegalStateException("`hasNext()` has not been invoked");
                }
                bVar2.f2681k = aVar;
                if (obj == W3.e.f2703l) {
                    Throwable thN2 = bVar2.f2683m.n();
                    int i7 = Z3.s.f3311a;
                    throw thN2;
                }
                fVar.n = eVar2;
                fVar.f2968o = rVar;
                fVar.f2969p = bVar2;
                fVar.f2970q = z4;
                fVar.f2972s = 2;
                rVar3 = rVar;
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z4 = fVar.f2970q;
                bVar2 = fVar.f2969p;
                W3.r rVar5 = fVar.f2968o;
                eVar2 = fVar.n;
                p095w1.g.n(objB);
                rVar3 = rVar5;
            }
            e eVar3 = eVar2;
            bVar = bVar2;
            eVar = eVar3;
            rVar2 = rVar3;
            fVar.n = eVar;
            fVar.f2968o = rVar2;
            fVar.f2969p = bVar;
            fVar.f2970q = z4;
            fVar.f2972s = 1;
            objB = bVar.b(fVar);
            if (objB == aVar2) {
                W3.b bVar4 = bVar;
                eVar2 = eVar;
                bVar2 = bVar4;
                rVar = rVar2;
                if (!((Boolean) objB).booleanValue()) {
                    if (z4) {
                        rVar.b(null);
                    }
                    return p097w3.h.f9088a;
                }
                obj = bVar2.f2681k;
                aVar = W3.e.f2706p;
                if (obj == aVar) {
                    throw new IllegalStateException("`hasNext()` has not been invoked");
                }
                bVar2.f2681k = aVar;
                if (obj == W3.e.f2703l) {
                    Throwable thN3 = bVar2.f2683m.n();
                    int i8 = Z3.s.f3311a;
                    throw thN3;
                }
                fVar.n = eVar2;
                fVar.f2968o = rVar;
                fVar.f2969p = bVar2;
                fVar.f2970q = z4;
                fVar.f2972s = 2;
                rVar3 = rVar;
            }
            return aVar2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (z4) {
                    CancellationException cancellationException = th instanceof CancellationException ? th : null;
                    if (cancellationException == null) {
                        cancellationException = new CancellationException("Channel was consumed, consumer had failed");
                        cancellationException.initCause(th);
                    }
                    pVar.b(cancellationException);
                }
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(d dVar, B3.c cVar) {
        o oVar;
        K3.r rVar;
        Y3.a e5;
        C0048y c0048y;
        if (cVar instanceof o) {
            oVar = (o) cVar;
            int i4 = oVar.f3002q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                oVar.f3002q = i4 - Integer.MIN_VALUE;
            } else {
                oVar = new o(cVar);
            }
        } else {
            oVar = new o(cVar);
        }
        Object obj = oVar.f3001p;
        Object obj2 = A3.a.f67k;
        int i5 = oVar.f3002q;
        if (i5 == 0) {
            p095w1.g.n(obj);
            K3.r rVar2 = new K3.r();
            C0048y c0048y2 = new C0048y(1, rVar2);
            try {
                oVar.n = rVar2;
                oVar.f3000o = c0048y2;
                oVar.f3002q = 1;
                if (dVar.o(c0048y2, oVar) == obj2) {
                    return obj2;
                }
                rVar = rVar2;
            } catch (Y3.a e6) {
                rVar = rVar2;
                e5 = e6;
                c0048y = c0048y2;
                if (e5.f3164k != c0048y) {
                    throw e5;
                }
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0048y = oVar.f3000o;
            rVar = oVar.n;
            try {
                p095w1.g.n(obj);
            } catch (Y3.a e7) {
                e5 = e7;
                if (e5.f3164k != c0048y) {
                    throw e5;
                }
            }
        }
        return rVar.f900k;
    }
}
