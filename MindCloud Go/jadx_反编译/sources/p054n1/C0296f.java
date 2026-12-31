package p054n1;

import B.b;
import E.H;
import android.R;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: renamed from: n1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0296f {
    public static final int[] x = {R.attr.state_pressed};
    public static final int[] y = new int[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StateListDrawable f7543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Drawable f7544c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final StateListDrawable f7546f;
    public final Drawable g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f7548i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f7549j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f7550k;
    public final RecyclerView n;
    public final ValueAnimator u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f7559v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final b f7560w;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7551l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7552m = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f7553o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f7554p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f7555q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7556r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int[] f7557s = new int[2];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f7558t = new int[2];

    public C0296f(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i4, int i5, int i6) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.u = valueAnimatorOfFloat;
        this.f7559v = 0;
        b bVar = new b(10, this);
        this.f7560w = bVar;
        C0293c c0293c = new C0293c();
        this.f7543b = stateListDrawable;
        this.f7544c = drawable;
        this.f7546f = stateListDrawable2;
        this.g = drawable2;
        this.d = Math.max(i4, stateListDrawable.getIntrinsicWidth());
        this.f7545e = Math.max(i4, drawable.getIntrinsicWidth());
        this.f7547h = Math.max(i4, stateListDrawable2.getIntrinsicWidth());
        this.f7548i = Math.max(i4, drawable2.getIntrinsicWidth());
        this.f7542a = i6;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new C0294d(this));
        valueAnimatorOfFloat.addUpdateListener(new C0295e(this));
        RecyclerView recyclerView2 = this.n;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            ArrayList arrayList = recyclerView2.f3921t;
            t tVar = recyclerView2.f3920s;
            if (tVar != null) {
                tVar.a("Cannot remove item decoration during a scroll  or layout");
            }
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
            }
            recyclerView2.m();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.n;
            recyclerView3.u.remove(this);
            if (recyclerView3.f3922v == this) {
                recyclerView3.f3922v = null;
            }
            ArrayList arrayList2 = this.n.f3904i0;
            if (arrayList2 != null) {
                arrayList2.remove(c0293c);
            }
            this.n.removeCallbacks(bVar);
        }
        this.n = recyclerView;
        ArrayList arrayList3 = recyclerView.f3921t;
        t tVar2 = recyclerView.f3920s;
        if (tVar2 != null) {
            tVar2.a("Cannot add item decoration during a scroll  or layout");
        }
        if (arrayList3.isEmpty()) {
            recyclerView.setWillNotDraw(false);
        }
        arrayList3.add(this);
        recyclerView.m();
        recyclerView.requestLayout();
        this.n.u.add(this);
        RecyclerView recyclerView4 = this.n;
        if (recyclerView4.f3904i0 == null) {
            recyclerView4.f3904i0 = new ArrayList();
        }
        recyclerView4.f3904i0.add(c0293c);
    }

    public static int d(float f3, float f5, int[] iArr, int i4, int i5, int i6) {
        int i7 = iArr[1] - iArr[0];
        if (i7 != 0) {
            int i8 = i4 - i6;
            int i9 = (int) (((f5 - f3) / i7) * i8);
            int i10 = i5 + i9;
            if (i10 < i8 && i10 >= 0) {
                return i9;
            }
        }
        return 0;
    }

    public final boolean a(float f3, float f5) {
        return f5 >= ((float) (this.f7552m - this.f7547h)) && f3 >= ((float) (0 - (0 / 2))) && f3 <= ((float) ((0 / 2) + 0));
    }

    public final boolean b(float f3, float f5) {
        Field field = H.f249a;
        int layoutDirection = this.n.getLayoutDirection();
        int i4 = this.d;
        if (layoutDirection != 1 ? f3 >= this.f7551l - i4 : f3 <= i4 / 2) {
            int i5 = 0 / 2;
            if (f5 >= 0 - i5 && f5 <= i5 + 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean c(MotionEvent motionEvent) {
        int i4 = this.f7555q;
        if (i4 != 1) {
            return i4 == 2;
        }
        boolean zB = b(motionEvent.getX(), motionEvent.getY());
        boolean zA = a(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0) {
            return false;
        }
        if (!zB && !zA) {
            return false;
        }
        if (zA) {
            this.f7556r = 1;
            this.f7550k = (int) motionEvent.getX();
        } else if (zB) {
            this.f7556r = 2;
            this.f7549j = (int) motionEvent.getY();
        }
        e(2);
        return true;
    }

    public final void e(int i4) {
        b bVar = this.f7560w;
        StateListDrawable stateListDrawable = this.f7543b;
        if (i4 == 2 && this.f7555q != 2) {
            stateListDrawable.setState(x);
            this.n.removeCallbacks(bVar);
        }
        if (i4 == 0) {
            this.n.invalidate();
        } else {
            f();
        }
        if (this.f7555q == 2 && i4 != 2) {
            stateListDrawable.setState(y);
            this.n.removeCallbacks(bVar);
            this.n.postDelayed(bVar, 1200);
        } else if (i4 == 1) {
            this.n.removeCallbacks(bVar);
            this.n.postDelayed(bVar, 1500);
        }
        this.f7555q = i4;
    }

    public final void f() {
        int i4 = this.f7559v;
        ValueAnimator valueAnimator = this.u;
        if (i4 != 0) {
            if (i4 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f7559v = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
