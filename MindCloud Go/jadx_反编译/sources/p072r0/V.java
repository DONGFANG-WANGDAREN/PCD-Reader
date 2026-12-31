package p072r0;

import U.A;
import Z.g;
import io.sentry.util.b;
import p053n0.K;
import p104z0.m;

/* JADX INFO: loaded from: classes.dex */
public final class V implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f8156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f8157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p004a3.b f8158c;
    public final K d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8159e;

    public V(g gVar, m mVar) {
        b bVar = new b(4, mVar);
        p004a3.b bVar2 = new p004a3.b();
        K k4 = new K();
        this.f8156a = gVar;
        this.f8157b = bVar;
        this.f8158c = bVar2;
        this.d = k4;
        this.f8159e = 1048576;
    }

    @Override // p072r0.A
    public final AbstractC0314a d(A a4) {
        a4.f2026b.getClass();
        return new W(a4, this.f8156a, this.f8157b, this.f8158c.h(a4), this.d, this.f8159e, null);
    }
}
