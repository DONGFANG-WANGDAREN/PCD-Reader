package io.sentry.android.replay.screenshot;

import K3.j;
import android.graphics.Matrix;

/* JADX INFO: loaded from: classes.dex */
public final class PixelCopyStrategy$prescaledMatrix$2 extends j implements J3.a {
    final /* synthetic */ PixelCopyStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixelCopyStrategy$prescaledMatrix$2(PixelCopyStrategy pixelCopyStrategy) {
        super(0);
        this.this$0 = pixelCopyStrategy;
    }

    @Override // J3.a
    public final Matrix invoke() {
        Matrix matrix = new Matrix();
        PixelCopyStrategy pixelCopyStrategy = this.this$0;
        matrix.preScale(pixelCopyStrategy.config.getScaleFactorX(), pixelCopyStrategy.config.getScaleFactorY());
        return matrix;
    }
}
