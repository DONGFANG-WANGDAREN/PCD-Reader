package androidx.media3.exoplayer.smoothstreaming;

import Z.g;
import io.sentry.TransactionOptions;
import java.util.List;
import p004a3.b;
import p017d2.j;
import p030g3.n;
import p032h0.f;
import p053n0.K;
import p054n1.k;
import p063p0.c;
import p072r0.A;
import p072r0.AbstractC0314a;

/* JADX INFO: loaded from: classes.dex */
public final class SsMediaSource$Factory implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f3843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f3844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f3845c;
    public final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final K f3846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f3847f;

    public SsMediaSource$Factory(g gVar) {
        f fVar = new f();
        fVar.f5786l = gVar;
        fVar.f5787m = new L1.g();
        this.f3843a = fVar;
        this.f3844b = gVar;
        this.d = new b();
        this.f3846e = new K();
        this.f3847f = TransactionOptions.DEFAULT_DEADLINE_TIMEOUT_AUTO_TRANSACTION;
        this.f3845c = new k();
        fVar.f5785k = true;
    }

    @Override // p072r0.A
    public final void b(boolean z4) {
        this.f3843a.f5785k = z4;
    }

    @Override // p072r0.A
    public final void c(L1.g gVar) {
        this.f3843a.f5787m = gVar;
    }

    @Override // p072r0.A
    public final AbstractC0314a d(U.A a4) {
        a4.f2026b.getClass();
        n nVar = new n(25);
        List list = a4.f2026b.f2290c;
        return new c(a4, this.f3844b, !list.isEmpty() ? new j(nVar, list, 28) : nVar, this.f3843a, this.f3845c, this.d.h(a4), this.f3846e, this.f3847f);
    }
}
