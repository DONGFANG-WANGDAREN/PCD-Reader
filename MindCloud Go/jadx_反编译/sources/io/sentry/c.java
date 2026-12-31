package io.sentry;

import java.net.InetAddress;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6656a;

    public /* synthetic */ c(int i4) {
        this.f6656a = i4;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f6656a) {
            case 0:
                return InetAddress.getLocalHost();
            case 1:
                return NoOpSentryExecutorService.lambda$schedule$2();
            case 2:
                return NoOpSentryExecutorService.lambda$submit$1();
            case 3:
                return NoOpSentryExecutorService.lambda$submit$0();
            default:
                return ProfilingTraceData.lambda$new$0();
        }
    }
}
