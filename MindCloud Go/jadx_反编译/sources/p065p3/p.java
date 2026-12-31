package p065p3;

import B3.c;
import X3.l;

/* JADX INFO: loaded from: classes.dex */
public final class p extends c {
    public /* synthetic */ Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7917o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ l f7918p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(l lVar, p106z3.c cVar) {
        super(cVar);
        this.f7918p = lVar;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.n = obj;
        this.f7917o |= Integer.MIN_VALUE;
        return this.f7918p.b(null, this);
    }
}
