package io.sentry.android.replay;

import K3.i;
import K3.j;
import K3.r;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class ReplayCache$rotate$1$1 extends j implements Function1 {
    final /* synthetic */ r $screen;
    final /* synthetic */ long $until;
    final /* synthetic */ ReplayCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayCache$rotate$1$1(long j4, ReplayCache replayCache, r rVar) {
        super(1);
        this.$until = j4;
        this.this$0 = replayCache;
        this.$screen = rVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(ReplayFrame replayFrame) {
        i.e(replayFrame, "it");
        if (replayFrame.getTimestamp() < this.$until) {
            this.this$0.deleteFile(replayFrame.getScreenshot());
            return Boolean.TRUE;
        }
        r rVar = this.$screen;
        if (rVar.f900k == null) {
            rVar.f900k = replayFrame.getScreen();
        }
        return Boolean.FALSE;
    }
}
