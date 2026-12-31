package g4;

import U3.InterfaceC0119t;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class i extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f5738o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k f5739p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f5740q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ k f5741r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ h4.d f5742s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ long f5743t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, String str, k kVar2, h4.d dVar, long j4, p106z3.c cVar) {
        super(2, cVar);
        this.f5739p = kVar;
        this.f5740q = str;
        this.f5741r = kVar2;
        this.f5742s = dVar;
        this.f5743t = j4;
    }

    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        i iVar = new i(this.f5739p, this.f5740q, this.f5741r, this.f5742s, this.f5743t, cVar);
        iVar.f5738o = obj;
        return iVar;
    }

    @Override // B3.a
    public final Object f(Object obj) {
        InterfaceC0119t interfaceC0119t = (InterfaceC0119t) this.f5738o;
        A3.a aVar = A3.a.f67k;
        p095w1.g.n(obj);
        k kVar = this.f5739p;
        m mVar = kVar.f5748k;
        StringBuilder sb = new StringBuilder("Now loading ");
        String str = this.f5740q;
        sb.append(str);
        mVar.c(sb.toString());
        int iLoad = kVar.f5753q.f5755a.load(str, 1);
        kVar.f5753q.f5756b.put(new Integer(iLoad), this.f5741r);
        kVar.n = new Integer(iLoad);
        kVar.f5748k.c("time to call load() for " + this.f5742s + ": " + (System.currentTimeMillis() - this.f5743t) + " player=" + interfaceC0119t);
        return p097w3.h.f9088a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        i iVar = (i) c((InterfaceC0119t) obj, (p106z3.c) obj2);
        p097w3.h hVar = p097w3.h.f9088a;
        iVar.f(hVar);
        return hVar;
    }
}
