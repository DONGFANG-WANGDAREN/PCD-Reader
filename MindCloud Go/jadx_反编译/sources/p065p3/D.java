package p065p3;

import A3.a;
import B3.h;
import K.InterfaceC0032h;
import K3.i;
import N.e;
import U3.InterfaceC0119t;
import android.content.Context;
import kotlin.jvm.functions.Function2;
import p095w1.g;
import p106z3.c;

/* JADX INFO: loaded from: classes.dex */
public final class D extends h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7850o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f7851p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ I f7852q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ double f7853r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(String str, I i4, double d, c cVar) {
        super(2, cVar);
        this.f7851p = str;
        this.f7852q = i4;
        this.f7853r = d;
    }

    @Override // B3.a
    public final c c(Object obj, c cVar) {
        return new D(this.f7851p, this.f7852q, this.f7853r, cVar);
    }

    @Override // B3.a
    public final Object f(Object obj) {
        a aVar = a.f67k;
        int i4 = this.f7850o;
        if (i4 == 0) {
            g.n(obj);
            e eVar = new e(this.f7851p);
            Context context = this.f7852q.f7869k;
            if (context == null) {
                i.g("context");
                throw null;
            }
            InterfaceC0032h interfaceC0032hA = J.a(context);
            C c5 = new C(eVar, this.f7853r, null);
            this.f7850o = 1;
            if (interfaceC0032hA.a(new N.i(c5, null), this) == aVar) {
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
        return ((D) c((InterfaceC0119t) obj, (c) obj2)).f(p097w3.h.f9088a);
    }
}
