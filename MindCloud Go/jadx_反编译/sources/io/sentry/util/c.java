package io.sentry.util;

import io.sentry.IScope;
import io.sentry.PropagationContext;
import io.sentry.Scope;
import io.sentry.ScopeCallback;
import io.sentry.SentryOptions;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements ScopeCallback, Scope.IWithPropagationContext {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6747k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6748l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f6749m;

    public /* synthetic */ c(int i4, Object obj, Object obj2) {
        this.f6747k = i4;
        this.f6748l = obj;
        this.f6749m = obj2;
    }

    @Override // io.sentry.Scope.IWithPropagationContext
    public void accept(PropagationContext propagationContext) {
        switch (this.f6747k) {
            case 1:
                ((IScope) this.f6748l).setPropagationContext((PropagationContext) this.f6749m);
                break;
            default:
                TracingUtils.lambda$maybeUpdateBaggage$5((IScope) this.f6748l, (SentryOptions) this.f6749m, propagationContext);
                break;
        }
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        TracingUtils.lambda$trace$4((TracingUtils.PropagationContextHolder) this.f6748l, (SentryOptions) this.f6749m, iScope);
    }
}
