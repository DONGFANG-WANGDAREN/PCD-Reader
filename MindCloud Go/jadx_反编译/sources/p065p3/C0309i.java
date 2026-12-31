package p065p3;

import A3.a;
import B3.h;
import K.InterfaceC0032h;
import K3.i;
import U3.InterfaceC0119t;
import android.content.Context;
import java.util.List;
import kotlin.jvm.functions.Function2;
import p095w1.g;
import p106z3.c;

/* JADX INFO: renamed from: p3.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0309i extends h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7895o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ I f7896p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ List f7897q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0309i(I i4, List list, c cVar) {
        super(2, cVar);
        this.f7896p = i4;
        this.f7897q = list;
    }

    @Override // B3.a
    public final c c(Object obj, c cVar) {
        return new C0309i(this.f7896p, this.f7897q, cVar);
    }

    @Override // B3.a
    public final Object f(Object obj) {
        a aVar = a.f67k;
        int i4 = this.f7895o;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.n(obj);
            return obj;
        }
        g.n(obj);
        Context context = this.f7896p.f7869k;
        if (context == null) {
            i.g("context");
            throw null;
        }
        InterfaceC0032h interfaceC0032hA = J.a(context);
        C0308h c0308h = new C0308h(this.f7897q, null);
        this.f7895o = 1;
        Object objA = interfaceC0032hA.a(new N.i(c0308h, null), this);
        return objA == aVar ? aVar : objA;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0309i) c((InterfaceC0119t) obj, (c) obj2)).f(p097w3.h.f9088a);
    }
}
