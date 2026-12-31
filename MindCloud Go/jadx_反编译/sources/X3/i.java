package X3;

import K.C0041q;

/* JADX INFO: loaded from: classes.dex */
public final class i implements d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C1.l f2979k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0041q f2980l;

    public i(C1.l lVar, C0041q c0041q) {
        this.f2979k = lVar;
        this.f2980l = c0041q;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // X3.d
    public final Object o(e eVar, p106z3.c cVar) throws Throwable {
        h hVar;
        i iVar;
        t tVar;
        C0041q c0041q;
        Y3.l lVar;
        Throwable th;
        Y3.l lVar2;
        C0041q c0041q2;
        if (cVar instanceof h) {
            hVar = (h) cVar;
            int i4 = hVar.f2975o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                hVar.f2975o = i4 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, cVar);
            }
        } else {
            hVar = new h(this, cVar);
        }
        Object obj = hVar.n;
        A3.a aVar = A3.a.f67k;
        int i5 = hVar.f2975o;
        if (i5 == 0) {
            p095w1.g.n(obj);
            try {
                C1.l lVar3 = this.f2979k;
                hVar.f2977q = this;
                hVar.f2978r = eVar;
                hVar.f2975o = 1;
                if (lVar3.o(eVar, hVar) != aVar) {
                    iVar = this;
                    p106z3.h hVar2 = hVar.f184l;
                    K3.i.b(hVar2);
                    lVar = new Y3.l(eVar, hVar2);
                    c0041q2 = iVar.f2980l;
                    hVar.f2977q = lVar;
                    hVar.f2978r = null;
                    hVar.f2975o = 3;
                    if (c0041q2.invoke(lVar, null, hVar) != aVar) {
                        lVar2 = lVar;
                        lVar2.g();
                        return p097w3.h.f9088a;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                iVar = this;
                tVar = new t(th);
                c0041q = iVar.f2980l;
                hVar.f2977q = th;
                hVar.f2978r = null;
                hVar.f2975o = 2;
                if (r.a(tVar, c0041q, th, hVar) == aVar) {
                    throw th;
                }
            }
            return aVar;
        }
        if (i5 != 1) {
            if (i5 == 2) {
                Throwable th3 = (Throwable) hVar.f2977q;
                p095w1.g.n(obj);
                throw th3;
            }
            if (i5 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVar2 = (Y3.l) hVar.f2977q;
            try {
                p095w1.g.n(obj);
                lVar2.g();
                return p097w3.h.f9088a;
            } catch (Throwable th4) {
                th = th4;
                lVar2.g();
                throw th;
            }
        }
        eVar = hVar.f2978r;
        iVar = (i) hVar.f2977q;
        try {
            p095w1.g.n(obj);
            p106z3.h hVar3 = hVar.f184l;
            K3.i.b(hVar3);
            lVar = new Y3.l(eVar, hVar3);
            try {
                c0041q2 = iVar.f2980l;
                hVar.f2977q = lVar;
                hVar.f2978r = null;
                hVar.f2975o = 3;
                if (c0041q2.invoke(lVar, null, hVar) != aVar) {
                    lVar2 = lVar;
                    lVar2.g();
                    return p097w3.h.f9088a;
                }
            } catch (Throwable th5) {
                th = th5;
                lVar2 = lVar;
                lVar2.g();
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            tVar = new t(th);
            c0041q = iVar.f2980l;
            hVar.f2977q = th;
            hVar.f2978r = null;
            hVar.f2975o = 2;
            if (r.a(tVar, c0041q, th, hVar) == aVar) {
                throw th;
            }
        }
        return aVar;
    }
}
