package W0;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p001a0.g implements d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d f2568o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f2569p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f2570q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Object f2571r;

    public /* synthetic */ c() {
    }

    @Override // W0.d
    public final int a(long j4) {
        d dVar = this.f2568o;
        dVar.getClass();
        return dVar.a(j4 - this.f2569p);
    }

    @Override // p001a0.g
    public final void e() {
        this.f3024l = 0;
        this.f3331m = 0L;
        this.n = false;
        this.f2568o = null;
    }

    @Override // p001a0.g
    public final void f() {
        switch (this.f2570q) {
            case 0:
                ((p082t0.b) this.f2571r).m(this);
                break;
            default:
                X0.h hVar = (X0.h) ((E0.a) this.f2571r).f326l;
                hVar.getClass();
                e();
                hVar.f2904b.add(this);
                break;
        }
    }

    @Override // W0.d
    public final long g(int i4) {
        d dVar = this.f2568o;
        dVar.getClass();
        return dVar.g(i4) + this.f2569p;
    }

    @Override // W0.d
    public final List r(long j4) {
        d dVar = this.f2568o;
        dVar.getClass();
        return dVar.r(j4 - this.f2569p);
    }

    @Override // W0.d
    public final int x() {
        d dVar = this.f2568o;
        dVar.getClass();
        return dVar.x();
    }

    public c(p082t0.b bVar) {
        this.f2571r = bVar;
    }
}
