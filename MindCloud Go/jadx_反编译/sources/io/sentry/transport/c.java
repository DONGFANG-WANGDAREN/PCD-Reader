package io.sentry.transport;

import io.sentry.hints.Retryable;
import io.sentry.hints.SubmissionResult;
import io.sentry.util.HintUtils;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements HintUtils.SentryConsumer {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6732k;

    public /* synthetic */ c(int i4) {
        this.f6732k = i4;
    }

    @Override // io.sentry.util.HintUtils.SentryConsumer
    public final void accept(Object obj) {
        switch (this.f6732k) {
            case 0:
                ((Retryable) obj).setRetry(true);
                break;
            case 1:
                ((Retryable) obj).setRetry(true);
                break;
            case 2:
                ((SubmissionResult) obj).setResult(false);
                break;
            default:
                ((SubmissionResult) obj).setResult(false);
                break;
        }
    }
}
