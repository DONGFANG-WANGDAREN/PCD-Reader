package io.sentry;

import io.sentry.hints.Retryable;
import io.sentry.util.HintUtils;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements JsonObjectDeserializer.NextValue, HintUtils.SentryConsumer, Scope.IWithPropagationContext, Scope.IWithTransaction {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6665k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6666l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f6667m;

    public /* synthetic */ e(int i4, Object obj, Object obj2) {
        this.f6665k = i4;
        this.f6666l = obj;
        this.f6667m = obj2;
    }

    @Override // io.sentry.Scope.IWithTransaction
    public void accept(ITransaction iTransaction) {
        ((SentryTracer) this.f6666l).lambda$finish$1((IScope) this.f6667m, iTransaction);
    }

    @Override // io.sentry.JsonObjectDeserializer.NextValue
    public Object nextValue() {
        return ((JsonObjectDeserializer) this.f6666l).lambda$parse$1((JsonObjectReader) this.f6667m);
    }

    @Override // io.sentry.Scope.IWithPropagationContext
    public void accept(PropagationContext propagationContext) {
        ((IScope) this.f6666l).setPropagationContext((PropagationContext) this.f6667m);
    }

    @Override // io.sentry.util.HintUtils.SentryConsumer
    public void accept(Object obj) {
        switch (this.f6665k) {
            case 1:
                ((EnvelopeSender) this.f6666l).lambda$processFile$2((File) this.f6667m, (Retryable) obj);
                break;
            default:
                ((OutboxSender) this.f6666l).lambda$processFile$0((File) this.f6667m, (Retryable) obj);
                break;
        }
    }
}
