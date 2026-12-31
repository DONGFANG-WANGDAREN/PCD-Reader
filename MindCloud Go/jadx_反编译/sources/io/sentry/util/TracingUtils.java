package io.sentry.util;

import io.sentry.Baggage;
import io.sentry.BaggageHeader;
import io.sentry.FilterString;
import io.sentry.IScope;
import io.sentry.IScopes;
import io.sentry.ISpan;
import io.sentry.NoOpLogger;
import io.sentry.PropagationContext;
import io.sentry.SentryOptions;
import io.sentry.SentryTraceHeader;
import io.sentry.SpanContext;
import io.sentry.TracesSamplingDecision;
import io.sentry.W3CTraceparentHeader;
import java.util.Iterator;
import java.util.List;
import p011c0.d;

/* JADX INFO: loaded from: classes.dex */
public final class TracingUtils {

    public static final class PropagationContextHolder {
        private PropagationContext propagationContext;

        private PropagationContextHolder() {
            this.propagationContext = null;
        }
    }

    public static Baggage ensureBaggage(Baggage baggage, TracesSamplingDecision tracesSamplingDecision) {
        return ensureBaggage(baggage, tracesSamplingDecision == null ? null : tracesSamplingDecision.getSampled(), tracesSamplingDecision == null ? null : tracesSamplingDecision.getSampleRate(), tracesSamplingDecision != null ? tracesSamplingDecision.getSampleRand() : null);
    }

