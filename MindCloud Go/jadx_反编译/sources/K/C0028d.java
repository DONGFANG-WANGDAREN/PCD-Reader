package K;

import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: K.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0028d extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f779o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f780p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ List f781q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0028d(List list, p106z3.c cVar) {
        super(2, cVar);
        this.f781q = list;
    }

    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        C0028d c0028d = new C0028d(this.f781q, cVar);
        c0028d.f780p = obj;
        return c0028d;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        A3.a aVar = A3.a.f67k;
        int i4 = this.f779o;
        if (i4 == 0) {
            p095w1.g.n(obj);
            C0035k c0035k = (C0035k) this.f780p;
            this.f779o = 1;
            if (p000a.a.b(this.f781q, c0035k, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p095w1.g.n(obj);
        }
        return p097w3.h.f9088a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0028d) c((C0035k) obj, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
