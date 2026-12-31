package Y3;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p106z3.h f3175k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3176l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final W3.a f3177m;

    public e(p106z3.h hVar, int i4, W3.a aVar) {
        this.f3175k = hVar;
        this.f3176l = i4;
        this.f3177m = aVar;
    }

    public abstract Object a(W3.q qVar, p106z3.c cVar);

    @Override // X3.d
    public Object o(X3.e eVar, p106z3.c cVar) throws Throwable {
        c cVar2 = new c(eVar, this, null);
        Z3.q qVar = new Z3.q(cVar, cVar.getContext());
        Object objD0 = p000a.a.d0(qVar, qVar, cVar2);
        return objD0 == A3.a.f67k ? objD0 : p097w3.h.f9088a;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        p106z3.i iVar = p106z3.i.f9439k;
        p106z3.h hVar = this.f3175k;
        if (hVar != iVar) {
            arrayList.add("context=" + hVar);
        }
        int i4 = this.f3176l;
        if (i4 != -3) {
            arrayList.add("capacity=" + i4);
        }
        W3.a aVar = W3.a.f2678k;
        W3.a aVar2 = this.f3177m;
        if (aVar2 != aVar) {
            arrayList.add("onBufferOverflow=" + aVar2);
        }
        return getClass().getSimpleName() + '[' + p100x3.g.w(arrayList, ", ", null, null, null, 62) + ']';
    }
}
