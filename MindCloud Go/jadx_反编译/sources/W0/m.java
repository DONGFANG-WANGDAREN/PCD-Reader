package W0;

import X.InterfaceC0132g;
import X.s;
import java.util.HashMap;
import p072r0.B;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements InterfaceC0132g, X.k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2587k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f2588l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f2589m;

    public /* synthetic */ m(n nVar, long j4, int i4) {
        this.f2589m = nVar;
        this.f2588l = j4;
        this.f2587k = i4;
    }

    @Override // X.InterfaceC0132g
    public void accept(Object obj) {
        n nVar = (n) this.f2589m;
        a aVar = (a) obj;
        nVar.f2595h.getClass();
        byte[] bArrQ = p008b2.g.q(aVar.f2564c, aVar.f2562a);
        s sVar = nVar.f2592c;
        sVar.getClass();
        sVar.K(bArrQ, bArrQ.length);
        nVar.f2590a.e(bArrQ.length, sVar);
        long j4 = aVar.f2563b;
        long j5 = this.f2588l;
        if (j4 == -9223372036854775807L) {
            p000a.a.u(nVar.f2595h.f2270s == Long.MAX_VALUE);
        } else {
            long j6 = nVar.f2595h.f2270s;
            j5 = j6 == Long.MAX_VALUE ? j5 + j4 : j4 + j6;
        }
        nVar.f2590a.g(j5, this.f2587k | 1, bArrQ.length, 0, null);
    }

    @Override // X.k
    public void invoke(Object obj) {
        p011c0.a aVar = (p011c0.a) this.f2589m;
        p011c0.l lVar = (p011c0.l) obj;
        HashMap map = lVar.f4451h;
        HashMap map2 = lVar.f4452i;
        B b5 = aVar.d;
        if (b5 != null) {
            String strC = lVar.f4448c.c(aVar.f4406b, b5);
            Long l3 = (Long) map2.get(strC);
            Long l4 = (Long) map.get(strC);
            map2.put(strC, Long.valueOf((l3 == null ? 0L : l3.longValue()) + this.f2588l));
            map.put(strC, Long.valueOf((l4 != null ? l4.longValue() : 0L) + ((long) this.f2587k)));
        }
    }

    public /* synthetic */ m(p011c0.a aVar, int i4, long j4, long j5) {
        this.f2589m = aVar;
        this.f2587k = i4;
        this.f2588l = j4;
    }
}
