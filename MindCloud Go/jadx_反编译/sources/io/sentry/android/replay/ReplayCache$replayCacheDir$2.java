package io.sentry.android.replay;

import K3.j;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class ReplayCache$replayCacheDir$2 extends j implements J3.a {
    final /* synthetic */ ReplayCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayCache$replayCacheDir$2(ReplayCache replayCache) {
        super(0);
        this.this$0 = replayCache;
    }

    @Override // J3.a
    public final File invoke() {
        return ReplayCache.Companion.makeReplayCacheDir(this.this$0.options, this.this$0.replayId);
    }
}
