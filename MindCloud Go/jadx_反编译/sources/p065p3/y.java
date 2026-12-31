package p065p3;

import B3.c;
import K.C0042s;

/* JADX INFO: loaded from: classes.dex */
public final class y extends c {
    public /* synthetic */ Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7949o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0042s f7950p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(C0042s c0042s, p106z3.c cVar) {
        super(cVar);
        this.f7950p = c0042s;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        this.n = obj;
        this.f7949o |= Integer.MIN_VALUE;
        return this.f7950p.b(null, this);
    }
}
