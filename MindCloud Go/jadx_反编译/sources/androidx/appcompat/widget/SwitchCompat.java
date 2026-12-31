package androidx.appcompat.widget;

import C1.i;
import E.C0021w;
import E.H;
import O.j;
import Q.h;
import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import java.lang.reflect.Field;
import p042k.C0257o;
import p042k.C0276y;
import p042k.E0;
import p042k.F0;
import p042k.G0;
import p042k.N;
import p042k.Z0;

/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final E0 f3509e0 = new E0(Float.class, "thumbPos");

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final int[] f3510f0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public CharSequence f3511A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public CharSequence f3512B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f3513C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f3514D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final int f3515E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public float f3516F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public float f3517G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final VelocityTracker f3518H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final int f3519I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public float f3520J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f3521K;
    public int L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f3522M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f3523N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f3524O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f3525P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f3526Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f3527R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final TextPaint f3528S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final ColorStateList f3529T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public StaticLayout f3530U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public StaticLayout f3531V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final p031h.a f3532W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ObjectAnimator f3533a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public C0257o f3534b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public h f3535c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final Rect f3536d0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f3537k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f3538l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f3539m;
    public boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3540o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f3541p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ColorStateList f3542q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public PorterDuff.Mode f3543r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3544s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3545t;
    public int u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f3546v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f3547w;
    public boolean x;
    public CharSequence y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CharSequence f3548z;

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        Typeface typeface;
        int resourceId;
        super(context, attributeSet, com.mindcloudgo.go.R.attr.switchStyle);
        this.f3538l = null;
        this.f3539m = null;
        this.n = false;
        this.f3540o = false;
        this.f3542q = null;
        this.f3543r = null;
        this.f3544s = false;
        this.f3545t = false;
        this.f3518H = VelocityTracker.obtain();
        this.f3527R = true;
        this.f3536d0 = new Rect();
        G0.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f3528S = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = p023f.a.f5241r;
        i iVarR = i.R(context, attributeSet, iArr, com.mindcloudgo.go.R.attr.switchStyle);
        TypedArray typedArray = (TypedArray) iVarR.f206m;
        H.c(this, context, iArr, attributeSet, typedArray, com.mindcloudgo.go.R.attr.switchStyle);
        Drawable drawableH = iVarR.H(2);
        this.f3537k = drawableH;
        if (drawableH != null) {
            drawableH.setCallback(this);
        }
        Drawable drawableH2 = iVarR.H(11);
        this.f3541p = drawableH2;
        if (drawableH2 != null) {
            drawableH2.setCallback(this);
        }
        setTextOnInternal(typedArray.getText(0));
        setTextOffInternal(typedArray.getText(1));
        this.f3513C = typedArray.getBoolean(3, true);
        this.u = typedArray.getDimensionPixelSize(8, 0);
        this.f3546v = typedArray.getDimensionPixelSize(5, 0);
        this.f3547w = typedArray.getDimensionPixelSize(6, 0);
        this.x = typedArray.getBoolean(4, false);
        ColorStateList colorStateListF = iVarR.F(9);
        if (colorStateListF != null) {
            this.f3538l = colorStateListF;
            this.n = true;
        }
        PorterDuff.Mode modeC = N.c(typedArray.getInt(10, -1), null);
        if (this.f3539m != modeC) {
            this.f3539m = modeC;
            this.f3540o = true;
        }
        if (this.n || this.f3540o) {
            a();
        }
        ColorStateList colorStateListF2 = iVarR.F(12);
        if (colorStateListF2 != null) {
            this.f3542q = colorStateListF2;
            this.f3544s = true;
        }
        PorterDuff.Mode modeC2 = N.c(typedArray.getInt(13, -1), null);
        if (this.f3543r != modeC2) {
            this.f3543r = modeC2;
            this.f3545t = true;
        }
        if (this.f3544s || this.f3545t) {
            b();
        }
        int resourceId2 = typedArray.getResourceId(7, 0);
        if (resourceId2 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId2, p023f.a.f5242s);
            ColorStateList colorStateList = (!typedArrayObtainStyledAttributes.hasValue(3) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateList = d4.a.r(context, resourceId)) == null) ? typedArrayObtainStyledAttributes.getColorStateList(3) : colorStateList;
            if (colorStateList != null) {
                this.f3529T = colorStateList;
            } else {
                this.f3529T = getTextColors();
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f3 = dimensionPixelSize;
                if (f3 != textPaint.getTextSize()) {
                    textPaint.setTextSize(f3);
                    requestLayout();
                }
            }
            int i4 = typedArrayObtainStyledAttributes.getInt(1, -1);
            int i5 = typedArrayObtainStyledAttributes.getInt(2, -1);
            if (i4 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i4 != 2) {
                typeface = i4 != 3 ? null : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            if (i5 > 0) {
                Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i5) : Typeface.create(typeface, i5);
                setSwitchTypeface(typefaceDefaultFromStyle);
                int i6 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i5;
                textPaint.setFakeBoldText((i6 & 1) != 0);
                textPaint.setTextSkewX((2 & i6) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
                Context context2 = getContext();
                p031h.a aVar = new p031h.a();
                aVar.f5771k = context2.getResources().getConfiguration().locale;
                this.f3532W = aVar;
            } else {
                this.f3532W = null;
            }
            setTextOnInternal(this.y);
            setTextOffInternal(this.f3511A);
            typedArrayObtainStyledAttributes.recycle();
        }
        new C0276y(this).d(attributeSet, com.mindcloudgo.go.R.attr.switchStyle);
        iVarR.V();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f3515E = viewConfiguration.getScaledTouchSlop();
        this.f3519I = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().a(attributeSet, com.mindcloudgo.go.R.attr.switchStyle);
        refreshDrawableState();
        setChecked(isChecked());
    }

    private C0257o getEmojiTextViewHelper() {
        if (this.f3534b0 == null) {
            this.f3534b0 = new C0257o(this);
        }
        return this.f3534b0;
    }

    private boolean getTargetCheckedState() {
        return this.f3520J > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((Z0.a(this) ? 1.0f - this.f3520J : this.f3520J) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f3541p;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f3536d0;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f3537k;
        Rect rectB = drawable2 != null ? N.b(drawable2) : N.f6955c;
        return ((((this.f3521K - this.f3522M) - rect.left) - rect.right) - rectB.left) - rectB.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f3511A = charSequence;
        TransformationMethod transformationMethodO = ((V.i) getEmojiTextViewHelper().f7095b.f215l).O(this.f3532W);
        if (transformationMethodO != null) {
            charSequence = transformationMethodO.getTransformation(charSequence, this);
        }
        this.f3512B = charSequence;
        this.f3531V = null;
        if (this.f3513C) {
            d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.y = charSequence;
        TransformationMethod transformationMethodO = ((V.i) getEmojiTextViewHelper().f7095b.f215l).O(this.f3532W);
        if (transformationMethodO != null) {
            charSequence = transformationMethodO.getTransformation(charSequence, this);
        }
        this.f3548z = charSequence;
        this.f3530U = null;
        if (this.f3513C) {
            d();
        }
    }

    public final void a() {
        Drawable drawable = this.f3537k;
        if (drawable != null) {
            if (this.n || this.f3540o) {
                Drawable drawableMutate = drawable.mutate();
                this.f3537k = drawableMutate;
                if (this.n) {
                    drawableMutate.setTintList(this.f3538l);
                }
                if (this.f3540o) {
                    this.f3537k.setTintMode(this.f3539m);
                }
                if (this.f3537k.isStateful()) {
                    this.f3537k.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f3541p;
        if (drawable != null) {
            if (this.f3544s || this.f3545t) {
                Drawable drawableMutate = drawable.mutate();
                this.f3541p = drawableMutate;
                if (this.f3544s) {
                    drawableMutate.setTintList(this.f3542q);
                }
                if (this.f3545t) {
                    this.f3541p.setTintMode(this.f3543r);
                }
                if (this.f3541p.isStateful()) {
                    this.f3541p.setState(getDrawableState());
                }
            }
        }
    }

    public final void c() {
        setTextOnInternal(this.y);
        setTextOffInternal(this.f3511A);
        requestLayout();
    }

    public final void d() {
        if (this.f3535c0 == null && ((V.i) this.f3534b0.f7095b.f215l).t() && j.f1315j != null) {
            j jVarA = j.a();
            int iB = jVarA.b();
            if (iB == 3 || iB == 0) {
                h hVar = new h(this);
                this.f3535c0 = hVar;
                jVarA.f(hVar);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i4;
        int i5;
        int i6 = this.f3523N;
        int i7 = this.f3524O;
        int i8 = this.f3525P;
        int i9 = this.f3526Q;
        int thumbOffset = getThumbOffset() + i6;
        Drawable drawable = this.f3537k;
        Rect rectB = drawable != null ? N.b(drawable) : N.f6955c;
        Drawable drawable2 = this.f3541p;
        Rect rect = this.f3536d0;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i10 = rect.left;
            thumbOffset += i10;
            if (rectB != null) {
                int i11 = rectB.left;
                if (i11 > i10) {
                    i6 += i11 - i10;
                }
                int i12 = rectB.top;
                int i13 = rect.top;
                i4 = i12 > i13 ? (i12 - i13) + i7 : i7;
                int i14 = rectB.right;
                int i15 = rect.right;
                if (i14 > i15) {
                    i8 -= i14 - i15;
                }
                int i16 = rectB.bottom;
                int i17 = rect.bottom;
                if (i16 > i17) {
                    i5 = i9 - (i16 - i17);
                }
                this.f3541p.setBounds(i6, i4, i8, i5);
            } else {
                i4 = i7;
            }
            i5 = i9;
            this.f3541p.setBounds(i6, i4, i8, i5);
        }
        Drawable drawable3 = this.f3537k;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i18 = thumbOffset - rect.left;
            int i19 = thumbOffset + this.f3522M + rect.right;
            this.f3537k.setBounds(i18, i7, i19, i9);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i18, i7, i19, i9);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f3, float f5) {
        super.drawableHotspotChanged(f3, f5);
        Drawable drawable = this.f3537k;
        if (drawable != null) {
            drawable.setHotspot(f3, f5);
        }
        Drawable drawable2 = this.f3541p;
        if (drawable2 != null) {
            drawable2.setHotspot(f3, f5);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f3537k;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f3541p;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!Z0.a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f3521K;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f3547w : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (Z0.a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f3521K;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f3547w : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return k2.a.T(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f3513C;
    }

    public boolean getSplitTrack() {
        return this.x;
    }

    public int getSwitchMinWidth() {
        return this.f3546v;
    }

    public int getSwitchPadding() {
        return this.f3547w;
    }

    public CharSequence getTextOff() {
        return this.f3511A;
    }

    public CharSequence getTextOn() {
        return this.y;
    }

    public Drawable getThumbDrawable() {
        return this.f3537k;
    }

    public final float getThumbPosition() {
        return this.f3520J;
    }

    public int getThumbTextPadding() {
        return this.u;
    }

    public ColorStateList getThumbTintList() {
        return this.f3538l;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f3539m;
    }

    public Drawable getTrackDrawable() {
        return this.f3541p;
    }

    public ColorStateList getTrackTintList() {
        return this.f3542q;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f3543r;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f3537k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f3541p;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f3533a0;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f3533a0.end();
        this.f3533a0 = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i4) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i4 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3510f0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f3541p;
        Rect rect = this.f3536d0;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i4 = this.f3524O;
        int i5 = this.f3526Q;
        int i6 = i4 + rect.top;
        int i7 = i5 - rect.bottom;
        Drawable drawable2 = this.f3537k;
        if (drawable != null) {
            if (!this.x || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectB = N.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectB.left;
                rect.right -= rectB.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.f3530U : this.f3531V;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            TextPaint textPaint = this.f3528S;
            ColorStateList colorStateList = this.f3529T;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i6 + i7) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.y : this.f3511A;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int iMax;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z4, i4, i5, i6, i7);
        int iMax2 = 0;
        if (this.f3537k != null) {
            Drawable drawable = this.f3541p;
            Rect rect = this.f3536d0;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectB = N.b(this.f3537k);
            iMax = Math.max(0, rectB.left - rect.left);
            iMax2 = Math.max(0, rectB.right - rect.right);
        } else {
            iMax = 0;
        }
        if (Z0.a(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f3521K + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f3521K) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i8 = this.L;
            int i9 = height2 - (i8 / 2);
            height = i8 + i9;
            paddingTop = i9;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.L + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.L;
        }
        this.f3523N = paddingLeft;
        this.f3524O = paddingTop;
        this.f3526Q = height;
        this.f3525P = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i4, int i5) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        int intrinsicHeight2 = 0;
        if (this.f3513C) {
            StaticLayout staticLayout = this.f3530U;
            TextPaint textPaint = this.f3528S;
            if (staticLayout == null) {
                CharSequence charSequence = this.f3548z;
                this.f3530U = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.f3531V == null) {
                CharSequence charSequence2 = this.f3512B;
                this.f3531V = new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.f3537k;
        Rect rect = this.f3536d0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f3537k.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f3537k.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.f3513C) {
            iMax = (this.u * 2) + Math.max(this.f3530U.getWidth(), this.f3531V.getWidth());
        } else {
            iMax = 0;
        }
        this.f3522M = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.f3541p;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f3541p.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        Drawable drawable3 = this.f3537k;
        if (drawable3 != null) {
            Rect rectB = N.b(drawable3);
            iMax2 = Math.max(iMax2, rectB.left);
            iMax3 = Math.max(iMax3, rectB.right);
        }
        int iMax4 = this.f3527R ? Math.max(this.f3546v, (this.f3522M * 2) + iMax2 + iMax3) : this.f3546v;
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f3521K = iMax4;
        this.L = iMax5;
        super.onMeasure(i4, i5);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.y : this.f3511A;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ee  */
    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        boolean zIsChecked;
        boolean targetCheckedState;
        float xVelocity;
        float f3;
        VelocityTracker velocityTracker = this.f3518H;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i4 = this.f3515E;
        if (actionMasked != 0) {
            float f5 = 0.0f;
            if (actionMasked == 1) {
                if (this.f3514D == 2) {
                    this.f3514D = 0;
                    if (motionEvent.getAction() == 1 || !isEnabled()) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    zIsChecked = isChecked();
                    if (z4) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= this.f3519I) {
                            targetCheckedState = Z0.a(this) ? xVelocity > 0.0f : xVelocity < 0.0f;
                        } else {
                            targetCheckedState = getTargetCheckedState();
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    super.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f3514D = 0;
                velocityTracker.clear();
            } else if (actionMasked == 2) {
                int i5 = this.f3514D;
                if (i5 == 1) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    float f6 = i4;
                    if (Math.abs(x - this.f3516F) > f6 || Math.abs(y - this.f3517G) > f6) {
                        this.f3514D = 2;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.f3516F = x;
                        this.f3517G = y;
                        return true;
                    }
                } else if (i5 == 2) {
                    float x4 = motionEvent.getX();
                    int thumbScrollRange = getThumbScrollRange();
                    float f7 = x4 - this.f3516F;
                    if (thumbScrollRange != 0) {
                        f3 = f7 / thumbScrollRange;
                    } else {
                        f3 = f7 > 0.0f ? 1.0f : -1.0f;
                    }
                    if (Z0.a(this)) {
                        f3 = -f3;
                    }
                    float f8 = this.f3520J;
                    float f9 = f3 + f8;
                    if (f9 >= 0.0f) {
                        f5 = f9 > 1.0f ? 1.0f : f9;
                    }
                    if (f5 != f8) {
                        this.f3516F = x4;
                        setThumbPosition(f5);
                    }
                    return true;
                }
            } else if (actionMasked == 3) {
                if (this.f3514D == 2) {
                    this.f3514D = 0;
                    if (motionEvent.getAction() == 1) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    zIsChecked = isChecked();
                    if (z4) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= this.f3519I) {
                            targetCheckedState = getTargetCheckedState();
                        } else if (Z0.a(this)) {
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                    motionEventObtain2.setAction(3);
                    super.onTouchEvent(motionEventObtain2);
                    motionEventObtain2.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f3514D = 0;
                velocityTracker.clear();
            }
        } else {
            float x5 = motionEvent.getX();
            float y3 = motionEvent.getY();
            if (isEnabled() && this.f3537k != null) {
                int thumbOffset = getThumbOffset();
                Drawable drawable = this.f3537k;
                Rect rect = this.f3536d0;
                drawable.getPadding(rect);
                int i6 = this.f3524O - i4;
                int i7 = (this.f3523N + thumbOffset) - i4;
                int i8 = this.f3522M + i7 + rect.left + rect.right + i4;
                int i9 = this.f3526Q + i4;
                if (x5 > i7 && x5 < i8 && y3 > i6 && y3 < i9) {
                    this.f3514D = 1;
                    this.f3516F = x5;
                    this.f3517G = y3;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z4) {
        super.setAllCaps(z4);
        ((V.i) getEmojiTextViewHelper().f7095b.f215l).C(z4);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z4) {
        super.setChecked(z4);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                CharSequence string = this.y;
                if (string == null) {
                    string = getResources().getString(com.mindcloudgo.go.R.string.abc_capital_on);
                }
                CharSequence charSequence = string;
                Field field = H.f249a;
                new C0021w(com.mindcloudgo.go.R.id.tag_state_description, CharSequence.class, 64, 30, 1).d(this, charSequence);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string2 = this.f3511A;
            if (string2 == null) {
                string2 = getResources().getString(com.mindcloudgo.go.R.string.abc_capital_off);
            }
            CharSequence charSequence2 = string2;
            Field field2 = H.f249a;
            new C0021w(com.mindcloudgo.go.R.id.tag_state_description, CharSequence.class, 64, 30, 1).d(this, charSequence2);
        }
        if (getWindowToken() != null) {
            Field field3 = H.f249a;
            if (isLaidOut()) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f3509e0, zIsChecked ? 1.0f : 0.0f);
                this.f3533a0 = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(250L);
                F0.a(this.f3533a0, true);
                this.f3533a0.start();
                return;
            }
        }
        ObjectAnimator objectAnimator = this.f3533a0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        setThumbPosition(zIsChecked ? 1.0f : 0.0f);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(k2.a.V(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z4) {
        ((V.i) getEmojiTextViewHelper().f7095b.f215l).E(z4);
        setTextOnInternal(this.y);
        setTextOffInternal(this.f3511A);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z4) {
        this.f3527R = z4;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((V.i) getEmojiTextViewHelper().f7095b.f215l).k(inputFilterArr));
    }

    public void setShowText(boolean z4) {
        if (this.f3513C != z4) {
            this.f3513C = z4;
            requestLayout();
            if (z4) {
                d();
            }
        }
    }

    public void setSplitTrack(boolean z4) {
        this.x = z4;
        invalidate();
    }

    public void setSwitchMinWidth(int i4) {
        this.f3546v = i4;
        requestLayout();
    }

    public void setSwitchPadding(int i4) {
        this.f3547w = i4;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.f3528S;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        CharSequence string = this.f3511A;
        if (string == null) {
            string = getResources().getString(com.mindcloudgo.go.R.string.abc_capital_off);
        }
        Field field = H.f249a;
        new C0021w(com.mindcloudgo.go.R.id.tag_state_description, CharSequence.class, 64, 30, 1).d(this, string);
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (!isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        CharSequence string = this.y;
        if (string == null) {
            string = getResources().getString(com.mindcloudgo.go.R.string.abc_capital_on);
        }
        Field field = H.f249a;
        new C0021w(com.mindcloudgo.go.R.id.tag_state_description, CharSequence.class, 64, 30, 1).d(this, string);
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f3537k;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f3537k = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f3) {
        this.f3520J = f3;
        invalidate();
    }

    public void setThumbResource(int i4) {
        setThumbDrawable(d4.a.u(getContext(), i4));
    }

    public void setThumbTextPadding(int i4) {
        this.u = i4;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f3538l = colorStateList;
        this.n = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f3539m = mode;
        this.f3540o = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f3541p;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f3541p = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i4) {
        setTrackDrawable(d4.a.u(getContext(), i4));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f3542q = colorStateList;
        this.f3544s = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f3543r = mode;
        this.f3545t = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3537k || drawable == this.f3541p;
    }
}
