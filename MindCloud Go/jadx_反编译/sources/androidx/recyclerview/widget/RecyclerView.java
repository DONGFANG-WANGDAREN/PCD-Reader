package androidx.recyclerview.widget;

import A.f;
import B.b;
import B0.c;
import C1.i;
import E.AbstractC0009j;
import E.C0010k;
import E.H;
import E.I;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.view.ScrollingView;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import p051m1.a;
import p053n0.K;
import p054n1.A;
import p054n1.B;
import p054n1.C;
import p054n1.C0292b;
import p054n1.C0296f;
import p054n1.D;
import p054n1.F;
import p054n1.J;
import p054n1.RunnableC0298h;
import p054n1.k;
import p054n1.n;
import p054n1.o;
import p054n1.p;
import p054n1.q;
import p054n1.r;
import p054n1.t;
import p054n1.u;
import p054n1.v;
import p054n1.w;
import p054n1.x;
import p054n1.y;
import p054n1.z;
import p057o.e;
import p057o.g;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements ScrollingView {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final int[] f3870r0 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final int[] f3871s0 = {R.attr.clipToPadding};

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final Class[] f3872t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final n f3873u0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f3874A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f3875B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f3876C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final AccessibilityManager f3877D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f3878E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f3879F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f3880G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final int f3881H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public q f3882I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public EdgeEffect f3883J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public EdgeEffect f3884K;
    public EdgeEffect L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public EdgeEffect f3885M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public r f3886N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f3887O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f3888P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public VelocityTracker f3889Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f3890R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f3891S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f3892T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f3893U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f3894V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final int f3895W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f3896a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final float f3897b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final float f3898c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f3899d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final D f3900e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public RunnableC0298h f3901f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final c f3902g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final B f3903h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public ArrayList f3904i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final K f3905j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p015d0.D f3906k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public F f3907k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public A f3908l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public C0010k f3909l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f3910m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final int[] f3911m0;
    public final i n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final int[] f3912n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final K f3913o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final int[] f3914o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3915p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final ArrayList f3916p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Rect f3917q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final b f3918q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Rect f3919r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public t f3920s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList f3921t;
    public final ArrayList u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public C0296f f3922v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3923w;
    public boolean x;
    public boolean y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f3924z;

    static {
        Class cls = Integer.TYPE;
        f3872t0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f3873u0 = new n();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        float fA;
        Constructor constructor;
        super(context, attributeSet, 0);
        this.f3906k = new p015d0.D(this);
        K k4 = new K();
        new e(0);
        new g();
        this.f3913o = k4;
        this.f3917q = new Rect();
        this.f3919r = new Rect();
        new RectF();
        this.f3921t = new ArrayList();
        this.u = new ArrayList();
        this.f3924z = 0;
        this.f3878E = false;
        this.f3879F = false;
        this.f3880G = 0;
        this.f3881H = 0;
        this.f3882I = new q();
        C0292b c0292b = new C0292b();
        Object[] objArr = null;
        c0292b.f7578a = null;
        c0292b.f7579b = new ArrayList();
        c0292b.f7580c = 250L;
        c0292b.d = 250L;
        c0292b.f7530e = new ArrayList();
        c0292b.f7531f = new ArrayList();
        c0292b.g = new ArrayList();
        c0292b.f7532h = new ArrayList();
        c0292b.f7533i = new ArrayList();
        c0292b.f7534j = new ArrayList();
        c0292b.f7535k = new ArrayList();
        c0292b.f7536l = new ArrayList();
        c0292b.f7537m = new ArrayList();
        c0292b.n = new ArrayList();
        c0292b.f7538o = new ArrayList();
        this.f3886N = c0292b;
        this.f3887O = 0;
        this.f3888P = -1;
        this.f3897b0 = Float.MIN_VALUE;
        this.f3898c0 = Float.MIN_VALUE;
        boolean z4 = true;
        this.f3899d0 = true;
        this.f3900e0 = new D(this);
        this.f3902g0 = new c();
        B b5 = new B();
        b5.f7507a = 0;
        b5.f7508b = false;
        b5.f7509c = false;
        b5.d = false;
        b5.f7510e = false;
        this.f3903h0 = b5;
        K k5 = new K();
        this.f3905j0 = k5;
        this.f3911m0 = new int[2];
        this.f3912n0 = new int[2];
        this.f3914o0 = new int[2];
        this.f3916p0 = new ArrayList();
        this.f3918q0 = new b(11, this);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3871s0, 0, 0);
            this.f3915p = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.f3915p = true;
        }
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f3894V = viewConfiguration.getScaledTouchSlop();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 26) {
            Method method = I.f252a;
            fA = AbstractC0009j.e(viewConfiguration);
        } else {
            fA = I.a(viewConfiguration, context);
        }
        this.f3897b0 = fA;
        this.f3898c0 = i4 >= 26 ? AbstractC0009j.f(viewConfiguration) : I.a(viewConfiguration, context);
        this.f3895W = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3896a0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f3886N.f7578a = k5;
        this.f3910m = new i(new k(this));
        this.n = new i(new p030g3.n(19, this));
        Field field = H.f249a;
        if ((i4 >= 26 ? E.D.a(this) : 0) == 0 && i4 >= 26) {
            E.D.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.f3877D = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new F(this));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, a.f7328a, 0, 0);
            String string = typedArrayObtainStyledAttributes2.getString(7);
            if (typedArrayObtainStyledAttributes2.getInt(1, -1) == -1) {
                setDescendantFocusability(262144);
            }
            if (typedArrayObtainStyledAttributes2.getBoolean(2, false)) {
                StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes2.getDrawable(5);
                Drawable drawable = typedArrayObtainStyledAttributes2.getDrawable(6);
                StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes2.getDrawable(3);
                Drawable drawable2 = typedArrayObtainStyledAttributes2.getDrawable(4);
                if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                    throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + h());
                }
                Resources resources = getContext().getResources();
                new C0296f(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.mindcloudgo.go.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.mindcloudgo.go.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.mindcloudgo.go.R.dimen.fastscroll_margin));
            }
            typedArrayObtainStyledAttributes2.recycle();
            if (string != null) {
                String strTrim = string.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.charAt(0) == '.') {
                        strTrim = context.getPackageName() + strTrim;
                    } else if (!strTrim.contains(".")) {
                        strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                    }
                    String str = strTrim;
                    try {
                        Class<? extends U> clsAsSubclass = (isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).loadClass(str).asSubclass(t.class);
                        try {
                            constructor = clsAsSubclass.getConstructor(f3872t0);
                            objArr = new Object[]{context, attributeSet, 0, 0};
                        } catch (NoSuchMethodException e5) {
                            try {
                                constructor = clsAsSubclass.getConstructor(null);
                            } catch (NoSuchMethodException e6) {
                                e6.initCause(e5);
                                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e6);
                            }
                        }
                        constructor.setAccessible(true);
                        setLayoutManager((t) constructor.newInstance(objArr));
                    } catch (ClassCastException e7) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e7);
                    } catch (ClassNotFoundException e8) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e8);
                    } catch (IllegalAccessException e9) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e9);
                    } catch (InstantiationException e10) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e10);
                    } catch (InvocationTargetException e11) {
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e11);
                    }
                }
            }
            TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f3870r0, 0, 0);
            z4 = typedArrayObtainStyledAttributes3.getBoolean(0, true);
            typedArrayObtainStyledAttributes3.recycle();
        } else {
            setDescendantFocusability(262144);
        }
        setNestedScrollingEnabled(z4);
    }

    private C0010k getScrollingChildHelper() {
        if (this.f3909l0 == null) {
            this.f3909l0 = new C0010k(this);
        }
        return this.f3909l0;
    }

    public static void j(View view) {
        if (view == null) {
            return;
        }
        ((u) view.getLayoutParams()).getClass();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i4, int i5) {
        t tVar = this.f3920s;
        if (tVar != null) {
            tVar.getClass();
        }
        super.addFocusables(arrayList, i4, i5);
    }

    public final void b(String str) {
        if (this.f3880G > 0) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + h());
        }
        if (this.f3881H > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + h()));
        }
    }

    public final void c(int i4, int i5) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f3883J;
        if (edgeEffect == null || edgeEffect.isFinished() || i4 <= 0) {
            zIsFinished = false;
        } else {
            this.f3883J.onRelease();
            zIsFinished = this.f3883J.isFinished();
        }
        EdgeEffect edgeEffect2 = this.L;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i4 < 0) {
            this.L.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f3884K;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i5 > 0) {
            this.f3884K.onRelease();
            zIsFinished |= this.f3884K.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f3885M;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i5 < 0) {
            this.f3885M.onRelease();
            zIsFinished |= this.f3885M.isFinished();
        }
        if (zIsFinished) {
            Field field = H.f249a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof u) && this.f3920s.d((u) layoutParams);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollExtent() {
        t tVar = this.f3920s;
        if (tVar != null && tVar.b()) {
            return this.f3920s.f(this.f3903h0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollOffset() {
        t tVar = this.f3920s;
        if (tVar != null && tVar.b()) {
            this.f3920s.g(this.f3903h0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollRange() {
        t tVar = this.f3920s;
        if (tVar != null && tVar.b()) {
            return this.f3920s.h(this.f3903h0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollExtent() {
        t tVar = this.f3920s;
        if (tVar != null && tVar.c()) {
            return this.f3920s.i(this.f3903h0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollOffset() {
        t tVar = this.f3920s;
        if (tVar != null && tVar.c()) {
            this.f3920s.j(this.f3903h0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public final int computeVerticalScrollRange() {
        t tVar = this.f3920s;
        if (tVar != null && tVar.c()) {
            return this.f3920s.k(this.f3903h0);
        }
        return 0;
    }

    public final void d() {
        if (!this.y || this.f3878E) {
            int i4 = f.f3a;
            Trace.beginSection("RV FullInvalidate");
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            Trace.endSection();
            return;
        }
        i iVar = this.f3910m;
        if (((ArrayList) iVar.f206m).size() > 0) {
            iVar.getClass();
            if (((ArrayList) iVar.f206m).size() > 0) {
                int i5 = f.f3a;
                Trace.beginSection("RV FullInvalidate");
                Log.e("RecyclerView", "No adapter attached; skipping layout");
                Trace.endSection();
            }
        }
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f3, float f5, boolean z4) {
        return getScrollingChildHelper().a(f3, f5, z4);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f3, float f5) {
        return getScrollingChildHelper().b(f3, f5);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i4, int i5, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i4, i5, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i4, int i5, int i6, int i7, int[] iArr) {
        return getScrollingChildHelper().d(i4, i5, i6, i7, iArr, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z4;
        super.draw(canvas);
        ArrayList arrayList = this.f3921t;
        int size = arrayList.size();
        boolean z5 = false;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                break;
            }
            C0296f c0296f = (C0296f) arrayList.get(i4);
            if (c0296f.f7551l != c0296f.n.getWidth() || c0296f.f7552m != c0296f.n.getHeight()) {
                c0296f.f7551l = c0296f.n.getWidth();
                c0296f.f7552m = c0296f.n.getHeight();
                c0296f.e(0);
            } else if (c0296f.f7559v != 0) {
                if (c0296f.f7553o) {
                    int i5 = c0296f.f7551l;
                    int i6 = c0296f.d;
                    int i7 = i5 - i6;
                    int i8 = 0 - (0 / 2);
                    StateListDrawable stateListDrawable = c0296f.f7543b;
                    stateListDrawable.setBounds(0, 0, i6, 0);
                    Drawable drawable = c0296f.f7544c;
                    drawable.setBounds(0, 0, c0296f.f7545e, c0296f.f7552m);
                    RecyclerView recyclerView = c0296f.n;
                    Field field = H.f249a;
                    if (recyclerView.getLayoutDirection() == 1) {
                        drawable.draw(canvas);
                        canvas.translate(i6, i8);
                        canvas.scale(-1.0f, 1.0f);
                        stateListDrawable.draw(canvas);
                        canvas.scale(1.0f, 1.0f);
                        canvas.translate(-i6, -i8);
                    } else {
                        canvas.translate(i7, 0.0f);
                        drawable.draw(canvas);
                        canvas.translate(0.0f, i8);
                        stateListDrawable.draw(canvas);
                        canvas.translate(-i7, -i8);
                    }
                }
                if (c0296f.f7554p) {
                    int i9 = c0296f.f7552m;
                    int i10 = c0296f.f7547h;
                    int i11 = i9 - i10;
                    int i12 = 0 - (0 / 2);
                    StateListDrawable stateListDrawable2 = c0296f.f7546f;
                    stateListDrawable2.setBounds(0, 0, 0, i10);
                    Drawable drawable2 = c0296f.g;
                    drawable2.setBounds(0, 0, c0296f.f7551l, c0296f.f7548i);
                    canvas.translate(0.0f, i11);
                    drawable2.draw(canvas);
                    canvas.translate(i12, 0.0f);
                    stateListDrawable2.draw(canvas);
                    canvas.translate(-i12, -i11);
                }
            }
            i4++;
        }
        EdgeEffect edgeEffect = this.f3883J;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z4 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f3915p ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f3883J;
            z4 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f3884K;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f3915p) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f3884K;
            z4 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.L;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f3915p ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.L;
            z4 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f3885M;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f3915p) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f3885M;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z5 = true;
            }
            z4 |= z5;
            canvas.restoreToCount(iSave4);
        }
        if ((z4 || this.f3886N == null || arrayList.size() <= 0 || !this.f3886N.b()) ? z4 : true) {
            Field field2 = H.f249a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j4) {
        return super.drawChild(canvas, view, j4);
    }

    public final void e(int i4, int i5) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        Field field = H.f249a;
        setMeasuredDimension(t.e(i4, paddingRight, getMinimumWidth()), t.e(i5, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final boolean f(int i4, int i5, int i6, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i4, i5, i6, iArr, iArr2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c2, code lost:
    
        if (r4 > 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e0, code lost:
    
        if (r7 > 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00e3, code lost:
    
        if (r4 < 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00e6, code lost:
    
        if (r7 < 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00ee, code lost:
    
        if ((r7 * r1) < 0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00f6, code lost:
    
        if ((r7 * r1) > 0) goto L83;
     */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View focusSearch(View view, int i4) {
        int i5;
        this.f3920s.getClass();
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i4);
        if (viewFindNextFocus != null && !viewFindNextFocus.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i4);
            }
            o(viewFindNextFocus, null);
            return view;
        }
        if (viewFindNextFocus != null && viewFindNextFocus != this && i(viewFindNextFocus) != null) {
            if (view != null && i(view) != null) {
                int width = view.getWidth();
                int height = view.getHeight();
                Rect rect = this.f3917q;
                byte b5 = 0;
                rect.set(0, 0, width, height);
                int width2 = viewFindNextFocus.getWidth();
                int height2 = viewFindNextFocus.getHeight();
                Rect rect2 = this.f3919r;
                rect2.set(0, 0, width2, height2);
                offsetDescendantRectToMyCoords(view, rect);
                offsetDescendantRectToMyCoords(viewFindNextFocus, rect2);
                RecyclerView recyclerView = this.f3920s.f7584b;
                Field field = H.f249a;
                int i6 = recyclerView.getLayoutDirection() == 1 ? -1 : 1;
                int i7 = rect.left;
                int i8 = rect2.left;
                if ((i7 < i8 || rect.right <= i8) && rect.right < rect2.right) {
                    i5 = 1;
                } else {
                    int i9 = rect.right;
                    int i10 = rect2.right;
                    i5 = ((i9 > i10 || i7 >= i10) && i7 > i8) ? -1 : 0;
                }
                int i11 = rect.top;
                int i12 = rect2.top;
                if ((i11 < i12 || rect.bottom <= i12) && rect.bottom < rect2.bottom) {
                    b5 = 1;
                } else {
                    int i13 = rect.bottom;
                    int i14 = rect2.bottom;
                    if ((i13 > i14 || i11 >= i14) && i11 > i12) {
                        b5 = -1;
                    }
                }
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 17) {
                            if (i4 != 33) {
                                if (i4 != 66) {
                                    if (i4 != 130) {
                                        throw new IllegalArgumentException("Invalid direction: " + i4 + h());
                                    }
                                }
                            }
                        }
                    } else if (b5 <= 0) {
                        if (b5 == 0) {
                        }
                    }
                } else if (b5 >= 0) {
                    if (b5 == 0) {
                    }
                }
            }
            return viewFindNextFocus;
        }
        return super.focusSearch(view, i4);
    }

    public final boolean g(int[] iArr, int i4) {
        return getScrollingChildHelper().d(0, 0, 0, 0, iArr, i4, null);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        t tVar = this.f3920s;
        if (tVar != null) {
            return tVar.l();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + h());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        t tVar = this.f3920s;
        if (tVar != null) {
            return tVar.m(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + h());
    }

    public o getAdapter() {
        return null;
    }

    @Override // android.view.View
    public int getBaseline() {
        t tVar = this.f3920s;
        if (tVar == null) {
            return super.getBaseline();
        }
        tVar.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i4, int i5) {
        return super.getChildDrawingOrder(i4, i5);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f3915p;
    }

    public F getCompatAccessibilityDelegate() {
        return this.f3907k0;
    }

    public q getEdgeEffectFactory() {
        return this.f3882I;
    }

    public r getItemAnimator() {
        return this.f3886N;
    }

    public int getItemDecorationCount() {
        return this.f3921t.size();
    }

    public t getLayoutManager() {
        return this.f3920s;
    }

    public int getMaxFlingVelocity() {
        return this.f3896a0;
    }

    public int getMinFlingVelocity() {
        return this.f3895W;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public v getOnFlingListener() {
        return null;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f3899d0;
    }

    public y getRecycledViewPool() {
        p015d0.D d = this.f3906k;
        if (((y) d.f4715o) == null) {
            y yVar = new y();
            yVar.f7590a = new SparseArray();
            yVar.f7591b = 0;
            d.f4715o = yVar;
        }
        return (y) d.f4715o;
    }

    public int getScrollState() {
        return this.f3887O;
    }

    public final String h() {
        return " " + super.toString() + ", adapter:null, layout:" + this.f3920s + ", context:" + getContext();
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final View i(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f3923w;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().d;
    }

    public final boolean k() {
        return getScrollingChildHelper().f(1);
    }

    public final boolean l() {
        return !this.y || this.f3878E || ((ArrayList) this.f3910m.f206m).size() > 0;
    }

    public final void m() {
        int iK = this.n.K();
        for (int i4 = 0; i4 < iK; i4++) {
            ((u) this.n.J(i4).getLayoutParams()).f7589b = true;
        }
        ArrayList arrayList = (ArrayList) this.f3906k.n;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    public final void n(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3888P) {
            int i4 = actionIndex == 0 ? 1 : 0;
            this.f3888P = motionEvent.getPointerId(i4);
            int x = (int) (motionEvent.getX(i4) + 0.5f);
            this.f3892T = x;
            this.f3890R = x;
            int y = (int) (motionEvent.getY(i4) + 0.5f);
            this.f3893U = y;
            this.f3891S = y;
        }
    }

    public final void o(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f3917q;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof u) {
            u uVar = (u) layoutParams;
            if (!uVar.f7589b) {
                Rect rect2 = uVar.f7588a;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.f3920s.G(this, view, this.f3917q, !this.y, view2 == null);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        boolean z4 = false;
        this.f3880G = 0;
        this.f3923w = true;
        if (this.y && !isLayoutRequested()) {
            z4 = true;
        }
        this.y = z4;
        t tVar = this.f3920s;
        if (tVar != null) {
            tVar.f7586e = true;
        }
        ThreadLocal threadLocal = RunnableC0298h.f7565o;
        RunnableC0298h runnableC0298h = (RunnableC0298h) threadLocal.get();
        this.f3901f0 = runnableC0298h;
        if (runnableC0298h == null) {
            RunnableC0298h runnableC0298h2 = new RunnableC0298h();
            runnableC0298h2.f7567k = new ArrayList();
            runnableC0298h2.n = new ArrayList();
            this.f3901f0 = runnableC0298h2;
            Field field = H.f249a;
            Display display = getDisplay();
            if (isInEditMode() || display == null) {
                refreshRate = 60.0f;
            } else {
                refreshRate = display.getRefreshRate();
                if (refreshRate < 30.0f) {
                    refreshRate = 60.0f;
                }
            }
            RunnableC0298h runnableC0298h3 = this.f3901f0;
            runnableC0298h3.f7569m = (long) (1.0E9f / refreshRate);
            threadLocal.set(runnableC0298h3);
        }
        this.f3901f0.f7567k.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Object obj;
        super.onDetachedFromWindow();
        r rVar = this.f3886N;
        if (rVar != null) {
            rVar.a();
        }
        setScrollState(0);
        D d = this.f3900e0;
        d.f7516q.removeCallbacks(d);
        d.f7513m.abortAnimation();
        this.f3923w = false;
        t tVar = this.f3920s;
        if (tVar != null) {
            tVar.f7586e = false;
            tVar.z(this);
        }
        this.f3916p0.clear();
        removeCallbacks(this.f3918q0);
        this.f3913o.getClass();
        do {
            D.b bVar = J.f7529a;
            Object[] objArr = (Object[]) bVar.f227m;
            int i4 = bVar.f226l;
            obj = null;
            if (i4 > 0) {
                int i5 = i4 - 1;
                Object obj2 = objArr[i5];
                K3.i.c(obj2, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
                objArr[i5] = null;
                bVar.f226l--;
                obj = obj2;
            }
        } while (obj != null);
        RunnableC0298h runnableC0298h = this.f3901f0;
        if (runnableC0298h != null) {
            runnableC0298h.f7567k.remove(this);
            this.f3901f0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f3921t;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((C0296f) arrayList.get(i4)).getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f3;
        float axisValue;
        if (this.f3920s != null && !this.f3874A && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f3 = this.f3920s.c() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.f3920s.b() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.f3920s.c()) {
                    f3 = -axisValue2;
                } else if (this.f3920s.b()) {
                    axisValue = axisValue2;
                    f3 = 0.0f;
                } else {
                    f3 = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f3 = 0.0f;
                axisValue = 0.0f;
            }
            if (f3 != 0.0f || axisValue != 0.0f) {
                q((int) (axisValue * this.f3897b0), (int) (f3 * this.f3898c0), motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        if (!this.f3874A) {
            int action = motionEvent.getAction();
            if (action == 3 || action == 0) {
                this.f3922v = null;
            }
            ArrayList arrayList = this.u;
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                C0296f c0296f = (C0296f) arrayList.get(i4);
                if (c0296f.c(motionEvent) && action != 3) {
                    this.f3922v = c0296f;
                    p();
                    setScrollState(0);
                    return true;
                }
            }
            t tVar = this.f3920s;
            if (tVar != null) {
                boolean zB = tVar.b();
                boolean zC = this.f3920s.c();
                if (this.f3889Q == null) {
                    this.f3889Q = VelocityTracker.obtain();
                }
                this.f3889Q.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.f3875B) {
                        this.f3875B = false;
                    }
                    this.f3888P = motionEvent.getPointerId(0);
                    int x = (int) (motionEvent.getX() + 0.5f);
                    this.f3892T = x;
                    this.f3890R = x;
                    int y = (int) (motionEvent.getY() + 0.5f);
                    this.f3893U = y;
                    this.f3891S = y;
                    if (this.f3887O == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                    }
                    int[] iArr = this.f3914o0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i5 = zB;
                    if (zC) {
                        i5 = (zB ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i5, 0);
                } else if (actionMasked == 1) {
                    this.f3889Q.clear();
                    s(0);
                } else if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f3888P);
                    if (iFindPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f3888P + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x4 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y3 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    if (this.f3887O != 1) {
                        int i6 = x4 - this.f3890R;
                        int i7 = y3 - this.f3891S;
                        if (!zB || Math.abs(i6) <= this.f3894V) {
                            z4 = false;
                        } else {
                            this.f3892T = x4;
                            z4 = true;
                        }
                        if (zC && Math.abs(i7) > this.f3894V) {
                            this.f3893U = y3;
                            z4 = true;
                        }
                        if (z4) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    p();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.f3888P = motionEvent.getPointerId(actionIndex);
                    int x5 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.f3892T = x5;
                    this.f3890R = x5;
                    int y4 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.f3893U = y4;
                    this.f3891S = y4;
                } else if (actionMasked == 6) {
                    n(motionEvent);
                }
                if (this.f3887O == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int i8 = f.f3a;
        Trace.beginSection("RV OnLayout");
        Log.e("RecyclerView", "No adapter attached; skipping layout");
        Trace.endSection();
        this.y = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        t tVar = this.f3920s;
        if (tVar == null) {
            e(i4, i5);
            return;
        }
        if (tVar.y()) {
            View.MeasureSpec.getMode(i4);
            View.MeasureSpec.getMode(i5);
            this.f3920s.f7584b.e(i4, i5);
        } else {
            if (this.x) {
                this.f3920s.f7584b.e(i4, i5);
                return;
            }
            B b5 = this.f3903h0;
            if (b5.f7510e) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            b5.getClass();
            this.f3924z++;
            this.f3920s.f7584b.e(i4, i5);
            if (this.f3924z < 1) {
                this.f3924z = 1;
            }
            this.f3924z--;
            b5.f7509c = false;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i4, Rect rect) {
        if (this.f3880G > 0) {
            return false;
        }
        return super.onRequestFocusInDescendants(i4, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof A)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        A a4 = (A) parcelable;
        this.f3908l = a4;
        super.onRestoreInstanceState(a4.f631k);
        t tVar = this.f3920s;
        if (tVar == null || (parcelable2 = this.f3908l.f7506m) == null) {
            return;
        }
        tVar.B(parcelable2);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        A a4 = new A(super.onSaveInstanceState());
        A a5 = this.f3908l;
        if (a5 != null) {
            a4.f7506m = a5.f7506m;
            return a4;
        }
        t tVar = this.f3920s;
        if (tVar != null) {
            a4.f7506m = tVar.C();
            return a4;
        }
        a4.f7506m = null;
        return a4;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i4, int i5, int i6, int i7) {
        super.onSizeChanged(i4, i5, i6, i7);
        if (i4 == i6 && i5 == i7) {
            return;
        }
        this.f3885M = null;
        this.f3884K = null;
        this.L = null;
        this.f3883J = null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0229  */
    /* JADX WARN: Code duplicated, block: B:101:0x022b  */
    /* JADX WARN: Code duplicated, block: B:103:0x022e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0231  */
    /* JADX WARN: Code duplicated, block: B:107:0x0239 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x023b  */
    /* JADX WARN: Code duplicated, block: B:109:0x023d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0241  */
    /* JADX WARN: Code duplicated, block: B:115:0x0248  */
    /* JADX WARN: Code duplicated, block: B:117:0x0254  */
    /* JADX WARN: Code duplicated, block: B:118:0x0256  */
    /* JADX WARN: Code duplicated, block: B:120:0x0259  */
    /* JADX WARN: Code duplicated, block: B:126:0x026a  */
    /* JADX WARN: Code duplicated, block: B:128:0x027b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0285  */
    /* JADX WARN: Code duplicated, block: B:131:0x0288  */
    /* JADX WARN: Code duplicated, block: B:132:0x0292  */
    /* JADX WARN: Code duplicated, block: B:137:0x029b  */
    /* JADX WARN: Code duplicated, block: B:139:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:140:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:143:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:145:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:147:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:149:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:151:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:155:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:157:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:158:0x02db A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:161:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:164:0x02e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:169:0x0329  */
    /* JADX WARN: Code duplicated, block: B:171:0x0345  */
    /* JADX WARN: Code duplicated, block: B:178:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0125  */
    /* JADX WARN: Code duplicated, block: B:58:0x012e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0143 A[LOOP:0: B:57:0x012c->B:63:0x0143, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x014c  */
    /* JADX WARN: Code duplicated, block: B:69:0x015a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0170  */
    /* JADX WARN: Code duplicated, block: B:75:0x0181  */
    /* JADX WARN: Code duplicated, block: B:77:0x0185 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0187 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0189  */
    /* JADX WARN: Code duplicated, block: B:81:0x018c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0191  */
    /* JADX WARN: Code duplicated, block: B:85:0x0196  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:91:0x01db  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:96:0x021d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x021f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0227 A[DONT_INVERT] */
    /* JADX WARN: Instruction removed from duplicated block: B:89:0x01c2, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        t tVar;
        boolean zB;
        boolean zC;
        MotionEvent motionEventObtain;
        int actionMasked;
        int actionIndex;
        int[] iArr;
        int i4;
        int i5;
        float f3;
        float f5;
        int i6;
        int i7;
        t tVar2;
        boolean zB2;
        boolean zC2;
        float f6;
        float f7;
        boolean z4;
        int i8;
        int iFindPointerIndex;
        int x;
        int y;
        int i9;
        int i10;
        boolean zF;
        int[] iArr2;
        int i11;
        RunnableC0298h runnableC0298h;
        boolean z5;
        int iAbs;
        int i12;
        int iAbs2;
        int i13;
        ArrayList arrayList;
        int size;
        int i14;
        C0296f c0296f;
        if (!this.f3874A && !this.f3875B) {
            int action = motionEvent.getAction();
            C0296f c0296f2 = this.f3922v;
            if (c0296f2 == null) {
                if (action != 0) {
                    arrayList = this.u;
                    size = arrayList.size();
                    for (i14 = 0; i14 < size; i14++) {
                        c0296f = (C0296f) arrayList.get(i14);
                        if (c0296f.c(motionEvent)) {
                            this.f3922v = c0296f;
                        }
                    }
                }
                tVar = this.f3920s;
                if (tVar != null) {
                    zB = tVar.b();
                    zC = this.f3920s.c();
                    if (this.f3889Q == null) {
                        this.f3889Q = VelocityTracker.obtain();
                    }
                    motionEventObtain = MotionEvent.obtain(motionEvent);
                    actionMasked = motionEvent.getActionMasked();
                    actionIndex = motionEvent.getActionIndex();
                    iArr = this.f3914o0;
                    if (actionMasked == 0) {
                        iArr[1] = 0;
                        iArr[0] = 0;
                    }
                    motionEventObtain.offsetLocation(iArr[0], iArr[1]);
                    if (actionMasked != 0) {
                        if (actionMasked != 1) {
                            this.f3889Q.addMovement(motionEventObtain);
                            VelocityTracker velocityTracker = this.f3889Q;
                            i5 = this.f3896a0;
                            velocityTracker.computeCurrentVelocity(1000, i5);
                            if (zB) {
                                f3 = -this.f3889Q.getXVelocity(this.f3888P);
                            } else {
                                f3 = 0.0f;
                            }
                            if (zC) {
                                f5 = -this.f3889Q.getYVelocity(this.f3888P);
                            } else {
                                f5 = 0.0f;
                            }
                            if (f3 == 0.0f || f5 != 0.0f) {
                                i6 = (int) f3;
                                i7 = (int) f5;
                                tVar2 = this.f3920s;
                                if (tVar2 == null) {
                                    Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                                } else if (!this.f3874A) {
                                    zB2 = tVar2.b();
                                    zC2 = this.f3920s.c();
                                    int i15 = this.f3895W;
                                    if (zB2 || Math.abs(i6) < i15) {
                                        i6 = 0;
                                    }
                                    if (zC2 || Math.abs(i7) < i15) {
                                        i7 = 0;
                                    }
                                    if (i6 == 0 || i7 != 0) {
                                        f6 = i6;
                                        f7 = i7;
                                        if (!dispatchNestedPreFling(f6, f7)) {
                                            if (!zB2 || zC2) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            dispatchNestedFling(f6, f7, z4);
                                            i8 = zB2;
                                            if (z4) {
                                                if (zC2) {
                                                    i8 = (zB2 ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().g(i8, 1);
                                                int i16 = -i5;
                                                int iMax = Math.max(i16, Math.min(i6, i5));
                                                int iMax2 = Math.max(i16, Math.min(i7, i5));
                                                D d = this.f3900e0;
                                                d.f7516q.setScrollState(2);
                                                d.f7512l = 0;
                                                d.f7511k = 0;
                                                d.f7513m.fling(0, 0, iMax, iMax2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                d.a();
                                            }
                                        }
                                    }
                                }
                                setScrollState(0);
                            } else {
                                setScrollState(0);
                            }
                            p();
                        } else if (actionMasked != 2) {
                            iFindPointerIndex = motionEvent.findPointerIndex(this.f3888P);
                            if (iFindPointerIndex < 0) {
                                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f3888P + " not found. Did any MotionEvents get skipped?");
                                return false;
                            }
                            x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                            y = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                            i9 = this.f3892T - x;
                            i10 = this.f3893U - y;
                            zF = f(i9, i10, 0, this.f3912n0, this.f3911m0);
                            iArr2 = this.f3911m0;
                            if (zF) {
                                int[] iArr3 = this.f3912n0;
                                i9 -= iArr3[0];
                                i10 -= iArr3[1];
                                motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
                                iArr[0] = iArr[0] + iArr2[0];
                                iArr[1] = iArr[1] + iArr2[1];
                            }
                            if (this.f3887O != 1) {
                                if (zB) {
                                    iAbs2 = Math.abs(i9);
                                    i13 = this.f3894V;
                                    if (iAbs2 > i13) {
                                        if (i9 > 0) {
                                            i9 -= i13;
                                        } else {
                                            i9 += i13;
                                        }
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                } else {
                                    z5 = false;
                                }
                                if (zC) {
                                    iAbs = Math.abs(i10);
                                    i12 = this.f3894V;
                                    if (iAbs > i12) {
                                        if (i10 > 0) {
                                            i10 -= i12;
                                        } else {
                                            i10 += i12;
                                        }
                                        z5 = true;
                                    }
                                }
                                if (z5) {
                                    setScrollState(1);
                                }
                            }
                            if (this.f3887O == 1) {
                                this.f3892T = x - iArr2[0];
                                this.f3893U = y - iArr2[1];
                                if (zB) {
                                    i11 = i9;
                                } else {
                                    i11 = 0;
                                }
                                q(i11, zC ? i10 : 0, motionEventObtain);
                                runnableC0298h = this.f3901f0;
                                if (runnableC0298h != null && (i9 != 0 || i10 != 0)) {
                                    runnableC0298h.a(this, i9, i10);
                                }
                            }
                        } else if (actionMasked != 3) {
                            p();
                            setScrollState(0);
                        } else if (actionMasked != 5) {
                            this.f3888P = motionEvent.getPointerId(actionIndex);
                            int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                            this.f3892T = x4;
                            this.f3890R = x4;
                            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                            this.f3893U = y3;
                            this.f3891S = y3;
                        } else if (actionMasked == 6) {
                            n(motionEvent);
                        }
                        motionEventObtain.recycle();
                        return true;
                    }
                    this.f3888P = motionEvent.getPointerId(0);
                    int x5 = (int) (motionEvent.getX() + 0.5f);
                    this.f3892T = x5;
                    this.f3890R = x5;
                    int y4 = (int) (motionEvent.getY() + 0.5f);
                    this.f3893U = y4;
                    this.f3891S = y4;
                    i4 = zB;
                    if (zC) {
                        i4 = (zB ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i4, 0);
                    this.f3889Q.addMovement(motionEventObtain);
                    motionEventObtain.recycle();
                    return true;
                }
            } else if (action == 0) {
                this.f3922v = null;
                if (action != 0) {
                    arrayList = this.u;
                    size = arrayList.size();
                    while (i14 < size) {
                        c0296f = (C0296f) arrayList.get(i14);
                        if (c0296f.c(motionEvent)) {
                            this.f3922v = c0296f;
                        }
                    }
                }
                tVar = this.f3920s;
                if (tVar != null) {
                    zB = tVar.b();
                    zC = this.f3920s.c();
                    if (this.f3889Q == null) {
                        this.f3889Q = VelocityTracker.obtain();
                    }
                    motionEventObtain = MotionEvent.obtain(motionEvent);
                    actionMasked = motionEvent.getActionMasked();
                    actionIndex = motionEvent.getActionIndex();
                    iArr = this.f3914o0;
                    if (actionMasked == 0) {
                        iArr[1] = 0;
                        iArr[0] = 0;
                    }
                    motionEventObtain.offsetLocation(iArr[0], iArr[1]);
                    if (actionMasked != 0) {
                        if (actionMasked != 1) {
                            this.f3889Q.addMovement(motionEventObtain);
                            VelocityTracker velocityTracker2 = this.f3889Q;
                            i5 = this.f3896a0;
                            velocityTracker2.computeCurrentVelocity(1000, i5);
                            if (zB) {
                                f3 = -this.f3889Q.getXVelocity(this.f3888P);
                            } else {
                                f3 = 0.0f;
                            }
                            if (zC) {
                                f5 = -this.f3889Q.getYVelocity(this.f3888P);
                            } else {
                                f5 = 0.0f;
                            }
                            if (f3 == 0.0f) {
                                i6 = (int) f3;
                                i7 = (int) f5;
                                tVar2 = this.f3920s;
                                if (tVar2 == null) {
                                    Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                                } else if (!this.f3874A) {
                                    zB2 = tVar2.b();
                                    zC2 = this.f3920s.c();
                                    int i17 = this.f3895W;
                                    if (zB2) {
                                        i6 = 0;
                                    } else {
                                        i6 = 0;
                                    }
                                    if (zC2) {
                                        i7 = 0;
                                    } else {
                                        i7 = 0;
                                    }
                                    if (i6 == 0) {
                                        f6 = i6;
                                        f7 = i7;
                                        if (!dispatchNestedPreFling(f6, f7)) {
                                            if (zB2) {
                                                z4 = true;
                                            } else {
                                                z4 = true;
                                            }
                                            dispatchNestedFling(f6, f7, z4);
                                            i8 = zB2;
                                            if (z4) {
                                                if (zC2) {
                                                    i8 = (zB2 ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().g(i8, 1);
                                                int i18 = -i5;
                                                int iMax3 = Math.max(i18, Math.min(i6, i5));
                                                int iMax4 = Math.max(i18, Math.min(i7, i5));
                                                D d5 = this.f3900e0;
                                                d5.f7516q.setScrollState(2);
                                                d5.f7512l = 0;
                                                d5.f7511k = 0;
                                                d5.f7513m.fling(0, 0, iMax3, iMax4, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                d5.a();
                                            }
                                        }
                                    } else {
                                        f6 = i6;
                                        f7 = i7;
                                        if (!dispatchNestedPreFling(f6, f7)) {
                                            if (zB2) {
                                                z4 = true;
                                            } else {
                                                z4 = true;
                                            }
                                            dispatchNestedFling(f6, f7, z4);
                                            i8 = zB2;
                                            if (z4) {
                                                if (zC2) {
                                                    i8 = (zB2 ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().g(i8, 1);
                                                int i19 = -i5;
                                                int iMax5 = Math.max(i19, Math.min(i6, i5));
                                                int iMax6 = Math.max(i19, Math.min(i7, i5));
                                                D d6 = this.f3900e0;
                                                d6.f7516q.setScrollState(2);
                                                d6.f7512l = 0;
                                                d6.f7511k = 0;
                                                d6.f7513m.fling(0, 0, iMax5, iMax6, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                d6.a();
                                            }
                                        }
                                    }
                                }
                                setScrollState(0);
                            } else {
                                i6 = (int) f3;
                                i7 = (int) f5;
                                tVar2 = this.f3920s;
                                if (tVar2 == null) {
                                    Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                                } else if (!this.f3874A) {
                                    zB2 = tVar2.b();
                                    zC2 = this.f3920s.c();
                                    int i110 = this.f3895W;
                                    if (zB2) {
                                        i6 = 0;
                                    } else {
                                        i6 = 0;
                                    }
                                    if (zC2) {
                                        i7 = 0;
                                    } else {
                                        i7 = 0;
                                    }
                                    if (i6 == 0) {
                                        f6 = i6;
                                        f7 = i7;
                                        if (!dispatchNestedPreFling(f6, f7)) {
                                            if (zB2) {
                                                z4 = true;
                                            } else {
                                                z4 = true;
                                            }
                                            dispatchNestedFling(f6, f7, z4);
                                            i8 = zB2;
                                            if (z4) {
                                                if (zC2) {
                                                    i8 = (zB2 ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().g(i8, 1);
                                                int i111 = -i5;
                                                int iMax7 = Math.max(i111, Math.min(i6, i5));
                                                int iMax8 = Math.max(i111, Math.min(i7, i5));
                                                D d7 = this.f3900e0;
                                                d7.f7516q.setScrollState(2);
                                                d7.f7512l = 0;
                                                d7.f7511k = 0;
                                                d7.f7513m.fling(0, 0, iMax7, iMax8, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                d7.a();
                                            }
                                        }
                                    } else {
                                        f6 = i6;
                                        f7 = i7;
                                        if (!dispatchNestedPreFling(f6, f7)) {
                                            if (zB2) {
                                                z4 = true;
                                            } else {
                                                z4 = true;
                                            }
                                            dispatchNestedFling(f6, f7, z4);
                                            i8 = zB2;
                                            if (z4) {
                                                if (zC2) {
                                                    i8 = (zB2 ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().g(i8, 1);
                                                int i112 = -i5;
                                                int iMax9 = Math.max(i112, Math.min(i6, i5));
                                                int iMax10 = Math.max(i112, Math.min(i7, i5));
                                                D d8 = this.f3900e0;
                                                d8.f7516q.setScrollState(2);
                                                d8.f7512l = 0;
                                                d8.f7511k = 0;
                                                d8.f7513m.fling(0, 0, iMax9, iMax10, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                d8.a();
                                            }
                                        }
                                    }
                                }
                                setScrollState(0);
                            }
                            p();
                        } else if (actionMasked != 2) {
                            iFindPointerIndex = motionEvent.findPointerIndex(this.f3888P);
                            if (iFindPointerIndex < 0) {
                                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f3888P + " not found. Did any MotionEvents get skipped?");
                                return false;
                            }
                            x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                            y = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                            i9 = this.f3892T - x;
                            i10 = this.f3893U - y;
                            zF = f(i9, i10, 0, this.f3912n0, this.f3911m0);
                            iArr2 = this.f3911m0;
                            if (zF) {
                                int[] iArr4 = this.f3912n0;
                                i9 -= iArr4[0];
                                i10 -= iArr4[1];
                                motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
                                iArr[0] = iArr[0] + iArr2[0];
                                iArr[1] = iArr[1] + iArr2[1];
                            }
                            if (this.f3887O != 1) {
                                if (zB) {
                                    iAbs2 = Math.abs(i9);
                                    i13 = this.f3894V;
                                    if (iAbs2 > i13) {
                                        if (i9 > 0) {
                                            i9 -= i13;
                                        } else {
                                            i9 += i13;
                                        }
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                } else {
                                    z5 = false;
                                }
                                if (zC) {
                                    iAbs = Math.abs(i10);
                                    i12 = this.f3894V;
                                    if (iAbs > i12) {
                                        if (i10 > 0) {
                                            i10 -= i12;
                                        } else {
                                            i10 += i12;
                                        }
                                        z5 = true;
                                    }
                                }
                                if (z5) {
                                    setScrollState(1);
                                }
                            }
                            if (this.f3887O == 1) {
                                this.f3892T = x - iArr2[0];
                                this.f3893U = y - iArr2[1];
                                if (zB) {
                                    i11 = i9;
                                } else {
                                    i11 = 0;
                                }
                                q(i11, zC ? i10 : 0, motionEventObtain);
                                runnableC0298h = this.f3901f0;
                                if (runnableC0298h != null) {
                                    runnableC0298h.a(this, i9, i10);
                                }
                            }
                        } else if (actionMasked != 3) {
                            p();
                            setScrollState(0);
                        } else if (actionMasked != 5) {
                            this.f3888P = motionEvent.getPointerId(actionIndex);
                            int x6 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                            this.f3892T = x6;
                            this.f3890R = x6;
                            int y5 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                            this.f3893U = y5;
                            this.f3891S = y5;
                        } else if (actionMasked == 6) {
                            n(motionEvent);
                        }
                        motionEventObtain.recycle();
                        return true;
                    }
                    this.f3888P = motionEvent.getPointerId(0);
                    int x7 = (int) (motionEvent.getX() + 0.5f);
                    this.f3892T = x7;
                    this.f3890R = x7;
                    int y6 = (int) (motionEvent.getY() + 0.5f);
                    this.f3893U = y6;
                    this.f3891S = y6;
                    i4 = zB;
                    if (zC) {
                        i4 = (zB ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i4, 0);
                    this.f3889Q.addMovement(motionEventObtain);
                    motionEventObtain.recycle();
                    return true;
                }
            } else {
                int i20 = c0296f2.f7542a;
                if (c0296f2.f7555q != 0) {
                    if (motionEvent.getAction() == 0) {
                        boolean zB3 = c0296f2.b(motionEvent.getX(), motionEvent.getY());
                        boolean zA = c0296f2.a(motionEvent.getX(), motionEvent.getY());
                        if (zB3 || zA) {
                            if (zA) {
                                c0296f2.f7556r = 1;
                                c0296f2.f7550k = (int) motionEvent.getX();
                            } else if (zB3) {
                                c0296f2.f7556r = 2;
                                c0296f2.f7549j = (int) motionEvent.getY();
                            }
                            c0296f2.e(2);
                        }
                    } else if (motionEvent.getAction() == 1 && c0296f2.f7555q == 2) {
                        c0296f2.f7549j = 0.0f;
                        c0296f2.f7550k = 0.0f;
                        c0296f2.e(1);
                        c0296f2.f7556r = 0;
                    } else if (motionEvent.getAction() == 2 && c0296f2.f7555q == 2) {
                        c0296f2.f();
                        if (c0296f2.f7556r == 1) {
                            float x8 = motionEvent.getX();
                            int[] iArr5 = c0296f2.f7558t;
                            iArr5[0] = i20;
                            int i21 = c0296f2.f7551l - i20;
                            iArr5[1] = i21;
                            float fMax = Math.max(i20, Math.min(i21, x8));
                            if (Math.abs(0 - fMax) >= 2.0f) {
                                float f8 = c0296f2.f7550k;
                                int iComputeHorizontalScrollRange = c0296f2.n.computeHorizontalScrollRange();
                                c0296f2.n.computeHorizontalScrollOffset();
                                int iD = C0296f.d(f8, fMax, iArr5, iComputeHorizontalScrollRange, 0, c0296f2.f7551l);
                                if (iD != 0) {
                                    c0296f2.n.scrollBy(iD, 0);
                                }
                                c0296f2.f7550k = fMax;
                            }
                        }
                        if (c0296f2.f7556r == 2) {
                            float y7 = motionEvent.getY();
                            int[] iArr6 = c0296f2.f7557s;
                            iArr6[0] = i20;
                            int i22 = c0296f2.f7552m - i20;
                            iArr6[1] = i22;
                            float fMax2 = Math.max(i20, Math.min(i22, y7));
                            if (Math.abs(0 - fMax2) >= 2.0f) {
                                float f9 = c0296f2.f7549j;
                                int iComputeVerticalScrollRange = c0296f2.n.computeVerticalScrollRange();
                                c0296f2.n.computeVerticalScrollOffset();
                                int iD2 = C0296f.d(f9, fMax2, iArr6, iComputeVerticalScrollRange, 0, c0296f2.f7552m);
                                if (iD2 != 0) {
                                    c0296f2.n.scrollBy(0, iD2);
                                }
                                c0296f2.f7549j = fMax2;
                            }
                        }
                    }
                }
                if (action == 3 || action == 1) {
                    this.f3922v = null;
                }
            }
            p();
            setScrollState(0);
            return true;
        }
        return false;
    }

    public final void p() {
        VelocityTracker velocityTracker = this.f3889Q;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        s(0);
        EdgeEffect edgeEffect = this.f3883J;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f3883J.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f3884K;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f3884K.isFinished();
        }
        EdgeEffect edgeEffect3 = this.L;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f3885M;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f3885M.isFinished();
        }
        if (zIsFinished) {
            Field field = H.f249a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x011a  */
    /* JADX WARN: Code duplicated, block: B:42:0x011f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0133  */
    /* JADX WARN: Code duplicated, block: B:45:0x0153  */
    /* JADX WARN: Code duplicated, block: B:47:0x0171  */
    /* JADX WARN: Code duplicated, block: B:49:0x0175  */
    /* JADX WARN: Code duplicated, block: B:52:0x017a  */
    /* JADX WARN: Code duplicated, block: B:54:0x018e  */
    /* JADX WARN: Code duplicated, block: B:55:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:57:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d6  */
    public final void q(int i4, int i5, MotionEvent motionEvent) {
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        d();
        if (!this.f3921t.isEmpty()) {
            invalidate();
        }
        int[] iArr = this.f3911m0;
        boolean z4 = false;
        boolean z5 = true;
        if (g(iArr, 0)) {
            int i6 = this.f3892T;
            int i7 = iArr[0];
            this.f3892T = i6 - i7;
            int i8 = this.f3893U;
            int i9 = iArr[1];
            this.f3893U = i8 - i9;
            if (motionEvent != null) {
                motionEvent.offsetLocation(i7, i9);
            }
            int[] iArr2 = this.f3914o0;
            iArr2[0] = iArr2[0] + iArr[0];
            iArr2[1] = iArr2[1] + iArr[1];
        } else if (getOverScrollMode() != 2) {
            if (motionEvent != null && (motionEvent.getSource() & 8194) != 8194) {
                float x = motionEvent.getX();
                float f3 = 0;
                float y = motionEvent.getY();
                if (f3 < 0.0f) {
                    if (this.f3883J == null) {
                        this.f3882I.getClass();
                        EdgeEffect edgeEffect3 = new EdgeEffect(getContext());
                        this.f3883J = edgeEffect3;
                        if (this.f3915p) {
                            edgeEffect3.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                        } else {
                            edgeEffect3.setSize(getMeasuredHeight(), getMeasuredWidth());
                        }
                    }
                    this.f3883J.onPull((-f3) / getWidth(), 1.0f - (y / getHeight()));
                } else if (f3 <= 0.0f) {
                    if (f3 < 0.0f) {
                        if (this.f3884K == null) {
                            this.f3882I.getClass();
                            edgeEffect2 = new EdgeEffect(getContext());
                            this.f3884K = edgeEffect2;
                            if (this.f3915p) {
                                edgeEffect2.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
                            } else {
                                edgeEffect2.setSize(getMeasuredWidth(), getMeasuredHeight());
                            }
                        }
                        this.f3884K.onPull((-f3) / getHeight(), x / getWidth());
                    } else if (f3 > 0.0f) {
                        if (this.f3885M == null) {
                            this.f3882I.getClass();
                            edgeEffect = new EdgeEffect(getContext());
                            this.f3885M = edgeEffect;
                            if (this.f3915p) {
                                edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
                            } else {
                                edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
                            }
                        }
                        this.f3885M.onPull(f3 / getHeight(), 1.0f - (x / getWidth()));
                    } else {
                        z5 = z4;
                    }
                    if (z5 || f3 != 0.0f || f3 != 0.0f) {
                        Field field = H.f249a;
                        postInvalidateOnAnimation();
                    }
                } else {
                    if (this.L == null) {
                        this.f3882I.getClass();
                        EdgeEffect edgeEffect4 = new EdgeEffect(getContext());
                        this.L = edgeEffect4;
                        if (this.f3915p) {
                            edgeEffect4.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
                        } else {
                            edgeEffect4.setSize(getMeasuredHeight(), getMeasuredWidth());
                        }
                    }
                    this.L.onPull(f3 / getWidth(), y / getHeight());
                }
                z4 = true;
                if (f3 < 0.0f) {
                    if (this.f3884K == null) {
                        this.f3882I.getClass();
                        edgeEffect2 = new EdgeEffect(getContext());
                        this.f3884K = edgeEffect2;
                        if (this.f3915p) {
                            edgeEffect2.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
                        } else {
                            edgeEffect2.setSize(getMeasuredWidth(), getMeasuredHeight());
                        }
                    }
                    this.f3884K.onPull((-f3) / getHeight(), x / getWidth());
                } else if (f3 > 0.0f) {
                    if (this.f3885M == null) {
                        this.f3882I.getClass();
                        edgeEffect = new EdgeEffect(getContext());
                        this.f3885M = edgeEffect;
                        if (this.f3915p) {
                            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
                        } else {
                            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
                        }
                    }
                    this.f3885M.onPull(f3 / getHeight(), 1.0f - (x / getWidth()));
                } else {
                    z5 = z4;
                }
                if (z5) {
                    Field field2 = H.f249a;
                    postInvalidateOnAnimation();
                } else {
                    Field field3 = H.f249a;
                    postInvalidateOnAnimation();
                }
            }
            c(i4, i5);
        }
        if (awakenScrollBars()) {
            return;
        }
        invalidate();
    }

    public final void r(int i4, int i5) {
        int iRound;
        t tVar = this.f3920s;
        if (tVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f3874A) {
            return;
        }
        int i6 = !tVar.b() ? 0 : i4;
        int i7 = !this.f3920s.c() ? 0 : i5;
        if (i6 == 0 && i7 == 0) {
            return;
        }
        D d = this.f3900e0;
        RecyclerView recyclerView = d.f7516q;
        int iAbs = Math.abs(i6);
        int iAbs2 = Math.abs(i7);
        boolean z4 = iAbs > iAbs2;
        int iSqrt = (int) Math.sqrt(0);
        int iSqrt2 = (int) Math.sqrt((i7 * i7) + (i6 * i6));
        int width = z4 ? recyclerView.getWidth() : recyclerView.getHeight();
        int i8 = width / 2;
        float f3 = width;
        float f5 = i8;
        float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f3) - 0.5f) * 0.47123894f)) * f5) + f5;
        if (iSqrt > 0) {
            iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
        } else {
            if (!z4) {
                iAbs = iAbs2;
            }
            iRound = (int) (((iAbs / f3) + 1.0f) * 300.0f);
        }
        int iMin = Math.min(iRound, 2000);
        Interpolator interpolator = d.n;
        n nVar = f3873u0;
        if (interpolator != nVar) {
            d.n = nVar;
            d.f7513m = new OverScroller(recyclerView.getContext(), nVar);
        }
        recyclerView.setScrollState(2);
        d.f7512l = 0;
        d.f7511k = 0;
        d.f7513m.startScroll(0, 0, i6, i7, iMin);
        d.a();
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z4) {
        j(view);
        view.clearAnimation();
        j(view);
        super.removeDetachedView(view, z4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        this.f3920s.getClass();
        if (this.f3880G <= 0 && view2 != null) {
            o(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z4) {
        return this.f3920s.G(this, view, rect, z4, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z4) {
        ArrayList arrayList = this.u;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((C0296f) arrayList.get(i4)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z4);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3924z != 0 || this.f3874A) {
            return;
        }
        super.requestLayout();
    }

    public final void s(int i4) {
        getScrollingChildHelper().h(i4);
    }

    @Override // android.view.View
    public final void scrollBy(int i4, int i5) {
        t tVar = this.f3920s;
        if (tVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f3874A) {
            return;
        }
        boolean zB = tVar.b();
        boolean zC = this.f3920s.c();
        if (zB || zC) {
            if (!zB) {
                i4 = 0;
            }
            if (!zC) {
                i5 = 0;
            }
            q(i4, i5, null);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i4, int i5) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (this.f3880G <= 0) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.f3876C |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(F f3) {
        this.f3907k0 = f3;
        H.d(this, f3);
    }

    public void setAdapter(o oVar) {
        setLayoutFrozen(false);
        r rVar = this.f3886N;
        if (rVar != null) {
            rVar.a();
        }
        t tVar = this.f3920s;
        p015d0.D d = this.f3906k;
        if (tVar != null) {
            tVar.E();
            this.f3920s.F(d);
        }
        ((ArrayList) d.f4714m).clear();
        ArrayList arrayList = (ArrayList) d.n;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            arrayList.get(size).getClass();
            throw new ClassCastException();
        }
        arrayList.clear();
        c cVar = ((RecyclerView) d.f4716p).f3902g0;
        cVar.getClass();
        cVar.f112c = 0;
        i iVar = this.f3910m;
        iVar.W((ArrayList) iVar.f206m);
        iVar.W((ArrayList) iVar.n);
        ArrayList arrayList2 = (ArrayList) d.f4714m;
        RecyclerView recyclerView = (RecyclerView) d.f4716p;
        ArrayList arrayList3 = (ArrayList) d.n;
        arrayList2.clear();
        int size2 = arrayList3.size() - 1;
        if (size2 >= 0) {
            arrayList3.get(size2).getClass();
            throw new ClassCastException();
        }
        arrayList3.clear();
        c cVar2 = recyclerView.f3902g0;
        cVar2.getClass();
        cVar2.f112c = 0;
        if (((y) d.f4715o) == null) {
            y yVar = new y();
            yVar.f7590a = new SparseArray();
            yVar.f7591b = 0;
            d.f4715o = yVar;
        }
        y yVar2 = (y) d.f4715o;
        if (yVar2.f7591b == 0) {
            SparseArray sparseArray = yVar2.f7590a;
            if (sparseArray.size() > 0) {
                ((x) sparseArray.valueAt(0)).getClass();
                throw null;
            }
        }
        this.f3903h0.f7508b = true;
        this.f3879F = this.f3879F;
        this.f3878E = true;
        int iK = this.n.K();
        for (int i4 = 0; i4 < iK; i4++) {
            j(this.n.J(i4));
        }
        m();
        int size3 = arrayList3.size();
        for (int i5 = 0; i5 < size3; i5++) {
            if (arrayList3.get(i5) != null) {
                throw new ClassCastException();
            }
        }
        int size4 = arrayList3.size() - 1;
        if (size4 >= 0) {
            arrayList3.get(size4).getClass();
            throw new ClassCastException();
        }
        arrayList3.clear();
        c cVar3 = recyclerView.f3902g0;
        cVar3.getClass();
        cVar3.f112c = 0;
        requestLayout();
    }

    public void setChildDrawingOrderCallback(p pVar) {
        if (pVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z4) {
        if (z4 != this.f3915p) {
            this.f3885M = null;
            this.f3884K = null;
            this.L = null;
            this.f3883J = null;
        }
        this.f3915p = z4;
        super.setClipToPadding(z4);
        if (this.y) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(q qVar) {
        qVar.getClass();
        this.f3882I = qVar;
        this.f3885M = null;
        this.f3884K = null;
        this.L = null;
        this.f3883J = null;
    }

    public void setHasFixedSize(boolean z4) {
        this.x = z4;
    }

    public void setItemAnimator(r rVar) {
        r rVar2 = this.f3886N;
        if (rVar2 != null) {
            rVar2.a();
            this.f3886N.f7578a = null;
        }
        this.f3886N = rVar;
        if (rVar != null) {
            rVar.f7578a = this.f3905j0;
        }
    }

    public void setItemViewCacheSize(int i4) {
        p015d0.D d = this.f3906k;
        d.f4712k = i4;
        d.d();
    }

    public void setLayoutFrozen(boolean z4) {
        if (z4 != this.f3874A) {
            b("Do not setLayoutFrozen in layout or scroll");
            if (!z4) {
                this.f3874A = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f3874A = true;
            this.f3875B = true;
            setScrollState(0);
            D d = this.f3900e0;
            d.f7516q.removeCallbacks(d);
            d.f7513m.abortAnimation();
        }
    }

    public void setLayoutManager(t tVar) {
        if (tVar == this.f3920s) {
            return;
        }
        setScrollState(0);
        D d = this.f3900e0;
        d.f7516q.removeCallbacks(d);
        d.f7513m.abortAnimation();
        t tVar2 = this.f3920s;
        p015d0.D d5 = this.f3906k;
        if (tVar2 != null) {
            r rVar = this.f3886N;
            if (rVar != null) {
                rVar.a();
            }
            this.f3920s.E();
            this.f3920s.F(d5);
            ((ArrayList) d5.f4714m).clear();
            ArrayList arrayList = (ArrayList) d5.n;
            int size = arrayList.size() - 1;
            if (size >= 0) {
                arrayList.get(size).getClass();
                throw new ClassCastException();
            }
            arrayList.clear();
            c cVar = ((RecyclerView) d5.f4716p).f3902g0;
            cVar.getClass();
            cVar.f112c = 0;
            if (this.f3923w) {
                t tVar3 = this.f3920s;
                tVar3.f7586e = false;
                tVar3.z(this);
            }
            this.f3920s.I(null);
            this.f3920s = null;
        } else {
            ((ArrayList) d5.f4714m).clear();
            ArrayList arrayList2 = (ArrayList) d5.n;
            int size2 = arrayList2.size() - 1;
            if (size2 >= 0) {
                arrayList2.get(size2).getClass();
                throw new ClassCastException();
            }
            arrayList2.clear();
            c cVar2 = ((RecyclerView) d5.f4716p).f3902g0;
            cVar2.getClass();
            cVar2.f112c = 0;
        }
        i iVar = this.n;
        p030g3.n nVar = (p030g3.n) iVar.f205l;
        ((H0.c) iVar.f206m).H();
        ArrayList arrayList3 = (ArrayList) iVar.n;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            j((View) arrayList3.get(size3));
            arrayList3.remove(size3);
        }
        RecyclerView recyclerView = (RecyclerView) nVar.f5707l;
        int childCount = recyclerView.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = recyclerView.getChildAt(i4);
            j(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.f3920s = tVar;
        if (tVar != null) {
            if (tVar.f7584b != null) {
                throw new IllegalArgumentException("LayoutManager " + tVar + " is already attached to a RecyclerView:" + tVar.f7584b.h());
            }
            tVar.I(this);
            if (this.f3923w) {
                this.f3920s.f7586e = true;
            }
        }
        d5.d();
        requestLayout();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z4) {
        C0010k scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            ViewGroup viewGroup = scrollingChildHelper.f303c;
            Field field = H.f249a;
            viewGroup.stopNestedScroll();
        }
        scrollingChildHelper.d = z4;
    }

    public void setPreserveFocusAfterLayout(boolean z4) {
        this.f3899d0 = z4;
    }

    public void setRecycledViewPool(y yVar) {
        p015d0.D d = this.f3906k;
        y yVar2 = (y) d.f4715o;
        if (yVar2 != null) {
            yVar2.f7591b--;
        }
        d.f4715o = yVar;
        if (yVar != null) {
            ((RecyclerView) d.f4716p).getAdapter();
        }
    }

    public void setScrollState(int i4) {
        if (i4 == this.f3887O) {
            return;
        }
        this.f3887O = i4;
        if (i4 != 2) {
            D d = this.f3900e0;
            d.f7516q.removeCallbacks(d);
            d.f7513m.abortAnimation();
        }
        t tVar = this.f3920s;
        if (tVar != null) {
            tVar.D(i4);
        }
        ArrayList arrayList = this.f3904i0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((w) this.f3904i0.get(size)).getClass();
            }
        }
    }

    public void setScrollingTouchSlop(int i4) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i4 != 0) {
            if (i4 == 1) {
                this.f3894V = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i4 + "; using default value");
        }
        this.f3894V = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(C c5) {
        this.f3906k.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i4) {
        return getScrollingChildHelper().g(i4, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        t tVar = this.f3920s;
        if (tVar != null) {
            return tVar.n(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + h());
    }

    public void setOnFlingListener(v vVar) {
    }

    @Deprecated
    public void setOnScrollListener(w wVar) {
    }

    public void setRecyclerListener(z zVar) {
    }
}
