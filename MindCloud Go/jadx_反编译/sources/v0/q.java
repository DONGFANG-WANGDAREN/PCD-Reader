package v0;

import X.G;
import Z.y;
import android.net.Uri;
import p072r0.C0332t;

/* JADX INFO: loaded from: classes.dex */
public final class q implements k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f8882k = C0332t.f8286b.getAndIncrement();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Z.k f8883l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f8884m;
    public final y n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p f8885o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile Object f8886p;

    public q(Z.h hVar, Z.k kVar, int i4, p pVar) {
        this.n = new y(hVar);
        this.f8883l = kVar;
        this.f8884m = i4;
        this.f8885o = pVar;
    }

    @Override // v0.k
    public final void load() {
        this.n.f3271l = 0L;
        Z.j jVar = new Z.j(this.n, this.f8883l);
        try {
            jVar.f3224k.g(jVar.f3225l);
            jVar.n = true;
            Uri uriX = this.n.f3270k.x();
            uriX.getClass();
            this.f8886p = this.f8885o.q(uriX, jVar);
        } finally {
            G.h(jVar);
        }
    }

    @Override // v0.k
    public final void e() {
    }
}
