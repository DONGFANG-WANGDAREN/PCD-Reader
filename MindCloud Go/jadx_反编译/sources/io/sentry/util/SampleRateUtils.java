package io.sentry.util;

import io.sentry.TracesSamplingDecision;

/* JADX INFO: loaded from: classes.dex */
public final class SampleRateUtils {
    public static Double backfilledSampleRand(Double d, Double d5, Boolean bool) {
        if (d != null) {
            return d;
        }
        double dNextDouble = SentryRandom.current().nextDouble();
        if (d5 == null || bool == null) {
            return Double.valueOf(dNextDouble);
        }
        if (bool.booleanValue()) {
            return Double.valueOf(d5.doubleValue() * dNextDouble);
        }
        return Double.valueOf(((1.0d - d5.doubleValue()) * dNextDouble) + d5.doubleValue());
    }

    public static boolean isValidContinuousProfilesSampleRate(Double d) {
        return isValidRate(d, true);
    }

    public static boolean isValidProfilesSampleRate(Double d) {
        return isValidRate(d, true);
    }

    private static boolean isValidRate(Double d, boolean z4) {
        if (d == null) {
            return z4;
        }
        return !d.isNaN() && d.doubleValue() >= 0.0d && d.doubleValue() <= 1.0d;
    }

    public static boolean isValidSampleRate(Double d) {
        return isValidRate(d, true);
    }

    public static boolean isValidTracesSampleRate(Double d) {
        return isValidTracesSampleRate(d, true);
    }

    public static boolean isValidTracesSampleRate(Double d, boolean z4) {
        return isValidRate(d, z4);
    }

    public static TracesSamplingDecision backfilledSampleRand(TracesSamplingDecision tracesSamplingDecision) {
        if (tracesSamplingDecision.getSampleRand() != null) {
            return tracesSamplingDecision;
        }
        return new TracesSamplingDecision(tracesSamplingDecision.getSampled(), tracesSamplingDecision.getSampleRate(), backfilledSampleRand(null, tracesSamplingDecision.getSampleRate(), tracesSamplingDecision.getSampled()), tracesSamplingDecision.getProfileSampled(), tracesSamplingDecision.getProfileSampleRate());
    }
}
