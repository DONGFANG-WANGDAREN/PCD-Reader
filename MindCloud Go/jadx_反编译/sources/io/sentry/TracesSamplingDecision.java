package io.sentry;

/* JADX INFO: loaded from: classes.dex */
public final class TracesSamplingDecision {
    private final Double profileSampleRate;
    private final Boolean profileSampled;
    private final Double sampleRand;
    private final Double sampleRate;
    private final Boolean sampled;

    public TracesSamplingDecision(Boolean bool) {
        this(bool, null);
    }

    public Double getProfileSampleRate() {
        return this.profileSampleRate;
    }

    public Boolean getProfileSampled() {
        return this.profileSampled;
    }

    public Double getSampleRand() {
        return this.sampleRand;
    }

    public Double getSampleRate() {
        return this.sampleRate;
    }

    public Boolean getSampled() {
        return this.sampled;
    }

    public TracesSamplingDecision(Boolean bool, Double d) {
        this(bool, d, null, Boolean.FALSE, null);
    }

    public TracesSamplingDecision(Boolean bool, Double d, Double d5) {
        this(bool, d, d5, Boolean.FALSE, null);
    }

    public TracesSamplingDecision(Boolean bool, Double d, Boolean bool2, Double d5) {
        this(bool, d, null, bool2, d5);
    }

    public TracesSamplingDecision(Boolean bool, Double d, Double d5, Boolean bool2, Double d6) {
        this.sampled = bool;
        this.sampleRate = d;
        this.sampleRand = d5;
        this.profileSampled = Boolean.valueOf(bool.booleanValue() && bool2.booleanValue());
        this.profileSampleRate = d6;
    }
}
