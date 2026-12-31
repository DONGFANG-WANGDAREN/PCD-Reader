package p065p3;

import A3.a;
import B3.h;
import N.b;
import N.e;
import kotlin.jvm.functions.Function2;
import p095w1.g;
import p106z3.c;

/* JADX INFO: loaded from: classes.dex */
public final class F extends h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f7858o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ e f7859p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f7860q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(e eVar, long j4, c cVar) {
        super(2, cVar);
        this.f7859p = eVar;
        this.f7860q = j4;
    }

    @Override // B3.a
    public final c c(Object obj, c cVar) {
        F f3 = new F(this.f7859p, this.f7860q, cVar);
        f3.f7858o = obj;
        return f3;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        b bVar = (b) this.f7858o;
        a aVar = a.f67k;
        g.n(obj);
        bVar.d(this.f7859p, new Long(this.f7860q));
        return p097w3.h.f9088a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        F f3 = (F) c((b) obj, (c) obj2);
        p097w3.h hVar = p097w3.h.f9088a;
        f3.f(hVar);
        return hVar;
    }
}
