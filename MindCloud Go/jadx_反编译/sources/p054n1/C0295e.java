package p054n1;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: n1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0295e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0296f f7541a;

    public C0295e(C0296f c0296f) {
        this.f7541a = c0296f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        C0296f c0296f = this.f7541a;
        c0296f.f7543b.setAlpha(iFloatValue);
        c0296f.f7544c.setAlpha(iFloatValue);
        c0296f.n.invalidate();
    }
}
