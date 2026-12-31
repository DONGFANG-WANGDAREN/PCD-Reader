package io.sentry;

import io.sentry.clientreport.ClientReport;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6718c;

    public /* synthetic */ q(int i4, Object obj, Object obj2) {
        this.f6716a = i4;
        this.f6717b = obj;
        this.f6718c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f6716a) {
            case 0:
                return SentryEnvelopeItem.lambda$fromSession$0((ISerializer) this.f6717b, (Session) this.f6718c);
            case 1:
                return SentryEnvelopeItem.lambda$fromEvent$3((ISerializer) this.f6717b, (SentryBaseEvent) this.f6718c);
            case 2:
                return SentryEnvelopeItem.lambda$fromUserFeedback$6((ISerializer) this.f6717b, (UserFeedback) this.f6718c);
            case 3:
                return SentryEnvelopeItem.lambda$fromClientReport$21((ISerializer) this.f6717b, (ClientReport) this.f6718c);
            case 4:
                return SentryEnvelopeItem.lambda$fromCheckIn$9((ISerializer) this.f6717b, (CheckIn) this.f6718c);
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                return SentryEnvelopeItem.lambda$fromLogs$27((ISerializer) this.f6717b, (SentryLogEvents) this.f6718c);
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return SentryEnvelopeItem.lambda$fromMetrics$30((ISerializer) this.f6717b, (SentryMetricsEvents) this.f6718c);
            default:
                return SentryWrapper.lambda$wrapCallable$0((IScopes) this.f6717b, (Callable) this.f6718c);
        }
    }
}
