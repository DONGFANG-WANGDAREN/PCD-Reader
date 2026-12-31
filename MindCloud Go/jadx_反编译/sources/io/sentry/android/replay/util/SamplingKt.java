package io.sentry.android.replay.util;

import K3.i;
import io.sentry.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class SamplingKt {
    public static final boolean sample(Random random, Double d) {
        i.e(random, "<this>");
        return d != null && d.doubleValue() >= random.nextDouble();
    }
}
