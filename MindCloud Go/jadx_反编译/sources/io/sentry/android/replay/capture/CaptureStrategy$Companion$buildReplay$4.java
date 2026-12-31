package io.sentry.android.replay.capture;

import K3.i;
import K3.j;
import io.sentry.rrweb.RRWebEvent;
import java.util.Date;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p097w3.h;

/* JADX INFO: loaded from: classes.dex */
public final class CaptureStrategy$Companion$buildReplay$4 extends j implements Function1 {
    final /* synthetic */ List<RRWebEvent> $recordingPayload;
    final /* synthetic */ Date $segmentTimestamp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CaptureStrategy$Companion$buildReplay$4(Date date, List<RRWebEvent> list) {
        super(1);
        this.$segmentTimestamp = date;
        this.$recordingPayload = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((RRWebEvent) obj);
        return h.f9088a;
    }

    public final void invoke(RRWebEvent rRWebEvent) {
        i.e(rRWebEvent, "event");
        if (rRWebEvent.getTimestamp() >= this.$segmentTimestamp.getTime()) {
            this.$recordingPayload.add(rRWebEvent);
        }
    }
}
