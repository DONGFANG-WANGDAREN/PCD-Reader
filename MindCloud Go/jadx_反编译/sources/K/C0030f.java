package K;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: K.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0030f extends B3.h implements Function1 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f791o;

    @Override // B3.a
    public final Object f(Object obj) {
        A3.a aVar = A3.a.f67k;
        int i4 = this.f791o;
        if (i4 == 0) {
            p095w1.g.n(obj);
            this.f791o = 1;
            throw null;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p095w1.g.n(obj);
        return p097w3.h.f9088a;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0030f c0030f = new C0030f(1, (p106z3.c) obj);
        p097w3.h hVar = p097w3.h.f9088a;
        c0030f.f(hVar);
        return hVar;
    }
}
