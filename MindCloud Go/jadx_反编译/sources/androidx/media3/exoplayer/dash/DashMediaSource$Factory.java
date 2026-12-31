package androidx.media3.exoplayer.dash;

import U.C0088m;
import Z.g;
import io.sentry.TransactionOptions;
import java.util.List;
import p004a3.b;
import p011c0.k;
import p017d2.j;
import p020e0.h;
import p024f0.e;
import p053n0.K;
import p072r0.A;
import p072r0.AbstractC0314a;

/* JADX INFO: loaded from: classes.dex */
public final class DashMediaSource$Factory implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f3827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f3828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f3829c;
    public final p054n1.k d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final K f3830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f3831f;
    public final long g;

    public DashMediaSource$Factory(g gVar) {
        C0088m c0088m = new C0088m();
        c0088m.f2205b = new L1.g();
        k kVar = new k();
        kVar.f4443m = c0088m;
        kVar.f4442l = gVar;
        kVar.f4441k = 1;
        this.f3827a = kVar;
        this.f3828b = gVar;
        this.f3829c = new b();
        this.f3830e = new K();
        this.f3831f = TransactionOptions.DEFAULT_DEADLINE_TIMEOUT_AUTO_TRANSACTION;
        this.g = 5000000L;
        this.d = new p054n1.k();
        ((C0088m) kVar.f4443m).f2204a = true;
    }

    @Override // p072r0.A
    public final void a() {
        ((C0088m) this.f3827a.f4443m).getClass();
    }

    @Override // p072r0.A
    public final void b(boolean z4) {
        ((C0088m) this.f3827a.f4443m).f2204a = z4;
    }

    @Override // p072r0.A
    public final void c(L1.g gVar) {
        C0088m c0088m = (C0088m) this.f3827a.f4443m;
        c0088m.getClass();
        c0088m.f2205b = gVar;
    }

    @Override // p072r0.A
    public final AbstractC0314a d(U.A a4) {
        a4.f2026b.getClass();
        e eVar = new e();
        List list = a4.f2026b.f2290c;
        return new h(a4, this.f3828b, !list.isEmpty() ? new j(eVar, list, 28) : eVar, this.f3827a, this.d, this.f3829c.h(a4), this.f3830e, this.f3831f, this.g);
    }
}
