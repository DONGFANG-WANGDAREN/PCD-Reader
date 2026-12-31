package p065p3;

import A3.a;
import B3.h;
import U3.InterfaceC0119t;
import kotlin.jvm.functions.Function2;
import p095w1.g;
import p106z3.c;

/* JADX INFO: loaded from: classes.dex */
public final class B extends h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7843o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ I f7844p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f7845q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f7846r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(I i4, String str, String str2, c cVar) {
        super(2, cVar);
        this.f7844p = i4;
        this.f7845q = str;
        this.f7846r = str2;
    }

    @Override // B3.a
    public final c c(Object obj, c cVar) {
        return new B(this.f7844p, this.f7845q, this.f7846r, cVar);
    }

    @Override // B3.a
    public final Object f(Object obj) {
        a aVar = a.f67k;
        int i4 = this.f7843o;
        if (i4 == 0) {
            g.n(obj);
            this.f7843o = 1;
            if (I.a(this.f7844p, this.f7845q, this.f7846r, this) == aVar) {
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
        return ((B) c((InterfaceC0119t) obj, (c) obj2)).f(p097w3.h.f9088a);
    }
}
