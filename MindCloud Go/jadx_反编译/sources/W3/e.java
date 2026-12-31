package W3;

import io.sentry.metrics.MetricsBatchProcessor;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f2694a = new k(-1, null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f2695b = Z3.a.j(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f2696c = Z3.a.j(MetricsBatchProcessor.MAX_QUEUE_SIZE, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");
    public static final Y.a d = new Y.a("BUFFERED", 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Y.a f2697e = new Y.a("SHOULD_BUFFER", 1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Y.a f2698f = new Y.a("S_RESUMING_BY_RCV", 1);
    public static final Y.a g = new Y.a("RESUMING_BY_EB", 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Y.a f2699h = new Y.a("POISONED", 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Y.a f2700i = new Y.a("DONE_RCV", 1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Y.a f2701j = new Y.a("INTERRUPTED_SEND", 1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Y.a f2702k = new Y.a("INTERRUPTED_RCV", 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Y.a f2703l = new Y.a("CHANNEL_CLOSED", 1);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Y.a f2704m = new Y.a("SUSPEND", 1);
    public static final Y.a n = new Y.a("SUSPEND_NO_WAITER", 1);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Y.a f2705o = new Y.a("FAILED", 1);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Y.a f2706p = new Y.a("NO_RECEIVE_RESULT", 1);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Y.a f2707q = new Y.a("CLOSE_HANDLER_CLOSED", 1);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Y.a f2708r = new Y.a("CLOSE_HANDLER_INVOKED", 1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Y.a f2709s = new Y.a("NO_CLOSE_CAUSE", 1);
}
