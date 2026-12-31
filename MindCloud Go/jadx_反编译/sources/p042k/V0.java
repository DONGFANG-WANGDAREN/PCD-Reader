package p042k;

import E.AbstractC0004e;
import E.H;
import E.I;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.mindcloudgo.go.R;
import io.sentry.ProfileChunk;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class V0 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static V0 u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static V0 f6991v;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final View f6992k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CharSequence f6993l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f6994m;
    public final U0 n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final U0 f6995o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f6996p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f6997q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public W0 f6998r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f6999s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f7000t;

    /* JADX WARN: Type inference failed for: r0v0, types: [k.U0] */
    /* JADX WARN: Type inference failed for: r0v1, types: [k.U0] */
    public V0(View view, CharSequence charSequence) {
        final int i4 = 0;
        this.n = new Runnable(this) { // from class: k.U0

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public final /* synthetic */ V0 f6990l;

            {
                this.f6990l = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i4) {
                    case 0:
                        this.f6990l.c(false);
                        break;
                    default:
                        this.f6990l.a();
                        break;
                }
            }
        };
        final int i5 = 1;
        this.f6995o = new Runnable(this) { // from class: k.U0

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public final /* synthetic */ V0 f6990l;

            {
                this.f6990l = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i5) {
                    case 0:
                        this.f6990l.c(false);
                        break;
                    default:
                        this.f6990l.a();
                        break;
                }
            }
        };
        this.f6992k = view;
        this.f6993l = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = I.f252a;
        this.f6994m = Build.VERSION.SDK_INT >= 28 ? AbstractC0004e.j(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.f7000t = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(V0 v4) {
        V0 v5 = u;
        if (v5 != null) {
            v5.f6992k.removeCallbacks(v5.n);
        }
        u = v4;
        if (v4 != null) {
            v4.f6992k.postDelayed(v4.n, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        V0 v4 = f6991v;
        View view = this.f6992k;
        if (v4 == this) {
            f6991v = null;
            W0 w4 = this.f6998r;
            if (w4 != null) {
                View view2 = (View) w4.f7004l;
                if (view2.getParent() != null) {
                    ((WindowManager) w4.f7003k.getSystemService("window")).removeView(view2);
                }
                this.f6998r = null;
                this.f7000t = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (u == this) {
            b(null);
        }
        view.removeCallbacks(this.f6995o);
    }

    public final void c(boolean z4) {
        int height;
        int i4;
        int i5;
        int i6;
        long longPressTimeout;
        long j4;
        long j5;
        Field field = H.f249a;
        View view = this.f6992k;
        if (view.isAttachedToWindow()) {
            b(null);
            V0 v4 = f6991v;
            if (v4 != null) {
                v4.a();
            }
            f6991v = this;
            this.f6999s = z4;
            W0 w4 = new W0(view.getContext(), 0);
            View view2 = (View) w4.f7004l;
            Context context = w4.f7003k;
            this.f6998r = w4;
            int width = this.f6996p;
            int i7 = this.f6997q;
            boolean z5 = this.f6999s;
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) w4.n;
            if (view2.getParent() != null && view2.getParent() != null) {
                ((WindowManager) context.getSystemService("window")).removeView(view2);
            }
            ((TextView) w4.f7005m).setText(this.f6993l);
            int[] iArr = (int[]) w4.f7008q;
            int[] iArr2 = (int[]) w4.f7007p;
            Rect rect = (Rect) w4.f7006o;
            layoutParams.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i7 + dimensionPixelOffset2;
                i4 = i7 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i4 = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(z5 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                for (Context context2 = view.getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    }
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                i6 = 1;
            } else {
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i5 = 0;
                    i6 = 1;
                } else {
                    Resources resources = context.getResources();
                    i6 = 1;
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", ProfileChunk.PLATFORM_ANDROID);
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i5 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                rootView.getLocationOnScreen(iArr);
                view.getLocationOnScreen(iArr2);
                int i8 = iArr2[i5] - iArr[i5];
                iArr2[i5] = i8;
                iArr2[i6] = iArr2[i6] - iArr[i6];
                layoutParams.x = (i8 + width) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, i5);
                view2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i9 = iArr2[i6];
                int i10 = ((i9 + i4) - dimensionPixelOffset3) - measuredHeight;
                int i11 = i9 + height + dimensionPixelOffset3;
                if (z5) {
                    if (i10 >= 0) {
                        layoutParams.y = i10;
                    } else {
                        layoutParams.y = i11;
                    }
                } else if (measuredHeight + i11 <= rect.height()) {
                    layoutParams.y = i11;
                } else {
                    layoutParams.y = i10;
                }
            }
            ((WindowManager) context.getSystemService("window")).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.f6999s) {
                j5 = 2500;
            } else {
                if ((view.getWindowSystemUiVisibility() & 1) == i6) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j4 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j4 = 15000;
                }
                j5 = j4 - longPressTimeout;
            }
            U0 u4 = this.f6995o;
            view.removeCallbacks(u4);
            view.postDelayed(u4, j5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f6998r == null || !this.f6999s) {
            View view2 = this.f6992k;
            AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action != 7) {
                    if (action == 10) {
                        this.f7000t = true;
                        a();
                        return false;
                    }
                } else if (view2.isEnabled() && this.f6998r == null) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    if (this.f7000t) {
                        this.f6996p = x;
                        this.f6997q = y;
                        this.f7000t = false;
                        b(this);
                    } else {
                        int iAbs = Math.abs(x - this.f6996p);
                        int i4 = this.f6994m;
                        if (iAbs > i4 || Math.abs(y - this.f6997q) > i4) {
                            this.f6996p = x;
                            this.f6997q = y;
                            this.f7000t = false;
                            b(this);
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f6996p = view.getWidth() / 2;
        this.f6997q = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
