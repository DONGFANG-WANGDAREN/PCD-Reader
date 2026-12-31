package io.sentry.android.replay.screenshot;

import K3.j;
import android.graphics.Matrix;

/* JADX INFO: loaded from: classes.dex */
public final class CanvasStrategy$prescaledMatrix$2 extends j implements J3.a {
    final /* synthetic */ CanvasStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanvasStrategy$prescaledMatrix$2(CanvasStrategy canvasStrategy) {
        super(0);
        this.this$0 = canvasStrategy;
    }

    @Override // J3.a
    public final Matrix invoke() {
        Matrix matrix = new Matrix();
        CanvasStrategy canvasStrategy = this.this$0;
        matrix.preScale(canvasStrategy.config.getScaleFactorX(), canvasStrategy.config.getScaleFactorY());
        return matrix;
    }
}
