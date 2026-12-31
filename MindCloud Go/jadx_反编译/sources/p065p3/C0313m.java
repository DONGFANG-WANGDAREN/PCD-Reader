package p065p3;

import A3.a;
import K.C0039o;
import N.b;
import X3.e;
import X3.n;
import p095w1.g;
import p097w3.h;
import p106z3.c;

/* JADX INFO: renamed from: p3.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0313m implements e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7906k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ e f7907l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f7908m;

    public /* synthetic */ C0313m(e eVar, N.e eVar2, int i4) {
        this.f7906k = i4;
        this.f7907l = eVar;
        this.f7908m = eVar2;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:72:0x0127  */
    /* JADX WARN: Code duplicated, block: B:89:0x0171  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // X3.e
    public final Object b(Object obj, c cVar) {
        C0312l c0312l;
        r rVar;
        v vVar;
        x xVar;
        n nVar;
        Object obj2;
        Object obj3;
        C0313m c0313m;
        switch (this.f7906k) {
            case 0:
                if (cVar instanceof C0312l) {
                    c0312l = (C0312l) cVar;
                    int i4 = c0312l.f7904o;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c0312l.f7904o = i4 - Integer.MIN_VALUE;
                    } else {
                        c0312l = new C0312l(this, cVar);
                    }
                } else {
                    c0312l = new C0312l(this, cVar);
                }
                Object obj4 = c0312l.n;
                a aVar = a.f67k;
                int i5 = c0312l.f7904o;
                if (i5 == 0) {
                    g.n(obj4);
                    Object objC = ((b) obj).c((N.e) this.f7908m);
                    c0312l.f7904o = 1;
                    if (this.f7907l.b(objC, c0312l) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g.n(obj4);
                }
                return h.f9088a;
            case 1:
                if (cVar instanceof r) {
                    rVar = (r) cVar;
                    int i6 = rVar.f7924o;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        rVar.f7924o = i6 - Integer.MIN_VALUE;
                    } else {
                        rVar = new r(this, cVar);
                    }
                } else {
                    rVar = new r(this, cVar);
                }
                Object obj5 = rVar.n;
                a aVar2 = a.f67k;
                int i7 = rVar.f7924o;
                if (i7 == 0) {
                    g.n(obj5);
                    Object objC2 = ((b) obj).c((N.e) this.f7908m);
                    rVar.f7924o = 1;
                    if (this.f7907l.b(objC2, rVar) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g.n(obj5);
                }
                return h.f9088a;
            case 2:
                if (cVar instanceof v) {
                    vVar = (v) cVar;
                    int i8 = vVar.f7940o;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        vVar.f7940o = i8 - Integer.MIN_VALUE;
                    } else {
                        vVar = new v(this, cVar);
                    }
                } else {
                    vVar = new v(this, cVar);
                }
                Object obj6 = vVar.n;
                a aVar3 = a.f67k;
                int i9 = vVar.f7940o;
                if (i9 == 0) {
                    g.n(obj6);
                    Object objC3 = ((b) obj).c((N.e) this.f7908m);
                    vVar.f7940o = 1;
                    if (this.f7907l.b(objC3, vVar) == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g.n(obj6);
                }
                return h.f9088a;
            case 3:
                if (cVar instanceof x) {
                    xVar = (x) cVar;
                    int i10 = xVar.f7947o;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        xVar.f7947o = i10 - Integer.MIN_VALUE;
                    } else {
                        xVar = new x(this, cVar);
                    }
                } else {
                    xVar = new x(this, cVar);
                }
                Object obj7 = xVar.n;
                a aVar4 = a.f67k;
                int i11 = xVar.f7947o;
                if (i11 == 0) {
                    g.n(obj7);
                    Object objC4 = ((b) obj).c((N.e) this.f7908m);
                    xVar.f7947o = 1;
                    if (this.f7907l.b(objC4, xVar) == aVar4) {
                        return aVar4;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g.n(obj7);
                }
                return h.f9088a;
            default:
                if (cVar instanceof n) {
                    nVar = (n) cVar;
                    int i12 = nVar.f2997p;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        nVar.f2997p = i12 - Integer.MIN_VALUE;
                    } else {
                        nVar = new n(this, cVar);
                    }
                } else {
                    nVar = new n(this, cVar);
                }
                Object obj8 = nVar.f2996o;
                a aVar5 = a.f67k;
                int i13 = nVar.f2997p;
                boolean z4 = true;
                if (i13 != 0) {
                    if (i13 == 1) {
                        Object obj9 = nVar.f2999r;
                        C0313m c0313m2 = nVar.n;
                        g.n(obj8);
                        obj3 = obj9;
                        c0313m = c0313m2;
                        obj2 = obj8;
                    } else {
                        if (i13 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c0313m = nVar.n;
                        g.n(obj8);
                    }
                    if (z4) {
                        return h.f9088a;
                    }
                    throw new Y3.a(c0313m);
                }
                g.n(obj8);
                C0039o c0039o = (C0039o) this.f7908m;
                nVar.n = this;
                nVar.f2999r = obj;
                nVar.f2997p = 1;
                Object objInvoke = c0039o.invoke(obj, nVar);
                if (objInvoke == aVar5) {
                    return aVar5;
                }
                obj2 = objInvoke;
                obj3 = obj;
                c0313m = this;
                if (((Boolean) obj2).booleanValue()) {
                    e eVar = c0313m.f7907l;
                    nVar.n = c0313m;
                    nVar.f2999r = null;
                    nVar.f2997p = 2;
                    if (eVar.b(obj3, nVar) == aVar5) {
                        return aVar5;
                    }
                } else {
                    z4 = false;
                }
                if (z4) {
                    return h.f9088a;
                }
                throw new Y3.a(c0313m);
        }
    }

    public C0313m(C0039o c0039o, e eVar) {
        this.f7906k = 4;
        this.f7908m = c0039o;
        this.f7907l = eVar;
    }
}
