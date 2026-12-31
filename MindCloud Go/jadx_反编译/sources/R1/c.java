package R1;

import X.B;
import X.D;
import X.H;
import X.I;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Looper;
import android.view.animation.DecelerateInterpolator;
import android.widget.OverScroller;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1621c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1623f;

    public /* synthetic */ c() {
        this.f1619a = 0;
    }

    public void a() {
        ((h) this.d).getScrollHandle();
    }

    public void b(boolean z4, boolean z5) {
        D d = (D) this.f1622e;
        if (z4 && z5) {
            d.c(new H(this, z4, z5, 0));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        D d5 = (D) this.f1623f;
        d5.f2726a.postDelayed(new G2.b(12, this, atomicBoolean), 1000L);
        d.c(new I(this, atomicBoolean, z4, z5, 0));
    }

    public void c(boolean z4, boolean z5) {
        D d = (D) this.f1622e;
        if (z4 && z5) {
            d.c(new H(this, z4, z5, 1));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        D d5 = (D) this.f1623f;
        d5.f2726a.postDelayed(new G2.b(14, this, atomicBoolean), 1000L);
        d.c(new I(this, atomicBoolean, z4, z5, 1));
    }

    public void d(boolean z4) {
        switch (this.f1619a) {
            case 1:
                if (this.f1621c != z4) {
                    this.f1621c = z4;
                    if (this.f1620b) {
                        b(true, z4);
                    }
                    break;
                }
                break;
            default:
                if (this.f1621c != z4) {
                    this.f1621c = z4;
                    if (this.f1620b) {
                        c(true, z4);
                    }
                    break;
                }
                break;
        }
    }

    public void e(float f3, float f5) {
        h();
        this.f1622e = ValueAnimator.ofFloat(f3, f5);
        a aVar = new a(this, 0);
        ((ValueAnimator) this.f1622e).setInterpolator(new DecelerateInterpolator());
        ((ValueAnimator) this.f1622e).addUpdateListener(aVar);
        ((ValueAnimator) this.f1622e).addListener(aVar);
        ((ValueAnimator) this.f1622e).setDuration(400L);
        ((ValueAnimator) this.f1622e).start();
    }

    public void f(float f3, float f5) {
        h();
        this.f1622e = ValueAnimator.ofFloat(f3, f5);
        a aVar = new a(this, 1);
        ((ValueAnimator) this.f1622e).setInterpolator(new DecelerateInterpolator());
        ((ValueAnimator) this.f1622e).addUpdateListener(aVar);
        ((ValueAnimator) this.f1622e).addListener(aVar);
        ((ValueAnimator) this.f1622e).setDuration(400L);
        ((ValueAnimator) this.f1622e).start();
    }

    public void g(float f3, float f5, float f6, float f7) {
        h();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f6, f7);
        this.f1622e = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        b bVar = new b(this, f3, f5);
        ((ValueAnimator) this.f1622e).addUpdateListener(bVar);
        ((ValueAnimator) this.f1622e).addListener(bVar);
        ((ValueAnimator) this.f1622e).setDuration(400L);
        ((ValueAnimator) this.f1622e).start();
    }

    public void h() {
        ValueAnimator valueAnimator = (ValueAnimator) this.f1622e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f1622e = null;
        }
        this.f1620b = false;
        ((OverScroller) this.f1623f).forceFinished(true);
    }

    public c(Context context, Looper looper, B b5, int i4) {
        this.f1619a = i4;
        switch (i4) {
            case 2:
                this.d = new T2.d(context.getApplicationContext(), 18, false);
                this.f1622e = b5.a(looper, null);
                this.f1623f = b5.a(Looper.getMainLooper(), null);
                break;
            default:
                this.d = new T2.d(context.getApplicationContext(), 17, false);
                this.f1622e = b5.a(looper, null);
                this.f1623f = b5.a(Looper.getMainLooper(), null);
                break;
        }
    }
}
