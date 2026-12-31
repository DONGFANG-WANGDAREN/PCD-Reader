package U3;

/* JADX INFO: renamed from: U3.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0106f implements J3.o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2372k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f2373l;

    public /* synthetic */ C0106f(int i4, Object obj) {
        this.f2372k = i4;
        this.f2373l = obj;
    }

    @Override // J3.o
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f2372k) {
            case 0:
                ((B2.d) this.f2373l).invoke((Throwable) obj);
                break;
            case 1:
                c4.c cVar = (c4.c) this.f2373l;
                c4.c.g.set(cVar, null);
                cVar.e(null);
                break;
            default:
                ((c4.g) this.f2373l).b();
                break;
        }
        return p097w3.h.f9088a;
    }

    public /* synthetic */ C0106f(c4.c cVar, c4.b bVar) {
        this.f2372k = 1;
        this.f2373l = cVar;
    }
}
