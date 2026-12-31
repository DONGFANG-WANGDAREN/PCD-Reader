package io.sentry;

import io.sentry.protocol.SentryId;

/* JADX INFO: loaded from: classes.dex */
public final class W3CTraceparentHeader {
    public static final String TRACEPARENT_HEADER = "traceparent";
    private final Boolean sampled;
    private final SpanId spanId;
    private final SentryId traceId;

    public W3CTraceparentHeader(SentryId sentryId, SpanId spanId, Boolean bool) {
        this.traceId = sentryId;
        this.spanId = spanId;
        this.sampled = bool;
    }

    public String getName() {
        return TRACEPARENT_HEADER;
    }

    public String getValue() {
        Boolean bool = this.sampled;
        String str = (bool == null || !bool.booleanValue()) ? "00" : "01";
        return "00-" + this.traceId + "-" + this.spanId + "-" + str;
    }
}
