package p072r0;

import U.C0091p;
import U.InterfaceC0083h;
import X.s;
import java.util.concurrent.atomic.AtomicReference;
import p104z0.E;
import p104z0.F;
import p104z0.n;

/* JADX INFO: loaded from: classes.dex */
public final class P implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f8099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f8100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f8101c = new n();
    public final AtomicReference d = new AtomicReference(O.f8096k);

    public P(b0 b0Var) {
        this.f8099a = b0Var;
        this.f8100b = b0Var;
    }

    @Override // p104z0.F
    public final void a(C0091p c0091p) {
        this.f8099a.a(c0091p);
    }

    @Override // p104z0.F
    public final int b(InterfaceC0083h interfaceC0083h, int i4, boolean z4) {
        return h().b(interfaceC0083h, i4, z4);
    }

    @Override // p104z0.F
    public final void c(s sVar, int i4, int i5) {
        h().c(sVar, i4, i5);
    }

    @Override // p104z0.F
    public final int d(InterfaceC0083h interfaceC0083h, int i4, boolean z4) {
        return h().d(interfaceC0083h, i4, z4);
    }

    @Override // p104z0.F
    public final void e(int i4, s sVar) {
        h().e(i4, sVar);
    }

    @Override // p104z0.F
    public final void g(long j4, int i4, int i5, int i6, E e5) {
        h().g(j4, i4, i5, i6, e5);
        AtomicReference atomicReference = this.d;
        if (atomicReference.get() == O.f8097l) {
            this.f8100b.E(false);
            atomicReference.set(O.f8098m);
        }
    }

    public final F h() {
        return this.d.get() == O.f8098m ? this.f8101c : this.f8100b;
    }

    @Override // p104z0.F
    public final void f(long j4) {
    }
}
