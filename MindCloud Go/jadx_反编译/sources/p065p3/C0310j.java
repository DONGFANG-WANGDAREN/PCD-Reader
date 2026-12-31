package p065p3;

import A3.a;
import B3.h;
import N.b;
import N.e;
import kotlin.jvm.functions.Function2;
import p095w1.g;
import p106z3.c;

/* JADX INFO: renamed from: p3.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0310j extends h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f7898o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ e f7899p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f7900q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0310j(e eVar, String str, c cVar) {
        super(2, cVar);
        this.f7899p = eVar;
        this.f7900q = str;
    }

    @Override // B3.a
    public final c c(Object obj, c cVar) {
        C0310j c0310j = new C0310j(this.f7899p, this.f7900q, cVar);
        c0310j.f7898o = obj;
        return c0310j;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        b bVar = (b) this.f7898o;
        a aVar = a.f67k;
        g.n(obj);
        bVar.d(this.f7899p, this.f7900q);
        return p097w3.h.f9088a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C0310j c0310j = (C0310j) c((b) obj, (c) obj2);
        p097w3.h hVar = p097w3.h.f9088a;
        c0310j.f(hVar);
        return hVar;
    }
}
