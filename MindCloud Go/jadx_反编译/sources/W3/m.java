package W3;

import U3.j0;

/* JADX INFO: loaded from: classes.dex */
public final class m extends c {
    public final a u;

    public m(int i4, a aVar) {
        super(i4);
        this.u = aVar;
        if (aVar != a.f2678k) {
            if (i4 < 1) {
                throw new IllegalArgumentException(A2.j.j("Buffered channel capacity must be at least 1, but ", i4, " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + K3.s.a(c.class).b() + " instead").toString());
        }
    }

    public final Object D(Object obj, boolean z4) {
        a aVar = this.u;
        a aVar2 = a.f2680m;
        p097w3.h hVar = p097w3.h.f9088a;
        if (aVar == aVar2) {
            Object objJ = super.j(obj);
            return (!(objJ instanceof i) || (objJ instanceof h)) ? objJ : hVar;
        }
        Object obj2 = e.d;
        k kVar = (k) c.f2687p.get(this);
        while (true) {
            long andIncrement = c.f2684l.getAndIncrement(this);
            long j4 = 1152921504606846975L & andIncrement;
            boolean zR = r(andIncrement, false);
            int i4 = e.f2695b;
            long j5 = i4;
            long j6 = j4 / j5;
            int i5 = (int) (j4 % j5);
            if (kVar.f3310c != j6) {
                k kVarA = c.a(this, j6, kVar);
                if (kVarA != null) {
                    kVar = kVarA;
                } else if (zR) {
                    return new h(o());
                }
            }
            int iD = c.d(this, kVar, i5, obj, j4, obj2, zR);
            if (iD == 0) {
                kVar.a();
                return hVar;
            }
            if (iD != 1) {
                if (iD != 2) {
                    if (iD == 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iD == 4) {
                        if (j4 < c.f2685m.get(this)) {
                            kVar.a();
                        }
                        return new h(o());
                    }
                    if (iD == 5) {
                        kVar.a();
                    }
                } else {
                    if (zR) {
                        kVar.h();
                        return new h(o());
                    }
                    j0 j0Var = obj2 instanceof j0 ? (j0) obj2 : null;
                    if (j0Var != null) {
                        j0Var.a(kVar, i5 + i4);
                    }
                    i((kVar.f3310c * j5) + ((long) i5));
                }
            }
            return hVar;
        }
    }

    @Override // W3.c, W3.s
    public final Object g(Object obj, p106z3.c cVar) throws Throwable {
        if (D(obj, true) instanceof h) {
            throw o();
        }
        return p097w3.h.f9088a;
    }

    @Override // W3.c, W3.s
    public final Object j(Object obj) {
        return D(obj, false);
    }

    @Override // W3.c
    public final boolean t() {
        return this.u == a.f2679l;
    }
}
