package z1;

import W3.q;
import android.app.Activity;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class j extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f9424o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f9425p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ b f9426q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Activity f9427r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(b bVar, Activity activity, p106z3.c cVar) {
        super(2, cVar);
        this.f9426q = bVar;
        this.f9427r = activity;
    }

    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        j jVar = new j(this.f9426q, this.f9427r, cVar);
        jVar.f9425p = obj;
        return jVar;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        A3.a aVar = A3.a.f67k;
        int i4 = this.f9424o;
        if (i4 == 0) {
            p095w1.g.n(obj);
            q qVar = (q) this.f9425p;
            W2.k kVar = new W2.k(1, qVar);
            b bVar = this.f9426q;
            ((A1.a) bVar.f9408l).a(this.f9427r, new p047l1.b(0), kVar);
            i iVar = new i(bVar, kVar);
            this.f9424o = 1;
            if (W3.j.b(qVar, iVar, this) == aVar) {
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
        return ((j) c((q) obj, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
