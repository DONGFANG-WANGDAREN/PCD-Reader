package p065p3;

import A3.a;
import B3.h;
import N.b;
import N.e;
import kotlin.jvm.functions.Function2;
import p095w1.g;
import p106z3.c;

/* JADX INFO: loaded from: classes.dex */
public final class z extends h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f7951o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ e f7952p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f7953q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(e eVar, boolean z4, c cVar) {
        super(2, cVar);
        this.f7952p = eVar;
        this.f7953q = z4;
    }

    @Override // B3.a
    public final c c(Object obj, c cVar) {
        z zVar = new z(this.f7952p, this.f7953q, cVar);
        zVar.f7951o = obj;
        return zVar;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        b bVar = (b) this.f7951o;
        a aVar = a.f67k;
        g.n(obj);
        bVar.d(this.f7952p, Boolean.valueOf(this.f7953q));
        return p097w3.h.f9088a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        z zVar = (z) c((b) obj, (c) obj2);
        p097w3.h hVar = p097w3.h.f9088a;
        zVar.f(hVar);
        return hVar;
    }
}
