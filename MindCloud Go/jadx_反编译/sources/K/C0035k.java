package K;

import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: K.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0035k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c4.a f821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K3.o f822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K3.r f823c;
    public final /* synthetic */ O d;

    public C0035k(c4.a aVar, K3.o oVar, K3.r rVar, O o4) {
        this.f821a = aVar;
        this.f822b = oVar;
        this.f823c = rVar;
        this.d = o4;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b6 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:21:0x0050, B:36:0x00ae, B:38:0x00b6), top: B:53:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(C0031g c0031g, B3.c cVar) throws Throwable {
        C0034j c0034j;
        O o4;
        K3.o oVar;
        K3.r rVar;
        c4.a aVar;
        Function2 function2;
        c4.a aVar2;
        c4.a aVar3;
        O o5;
        Object obj;
        K3.r rVar2;
        c4.a aVar4;
        if (cVar instanceof C0034j) {
            c0034j = (C0034j) cVar;
            int i4 = c0034j.u;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0034j.u = i4 - Integer.MIN_VALUE;
            } else {
                c0034j = new C0034j(this, cVar);
            }
        } else {
            c0034j = new C0034j(this, cVar);
        }
        Object obj2 = c0034j.f816s;
        A3.a aVar5 = A3.a.f67k;
        int i5 = c0034j.u;
        try {
            if (i5 == 0) {
                p095w1.g.n(obj2);
                c0034j.n = c0031g;
                c4.a aVar6 = this.f821a;
                c0034j.f812o = aVar6;
                K3.o oVar2 = this.f822b;
                c0034j.f813p = oVar2;
                K3.r rVar3 = this.f823c;
                c0034j.f814q = rVar3;
                o4 = this.d;
                c0034j.f815r = o4;
                c0034j.u = 1;
                c4.c cVar2 = (c4.c) aVar6;
                if (cVar2.c(c0034j) != aVar5) {
                    oVar = oVar2;
                    rVar = rVar3;
                    function2 = c0031g;
                    aVar = cVar2;
                }
                return aVar5;
            }
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = c0034j.f813p;
                    rVar2 = (K3.r) c0034j.f812o;
                    aVar2 = (c4.a) c0034j.n;
                    try {
                        p095w1.g.n(obj2);
                        aVar4 = aVar2;
                        rVar2.f900k = obj;
                        rVar = rVar2;
                        aVar2 = aVar4;
                        Object obj3 = rVar.f900k;
                        ((c4.c) aVar2).e(null);
                        return obj3;
                    } catch (Throwable th) {
                        th = th;
                        ((c4.c) aVar2).e(null);
                        throw th;
                    }
                }
                o5 = (O) c0034j.f813p;
                rVar = (K3.r) c0034j.f812o;
                aVar3 = (c4.a) c0034j.n;
                try {
                    p095w1.g.n(obj2);
                    aVar3 = aVar3;
                    if (!K3.i.a(obj2, rVar.f900k)) {
                        c0034j.n = aVar3;
                        c0034j.f812o = rVar;
                        c0034j.f813p = obj2;
                        c0034j.u = 3;
                        if (o5.j(obj2, false, c0034j) != aVar5) {
                            obj = obj2;
                            rVar2 = rVar;
                            aVar4 = aVar3;
                            rVar2.f900k = obj;
                            rVar = rVar2;
                            aVar2 = aVar4;
                        }
                        return aVar5;
                    }
                    aVar2 = aVar3;
                    Object obj4 = rVar.f900k;
                    ((c4.c) aVar2).e(null);
                    return obj4;
                } catch (Throwable th2) {
                    th = th2;
                    aVar2 = aVar3;
                    ((c4.c) aVar2).e(null);
                    throw th;
                }
            }
            O o6 = c0034j.f815r;
            rVar = c0034j.f814q;
            oVar = (K3.o) c0034j.f813p;
            c4.a aVar7 = (c4.a) c0034j.f812o;
            Function2 function3 = (Function2) c0034j.n;
            p095w1.g.n(obj2);
            o4 = o6;
            function2 = function3;
            aVar = aVar7;
            if (oVar.f897k) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj5 = rVar.f900k;
            c0034j.n = aVar;
            c0034j.f812o = rVar;
            c0034j.f813p = o4;
            c0034j.f814q = null;
            c0034j.f815r = null;
            c0034j.u = 2;
            Object objInvoke = function2.invoke(obj5, c0034j);
            if (objInvoke != aVar5) {
                aVar3 = aVar;
                obj2 = objInvoke;
                o5 = o4;
                if (!K3.i.a(obj2, rVar.f900k)) {
                    c0034j.n = aVar3;
                    c0034j.f812o = rVar;
                    c0034j.f813p = obj2;
                    c0034j.u = 3;
                    if (o5.j(obj2, false, c0034j) != aVar5) {
                        obj = obj2;
                        rVar2 = rVar;
                        aVar4 = aVar3;
                        rVar2.f900k = obj;
                        rVar = rVar2;
                        aVar2 = aVar4;
                    }
                } else {
                    aVar2 = aVar3;
                }
                Object obj6 = rVar.f900k;
                ((c4.c) aVar2).e(null);
                return obj6;
            }
            return aVar5;
        } catch (Throwable th3) {
            th = th3;
            aVar2 = aVar;
            ((c4.c) aVar2).e(null);
            throw th;
        }
    }
}
