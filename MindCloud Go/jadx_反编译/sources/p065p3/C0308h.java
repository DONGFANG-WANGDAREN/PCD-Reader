package p065p3;

import A3.a;
import B3.h;
import K3.i;
import N.b;
import N.e;
import java.util.List;
import kotlin.jvm.functions.Function2;
import p095w1.g;
import p106z3.c;

/* JADX INFO: renamed from: p3.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0308h extends h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f7893o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ List f7894p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0308h(List list, c cVar) {
        super(2, cVar);
        this.f7894p = list;
    }

    @Override // B3.a
    public final c c(Object obj, c cVar) {
        C0308h c0308h = new C0308h(this.f7894p, cVar);
        c0308h.f7893o = obj;
        return c0308h;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        b bVar = (b) this.f7893o;
        a aVar = a.f67k;
        g.n(obj);
        List<String> list = this.f7894p;
        if (list != null) {
            for (String str : list) {
                i.e(str, "name");
                e eVar = new e(str);
                bVar.b();
                bVar.f1244a.remove(eVar);
            }
        } else {
            bVar.b();
            bVar.f1244a.clear();
        }
        return p097w3.h.f9088a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C0308h c0308h = (C0308h) c((b) obj, (c) obj2);
        p097w3.h hVar = p097w3.h.f9088a;
        c0308h.f(hVar);
        return hVar;
    }
}
