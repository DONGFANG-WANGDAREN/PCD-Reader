package R1;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f1618c;

    public b(c cVar, float f3, float f5) {
        this.f1618c = cVar;
        this.f1616a = f3;
        this.f1617b = f5;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        c cVar = this.f1618c;
        ((h) cVar.d).m();
        cVar.a();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        c cVar = this.f1618c;
        ((h) cVar.d).m();
        ((h) cVar.d).o();
        cVar.a();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((h) this.f1618c.d).s(((Float) valueAnimator.getAnimatedValue()).floatValue(), new PointF(this.f1616a, this.f1617b));
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
