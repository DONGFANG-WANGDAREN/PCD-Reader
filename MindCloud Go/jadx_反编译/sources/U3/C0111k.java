package U3;

/* JADX INFO: renamed from: U3.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0111k extends T implements InterfaceC0110j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final X f2385e;

    public C0111k(X x) {
        this.f2385e = x;
    }

    @Override // U3.InterfaceC0110j
    public final boolean c(Throwable th) {
        return j().s(th);
    }

    @Override // U3.T
    public final boolean k() {
        return true;
    }

    @Override // U3.T
    public final void l(Throwable th) {
        this.f2385e.o(j());
    }
}
