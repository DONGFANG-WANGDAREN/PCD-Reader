package p065p3;

import A3.a;
import B3.h;
import N.b;
import N.e;
import kotlin.jvm.functions.Function2;
import p095w1.g;
import p106z3.c;

/* JADX INFO: loaded from: classes.dex */
public final class C extends h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f7847o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ e f7848p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ double f7849q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(e eVar, double d, c cVar) {
        super(2, cVar);
        this.f7848p = eVar;
        this.f7849q = d;
    }

    @Override // B3.a
    public final c c(Object obj, c cVar) {
        C c5 = new C(this.f7848p, this.f7849q, cVar);
        c5.f7847o = obj;
        return c5;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        b bVar = (b) this.f7847o;
        a aVar = a.f67k;
        g.n(obj);
        bVar.d(this.f7848p, new Double(this.f7849q));
        return p097w3.h.f9088a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C c5 = (C) c((b) obj, (c) obj2);
        p097w3.h hVar = p097w3.h.f9088a;
        c5.f(hVar);
        return hVar;
    }
}
