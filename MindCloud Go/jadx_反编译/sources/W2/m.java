package W2;

import L2.b0;

/* JADX INFO: loaded from: classes.dex */
public final class m implements io.flutter.embedding.engine.renderer.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ io.flutter.embedding.engine.renderer.j f2633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b0 f2634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f2635c;

    public m(n nVar, io.flutter.embedding.engine.renderer.j jVar, b0 b0Var) {
        this.f2635c = nVar;
        this.f2633a = jVar;
        this.f2634b = b0Var;
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void b() {
        h hVar;
        this.f2633a.g(this);
        this.f2634b.run();
        n nVar = this.f2635c;
        if ((nVar.f2648m instanceof h) || (hVar = nVar.f2647l) == null) {
            return;
        }
        hVar.a();
        h hVar2 = nVar.f2647l;
        if (hVar2 != null) {
            hVar2.f2619k.close();
            nVar.removeView(nVar.f2647l);
            nVar.f2647l = null;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void a() {
    }
}
