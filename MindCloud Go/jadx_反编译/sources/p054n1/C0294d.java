package p054n1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: n1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0294d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7539a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0296f f7540b;

    public C0294d(C0296f c0296f) {
        this.f7540b = c0296f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f7539a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f7539a) {
            this.f7539a = false;
            return;
        }
        C0296f c0296f = this.f7540b;
        if (((Float) c0296f.u.getAnimatedValue()).floatValue() == 0.0f) {
            c0296f.f7559v = 0;
            c0296f.e(0);
        } else {
            c0296f.f7559v = 2;
            c0296f.n.invalidate();
        }
    }
}
