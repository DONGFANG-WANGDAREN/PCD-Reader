package N;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class i extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1253o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f1254p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.h f1255q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i(Function2 function2, p106z3.c cVar) {
        super(2, cVar);
        this.f1255q = (B3.h) function2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B3.h, kotlin.jvm.functions.Function2] */
    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        i iVar = new i(this.f1255q, cVar);
        iVar.f1254p = obj;
        return iVar;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [B3.h, kotlin.jvm.functions.Function2] */
    @Override // B3.a
    public final Object f(Object obj) {
        A3.a aVar = A3.a.f67k;
        int i4 = this.f1253o;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b bVar = (b) this.f1254p;
            p095w1.g.n(obj);
            return bVar;
        }
        p095w1.g.n(obj);
        b bVar2 = new b(new LinkedHashMap(((b) this.f1254p).a()), false);
        this.f1254p = bVar2;
        this.f1253o = 1;
        return this.f1255q.invoke(bVar2, this) == aVar ? aVar : bVar2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((i) c((b) obj, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
