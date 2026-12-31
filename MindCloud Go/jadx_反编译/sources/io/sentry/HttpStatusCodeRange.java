package io.sentry;

/* JADX INFO: loaded from: classes.dex */
public final class HttpStatusCodeRange {
    public static final int DEFAULT_MAX = 599;
    public static final int DEFAULT_MIN = 500;
    private final int max;
    private final int min;

    public HttpStatusCodeRange(int i4, int i5) {
        this.min = i4;
        this.max = i5;
    }

    public boolean isInRange(int i4) {
        return i4 >= this.min && i4 <= this.max;
    }

    public HttpStatusCodeRange(int i4) {
        this.min = i4;
        this.max = i4;
    }
}
