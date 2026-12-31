package p020e0;

import p077s0.b;

/* JADX INFO: loaded from: classes.dex */
public final class k extends b {
    public final /* synthetic */ int n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f5101o;

    public k(p067q0.b bVar, int i4) {
        super(i4, bVar.f7985k - 1);
        this.f5101o = bVar;
    }

    @Override // p077s0.n
    public final long a() {
        switch (this.n) {
            case 0:
                b();
                return ((j) this.f5101o).d(this.f8411m);
            default:
                return ((p067q0.b) this.f5101o).b((int) this.f8411m) + d();
        }
    }

    @Override // p077s0.n
    public final long d() {
        switch (this.n) {
            case 0:
                b();
                return ((j) this.f5101o).e(this.f8411m);
            default:
                b();
                p067q0.b bVar = (p067q0.b) this.f5101o;
                return bVar.f7988o[(int) this.f8411m];
        }
    }

    public k(j jVar, long j4, long j5) {
        super(j4, j5);
        this.f5101o = jVar;
    }
}
