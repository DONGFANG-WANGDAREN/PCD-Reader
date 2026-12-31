package androidx.media3.exoplayer.hls;

import L1.g;
import java.util.List;
import p004a3.b;
import p011c0.d;
import p017d2.j;
import p027g0.i;
import p030g3.n;
import p032h0.c;
import p032h0.m;
import p035i0.s;
import p053n0.K;
import p054n1.k;
import p072r0.A;
import p072r0.AbstractC0314a;

/* JADX INFO: loaded from: classes.dex */
public final class HlsMediaSource$Factory implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f3832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f3833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f3834c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f3837h = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p008b2.g f3835e = new p008b2.g(24);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f3836f = p035i0.c.y;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final K f3838i = new K();
    public final k g = new k();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3840k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f3841l = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f3839j = true;
    public boolean d = true;

    public HlsMediaSource$Factory(Z.g gVar) {
        this.f3832a = new n(1, gVar);
    }

    @Override // p072r0.A
    public final void b(boolean z4) {
        this.d = z4;
    }

    @Override // p072r0.A
    public final void c(g gVar) {
        this.f3834c = gVar;
    }

    @Override // p072r0.A
    public final AbstractC0314a d(U.A a4) {
        a4.f2026b.getClass();
        if (this.f3833b == null) {
            c cVar = new c();
            cVar.f5781a = new g();
            this.f3833b = cVar;
        }
        g gVar = this.f3834c;
        if (gVar != null) {
            this.f3833b.f5781a = gVar;
        }
        c cVar2 = this.f3833b;
        cVar2.f5782b = this.d;
        List list = a4.f2026b.f2290c;
        boolean zIsEmpty = list.isEmpty();
        s jVar = this.f3835e;
        if (!zIsEmpty) {
            jVar = new j(jVar, list, 22);
        }
        i iVarH = this.f3837h.h(a4);
        this.f3836f.getClass();
        n nVar = this.f3832a;
        K k4 = this.f3838i;
        return new m(a4, nVar, cVar2, this.g, iVarH, k4, new p035i0.c(nVar, k4, jVar), this.f3841l, this.f3839j, this.f3840k);
    }

    @Override // p072r0.A
    public final void a() {
    }
}
