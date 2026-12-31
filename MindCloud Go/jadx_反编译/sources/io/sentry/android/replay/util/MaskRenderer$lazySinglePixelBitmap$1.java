package io.sentry.android.replay.util;

import J3.a;
import K3.j;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class MaskRenderer$lazySinglePixelBitmap$1 extends j implements a {
    public static final MaskRenderer$lazySinglePixelBitmap$1 INSTANCE = new MaskRenderer$lazySinglePixelBitmap$1();

    public MaskRenderer$lazySinglePixelBitmap$1() {
        super(0);
    }

    @Override // J3.a
    public final Bitmap invoke() {
        return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
    }
}
