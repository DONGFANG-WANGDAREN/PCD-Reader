package K;

import U3.AbstractC0121v;
import U3.C0113m;
import U3.C0115o;
import U3.InterfaceC0112l;
import U3.InterfaceC0119t;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class O implements InterfaceC0032h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p008b2.g f732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0119t f733c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f735f;
    public U3.c0 g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final B2.b f737i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final B2.b f740l;
    public final C1.l d = new C1.l(new C0043t(this, null));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c4.c f734e = new c4.c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1.l f736h = new C1.l(6);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p097w3.f f738j = p093w.k.h(new C0037m(this, 1));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p097w3.f f739k = p093w.k.h(new C0037m(this, 0));

    public O(U u, List list, p008b2.g gVar, InterfaceC0119t interfaceC0119t) {
        this.f731a = u;
        this.f732b = gVar;
        this.f733c = interfaceC0119t;
        this.f737i = new B2.b(this, list);
        this.f740l = new B2.b(interfaceC0119t, new K(this), new L(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(O o4, B3.c cVar) {
        C0044u c0044u;
        c4.c cVar2;
        if (cVar instanceof C0044u) {
            c0044u = (C0044u) cVar;
            int i4 = c0044u.f859r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0044u.f859r = i4 - Integer.MIN_VALUE;
            } else {
                c0044u = new C0044u(o4, cVar);
            }
        } else {
            c0044u = new C0044u(o4, cVar);
        }
        Object obj = c0044u.f857p;
        A3.a aVar = A3.a.f67k;
        int i5 = c0044u.f859r;
        if (i5 == 0) {
            p095w1.g.n(obj);
            cVar2 = o4.f734e;
            c0044u.n = o4;
            c0044u.f856o = cVar2;
            c0044u.f859r = 1;
            if (cVar2.c(c0044u) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4.c cVar3 = c0044u.f856o;
            O o5 = c0044u.n;
            p095w1.g.n(obj);
            cVar2 = cVar3;
            o4 = o5;
        }
        try {
            int i6 = o4.f735f - 1;
            o4.f735f = i6;
            if (i6 == 0) {
                U3.c0 c0Var = o4.g;
                if (c0Var != null) {
                    c0Var.b(null);
                }
                o4.g = null;
            }
            return p097w3.h.f9088a;
        } finally {
            cVar2.e(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0076, code lost:
    
        if (r9 == r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0079, code lost:
    
        r8 = r11;
        r11 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ba, code lost:
    
        if (r9 == r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [B3.h, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r2v9, types: [B3.h, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r9v0, types: [K.O] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v9, types: [K.O] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(O o4, b0 b0Var, B3.c cVar) {
        C0046w c0046w;
        InterfaceC0112l interfaceC0112l;
        C0113m c0113m;
        ?? r9;
        ?? r4;
        p106z3.h hVar;
        Object objB;
        ?? r10;
        if (cVar instanceof C0046w) {
            c0046w = (C0046w) cVar;
            int i4 = c0046w.f866s;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0046w.f866s = i4 - Integer.MIN_VALUE;
            } else {
                c0046w = new C0046w(o4, cVar);
            }
        } else {
            c0046w = new C0046w(o4, cVar);
        }
        Object objE = c0046w.f864q;
        A3.a aVar = A3.a.f67k;
        int i5 = c0046w.f866s;
        boolean z4 = true;
        try {
            if (i5 != 0) {
                try {
                    if (i5 == 1) {
                        interfaceC0112l = (InterfaceC0112l) c0046w.n;
                    } else if (i5 == 2) {
                        C0113m c0113m2 = c0046w.f863p;
                        O o5 = c0046w.f862o;
                        b0 b0Var2 = (b0) c0046w.n;
                        p095w1.g.n(objE);
                        c0113m = c0113m2;
                        r9 = o5;
                        b0Var = b0Var2;
                    } else {
                        if (i5 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC0112l = (InterfaceC0112l) c0046w.n;
                    }
                    p095w1.g.n(objE);
                    r10 = interfaceC0112l;
                } catch (Throwable th) {
                    th = th;
                    objE = p095w1.g.e(th);
                    r10 = o4;
                }
                Throwable thA = p097w3.e.a(objE);
                C0113m c0113m3 = (C0113m) r10;
                if (thA == null) {
                    c0113m3.F(objE);
                } else {
                    c0113m3.getClass();
                    c0113m3.F(new C0115o(thA, false));
                }
                return p097w3.h.f9088a;
            }
            p095w1.g.n(objE);
            c0113m = b0Var.f774b;
            try {
                k0 k0VarK = o4.f736h.k();
                if (k0VarK instanceof C0027c) {
                    ?? r5 = b0Var.f773a;
                    p106z3.h hVar2 = b0Var.d;
                    c0046w.n = c0113m;
                    c0046w.f866s = 1;
                    try {
                        objB = o4.g().b(new G((O) o4, hVar2, (Function2) r5, (p106z3.c) null), c0046w);
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        o4 = c0113m;
                        objE = p095w1.g.e(th);
                        r10 = o4;
                    }
                } else {
                    if (!(k0VarK instanceof c0)) {
                        z4 = k0VarK instanceof l0;
                    }
                    if (!z4) {
                        if (k0VarK instanceof a0) {
                            throw ((a0) k0VarK).f772b;
                        }
                        throw new Q1.a();
                    }
                    if (k0VarK != b0Var.f775c) {
                        K3.i.c(k0VarK, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>");
                        throw ((c0) k0VarK).f778b;
                    }
                    c0046w.n = b0Var;
                    c0046w.f862o = o4;
                    c0046w.f863p = c0113m;
                    c0046w.f866s = 2;
                    Object objH = o4.h(c0046w);
                    r9 = o4;
                    if (objH == aVar) {
                    }
                }
                return aVar;
            } catch (Throwable th3) {
                th = th3;
                o4 = c0113m;
                objE = p095w1.g.e(th);
                r10 = o4;
            }
            objB = r9.g().b(new G((O) r9, hVar, (Function2) r4, (p106z3.c) null), c0046w);
        } catch (Throwable th4) {
            th = th4;
            th = th;
            o4 = c0113m;
            objE = p095w1.g.e(th);
            r10 = o4;
        }
        r4 = b0Var.f773a;
        hVar = b0Var.d;
        c0046w.n = c0113m;
        c0046w.f862o = null;
        c0046w.f863p = null;
        c0046w.f866s = 3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(O o4, B3.c cVar) {
        C0047x c0047x;
        c4.c cVar2;
        if (cVar instanceof C0047x) {
            c0047x = (C0047x) cVar;
            int i4 = c0047x.f870r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0047x.f870r = i4 - Integer.MIN_VALUE;
            } else {
                c0047x = new C0047x(o4, cVar);
            }
        } else {
            c0047x = new C0047x(o4, cVar);
        }
        Object obj = c0047x.f868p;
        A3.a aVar = A3.a.f67k;
        int i5 = c0047x.f870r;
        if (i5 == 0) {
            p095w1.g.n(obj);
            cVar2 = o4.f734e;
            c0047x.n = o4;
            c0047x.f867o = cVar2;
            c0047x.f870r = 1;
            if (cVar2.c(c0047x) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4.c cVar3 = c0047x.f867o;
            O o5 = c0047x.n;
            p095w1.g.n(obj);
            cVar2 = cVar3;
            o4 = o5;
        }
        try {
            int i6 = o4.f735f + 1;
            o4.f735f = i6;
            if (i6 == 1) {
                o4.g = AbstractC0121v.g(o4.f733c, null, new C0049z(o4, null), 3);
            }
            return p097w3.h.f9088a;
        } finally {
            cVar2.e(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e(O o4, boolean z4, p106z3.c cVar) throws Throwable {
        B b5;
        O o5;
        k0 k0Var;
        O o6;
        p097w3.c cVar2;
        k0 k0Var2;
        if (cVar instanceof B) {
            b5 = (B) cVar;
            int i4 = b5.f682s;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                b5.f682s = i4 - Integer.MIN_VALUE;
            } else {
                b5 = new B(o4, cVar);
            }
        } else {
            b5 = new B(o4, cVar);
        }
        Object objC = b5.f680q;
        A3.a aVar = A3.a.f67k;
        int i5 = b5.f682s;
        if (i5 == 0) {
            p095w1.g.n(objC);
            k0 k0VarK = o4.f736h.k();
            if (k0VarK instanceof l0) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            j0 j0VarG = o4.g();
            b5.n = o4;
            b5.f678o = k0VarK;
            b5.f679p = z4;
            b5.f682s = 1;
            Integer numA = j0VarG.a();
            if (numA != aVar) {
                o5 = o4;
                k0Var = k0VarK;
                objC = numA;
            }
            return aVar;
        }
        if (i5 != 1) {
            if (i5 == 2) {
                o6 = b5.n;
                p095w1.g.n(objC);
                cVar2 = (p097w3.c) objC;
                k0Var2 = (k0) cVar2.f9080k;
                if (((Boolean) cVar2.f9081l).booleanValue()) {
                    o6.f736h.p(k0Var2);
                }
                return k0Var2;
            }
            if (i5 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o6 = b5.n;
            p095w1.g.n(objC);
            cVar2 = (p097w3.c) objC;
            k0Var2 = (k0) cVar2.f9080k;
            if (((Boolean) cVar2.f9081l).booleanValue()) {
                o6.f736h.p(k0Var2);
            }
            return k0Var2;
        }
        z4 = b5.f679p;
        k0Var = b5.f678o;
        o5 = b5.n;
        p095w1.g.n(objC);
        int iIntValue = ((Number) objC).intValue();
        boolean z5 = k0Var instanceof C0027c;
        int i6 = z5 ? k0Var.f824a : -1;
        if (z5 && iIntValue == i6) {
            return k0Var;
        }
        if (z4) {
            j0 j0VarG2 = o5.g();
            C c5 = new C(o5, null);
            b5.n = o5;
            b5.f678o = null;
            b5.f682s = 2;
            objC = j0VarG2.b(c5, b5);
            if (objC != aVar) {
                o6 = o5;
                cVar2 = (p097w3.c) objC;
                k0Var2 = (k0) cVar2.f9080k;
                if (((Boolean) cVar2.f9081l).booleanValue()) {
                    o6.f736h.p(k0Var2);
                }
                return k0Var2;
            }
        } else {
            j0 j0VarG3 = o5.g();
            D d = new D(o5, i6, null);
            b5.n = o5;
            b5.f678o = null;
            b5.f682s = 3;
            objC = j0VarG3.c(d, b5);
            if (objC != aVar) {
                o6 = o5;
                cVar2 = (p097w3.c) objC;
                k0Var2 = (k0) cVar2.f9080k;
                if (((Boolean) cVar2.f9081l).booleanValue()) {
                    o6.f736h.p(k0Var2);
                }
                return k0Var2;
            }
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e6 A[Catch: b -> 0x00a7, TryCatch #2 {b -> 0x00a7, blocks: (B:36:0x00a2, B:70:0x013f, B:41:0x00b0, B:67:0x0122, B:49:0x00cd, B:57:0x00e6, B:58:0x00ea, B:53:0x00d6, B:64:0x0110), top: B:77:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0100  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x013c, code lost:
    
        if (r10 == r1) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f(O o4, boolean z4, B3.c cVar) {
        E e5;
        int iHashCode;
        Integer numA;
        Object obj;
        O o5;
        int i4;
        C0026b c0026b;
        Object objB;
        K3.p pVar;
        K3.r rVar;
        if (cVar instanceof E) {
            e5 = (E) cVar;
            int i5 = e5.f697v;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                e5.f697v = i5 - Integer.MIN_VALUE;
            } else {
                e5 = new E(o4, cVar);
            }
        } else {
            e5 = new E(o4, cVar);
        }
        Object objA = e5.f696t;
        A3.a aVar = A3.a.f67k;
        try {
            switch (e5.f697v) {
                case 0:
                    p095w1.g.n(objA);
                    if (!z4) {
                        j0 j0VarG = o4.g();
                        e5.n = o4;
                        e5.f694r = z4;
                        e5.f697v = 3;
                        objA = j0VarG.a();
                        if (objA != aVar) {
                            int iIntValue = ((Number) objA).intValue();
                            j0 j0VarG2 = o4.g();
                            F f3 = new F(o4, iIntValue, null);
                            e5.n = o4;
                            e5.f694r = z4;
                            e5.f697v = 4;
                            objA = j0VarG2.c(f3, e5);
                            break;
                        }
                    } else {
                        e5.n = o4;
                        e5.f694r = z4;
                        e5.f697v = 1;
                        objA = o4.i(e5);
                        if (objA != aVar) {
                            iHashCode = objA != null ? objA.hashCode() : 0;
                            j0 j0VarG3 = o4.g();
                            e5.n = o4;
                            e5.f691o = objA;
                            e5.f694r = z4;
                            e5.f695s = iHashCode;
                            e5.f697v = 2;
                            numA = j0VarG3.a();
                            if (numA != aVar) {
                                obj = objA;
                                objA = numA;
                                o5 = o4;
                                i4 = iHashCode;
                                return new C0027c(i4, ((Number) objA).intValue(), obj);
                            }
                        }
                    }
                    return aVar;
                case 1:
                    z4 = e5.f694r;
                    o4 = (O) e5.n;
                    p095w1.g.n(objA);
                    if (objA != null) {
                    }
                    j0 j0VarG4 = o4.g();
                    e5.n = o4;
                    e5.f691o = objA;
                    e5.f694r = z4;
                    e5.f695s = iHashCode;
                    e5.f697v = 2;
                    numA = j0VarG4.a();
                    if (numA != aVar) {
                        obj = objA;
                        objA = numA;
                        o5 = o4;
                        i4 = iHashCode;
                        return new C0027c(i4, ((Number) objA).intValue(), obj);
                    }
                    return aVar;
                case 2:
                    i4 = e5.f695s;
                    z4 = e5.f694r;
                    obj = e5.f691o;
                    o5 = (O) e5.n;
                    try {
                        p095w1.g.n(objA);
                        return new C0027c(i4, ((Number) objA).intValue(), obj);
                    } catch (C0026b e6) {
                        e = e6;
                        o4 = o5;
                        K3.r rVar2 = new K3.r();
                        p008b2.g gVar = o4.f732b;
                        e5.n = o4;
                        e5.f691o = e;
                        e5.f692p = rVar2;
                        e5.f693q = rVar2;
                        e5.f694r = z4;
                        e5.f697v = 5;
                        throw e;
                    }
                case 3:
                    z4 = e5.f694r;
                    o4 = (O) e5.n;
                    p095w1.g.n(objA);
                    int iIntValue2 = ((Number) objA).intValue();
                    j0 j0VarG5 = o4.g();
                    F f5 = new F(o4, iIntValue2, null);
                    e5.n = o4;
                    e5.f694r = z4;
                    e5.f697v = 4;
                    objA = j0VarG5.c(f5, e5);
                    break;
                case 4:
                    boolean z5 = e5.f694r;
                    p095w1.g.n(objA);
                    return (C0027c) objA;
                case M.j.STRING_FIELD_NUMBER /* 5 */:
                    boolean z6 = e5.f694r;
                    K3.r rVar3 = e5.f693q;
                    K3.r rVar4 = (K3.r) e5.f692p;
                    C0026b c0026b2 = (C0026b) e5.f691o;
                    O o6 = (O) e5.n;
                    p095w1.g.n(objA);
                    rVar3.f900k = objA;
                    K3.p pVar2 = new K3.p();
                    try {
                        G g = new G(rVar4, o6, pVar2, (p106z3.c) null);
                        e5.n = c0026b2;
                        e5.f691o = rVar4;
                        e5.f692p = pVar2;
                        e5.f693q = null;
                        e5.f697v = 6;
                        if (z6) {
                            o6.getClass();
                            objB = g.invoke(e5);
                        } else {
                            objB = o6.g().b(new C0045v(g, null), e5);
                        }
                        if (objB != aVar) {
                            pVar = pVar2;
                            rVar = rVar4;
                            Object obj2 = rVar.f900k;
                            return new C0027c(obj2 != null ? obj2.hashCode() : 0, pVar.f898k, obj2);
                        }
                        return aVar;
                    } catch (Throwable th) {
                        th = th;
                        c0026b = c0026b2;
                        p093w.j.a(c0026b, th);
                        throw c0026b;
                    }
                case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    pVar = (K3.p) e5.f692p;
                    rVar = (K3.r) e5.f691o;
                    c0026b = (C0026b) e5.n;
                    try {
                        p095w1.g.n(objA);
                        Object obj3 = rVar.f900k;
                        return new C0027c(obj3 != null ? obj3.hashCode() : 0, pVar.f898k, obj3);
                    } catch (Throwable th2) {
                        th = th2;
                        p093w.j.a(c0026b, th);
                        throw c0026b;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (C0026b e7) {
            e = e7;
        }
    }

    @Override // K.InterfaceC0032h
    public final Object a(Function2 function2, B3.h hVar) {
        p106z3.h hVar2 = hVar.f184l;
        K3.i.b(hVar2);
        o0 o0Var = (o0) hVar2.c(n0.f839k);
        if (o0Var != null) {
            o0Var.d(this);
        }
        return AbstractC0121v.n(new o0(o0Var, this), new J(this, function2, null), hVar);
    }

    public final j0 g() {
        return (j0) this.f739k.getValue();
    }

    @Override // K.InterfaceC0032h
    public final X3.d getData() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0063, code lost:
    
        if (r4.l(r0) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(B3.c cVar) throws Throwable {
        A a4;
        O o4;
        int iIntValue;
        int i4;
        Throwable th;
        O o5;
        if (cVar instanceof A) {
            a4 = (A) cVar;
            int i5 = a4.f677r;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                a4.f677r = i5 - Integer.MIN_VALUE;
            } else {
                a4 = new A(this, cVar);
            }
        } else {
            a4 = new A(this, cVar);
        }
        Object objA = a4.f675p;
        Object obj = A3.a.f67k;
        int i6 = a4.f677r;
        try {
            if (i6 == 0) {
                p095w1.g.n(objA);
                j0 j0VarG = g();
                a4.n = this;
                a4.f677r = 1;
                objA = j0VarG.a();
                if (objA != obj) {
                    o4 = this;
                }
                return obj;
            }
            if (i6 != 1) {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = a4.f674o;
                o5 = a4.n;
                try {
                    p095w1.g.n(objA);
                    return p097w3.h.f9088a;
                } catch (Throwable th2) {
                    th = th2;
                    o5.f736h.p(new c0(th, i4));
                    throw th;
                }
            }
            o4 = a4.n;
            p095w1.g.n(objA);
            B2.b bVar = o4.f737i;
            a4.n = o4;
            a4.f674o = iIntValue;
            a4.f677r = 2;
        } catch (Throwable th3) {
            i4 = iIntValue;
            th = th3;
            o5 = o4;
            o5.f736h.p(new c0(th, i4));
            throw th;
        }
        iIntValue = ((Number) objA).intValue();
    }

    public final Object i(B3.c cVar) {
        return ((X) this.f738j.getValue()).a(new C0041q(3, (p106z3.c) null), cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(Object obj, boolean z4, B3.c cVar) {
        M m4;
        K3.p pVar;
        if (cVar instanceof M) {
            m4 = (M) cVar;
            int i4 = m4.f724q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                m4.f724q = i4 - Integer.MIN_VALUE;
            } else {
                m4 = new M(this, cVar);
            }
        } else {
            m4 = new M(this, cVar);
        }
        Object obj2 = m4.f722o;
        A3.a aVar = A3.a.f67k;
        int i5 = m4.f724q;
        if (i5 == 0) {
            p095w1.g.n(obj2);
            K3.p pVar2 = new K3.p();
            X x = (X) this.f738j.getValue();
            N n = new N(pVar2, this, obj, z4, null);
            m4.n = pVar2;
            m4.f724q = 1;
            if (x.b(n, m4) == aVar) {
                return aVar;
            }
            pVar = pVar2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pVar = m4.n;
            p095w1.g.n(obj2);
        }
        return new Integer(pVar.f898k);
    }
}
