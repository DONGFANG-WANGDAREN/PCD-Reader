package U3;

import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: U3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0101a extends X implements p106z3.c, InterfaceC0119t {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p106z3.h f2368m;

    public AbstractC0101a(p106z3.h hVar, boolean z4) {
        super(z4);
        C((O) hVar.c(C0118s.f2397l));
        this.f2368m = hVar.l(this);
    }

    @Override // U3.X
    public final void B(Q1.a aVar) {
        AbstractC0121v.e(aVar, this.f2368m);
    }

    @Override // U3.X
    public final void J(Object obj) {
        if (!(obj instanceof C0115o)) {
            S(obj);
        } else {
            C0115o c0115o = (C0115o) obj;
            R(c0115o.f2391a, C0115o.f2390b.get(c0115o) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T(EnumC0120u enumC0120u, AbstractC0101a abstractC0101a, Function2 function2) {
        int iOrdinal = enumC0120u.ordinal();
        p097w3.h hVar = p097w3.h.f9088a;
        if (iOrdinal == 0) {
            try {
                Z3.a.h(hVar, p000a.a.U(((B3.a) function2).c(abstractC0101a, this)));
                return;
            } catch (Throwable th) {
                resumeWith(p095w1.g.e(th));
                throw th;
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                p000a.a.U(((B3.a) function2).c(abstractC0101a, this)).resumeWith(hVar);
                return;
            }
            if (iOrdinal != 3) {
                throw new Q1.a();
            }
            try {
                p106z3.h hVar2 = this.f2368m;
                Object objL = Z3.a.l(hVar2, null);
                try {
                    K3.u.a(2, function2);
                    Object objInvoke = function2.invoke(abstractC0101a, this);
                    Z3.a.g(hVar2, objL);
                    if (objInvoke != A3.a.f67k) {
                        resumeWith(objInvoke);
                    }
                } catch (Throwable th2) {
                    Z3.a.g(hVar2, objL);
                    throw th2;
                }
            } catch (Throwable th3) {
                resumeWith(p095w1.g.e(th3));
            }
        }
    }

    @Override // U3.InterfaceC0119t
    public final p106z3.h e() {
        return this.f2368m;
    }

    @Override // p106z3.c
    public final p106z3.h getContext() {
        return this.f2368m;
    }

    @Override // U3.X
    public final String r() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // p106z3.c
    public final void resumeWith(Object obj) {
        Throwable thA = p097w3.e.a(obj);
        if (thA != null) {
            obj = new C0115o(thA, false);
        }
        Object objG = G(obj);
        if (objG == AbstractC0121v.d) {
            return;
        }
        n(objG);
    }

    public void S(Object obj) {
    }

    public void R(Throwable th, boolean z4) {
    }
}
