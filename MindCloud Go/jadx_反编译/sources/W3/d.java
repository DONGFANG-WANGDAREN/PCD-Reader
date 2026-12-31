package W3;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d extends K3.h implements Function2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final d f2693s = new d(2, e.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        k kVar = (k) obj2;
        k kVar2 = e.f2694a;
        c cVar = kVar.f2715e;
        K3.i.b(cVar);
        return new k(jLongValue, kVar, cVar, 0);
    }
}
