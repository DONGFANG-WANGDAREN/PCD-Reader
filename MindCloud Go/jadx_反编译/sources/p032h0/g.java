package p032h0;

import java.util.List;
import p035i0.j;
import p077s0.b;

/* JADX INFO: loaded from: classes.dex */
public final class g extends b {
    public final List n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f5788o;

    public g(List list, long j4) {
        super(0L, list.size() - 1);
        this.f5788o = j4;
        this.n = list;
    }

    @Override // p077s0.n
    public final long a() {
        b();
        j jVar = (j) this.n.get((int) this.f8411m);
        return this.f5788o + jVar.f6093o + jVar.f6092m;
    }

    @Override // p077s0.n
    public final long d() {
        b();
        return this.f5788o + ((j) this.n.get((int) this.f8411m)).f6093o;
    }
}
