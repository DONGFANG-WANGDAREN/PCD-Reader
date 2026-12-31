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
public final class A extends h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7839o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f7840p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ I f7841q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f7842r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(String str, I i4, boolean z4, c cVar) {
        super(2, cVar);
        this.f7840p = str;
        this.f7841q = i4;
        this.f7842r = z4;
    }

    @Override // B3.a
    public final c c(Object obj, c cVar) {
        return new A(this.f7840p, this.f7841q, this.f7842r, cVar);
    }

    @Override // B3.a
    public final Object f(Object obj) {
        a aVar = a.f67k;
        int i4 = this.f7839o;
        if (i4 == 0) {
            g.n(obj);
            e eVar = new e(this.f7840p);
            Context context = this.f7841q.f7869k;
            if (context == null) {
                i.g("context");
                throw null;
            }
            InterfaceC0032h interfaceC0032hA = J.a(context);
            z zVar = new z(eVar, this.f7842r, null);
            this.f7839o = 1;
            if (interfaceC0032hA.a(new N.i(zVar, null), this) == aVar) {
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
        return ((A) c((InterfaceC0119t) obj, (c) obj2)).f(p097w3.h.f9088a);
    }
}
