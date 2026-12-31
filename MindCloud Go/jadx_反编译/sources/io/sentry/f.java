package io.sentry;

import io.sentry.hints.Resettable;
import io.sentry.protocol.SentryStackFrame;
import io.sentry.util.CollectionUtils;
import io.sentry.util.HintUtils;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements JsonObjectDeserializer.NextValue, Scope.IWithSession, HintUtils.SentryConsumer, ScopeCallback, Sentry.OptionsConfiguration, CollectionUtils.Predicate {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6668k;

    public /* synthetic */ f(int i4) {
        this.f6668k = i4;
    }

    @Override // io.sentry.Scope.IWithSession
    public void accept(Session session) {
        SentryClient.lambda$captureEvent$0(session);
    }

    @Override // io.sentry.Sentry.OptionsConfiguration
    public void configure(SentryOptions sentryOptions) {
        sentryOptions.setEnableExternalConfiguration(true);
    }

    @Override // io.sentry.JsonObjectDeserializer.NextValue
    public Object nextValue() {
        return JsonObjectDeserializer.lambda$parse$3();
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        switch (this.f6668k) {
            case 3:
                iScope.clear();
                break;
            default:
                iScope.clear();
                break;
        }
    }

    @Override // io.sentry.util.CollectionUtils.Predicate
    public boolean test(Object obj) {
        SentryStackFrame sentryStackFrame = (SentryStackFrame) obj;
        switch (this.f6668k) {
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return SentryStackTraceFactory.lambda$getInAppCallStack$0(sentryStackFrame);
            default:
                return SentryStackTraceFactory.lambda$getInAppCallStack$1(sentryStackFrame);
        }
    }

    @Override // io.sentry.util.HintUtils.SentryConsumer
    public void accept(Object obj) {
        ((Resettable) obj).reset();
    }
}
