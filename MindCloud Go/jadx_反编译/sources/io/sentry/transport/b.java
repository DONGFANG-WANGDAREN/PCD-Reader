package io.sentry.transport;

import io.sentry.hints.DiskFlushNotification;
import io.sentry.hints.Enqueable;
import io.sentry.util.HintUtils;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements HintUtils.SentryConsumer {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6730k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6731l;

    public /* synthetic */ b(int i4, Object obj) {
        this.f6730k = i4;
        this.f6731l = obj;
    }

    @Override // io.sentry.util.HintUtils.SentryConsumer
    public final void accept(Object obj) {
        switch (this.f6730k) {
            case 0:
                ((AsyncHttpTransport.EnvelopeSender) this.f6731l).lambda$flush$1((DiskFlushNotification) obj);
                break;
            case 1:
                ((AsyncHttpTransport) this.f6731l).lambda$send$0((Enqueable) obj);
                break;
            default:
                ((RateLimiter) this.f6731l).lambda$markHintWhenSendingFailed$2((DiskFlushNotification) obj);
                break;
        }
    }
}
