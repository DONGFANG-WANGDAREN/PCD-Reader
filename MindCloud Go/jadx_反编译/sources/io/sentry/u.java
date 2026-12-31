package io.sentry;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements ScopeCallback, SpanFinishedCallback {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6740k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ SentryTracer f6741l;

    public /* synthetic */ u(SentryTracer sentryTracer, int i4) {
        this.f6740k = i4;
        this.f6741l = sentryTracer;
    }

    @Override // io.sentry.SpanFinishedCallback
    public void execute(Span span) {
        this.f6741l.lambda$createChild$3(span);
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        switch (this.f6740k) {
            case 0:
                this.f6741l.lambda$finish$2(iScope);
                break;
            default:
                this.f6741l.lambda$makeCurrent$5(iScope);
                break;
        }
    }
}
