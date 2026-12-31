package K;

import U3.AbstractC0121v;
import java.io.Serializable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class G extends B3.h implements Function1 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f703o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f704p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ O f705q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Object f706r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f707s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Serializable f708t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public G(O o4, p106z3.h hVar, Function2 function2, p106z3.c cVar) {
        super(1, cVar);
        this.f705q = o4;
        this.f707s = hVar;
        this.f708t = (B3.h) function2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:33:0x007b  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v2, types: [B3.h, kotlin.jvm.functions.Function2] */
    @Override // B3.a
    public final Object f(Object obj) throws Throwable {
        K3.r rVar;
        K3.p pVar;
        C0027c c0027c;
        Object obj2;
        int iHashCode;
        switch (this.f703o) {
            case 0:
                K3.p pVar2 = (K3.p) this.f708t;
                K3.r rVar2 = (K3.r) this.f707s;
                A3.a aVar = A3.a.f67k;
                int i4 = this.f704p;
                O o4 = this.f705q;
                try {
                    if (i4 != 0) {
                        if (i4 == 1) {
                            rVar = (K3.r) ((Serializable) this.f706r);
                            p095w1.g.n(obj);
                        } else {
                            if (i4 != 2) {
                                if (i4 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                pVar2 = (K3.p) ((Serializable) this.f706r);
                                p095w1.g.n(obj);
                                pVar2.f898k = ((Number) obj).intValue();
                                return p097w3.h.f9088a;
                            }
                            pVar = (K3.p) ((Serializable) this.f706r);
                            p095w1.g.n(obj);
                        }
                        pVar.f898k = ((Number) obj).intValue();
                        return p097w3.h.f9088a;
                    }
                    p095w1.g.n(obj);
                    this.f706r = rVar2;
                    this.f704p = 1;
                    obj = o4.i(this);
                    if (obj == aVar) {
                        return aVar;
                    }
                    rVar = rVar2;
                    rVar.f900k = obj;
                    j0 j0VarG = o4.g();
                    this.f706r = pVar2;
                    this.f704p = 2;
                    obj = j0VarG.a();
                    if (obj == aVar) {
                        return aVar;
                    }
                    pVar = pVar2;
                    pVar.f898k = ((Number) obj).intValue();
                    return p097w3.h.f9088a;
                } catch (C0026b unused) {
                    Object obj3 = rVar2.f900k;
                    this.f706r = pVar2;
                    this.f704p = 3;
                    obj = o4.j(obj3, true, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                }
            default:
                A3.a aVar2 = A3.a.f67k;
                int i5 = this.f704p;
                O o5 = this.f705q;
                if (i5 != 0) {
                    if (i5 == 1) {
                        p095w1.g.n(obj);
                    } else {
                        if (i5 != 2) {
                            if (i5 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Object obj4 = this.f706r;
                            p095w1.g.n(obj);
                            return obj4;
                        }
                        c0027c = (C0027c) this.f706r;
                        p095w1.g.n(obj);
                    }
                    obj2 = c0027c.f776b;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    if (iHashCode == c0027c.f777c) {
                        throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                    }
                    if (!K3.i.a(c0027c.f776b, obj)) {
                        this.f706r = obj;
                        this.f704p = 3;
                        if (o5.j(obj, true, this) == aVar2) {
                            return aVar2;
                        }
                    }
                    return obj;
                }
                p095w1.g.n(obj);
                this.f704p = 1;
                obj = O.f(o5, true, this);
                if (obj == aVar2) {
                    return aVar2;
                }
                c0027c = (C0027c) obj;
                p106z3.h hVar = (p106z3.h) this.f707s;
                I i6 = new I((B3.h) this.f708t, c0027c, null);
                this.f706r = c0027c;
                this.f704p = 2;
                obj = AbstractC0121v.n(hVar, i6, this);
                if (obj == aVar2) {
                    return aVar2;
                }
                obj2 = c0027c.f776b;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                if (iHashCode == c0027c.f777c) {
                    throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                }
                if (!K3.i.a(c0027c.f776b, obj)) {
                    this.f706r = obj;
                    this.f704p = 3;
                    if (o5.j(obj, true, this) == aVar2) {
                        return aVar2;
                    }
                }
                return obj;
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [B3.h, kotlin.jvm.functions.Function2] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p106z3.c cVar = (p106z3.c) obj;
        switch (this.f703o) {
            case 0:
                return new G((K3.r) this.f707s, this.f705q, (K3.p) this.f708t, cVar).f(p097w3.h.f9088a);
            default:
                return new G(this.f705q, (p106z3.h) this.f707s, (Function2) this.f708t, cVar).f(p097w3.h.f9088a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(K3.r rVar, O o4, K3.p pVar, p106z3.c cVar) {
        super(1, cVar);
        this.f707s = rVar;
        this.f705q = o4;
        this.f708t = pVar;
    }
}
