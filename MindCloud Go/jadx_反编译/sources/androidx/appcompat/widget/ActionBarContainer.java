package androidx.appcompat.widget;

import E.H;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.mindcloudgo.go.R;
import java.lang.reflect.Field;
import p042k.AbstractC0262q0;
import p042k.C0229a;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3406k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f3407l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f3408m;
    public Drawable n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f3409o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f3410p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f3411q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3412r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f3413s;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0229a c0229a = new C0229a(this);
        Field field = H.f249a;
        setBackground(c0229a);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p023f.a.f5227a);
        boolean z4 = false;
        this.n = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f3409o = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f3413s = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f3411q = true;
            this.f3410p = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f3411q ? !(this.n != null || this.f3409o != null) : this.f3410p == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.n;
        if (drawable != null && drawable.isStateful()) {
            this.n.setState(getDrawableState());
        }
        Drawable drawable2 = this.f3409o;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f3409o.setState(getDrawableState());
        }
        Drawable drawable3 = this.f3410p;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f3410p.setState(getDrawableState());
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.n;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f3409o;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f3410p;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f3407l = findViewById(R.id.action_bar);
        this.f3408m = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f3406k || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        super.onLayout(z4, i4, i5, i6, i7);
        boolean z5 = true;
        if (this.f3411q) {
            Drawable drawable = this.f3410p;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z5 = false;
            }
        } else {
            if (this.n == null) {
                z5 = false;
            } else if (this.f3407l.getVisibility() == 0) {
                this.n.setBounds(this.f3407l.getLeft(), this.f3407l.getTop(), this.f3407l.getRight(), this.f3407l.getBottom());
            } else {
                View view = this.f3408m;
                if (view == null || view.getVisibility() != 0) {
                    this.n.setBounds(0, 0, 0, 0);
                } else {
                    this.n.setBounds(this.f3408m.getLeft(), this.f3408m.getTop(), this.f3408m.getRight(), this.f3408m.getBottom());
                }
            }
            this.f3412r = false;
        }
        if (z5) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        int i6;
        if (this.f3407l == null && View.MeasureSpec.getMode(i5) == Integer.MIN_VALUE && (i6 = this.f3413s) >= 0) {
            i5 = View.MeasureSpec.makeMeasureSpec(Math.min(i6, View.MeasureSpec.getSize(i5)), Integer.MIN_VALUE);
        }
        super.onMeasure(i4, i5);
        if (this.f3407l == null) {
            return;
        }
        View.MeasureSpec.getMode(i5);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.n;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.n);
        }
        this.n = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f3407l;
            if (view != null) {
                this.n.setBounds(view.getLeft(), this.f3407l.getTop(), this.f3407l.getRight(), this.f3407l.getBottom());
            }
        }
        boolean z4 = false;
        if (!this.f3411q ? !(this.n != null || this.f3409o != null) : this.f3410p == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f3410p;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f3410p);
        }
        this.f3410p = drawable;
        boolean z4 = this.f3411q;
        boolean z5 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z4 && (drawable2 = this.f3410p) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z4 ? !(this.n != null || this.f3409o != null) : this.f3410p == null) {
            z5 = true;
        }
        setWillNotDraw(z5);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f3409o;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f3409o);
        }
        this.f3409o = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f3412r && this.f3409o != null) {
                throw null;
            }
        }
        boolean z4 = false;
        if (!this.f3411q ? !(this.n != null || this.f3409o != null) : this.f3410p == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
        invalidateOutline();
    }

    public void setTransitioning(boolean z4) {
        this.f3406k = z4;
        setDescendantFocusability(z4 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i4) {
        super.setVisibility(i4);
        boolean z4 = i4 == 0;
        Drawable drawable = this.n;
        if (drawable != null) {
            drawable.setVisible(z4, false);
        }
        Drawable drawable2 = this.f3409o;
        if (drawable2 != null) {
            drawable2.setVisible(z4, false);
        }
        Drawable drawable3 = this.f3410p;
        if (drawable3 != null) {
            drawable3.setVisible(z4, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.n;
        boolean z4 = this.f3411q;
        if (drawable == drawable2 && !z4) {
            return true;
        }
        if (drawable == this.f3409o && this.f3412r) {
            return true;
        }
        return (drawable == this.f3410p && z4) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i4) {
        if (i4 != 0) {
            return super.startActionModeForChild(view, callback, i4);
        }
        return null;
    }

    public void setTabContainer(AbstractC0262q0 abstractC0262q0) {
    }
}
