package X3;

/* JADX INFO: loaded from: classes.dex */
public final class c extends Y3.e {
    public final z1.j n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final z1.j f2967o;

    public c(z1.j jVar, p106z3.h hVar, int i4, W3.a aVar) {
        super(hVar, i4, aVar);
        this.n = jVar;
        this.f2967o = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Y3.e
    public final Object a(W3.q qVar, p106z3.c cVar) {
        b bVar;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i4 = bVar.f2966q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bVar.f2966q = i4 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, (B3.c) cVar);
            }
        } else {
            bVar = new b(this, (B3.c) cVar);
        }
        Object obj = bVar.f2964o;
        A3.a aVar = A3.a.f67k;
        int i5 = bVar.f2966q;
        p097w3.h hVar = p097w3.h.f9088a;
        if (i5 == 0) {
            p095w1.g.n(obj);
            bVar.n = qVar;
            bVar.f2966q = 1;
            Object objInvoke = this.n.invoke(qVar, bVar);
            if (objInvoke != aVar) {
                objInvoke = hVar;
            }
            if (objInvoke == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qVar = bVar.n;
            p095w1.g.n(obj);
        }
        if (((W3.p) qVar).n.s()) {
            return hVar;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    @Override // Y3.e
    public final String toString() {
        return "block[" + this.n + "] -> " + super.toString();
    }
}
