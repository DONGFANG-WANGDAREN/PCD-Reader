package p054n1;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f3) {
        float f5 = f3 - 1.0f;
        return (f5 * f5 * f5 * f5 * f5) + 1.0f;
    }
}
