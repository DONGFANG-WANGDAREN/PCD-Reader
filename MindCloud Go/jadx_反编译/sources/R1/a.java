package R1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class a extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f1615b;

    public /* synthetic */ a(c cVar, int i4) {
        this.f1614a = i4;
        this.f1615b = cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f1614a) {
            case 0:
                c cVar = this.f1615b;
                ((h) cVar.d).m();
                cVar.f1621c = false;
                cVar.a();
                break;
            default:
                c cVar2 = this.f1615b;
                ((h) cVar2.d).m();
                cVar2.f1621c = false;
                cVar2.a();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f1614a) {
            case 0:
                c cVar = this.f1615b;
                ((h) cVar.d).m();
                cVar.f1621c = false;
                cVar.a();
                break;
            default:
                c cVar2 = this.f1615b;
                ((h) cVar2.d).m();
                cVar2.f1621c = false;
                cVar2.a();
                break;
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f1614a) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c cVar = this.f1615b;
                h hVar = (h) cVar.d;
                hVar.n(fFloatValue, hVar.getCurrentYOffset());
                ((h) cVar.d).l();
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c cVar2 = this.f1615b;
                h hVar2 = (h) cVar2.d;
                hVar2.n(hVar2.getCurrentXOffset(), fFloatValue2);
                ((h) cVar2.d).l();
                break;
        }
    }
}
