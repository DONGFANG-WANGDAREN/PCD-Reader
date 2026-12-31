package p104z0;

/* JADX INFO: renamed from: z0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0396f implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f9332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9334c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f9336f;

    public C0396f(h hVar, long j4, long j5, long j6, long j7, long j8) {
        this.f9332a = hVar;
        this.f9333b = j4;
        this.f9334c = j5;
        this.d = j6;
        this.f9335e = j7;
        this.f9336f = j8;
    }

    @Override // p104z0.y
    public final boolean d() {
        return true;
    }

    @Override // p104z0.y
    public final x e(long j4) {
        z zVar = new z(j4, C0397g.a(this.f9332a.b(j4), 0L, this.f9334c, this.d, this.f9335e, this.f9336f));
        return new x(zVar, zVar);
    }

    @Override // p104z0.y
    public final long g() {
        return this.f9333b;
    }
}
