package Z3;

import U3.AbstractC0101a;
import U3.AbstractC0121v;

/* JADX INFO: loaded from: classes.dex */
public class q extends AbstractC0101a implements B3.d {
    public final p106z3.c n;

    public q(p106z3.c cVar, p106z3.h hVar) {
        super(hVar, true);
        this.n = cVar;
    }

    @Override // U3.X
    public final boolean E() {
        return true;
    }

    @Override // B3.d
    public final B3.d d() {
        p106z3.c cVar = this.n;
        if (cVar instanceof B3.d) {
            return (B3.d) cVar;
        }
        return null;
    }

    @Override // U3.X
    public void m(Object obj) {
        a.h(AbstractC0121v.h(obj), p000a.a.U(this.n));
    }

    @Override // U3.X
    public void n(Object obj) {
        this.n.resumeWith(AbstractC0121v.h(obj));
    }
}
