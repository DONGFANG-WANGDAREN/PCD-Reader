package io.sentry;

/* JADX INFO: loaded from: classes.dex */
public final class PerformanceCollectionData {
    private final long nanoTimestamp;
    private Double cpuUsagePercentage = null;
    private Long usedHeapMemory = null;
    private Long usedNativeMemory = null;

    public PerformanceCollectionData(long j4) {
        this.nanoTimestamp = j4;
    }

    public Double getCpuUsagePercentage() {
        return this.cpuUsagePercentage;
    }

    public long getNanoTimestamp() {
        return this.nanoTimestamp;
    }

    public Long getUsedHeapMemory() {
        return this.usedHeapMemory;
    }

    public Long getUsedNativeMemory() {
        return this.usedNativeMemory;
    }

    public void setCpuUsagePercentage(Double d) {
        this.cpuUsagePercentage = d;
    }

    public void setUsedHeapMemory(Long l3) {
        this.usedHeapMemory = l3;
    }

    public void setUsedNativeMemory(Long l3) {
        this.usedNativeMemory = l3;
    }
}
