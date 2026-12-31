package p032h0;

import L1.g;
import U.C0090o;
import U.C0091p;
import U.G;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f5780c = {8, 13, 11, 2, 0, 1, 7};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f5781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5782b;

    public static void a(int i4, ArrayList arrayList) {
        if (p095w1.g.i(i4, 0, 7, f5780c) == -1 || arrayList.contains(Integer.valueOf(i4))) {
            return;
        }
        arrayList.add(Integer.valueOf(i4));
    }

    public final C0091p b(C0091p c0091p) {
        if (!this.f5782b || !this.f5781a.b(c0091p)) {
            return c0091p;
        }
        C0090o c0090oA = c0091p.a();
        String str = c0091p.f2263k;
        c0090oA.f2230m = G.n("application/x-media3-cues");
        c0090oA.f2217K = this.f5781a.c(c0091p);
        StringBuilder sb = new StringBuilder();
        sb.append(c0091p.n);
        sb.append(str != null ? " ".concat(str) : "");
        c0090oA.f2227j = sb.toString();
        c0090oA.f2234r = Long.MAX_VALUE;
        return new C0091p(c0090oA);
    }
}
