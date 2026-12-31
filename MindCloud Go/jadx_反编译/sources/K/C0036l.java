package K;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: K.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0036l extends B3.h implements Function1 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object f825o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Serializable f826p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Object f827q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Object f828r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Iterator f829s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f830t;
    public int u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ O f831v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ B2.b f832w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0036l(O o4, B2.b bVar, p106z3.c cVar) {
        super(1, cVar);
        this.f831v = o4;
        this.f832w = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00db  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:39:0x0103  */
    /* JADX WARN: Code duplicated, block: B:48:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:21:0x00a1->B:50:?, LOOP_END, SYNTHETIC] */
    @Override // B3.a
    public final Object f(Object obj) {
        c4.a cVar;
        K3.o oVar;
        K3.r rVar;
        K3.r rVar2;
        Iterator it;
        c4.a aVar;
        K3.o oVar2;
        K3.r rVar3;
        C0035k c0035k;
        c4.c cVar2;
        K3.r rVar4;
        K3.o oVar3;
        Function2 function2;
        c4.a aVar2;
        Object obj2;
        int iHashCode;
        Integer numA;
        int i4;
        A3.a aVar3 = A3.a.f67k;
        int i5 = this.u;
        B2.b bVar = this.f832w;
        O o4 = this.f831v;
        if (i5 == 0) {
            p095w1.g.n(obj);
            cVar = new c4.c();
            oVar = new K3.o();
            rVar = new K3.r();
            this.f825o = cVar;
            this.f826p = oVar;
            this.f827q = rVar;
            this.f828r = rVar;
            this.u = 1;
            obj = O.f(o4, true, this);
            if (obj != aVar3) {
                rVar2 = rVar;
            }
            return aVar3;
        }
        if (i5 == 1) {
            rVar = (K3.r) this.f828r;
            rVar2 = (K3.r) this.f827q;
            oVar = (K3.o) this.f826p;
            cVar = (c4.a) this.f825o;
            p095w1.g.n(obj);
        } else {
            if (i5 == 2) {
                it = this.f829s;
                c0035k = (C0035k) this.f828r;
                rVar3 = (K3.r) this.f827q;
                oVar2 = (K3.o) this.f826p;
                aVar = (c4.a) this.f825o;
                p095w1.g.n(obj);
                while (it.hasNext()) {
                    function2 = (Function2) it.next();
                    this.f825o = aVar;
                    this.f826p = oVar2;
                    this.f827q = rVar3;
                    this.f828r = c0035k;
                    this.f829s = it;
                    this.u = 2;
                    if (function2.invoke(c0035k, this) == aVar3) {
                        return aVar3;
                    }
                }
                rVar2 = rVar3;
                oVar = oVar2;
                cVar = aVar;
                bVar.n = null;
                this.f825o = oVar;
                this.f826p = rVar2;
                this.f827q = cVar;
                this.f828r = null;
                this.f829s = null;
                this.u = 3;
                cVar2 = (c4.c) cVar;
                if (cVar2.c(this) != aVar3) {
                    rVar4 = rVar2;
                    oVar3 = oVar;
                    aVar2 = cVar2;
                    oVar3.f897k = true;
                    ((c4.c) aVar2).e(null);
                    obj2 = rVar4.f900k;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    j0 j0VarG = o4.g();
                    this.f825o = obj2;
                    this.f826p = null;
                    this.f827q = null;
                    this.f830t = iHashCode;
                    this.u = 4;
                    numA = j0VarG.a();
                    if (numA != aVar3) {
                        i4 = iHashCode;
                        obj = numA;
                    }
                }
                return aVar3;
            }
            if (i5 == 3) {
                c4.a aVar4 = (c4.a) this.f827q;
                rVar4 = (K3.r) this.f826p;
                oVar3 = (K3.o) this.f825o;
                p095w1.g.n(obj);
                aVar2 = aVar4;
                try {
                    oVar3.f897k = true;
                    ((c4.c) aVar2).e(null);
                    obj2 = rVar4.f900k;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    j0 j0VarG2 = o4.g();
                    this.f825o = obj2;
                    this.f826p = null;
                    this.f827q = null;
                    this.f830t = iHashCode;
                    this.u = 4;
                    numA = j0VarG2.a();
                    if (numA != aVar3) {
                        i4 = iHashCode;
                        obj = numA;
                    }
                    return aVar3;
                } catch (Throwable th) {
                    ((c4.c) aVar2).e(null);
                    throw th;
                }
            }
            if (i5 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i4 = this.f830t;
            obj2 = this.f825o;
            p095w1.g.n(obj);
        }
        return new C0027c(i4, ((Number) obj).intValue(), obj2);
        rVar.f900k = ((C0027c) obj).f776b;
        C0035k c0035k2 = new C0035k(cVar, oVar, rVar2, o4);
        List list = (List) bVar.n;
        if (list != null) {
            it = list.iterator();
            aVar = cVar;
            oVar2 = oVar;
            rVar3 = rVar2;
            c0035k = c0035k2;
            while (it.hasNext()) {
                function2 = (Function2) it.next();
                this.f825o = aVar;
                this.f826p = oVar2;
                this.f827q = rVar3;
                this.f828r = c0035k;
                this.f829s = it;
                this.u = 2;
                if (function2.invoke(c0035k, this) == aVar3) {
                }
            }
            rVar2 = rVar3;
            oVar = oVar2;
            cVar = aVar;
            bVar.n = null;
            this.f825o = oVar;
            this.f826p = rVar2;
            this.f827q = cVar;
            this.f828r = null;
            this.f829s = null;
            this.u = 3;
            cVar2 = (c4.c) cVar;
            if (cVar2.c(this) != aVar3) {
                rVar4 = rVar2;
                oVar3 = oVar;
                aVar2 = cVar2;
                oVar3.f897k = true;
                ((c4.c) aVar2).e(null);
                obj2 = rVar4.f900k;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                j0 j0VarG3 = o4.g();
                this.f825o = obj2;
                this.f826p = null;
                this.f827q = null;
                this.f830t = iHashCode;
                this.u = 4;
                numA = j0VarG3.a();
                if (numA != aVar3) {
                    i4 = iHashCode;
                    obj = numA;
                    return new C0027c(i4, ((Number) obj).intValue(), obj2);
                }
            }
        } else {
            bVar.n = null;
            this.f825o = oVar;
            this.f826p = rVar2;
            this.f827q = cVar;
            this.f828r = null;
            this.f829s = null;
            this.u = 3;
            cVar2 = (c4.c) cVar;
            if (cVar2.c(this) != aVar3) {
                rVar4 = rVar2;
                oVar3 = oVar;
                aVar2 = cVar2;
                oVar3.f897k = true;
                ((c4.c) aVar2).e(null);
                obj2 = rVar4.f900k;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                j0 j0VarG4 = o4.g();
                this.f825o = obj2;
                this.f826p = null;
                this.f827q = null;
                this.f830t = iHashCode;
                this.u = 4;
                numA = j0VarG4.a();
                if (numA != aVar3) {
                    i4 = iHashCode;
                    obj = numA;
                    return new C0027c(i4, ((Number) obj).intValue(), obj2);
                }
            }
        }
        return aVar3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new C0036l(this.f831v, this.f832w, (p106z3.c) obj).f(p097w3.h.f9088a);
    }
}
