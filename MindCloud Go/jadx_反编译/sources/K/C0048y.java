package K;

/* JADX INFO: renamed from: K.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0048y implements X3.e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f871k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f872l;

    public /* synthetic */ C0048y(int i4, Object obj) {
        this.f871k = i4;
        this.f872l = obj;
    }

    @Override // X3.e
    public final Object b(Object obj, p106z3.c cVar) {
        Object objE;
        switch (this.f871k) {
            case 0:
                O o4 = (O) this.f872l;
                return ((o4.f736h.k() instanceof a0) || (objE = O.e(o4, true, cVar)) != A3.a.f67k) ? p097w3.h.f9088a : objE;
            case 1:
                ((K3.r) this.f872l).f900k = obj;
                throw new Y3.a(this);
            default:
                ((D.a) this.f872l).accept(obj);
                return p097w3.h.f9088a;
        }
    }
}
