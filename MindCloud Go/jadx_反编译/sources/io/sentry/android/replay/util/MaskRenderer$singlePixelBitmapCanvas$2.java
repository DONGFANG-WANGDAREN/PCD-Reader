package io.sentry.android.replay.util;

import J3.a;
import K3.j;
import android.graphics.Canvas;

/* JADX INFO: loaded from: classes.dex */
public final class MaskRenderer$singlePixelBitmapCanvas$2 extends j implements a {
    final /* synthetic */ MaskRenderer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaskRenderer$singlePixelBitmapCanvas$2(MaskRenderer maskRenderer) {
        super(0);
        this.this$0 = maskRenderer;
    }

    @Override // J3.a
    public final Canvas invoke() {
        return new Canvas(this.this$0.getSinglePixelBitmap$sentry_android_replay_release());
    }
}
