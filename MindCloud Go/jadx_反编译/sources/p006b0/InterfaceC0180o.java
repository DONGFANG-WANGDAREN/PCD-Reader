package p006b0;

import U.N;
import X.G;
import android.os.Build;
import io.sentry.metrics.MetricsBatchProcessor;
import k2.a;

/* JADX INFO: renamed from: b0.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0180o extends N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f4292a;

    static {
        String str = G.f2730a;
        String strR = a.R(Build.DEVICE);
        f4292a = (strR.contains("emulator") || strR.contains("emu64a") || strR.contains("emu64x") || strR.contains("generic")) ? 30000 : MetricsBatchProcessor.MAX_QUEUE_SIZE;
    }
}
