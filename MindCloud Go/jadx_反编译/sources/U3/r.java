package U3;

/* JADX INFO: loaded from: classes.dex */
public abstract class r extends p106z3.a implements p106z3.e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0117q f2395l = new C0117q(p106z3.d.f9438k, new L2.j0(2));

    public r() {
        super(p106z3.d.f9438k);
    }

    @Override // p106z3.a, p106z3.h
    public final p106z3.f c(p106z3.g gVar) {
        p106z3.f fVar;
        K3.i.e(gVar, "key");
        if (gVar instanceof C0117q) {
            C0117q c0117q = (C0117q) gVar;
            p106z3.g gVar2 = this.f9435k;
            if ((gVar2 == c0117q || c0117q.f2394l == gVar2) && (fVar = (p106z3.f) c0117q.f2393k.invoke(this)) != null) {
                return fVar;
            }
        } else if (p106z3.d.f9438k == gVar) {
            return this;
        }
        return null;
    }

    public abstract void d(p106z3.h hVar, Runnable runnable);

    public boolean e(p106z3.h hVar) {
        return !(this instanceof g0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        if (((p106z3.f) r3.f2393k.invoke(r2)) == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0022, code lost:
    
        if (p106z3.d.f9438k == r3) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        return p106z3.i.f9439k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0027, code lost:
    
        return r2;
     */
    @Override // p106z3.a, p106z3.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final p106z3.h f(p106z3.g gVar) {
        K3.i.e(gVar, "key");
        if (gVar instanceof C0117q) {
            C0117q c0117q = (C0117q) gVar;
            p106z3.g gVar2 = this.f9435k;
            if (gVar2 != c0117q) {
                if (c0117q.f2394l != gVar2) {
                    return this;
                }
            }
        }
    }

    public r g(int i4) {
        Z3.a.a(i4);
        return new Z3.g(this, i4);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0121v.c(this);
    }
}