    public static boolean isIgnored(List<FilterString> list, String str) {
        if (str != null && list != null && !list.isEmpty()) {
            Iterator<FilterString> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().getFilterString().equalsIgnoreCase(str)) {
                    return true;
                }
            }
            Iterator<FilterString> it2 = list.iterator();
            while (it2.hasNext()) {
                try {
                    if (it2.next().matches(str)) {
                        return true;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$maybeUpdateBaggage$5(IScope iScope, SentryOptions sentryOptions, PropagationContext propagationContext) {
        Baggage baggage = propagationContext.getBaggage();
        if (baggage.isMutable()) {
            baggage.setValuesFromScope(iScope, sentryOptions);
            baggage.freeze();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setTrace$3(PropagationContext propagationContext, IScope iScope) {
        iScope.withPropagationContext(new c(1, iScope, propagationContext));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startNewTrace$0(IScope iScope, PropagationContext propagationContext) {
        iScope.setPropagationContext(new PropagationContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startNewTrace$1(IScope iScope) {
        iScope.withPropagationContext(new b(1, iScope));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$trace$4(PropagationContextHolder propagationContextHolder, SentryOptions sentryOptions, IScope iScope) {
        propagationContextHolder.propagationContext = maybeUpdateBaggage(iScope, sentryOptions);
    }

    public static PropagationContext maybeUpdateBaggage(IScope iScope, SentryOptions sentryOptions) {
        return iScope.withPropagationContext(new c(2, iScope, sentryOptions));
    }

    public static void setTrace(IScopes iScopes, PropagationContext propagationContext) {
        iScopes.configureScope(new b(0, propagationContext));
    }

    private static boolean shouldAttachTracingHeaders(String str, SentryOptions sentryOptions) {
        return PropagationTargetsUtils.contain(sentryOptions.getTracePropagationTargets(), str);
    }

    public static boolean shouldContinueTrace(SentryOptions sentryOptions, Baggage baggage) {
        String effectiveOrgId = sentryOptions.getEffectiveOrgId();
        String strTrim = null;
        String orgId = baggage != null ? baggage.getOrgId() : null;
        if (orgId != null && !orgId.trim().isEmpty()) {
            strTrim = orgId.trim();
        }
        if (effectiveOrgId != null && strTrim != null && !effectiveOrgId.equals(strTrim)) {
            return false;
        }
        if (!sentryOptions.isStrictTraceContinuation()) {
            return true;
        }
        if (effectiveOrgId == null && strTrim == null) {
            return true;
        }
        return effectiveOrgId != null && effectiveOrgId.equals(strTrim);
    }

    public static void startNewTrace(IScopes iScopes) {
        iScopes.configureScope(new d(26));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [io.sentry.util.TracingUtils$1] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public static TracingHeaders trace(IScopes iScopes, List<String> list, ISpan iSpan) {
        SentryOptions options = iScopes.getOptions();
        W3CTraceparentHeader w3CTraceparentHeader = 0;
        W3CTraceparentHeader w3CTraceparentHeader2 = null;
        if (iSpan != null && !iSpan.isNoOp()) {
            SentryTraceHeader sentryTrace = iSpan.toSentryTrace();
            BaggageHeader baggageHeader = iSpan.toBaggageHeader(list);
            if (options.isPropagateTraceparent()) {
                SpanContext spanContext = iSpan.getSpanContext();
                w3CTraceparentHeader2 = new W3CTraceparentHeader(spanContext.getTraceId(), spanContext.getSpanId(), sentryTrace.isSampled());
            }
            return new TracingHeaders(sentryTrace, baggageHeader, w3CTraceparentHeader2);
        }
        PropagationContextHolder propagationContextHolder = new PropagationContextHolder();
        iScopes.configureScope(new c(0, propagationContextHolder, options));
        if (propagationContextHolder.propagationContext == null) {
            return null;
        }
        PropagationContext propagationContext = propagationContextHolder.propagationContext;
        return new TracingHeaders(new SentryTraceHeader(propagationContext.getTraceId(), propagationContext.getSpanId(), propagationContext.isSampled()), BaggageHeader.fromBaggageAndOutgoingHeader(propagationContext.getBaggage(), list), options.isPropagateTraceparent() ? new W3CTraceparentHeader(propagationContext.getTraceId(), propagationContext.getSpanId(), propagationContext.isSampled()) : 0);
    }

    public static TracingHeaders traceIfAllowed(IScopes iScopes, String str, List<String> list, ISpan iSpan) {
        SentryOptions options = iScopes.getOptions();
        if (options.isTraceSampling() && shouldAttachTracingHeaders(str, options)) {
            return trace(iScopes, list, iSpan);
        }
        return null;
    }

    public static final class TracingHeaders {
        private final BaggageHeader baggageHeader;
        private final SentryTraceHeader sentryTraceHeader;
        private final W3CTraceparentHeader w3cTraceparentHeader;

        public TracingHeaders(SentryTraceHeader sentryTraceHeader, BaggageHeader baggageHeader) {
            this.sentryTraceHeader = sentryTraceHeader;
            this.baggageHeader = baggageHeader;
            this.w3cTraceparentHeader = null;
        }

        public BaggageHeader getBaggageHeader() {
            return this.baggageHeader;
        }

        public SentryTraceHeader getSentryTraceHeader() {
            return this.sentryTraceHeader;
        }

        public W3CTraceparentHeader getW3cTraceparentHeader() {
            return this.w3cTraceparentHeader;
        }

        public TracingHeaders(SentryTraceHeader sentryTraceHeader, BaggageHeader baggageHeader, W3CTraceparentHeader w3CTraceparentHeader) {
            this.sentryTraceHeader = sentryTraceHeader;
            this.baggageHeader = baggageHeader;
            this.w3cTraceparentHeader = w3CTraceparentHeader;
        }
    }

    public static Baggage ensureBaggage(Baggage baggage, Boolean bool, Double d, Double d5) {
        if (baggage == null) {
            baggage = new Baggage(NoOpLogger.getInstance());
        }
        if (baggage.getSampleRand() == null) {
            Double sampleRate = baggage.getSampleRate();
            if (sampleRate != null) {
                d = sampleRate;
            }
            baggage.setSampleRand(SampleRateUtils.backfilledSampleRand(d5, d, bool));
        }
        if (baggage.isMutable() && baggage.isShouldFreeze()) {
            baggage.freeze();
        }
        return baggage;
    }
}
