package io.sentry;

import io.sentry.hints.Retryable;
import io.sentry.util.HintUtils;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Scope.IWithSession, HintUtils.SentryConsumer, SpanFinishedCallback {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f6696k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6697l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f6698m;

    public /* synthetic */ m(Object obj, Object obj2, Object obj3) {
        this.f6696k = obj;
        this.f6697l = obj2;
        this.f6698m = obj3;
    }

    @Override // io.sentry.Scope.IWithSession
    public void accept(Session session) {
        ((SentryClient) this.f6696k).lambda$updateSessionData$1((SentryEvent) this.f6697l, (Hint) this.f6698m, session);
    }

    @Override // io.sentry.SpanFinishedCallback
    public void execute(Span span) {
        ((SentryTracer) this.f6696k).lambda$finish$0((SpanFinishedCallback) this.f6697l, (AtomicReference) this.f6698m, span);
    }

    @Override // io.sentry.util.HintUtils.SentryConsumer
    public void accept(Object obj) {
        ((EnvelopeSender) this.f6696k).lambda$processFile$1((Throwable) this.f6697l, (File) this.f6698m, (Retryable) obj);
    }
}
