package K;

import java.util.Set;

/* JADX INFO: renamed from: K.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0042s implements X3.e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f850k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ X3.e f851l;

    public /* synthetic */ C0042s(X3.e eVar, int i4) {
        this.f850k = i4;
        this.f851l = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // X3.e
    public final Object b(Object obj, p106z3.c cVar) throws Throwable {
        r rVar;
        p065p3.y yVar;
        switch (this.f850k) {
            case 0:
                if (cVar instanceof r) {
                    rVar = (r) cVar;
                    int i4 = rVar.f848o;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        rVar.f848o = i4 - Integer.MIN_VALUE;
                    } else {
                        rVar = new r(this, cVar);
                    }
                } else {
                    rVar = new r(this, cVar);
                }
                Object obj2 = rVar.n;
                A3.a aVar = A3.a.f67k;
                int i5 = rVar.f848o;
                if (i5 == 0) {
                    p095w1.g.n(obj2);
                    k0 k0Var = (k0) obj;
                    if (k0Var instanceof c0) {
                        throw ((c0) k0Var).f778b;
                    }
                    if (!(k0Var instanceof C0027c)) {
                        if (k0Var instanceof a0 ? true : k0Var instanceof l0) {
                            throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        }
                        throw new Q1.a();
                    }
                    Object obj3 = ((C0027c) k0Var).f776b;
                    rVar.f848o = 1;
                    if (this.f851l.b(obj3, rVar) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p095w1.g.n(obj2);
                }
                return p097w3.h.f9088a;
            default:
                if (cVar instanceof p065p3.y) {
                    yVar = (p065p3.y) cVar;
                    int i6 = yVar.f7949o;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        yVar.f7949o = i6 - Integer.MIN_VALUE;
                    } else {
                        yVar = new p065p3.y(this, cVar);
                    }
                } else {
                    yVar = new p065p3.y(this, cVar);
                }
                Object obj4 = yVar.n;
                A3.a aVar2 = A3.a.f67k;
                int i7 = yVar.f7949o;
                if (i7 == 0) {
                    p095w1.g.n(obj4);
                    Set setKeySet = ((N.b) obj).a().keySet();
                    yVar.f7949o = 1;
                    if (this.f851l.b(setKeySet, yVar) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p095w1.g.n(obj4);
                }
                return p097w3.h.f9088a;
        }
    }
}
