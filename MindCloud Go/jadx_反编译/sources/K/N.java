package K;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class N extends B3.h implements Function2 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public K3.p f725o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f726p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f727q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ K3.p f728r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ O f729s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f730t;
    public final /* synthetic */ boolean u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(K3.p pVar, O o4, Object obj, boolean z4, p106z3.c cVar) {
        super(2, cVar);
        this.f728r = pVar;
        this.f729s = o4;
        this.f730t = obj;
        this.u = z4;
    }

    @Override // B3.a
    public final p106z3.c c(Object obj, p106z3.c cVar) {
        N n = new N(this.f728r, this.f729s, this.f730t, this.u, cVar);
        n.f727q = obj;
        return n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0062, code lost:
    
        if (r6.b(r2, r7) == r0) goto L16;
     */
    @Override // B3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Object obj) {
        Z z4;
        K3.p pVar;
        A3.a aVar = A3.a.f67k;
        int i4 = this.f726p;
        Object obj2 = this.f730t;
        O o4 = this.f729s;
        K3.p pVar2 = this.f728r;
        if (i4 != 0) {
            if (i4 == 1) {
                pVar = this.f725o;
                z4 = (Z) this.f727q;
                p095w1.g.n(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p095w1.g.n(obj);
            }
            if (this.u) {
                o4.f736h.p(new C0027c(obj2 != null ? obj2.hashCode() : 0, pVar2.f898k, obj2));
            }
            return p097w3.h.f9088a;
        }
        p095w1.g.n(obj);
        Z z5 = (Z) this.f727q;
        j0 j0VarG = o4.g();
        this.f727q = z5;
        this.f725o = pVar2;
        this.f726p = 1;
        Integer num = new Integer(((AtomicInteger) j0VarG.f819b.f215l).incrementAndGet());
        if (num != aVar) {
            z4 = z5;
            obj = num;
            pVar = pVar2;
        }
        return aVar;
        pVar.f898k = ((Number) obj).intValue();
        this.f727q = null;
        this.f725o = null;
        this.f726p = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((N) c((Z) obj, (p106z3.c) obj2)).f(p097w3.h.f9088a);
    }
}
