package p065p3;

import A3.a;
import B3.h;
import U3.InterfaceC0119t;
import java.util.List;
import kotlin.jvm.functions.Function2;
import p095w1.g;
import p106z3.c;

/* JADX INFO: loaded from: classes.dex */
public final class t extends h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7931o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ I f7932p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ List f7933q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(I i4, List list, c cVar) {
        super(2, cVar);
        this.f7932p = i4;
        this.f7933q = list;
    }

    @Override // B3.a
    public final c c(Object obj, c cVar) {
        return new t(this.f7932p, this.f7933q, cVar);
    }

    @Override // B3.a
    public final Object f(Object obj) {
        a aVar = a.f67k;
        int i4 = this.f7931o;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.n(obj);
            return obj;
        }
        g.n(obj);
        this.f7931o = 1;
        Object objB = I.b(this.f7932p, this.f7933q, this);
        return objB == aVar ? aVar : objB;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((t) c((InterfaceC0119t) obj, (c) obj2)).f(p097w3.h.f9088a);
    }
}
