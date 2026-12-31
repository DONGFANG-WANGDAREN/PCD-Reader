package io.sentry;

import io.sentry.vendor.Base64;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6705b;

    public /* synthetic */ o(int i4, Object obj) {
        this.f6704a = i4;
        this.f6705b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f6704a) {
            case 0:
                return SentryEnvelopeItem.lambda$fromProfileChunk$16((SentryEnvelopeItem.CachedItem) this.f6705b);
            case 1:
                return ((SentryEnvelopeItem.CachedItem) this.f6705b).getBytes();
            case 2:
                return SentryEnvelopeItem.lambda$fromProfilingTrace$19((SentryEnvelopeItem.CachedItem) this.f6705b);
            case 3:
                return ((SentryEnvelopeItem.CachedItem) this.f6705b).getBytes();
            case 4:
                return SentryEnvelopeItem.lambda$fromSession$1((SentryEnvelopeItem.CachedItem) this.f6705b);
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                return ((SentryEnvelopeItem.CachedItem) this.f6705b).getBytes();
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return SentryEnvelopeItem.lambda$fromEvent$4((SentryEnvelopeItem.CachedItem) this.f6705b);
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return SentryEnvelopeItem.lambda$fromReplay$25((SentryEnvelopeItem.CachedItem) this.f6705b);
            case 8:
                return ((SentryEnvelopeItem.CachedItem) this.f6705b).getBytes();
            case 9:
                return SentryEnvelopeItem.lambda$fromUserFeedback$7((SentryEnvelopeItem.CachedItem) this.f6705b);
            case 10:
                return ((SentryEnvelopeItem.CachedItem) this.f6705b).getBytes();
            case 11:
                return SentryEnvelopeItem.lambda$fromClientReport$22((SentryEnvelopeItem.CachedItem) this.f6705b);
            case 12:
                return ((SentryEnvelopeItem.CachedItem) this.f6705b).getBytes();
            case 13:
                return SentryEnvelopeItem.lambda$fromCheckIn$10((SentryEnvelopeItem.CachedItem) this.f6705b);
            case 14:
                return ((SentryEnvelopeItem.CachedItem) this.f6705b).getBytes();
            case SentryLockReason.ANY /* 15 */:
                return ((SentryEnvelopeItem.CachedItem) this.f6705b).getBytes();
            case 16:
                return SentryEnvelopeItem.lambda$fromLogs$28((SentryEnvelopeItem.CachedItem) this.f6705b);
            case 17:
                return ((SentryEnvelopeItem.CachedItem) this.f6705b).getBytes();
            case 18:
                return SentryEnvelopeItem.lambda$fromMetrics$31((SentryEnvelopeItem.CachedItem) this.f6705b);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return ((SentryEnvelopeItem.CachedItem) this.f6705b).getBytes();
            case 20:
                return SentryEnvelopeItem.lambda$fromAttachment$13((SentryEnvelopeItem.CachedItem) this.f6705b);
            case 21:
                return ((SentryEnvelopeItem.CachedItem) this.f6705b).getBytes();
            default:
                return ((HostnameCache) this.f6705b).lambda$updateCache$1();
        }
    }
}
