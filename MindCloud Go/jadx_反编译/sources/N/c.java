package N;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class c extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1246o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f1247p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.h f1248q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(Function2 function2, p106z3.c cVar) {
        super(2, cVar);
        this.f1248q = (B3.h) function2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B3.h, kotlin.jvm.functions.Function2] */
    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        c cVar2 = new c(this.f1248q, cVar);
        cVar2.f1247p = obj;
        return cVar2;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [B3.h, kotlin.jvm.functions.Function2] */
    @Override // B3.a
    public final Object f(Object obj) {
        A3.a aVar = A3.a.f67k;
        int i4 = this.f1246o;
        if (i4 == 0) {
            p095w1.g.n(obj);
            b bVar = (b) this.f1247p;
            this.f1246o = 1;
            obj = this.f1248q.invoke(bVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p095w1.g.n(obj);
        }
        b bVar2 = (b) obj;
        K3.i.c(bVar2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
        ((AtomicBoolean) bVar2.f1245b.f215l).set(true);
        return bVar2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((c) c((b) obj, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
