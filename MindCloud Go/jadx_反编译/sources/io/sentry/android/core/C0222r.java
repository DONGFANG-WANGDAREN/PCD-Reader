package io.sentry.android.core;

import U.U;
import io.sentry.IScope;
import io.sentry.ScopeCallback;
import io.sentry.SentryOptions;
import io.sentry.Session;
import java.util.concurrent.atomic.AtomicReference;
import p091v2.F;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: renamed from: io.sentry.android.core.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0222r implements ScopeCallback, p086u0.m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f6607k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6608l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f6609m;
    public final /* synthetic */ Object n;

    public /* synthetic */ C0222r(Session.State state, boolean z4, AtomicReference atomicReference, SentryOptions sentryOptions) {
        this.f6608l = state;
        this.f6607k = z4;
        this.f6609m = atomicReference;
        this.n = sentryOptions;
    }

    @Override // p086u0.m
    public a0 a(int i4, U u, int[] iArr) {
        p086u0.p pVar = (p086u0.p) this.f6608l;
        p086u0.j jVar = (p086u0.j) this.f6609m;
        int[] iArr2 = (int[]) this.n;
        pVar.getClass();
        p086u0.e eVar = new p086u0.e(pVar, jVar);
        int i5 = iArr2[i4];
        F fI = I.i();
        for (int i6 = 0; i6 < u.f2117a; i6++) {
            fI.b(new p086u0.f(i4, u, i6, jVar, iArr[i6], this.f6607k, eVar, i5));
        }
        return fI.f();
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        InternalSentrySdk.lambda$updateSession$2((Session.State) this.f6608l, this.f6607k, (AtomicReference) this.f6609m, (SentryOptions) this.n, iScope);
    }

    public /* synthetic */ C0222r(p086u0.p pVar, p086u0.j jVar, boolean z4, int[] iArr) {
        this.f6608l = pVar;
        this.f6609m = jVar;
        this.f6607k = z4;
        this.n = iArr;
    }
}
