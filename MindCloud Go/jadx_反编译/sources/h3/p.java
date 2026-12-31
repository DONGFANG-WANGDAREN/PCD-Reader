package h3;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f5978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f5980c;

    public p(f fVar, String str) {
        this(fVar, str, v.f5984b);
    }

    public final void a(String str, Object obj, M2.f fVar) {
        this.f5978a.f(this.f5979b, this.f5980c.d(new m(str, obj)), fVar == null ? null : new a(1, this, fVar));
    }

    public final void b(n nVar) {
        this.f5978a.b(this.f5979b, nVar == null ? null : new p017d2.j(21, this, nVar));
    }

    public p(f fVar, String str, q qVar) {
        this.f5978a = fVar;
        this.f5979b = str;
        this.f5980c = qVar;
    }
}
