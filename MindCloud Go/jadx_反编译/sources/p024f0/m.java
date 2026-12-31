package p024f0;

import U.C0091p;
import X.G;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.List;
import p000a.a;
import p020e0.i;
import p091v2.I;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0091p f5293k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final I f5294l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f5295m;
    public final List n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final j f5296o;

    public m(C0091p c0091p, List list, s sVar, List list2) {
        a.i(!list.isEmpty());
        this.f5293k = c0091p;
        this.f5294l = I.j(list);
        this.n = list2 == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list2);
        this.f5296o = sVar.a(this);
        long j4 = sVar.f5310c;
        long j5 = sVar.f5309b;
        String str = G.f2730a;
        this.f5295m = G.U(j4, 1000000L, j5, RoundingMode.DOWN);
    }

    public abstract String c();

    public abstract i d();

    public abstract j f();
}
