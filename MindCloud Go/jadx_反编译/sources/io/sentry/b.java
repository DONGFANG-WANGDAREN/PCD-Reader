package io.sentry;

import io.sentry.hints.Flushable;
import io.sentry.protocol.SentryId;
import io.sentry.util.HintUtils;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements HintUtils.SentryConsumer, ScopeCallback, Sentry.OptionsConfiguration, SentryFeedbackOptions.IDialogHandler {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6654k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6655l;

    public /* synthetic */ b(int i4, Object obj) {
        this.f6654k = i4;
        this.f6655l = obj;
    }

    @Override // io.sentry.util.HintUtils.SentryConsumer
    public void accept(Object obj) {
        ((EnvelopeSender) this.f6655l).lambda$processFile$0((Flushable) obj);
    }

    @Override // io.sentry.Sentry.OptionsConfiguration
    public void configure(SentryOptions sentryOptions) {
        sentryOptions.setDsn((String) this.f6655l);
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        switch (this.f6654k) {
            case 1:
                Scopes.lambda$continueTrace$7((PropagationContext) this.f6655l, iScope);
                break;
            default:
                SentryTracer.lambda$updateBaggageValues$4((AtomicReference) this.f6655l, iScope);
                break;
        }
    }

    @Override // io.sentry.SentryFeedbackOptions.IDialogHandler
    public void showDialog(SentryId sentryId, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
        ((SentryOptions) this.f6655l).lambda$new$4(sentryId, optionsConfigurator);
    }
}
