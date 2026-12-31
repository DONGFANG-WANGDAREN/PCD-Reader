package io.sentry.android.replay;

import K3.i;
import K3.j;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class ReplayCache$persistSegmentValues$1$2 extends j implements Function1 {
    public static final ReplayCache$persistSegmentValues$1$2 INSTANCE = new ReplayCache$persistSegmentValues$1$2();

    public ReplayCache$persistSegmentValues$1$2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(Map.Entry<String, String> entry) {
        i.e(entry, "<name for destructuring parameter 0>");
        return entry.getKey() + '=' + entry.getValue();
    }
}
