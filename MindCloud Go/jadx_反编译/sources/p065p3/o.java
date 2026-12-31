package p065p3;

import A3.a;
import B3.h;
import K3.i;
import K3.r;
import N.e;
import U3.InterfaceC0119t;
import android.content.Context;
import kotlin.jvm.functions.Function2;
import p095w1.g;
import p106z3.c;

/* JADX INFO: loaded from: classes.dex */
public final class o extends h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public r f7912o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7913p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f7914q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ I f7915r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ r f7916s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str, I i4, r rVar, c cVar) {
        super(2, cVar);
        this.f7914q = str;
        this.f7915r = i4;
        this.f7916s = rVar;
    }

    @Override // B3.a
    public final c c(Object obj, c cVar) {
        return new o(this.f7914q, this.f7915r, this.f7916s, cVar);
    }

    @Override // B3.a
    public final Object f(Object obj) {
        r rVar;
        a aVar = a.f67k;
        int i4 = this.f7913p;
        if (i4 == 0) {
            g.n(obj);
            e eVar = new e(this.f7914q);
            Context context = this.f7915r.f7869k;
            if (context == null) {
                i.g("context");
                throw null;
            }
            n nVar = new n(J.a(context).getData(), eVar, 0);
            r rVar2 = this.f7916s;
            this.f7912o = rVar2;
            this.f7913p = 1;
            Object objC = X3.r.c(nVar, this);
            if (objC == aVar) {
                return aVar;
            }
            rVar = rVar2;
            obj = objC;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rVar = this.f7912o;
            g.n(obj);
        }
        rVar.f900k = obj;
        return p097w3.h.f9088a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((o) c((InterfaceC0119t) obj, (c) obj2)).f(p097w3.h.f9088a);
    }
}
