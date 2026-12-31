package X3;

import K.C0040p;
import p065p3.I;
import p065p3.J;

/* JADX INFO: loaded from: classes.dex */
public final class l implements e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2990k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f2991l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f2992m;
    public final Object n;

    public l(K3.o oVar, e eVar, C0040p c0040p) {
        this.f2991l = oVar;
        this.f2992m = eVar;
        this.n = c0040p;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // X3.e
    public final Object b(Object obj, p106z3.c cVar) {
        k kVar;
        l lVar;
        e eVar;
        p065p3.p pVar;
        switch (this.f2990k) {
            case 0:
                if (cVar instanceof k) {
                    kVar = (k) cVar;
                    int i4 = kVar.f2989r;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        kVar.f2989r = i4 - Integer.MIN_VALUE;
                    } else {
                        kVar = new k(this, cVar);
                    }
                } else {
                    kVar = new k(this, cVar);
                }
                Object objInvoke = kVar.f2987p;
                A3.a aVar = A3.a.f67k;
                int i5 = kVar.f2989r;
                p097w3.h hVar = p097w3.h.f9088a;
                if (i5 != 0) {
                    if (i5 != 1) {
                        if (i5 == 2) {
                            obj = kVar.f2986o;
                            lVar = kVar.n;
                            p095w1.g.n(objInvoke);
                            if (!((Boolean) objInvoke).booleanValue()) {
                                ((K3.o) lVar.f2991l).f897k = true;
                                eVar = (e) lVar.f2992m;
                                kVar.n = null;
                                kVar.f2986o = null;
                                kVar.f2989r = 3;
                                if (eVar.b(obj, kVar) == aVar) {
                                    return aVar;
                                }
                            }
                        } else if (i5 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                    p095w1.g.n(objInvoke);
                } else {
                    p095w1.g.n(objInvoke);
                    if (((K3.o) this.f2991l).f897k) {
                        e eVar2 = (e) this.f2992m;
                        kVar.f2989r = 1;
                        if (eVar2.b(obj, kVar) == aVar) {
                            return aVar;
                        }
                    } else {
                        C0040p c0040p = (C0040p) this.n;
                        kVar.n = this;
                        kVar.f2986o = obj;
                        kVar.f2989r = 2;
                        objInvoke = c0040p.invoke(obj, kVar);
                        if (objInvoke == aVar) {
                            return aVar;
                        }
                        lVar = this;
                        if (!((Boolean) objInvoke).booleanValue()) {
                            ((K3.o) lVar.f2991l).f897k = true;
                            eVar = (e) lVar.f2992m;
                            kVar.n = null;
                            kVar.f2986o = null;
                            kVar.f2989r = 3;
                            if (eVar.b(obj, kVar) == aVar) {
                                return aVar;
                            }
                        }
                    }
                }
                return hVar;
            case 1:
                Object objB = Y3.k.b((p106z3.h) this.f2991l, obj, this.f2992m, (Y3.q) this.n, cVar);
                return objB == A3.a.f67k ? objB : p097w3.h.f9088a;
            default:
                if (cVar instanceof p065p3.p) {
                    pVar = (p065p3.p) cVar;
                    int i6 = pVar.f7917o;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        pVar.f7917o = i6 - Integer.MIN_VALUE;
                    } else {
                        pVar = new p065p3.p(this, cVar);
                    }
                } else {
                    pVar = new p065p3.p(this, cVar);
                }
                Object obj2 = pVar.n;
                A3.a aVar2 = A3.a.f67k;
                int i7 = pVar.f7917o;
                if (i7 == 0) {
                    p095w1.g.n(obj2);
                    e eVar3 = (e) this.f2992m;
                    Double d = (Double) J.c(((N.b) obj).c((N.e) this.f2991l), ((I) this.n).f7871m);
                    pVar.f7917o = 1;
                    if (eVar3.b(d, pVar) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p095w1.g.n(obj2);
                }
                return p097w3.h.f9088a;
        }
    }

    public l(e eVar, N.e eVar2, I i4) {
        this.f2992m = eVar;
        this.f2991l = eVar2;
        this.n = i4;
    }

    public l(e eVar, p106z3.h hVar) {
        this.f2991l = hVar;
        this.f2992m = Z3.a.k(hVar);
        this.n = new Y3.q(eVar, null);
    }
}
