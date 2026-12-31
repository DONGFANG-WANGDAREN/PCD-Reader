package H;

import E.H;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import io.sentry.HttpStatusCodeRange;
import java.lang.reflect.Field;
import p042k.U;

/* JADX INFO: loaded from: classes.dex */
public final class c implements View.OnTouchListener {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int f508B = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final U f509A;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f510k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AccelerateInterpolator f511l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final U f512m;
    public B.b n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float[] f513o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float[] f514p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f515q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f516r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float[] f517s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float[] f518t;
    public final float[] u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f519v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f520w;
    public boolean x;
    public boolean y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f521z;

    public c(U u) {
        a aVar = new a();
        aVar.f504e = Long.MIN_VALUE;
        aVar.g = -1L;
        aVar.f505f = 0L;
        this.f510k = aVar;
        this.f511l = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f513o = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f514p = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f517s = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f518t = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.u = fArr5;
        this.f512m = u;
        float f3 = Resources.getSystem().getDisplayMetrics().density;
        float f5 = ((int) ((1575.0f * f3) + 0.5f)) / 1000.0f;
        fArr5[0] = f5;
        fArr5[1] = f5;
        float f6 = ((int) ((f3 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f6;
        fArr4[1] = f6;
        this.f515q = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f516r = f508B;
        aVar.f501a = HttpStatusCodeRange.DEFAULT_MIN;
        aVar.f502b = HttpStatusCodeRange.DEFAULT_MIN;
        this.f509A = u;
    }

    public static float b(float f3, float f5, float f6) {
        if (f3 > f6) {
            return f6;
        }
        return f3 < f5 ? f5 : f3;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    public final float a(int i4, float f3, float f5, float f6) {
        float fB;
        float interpolation;
        float fB2 = b(this.f513o[i4] * f5, 0.0f, this.f514p[i4]);
        float fC = c(f5 - f3, fB2) - c(f3, fB2);
        AccelerateInterpolator accelerateInterpolator = this.f511l;
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f7 = this.f517s[i4];
            float f8 = this.f518t[i4];
            float f9 = this.u[i4];
            float f10 = f7 * f6;
            return fB > 0.0f ? b(fB * f10, f8, f9) : -b((-fB) * f10, f8, f9);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f11 = this.f517s[i4];
        float f12 = this.f518t[i4];
        float f13 = this.u[i4];
        float f14 = f11 * f6;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f3, float f5) {
        if (f5 != 0.0f) {
            int i4 = this.f515q;
            if (i4 == 0 || i4 == 1) {
                if (f3 < f5) {
                    if (f3 >= 0.0f) {
                        return 1.0f - (f3 / f5);
                    }
                    if (this.y && i4 == 1) {
                        return 1.0f;
                    }
                }
            } else if (i4 == 2 && f3 < 0.0f) {
                return f3 / (-f5);
            }
        }
        return 0.0f;
    }

    public final void d() {
        int i4 = 0;
        if (this.f520w) {
            this.y = false;
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        a aVar = this.f510k;
        int i5 = (int) (jCurrentAnimationTimeMillis - aVar.f504e);
        int i6 = aVar.f502b;
        if (i5 > i6) {
            i4 = i6;
        } else if (i5 >= 0) {
            i4 = i5;
        }
        aVar.f507i = i4;
        aVar.f506h = aVar.a(jCurrentAnimationTimeMillis);
        aVar.g = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        U u;
        int count;
        a aVar = this.f510k;
        float f3 = aVar.d;
        int iAbs = (int) (f3 / Math.abs(f3));
        Math.abs(aVar.f503c);
        if (iAbs != 0 && (count = (u = this.f509A).getCount()) != 0) {
            int childCount = u.getChildCount();
            int firstVisiblePosition = u.getFirstVisiblePosition();
            int i4 = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && u.getChildAt(0).getTop() >= 0)) : !(i4 >= count && u.getChildAt(childCount - 1).getBottom() <= u.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i4;
        if (this.f521z) {
            int actionMasked = motionEvent.getActionMasked();
            int i5 = 1;
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                    }
                }
                d();
                return false;
            }
            this.x = true;
            this.f519v = false;
            float x = motionEvent.getX();
            float width = view.getWidth();
            U u = this.f512m;
            float fA = a(0, x, width, u.getWidth());
            float fA2 = a(1, motionEvent.getY(), view.getHeight(), u.getHeight());
            a aVar = this.f510k;
            aVar.f503c = fA;
            aVar.d = fA2;
            if (!this.y && e()) {
                if (this.n == null) {
                    this.n = new B.b(i5, this);
                }
                this.y = true;
                this.f520w = true;
                if (this.f519v || (i4 = this.f516r) <= 0) {
                    this.n.run();
                } else {
                    B.b bVar = this.n;
                    long j4 = i4;
                    Field field = H.f249a;
                    u.postOnAnimationDelayed(bVar, j4);
                }
                this.f519v = true;
            }
        }
        return false;
    }
}
