package x1;

import B3.h;
import K.C0048y;
import U3.InterfaceC0119t;
import X3.d;
import kotlin.jvm.functions.Function2;
import p095w1.g;
import p106z3.c;

/* JADX INFO: loaded from: classes.dex */
public final class a extends h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f9240o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ d f9241p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ D.a f9242q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, D.a aVar, c cVar) {
        super(2, cVar);
        this.f9241p = dVar;
        this.f9242q = aVar;
    }

    @Override // B3.a
    public final c c(Object obj, c cVar) {
        return new a(this.f9241p, this.f9242q, cVar);
    }

    @Override // B3.a
    public final Object f(Object obj) {
        A3.a aVar = A3.a.f67k;
        int i4 = this.f9240o;
        if (i4 == 0) {
            g.n(obj);
            C0048y c0048y = new C0048y(2, this.f9242q);
            this.f9240o = 1;
            if (this.f9241p.o(c0048y, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.n(obj);
        }
        return p097w3.h.f9088a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((a) c((InterfaceC0119t) obj, (c) obj2)).f(p097w3.h.f9088a);
    }
}
