package p042k;

import C1.i;
import E.H;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import java.lang.reflect.Field;
import p023f.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class Y extends ViewGroup {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7010k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7011l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7012m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7013o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7014p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f7015q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f7016r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int[] f7017s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int[] f7018t;
    public Drawable u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f7019v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f7020w;
    public int x;
    public int y;

    public Y(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f7010k = true;
        this.f7011l = -1;
        this.f7012m = 0;
        this.f7013o = 8388659;
        int[] iArr = a.f5234j;
        i iVarR = i.R(context, attributeSet, iArr, i4);
        H.c(this, context, iArr, attributeSet, (TypedArray) iVarR.f206m, i4);
        TypedArray typedArray = (TypedArray) iVarR.f206m;
        int i5 = typedArray.getInt(1, -1);
        if (i5 >= 0) {
            setOrientation(i5);
        }
        int i6 = typedArray.getInt(0, -1);
        if (i6 >= 0) {
            setGravity(i6);
        }
        boolean z4 = typedArray.getBoolean(2, true);
        if (!z4) {
            setBaselineAligned(z4);
        }
        this.f7015q = typedArray.getFloat(4, -1.0f);
        this.f7011l = typedArray.getInt(3, -1);
        this.f7016r = typedArray.getBoolean(7, false);
        setDividerDrawable(iVarR.H(5));
        this.x = typedArray.getInt(8, 0);
        this.y = typedArray.getDimensionPixelSize(6, 0);
        iVarR.V();
    }

    public final void b(Canvas canvas, int i4) {
        this.u.setBounds(getPaddingLeft() + this.y, i4, (getWidth() - getPaddingRight()) - this.y, this.f7020w + i4);
        this.u.draw(canvas);
    }

    public final void c(Canvas canvas, int i4) {
        this.u.setBounds(i4, getPaddingTop() + this.y, this.f7019v + i4, (getHeight() - getPaddingBottom()) - this.y);
        this.u.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof X;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public X generateDefaultLayoutParams() {
        int i4 = this.n;
        if (i4 == 0) {
            return new X(-2, -2);
        }
        if (i4 == 1) {
            return new X(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public X generateLayoutParams(AttributeSet attributeSet) {
        return new X(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public X generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new X(layoutParams);
    }

    public final boolean g(int i4) {
        if (i4 == 0) {
            return (this.x & 1) != 0;
        }
        if (i4 == getChildCount()) {
            return (this.x & 4) != 0;
        }
        if ((this.x & 2) != 0) {
            for (int i5 = i4 - 1; i5 >= 0; i5--) {
                if (getChildAt(i5).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public int getBaseline() {
        int i4;
        if (this.f7011l < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i5 = this.f7011l;
        if (childCount <= i5) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i5);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f7011l == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f7012m;
        if (this.n == 1 && (i4 = this.f7013o & 112) != 48) {
            if (i4 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f7014p) / 2;
            } else if (i4 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f7014p;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((X) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f7011l;
    }

    public Drawable getDividerDrawable() {
        return this.u;
    }

    public int getDividerPadding() {
        return this.y;
    }

    public int getDividerWidth() {
        return this.f7019v;
    }

    public int getGravity() {
        return this.f7013o;
    }

    public int getOrientation() {
        return this.n;
    }

    public int getShowDividers() {
        return this.x;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f7015q;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i4;
        int bottom;
        if (this.u == null) {
            return;
        }
        int i5 = 0;
        if (this.n == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i5 < virtualChildCount) {
                View childAt = getChildAt(i5);
                if (childAt != null && childAt.getVisibility() != 8 && g(i5)) {
                    b(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((X) childAt.getLayoutParams())).topMargin) - this.f7020w);
                }
                i5++;
            }
            if (g(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                if (childAt2 == null) {
                    bottom = (getHeight() - getPaddingBottom()) - this.f7020w;
                } else {
                    bottom = childAt2.getBottom() + ((LinearLayout.LayoutParams) ((X) childAt2.getLayoutParams())).bottomMargin;
                }
                b(canvas, bottom);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean zA = Z0.a(this);
        while (i5 < virtualChildCount2) {
            View childAt3 = getChildAt(i5);
            if (childAt3 != null && childAt3.getVisibility() != 8 && g(i5)) {
                X x = (X) childAt3.getLayoutParams();
                c(canvas, zA ? childAt3.getRight() + ((LinearLayout.LayoutParams) x).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) x).leftMargin) - this.f7019v);
            }
            i5++;
        }
        if (g(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                X x4 = (X) childAt4.getLayoutParams();
                if (zA) {
                    left = childAt4.getLeft() - ((LinearLayout.LayoutParams) x4).leftMargin;
                    i4 = this.f7019v;
                    right = left - i4;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) x4).rightMargin;
                }
            } else if (zA) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i4 = this.f7019v;
                right = left - i4;
            }
            c(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0157  */
    /* JADX WARN: Code duplicated, block: B:61:0x0160  */
    /* JADX WARN: Code duplicated, block: B:63:0x0164  */
    /* JADX WARN: Code duplicated, block: B:65:0x0168  */
    /* JADX WARN: Code duplicated, block: B:66:0x016c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0174  */
    /* JADX WARN: Code duplicated, block: B:70:0x0180  */
    /* JADX WARN: Code duplicated, block: B:72:0x0187  */
    /* JADX WARN: Code duplicated, block: B:73:0x018e  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a6  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int paddingLeft;
        int i8;
        int i9;
        int i10;
        int i11;
        int baseline;
        int i12;
        int i13;
        int i14;
        int measuredHeight;
        int i15;
        int paddingTop;
        int i16;
        int i17;
        int i18;
        int i19 = 8;
        char c5 = 2;
        if (this.n == 1) {
            int paddingLeft2 = getPaddingLeft();
            int i20 = i6 - i4;
            int paddingRight = i20 - getPaddingRight();
            int paddingRight2 = (i20 - paddingLeft2) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i21 = this.f7013o;
            int i22 = i21 & 112;
            int i23 = 8388615 & i21;
            if (i22 != 16) {
                paddingTop = i22 != 80 ? getPaddingTop() : ((getPaddingTop() + i7) - i5) - this.f7014p;
            } else {
                paddingTop = getPaddingTop() + (((i7 - i5) - this.f7014p) / 2);
            }
            int i24 = 0;
            while (i24 < virtualChildCount) {
                View childAt = getChildAt(i24);
                if (childAt != null && childAt.getVisibility() != i19) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    X x = (X) childAt.getLayoutParams();
                    int i25 = ((LinearLayout.LayoutParams) x).gravity;
                    if (i25 < 0) {
                        i25 = i23;
                    }
                    Field field = H.f249a;
                    int absoluteGravity = Gravity.getAbsoluteGravity(i25, getLayoutDirection()) & 7;
                    if (absoluteGravity != 1) {
                        if (absoluteGravity != 5) {
                            i18 = ((LinearLayout.LayoutParams) x).leftMargin + paddingLeft2;
                        } else {
                            i16 = paddingRight - measuredWidth;
                            i17 = ((LinearLayout.LayoutParams) x).rightMargin;
                        }
                        if (g(i24)) {
                            paddingTop += this.f7020w;
                        }
                        int i26 = paddingTop + ((LinearLayout.LayoutParams) x).topMargin;
                        childAt.layout(i18, i26, measuredWidth + i18, i26 + measuredHeight2);
                        paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) x).bottomMargin + i26;
                    } else {
                        i16 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft2 + ((LinearLayout.LayoutParams) x).leftMargin;
                        i17 = ((LinearLayout.LayoutParams) x).rightMargin;
                    }
                    i18 = i16 - i17;
                    if (g(i24)) {
                        paddingTop += this.f7020w;
                    }
                    int i27 = paddingTop + ((LinearLayout.LayoutParams) x).topMargin;
                    childAt.layout(i18, i27, measuredWidth + i18, i27 + measuredHeight2);
                    paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) x).bottomMargin + i27;
                }
                i24++;
                c5 = c5;
                i19 = 8;
            }
            return;
        }
        boolean zA = Z0.a(this);
        int paddingTop2 = getPaddingTop();
        int i28 = i7 - i5;
        int paddingBottom = i28 - getPaddingBottom();
        int paddingBottom2 = (i28 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i29 = this.f7013o;
        int i30 = 8388615 & i29;
        int i31 = i29 & 112;
        boolean z5 = this.f7010k;
        int[] iArr = this.f7017s;
        int[] iArr2 = this.f7018t;
        Field field2 = H.f249a;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i30, getLayoutDirection());
        if (absoluteGravity2 != 1) {
            paddingLeft = absoluteGravity2 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i6) - i4) - this.f7014p;
        } else {
            paddingLeft = getPaddingLeft() + (((i6 - i4) - this.f7014p) / 2);
        }
        if (zA) {
            i9 = virtualChildCount2 - 1;
            i8 = -1;
        } else {
            i8 = 1;
            i9 = 0;
        }
        int i32 = 0;
        while (i32 < virtualChildCount2) {
            int i33 = (i8 * i32) + i9;
            View childAt2 = getChildAt(i33);
            if (childAt2 == null) {
                i10 = i9;
            } else {
                i10 = i9;
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight3 = childAt2.getMeasuredHeight();
                    X x4 = (X) childAt2.getLayoutParams();
                    int i34 = paddingLeft;
                    if (z5) {
                        i11 = paddingTop2;
                        baseline = ((LinearLayout.LayoutParams) x4).height != -1 ? childAt2.getBaseline() : -1;
                        i12 = ((LinearLayout.LayoutParams) x4).gravity;
                        if (i12 < 0) {
                            i12 = i31;
                        }
                        i13 = i12 & 112;
                        if (i13 != 16) {
                            if (i13 != 48) {
                                i14 = i11 + ((LinearLayout.LayoutParams) x4).topMargin;
                                if (baseline != -1) {
                                    i14 = (iArr[1] - baseline) + i14;
                                }
                            } else if (i13 != 80) {
                                i14 = i11;
                            } else {
                                i14 = (paddingBottom - measuredHeight3) - ((LinearLayout.LayoutParams) x4).bottomMargin;
                                if (baseline != -1) {
                                    measuredHeight = iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                                }
                            }
                            if (g(i33)) {
                                i15 = i34 + this.f7019v;
                            } else {
                                i15 = i34;
                            }
                            int i35 = i15 + ((LinearLayout.LayoutParams) x4).leftMargin;
                            childAt2.layout(i35, i14, i35 + measuredWidth2, i14 + measuredHeight3);
                            paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) x4).rightMargin + i35;
                        } else {
                            i14 = ((paddingBottom2 - measuredHeight3) / 2) + i11 + ((LinearLayout.LayoutParams) x4).topMargin;
                            measuredHeight = ((LinearLayout.LayoutParams) x4).bottomMargin;
                        }
                        i14 -= measuredHeight;
                        if (g(i33)) {
                            i15 = i34 + this.f7019v;
                        } else {
                            i15 = i34;
                        }
                        int i36 = i15 + ((LinearLayout.LayoutParams) x4).leftMargin;
                        childAt2.layout(i36, i14, i36 + measuredWidth2, i14 + measuredHeight3);
                        paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) x4).rightMargin + i36;
                    } else {
                        i11 = paddingTop2;
                    }
                    i12 = ((LinearLayout.LayoutParams) x4).gravity;
                    if (i12 < 0) {
                        i12 = i31;
                    }
                    i13 = i12 & 112;
                    if (i13 != 16) {
                        if (i13 != 48) {
                            i14 = i11 + ((LinearLayout.LayoutParams) x4).topMargin;
                            if (baseline != -1) {
                                i14 = (iArr[1] - baseline) + i14;
                            }
                        } else if (i13 != 80) {
                            i14 = i11;
                        } else {
                            i14 = (paddingBottom - measuredHeight3) - ((LinearLayout.LayoutParams) x4).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight = iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                            }
                        }
                        if (g(i33)) {
                            i15 = i34 + this.f7019v;
                        } else {
                            i15 = i34;
                        }
                        int i37 = i15 + ((LinearLayout.LayoutParams) x4).leftMargin;
                        childAt2.layout(i37, i14, i37 + measuredWidth2, i14 + measuredHeight3);
                        paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) x4).rightMargin + i37;
                    } else {
                        i14 = ((paddingBottom2 - measuredHeight3) / 2) + i11 + ((LinearLayout.LayoutParams) x4).topMargin;
                        measuredHeight = ((LinearLayout.LayoutParams) x4).bottomMargin;
                    }
                    i14 -= measuredHeight;
                    if (g(i33)) {
                        i15 = i34 + this.f7019v;
                    } else {
                        i15 = i34;
                    }
                    int i38 = i15 + ((LinearLayout.LayoutParams) x4).leftMargin;
                    childAt2.layout(i38, i14, i38 + measuredWidth2, i14 + measuredHeight3);
                    paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) x4).rightMargin + i38;
                }
                i32++;
                i9 = i10;
                paddingTop2 = i11;
            }
            i11 = paddingTop2;
            i32++;
            i9 = i10;
            paddingTop2 = i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:228:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:231:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:233:0x0501  */
    /* JADX WARN: Code duplicated, block: B:235:0x0505  */
    /* JADX WARN: Code duplicated, block: B:237:0x0526  */
    /* JADX WARN: Code duplicated, block: B:243:0x0536  */
    /* JADX WARN: Code duplicated, block: B:246:0x053d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:248:0x0540  */
    /* JADX WARN: Code duplicated, block: B:250:0x0547 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x054a  */
    /* JADX WARN: Code duplicated, block: B:366:0x079c  */
    /* JADX WARN: Code duplicated, block: B:64:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0142  */
    /* JADX WARN: Code duplicated, block: B:68:0x0148 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x014b  */
    @Override // android.view.View
    public void onMeasure(int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int iMax;
        int i9;
        int baseline;
        int i10;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        boolean z4;
        boolean z5;
        X x;
        View view;
        int i14;
        int[] iArr2;
        int i15;
        int i16;
        boolean z6;
        int i17;
        int measuredHeight;
        boolean z7;
        boolean z8;
        int iMax2;
        int i18;
        int baseline2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean z9;
        int i24;
        int i25;
        int i26;
        View view2;
        boolean z10;
        Y y = this;
        int i27 = -2;
        int iMax3 = 0;
        int i28 = 1073741824;
        int i29 = 8;
        if (y.n == 1) {
            y.f7014p = 0;
            int virtualChildCount = y.getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i4);
            int mode2 = View.MeasureSpec.getMode(i5);
            int i30 = y.f7011l;
            boolean z11 = y.f7016r;
            int i31 = 0;
            int iMax4 = 0;
            int iMax5 = 0;
            boolean z12 = false;
            int i32 = 0;
            boolean z13 = false;
            boolean z14 = true;
            float f3 = 0.0f;
            int iMax6 = 0;
            while (i31 < virtualChildCount) {
                int i33 = mode;
                View childAt = y.getChildAt(i31);
                if (childAt == null) {
                    y.f7014p = y.f7014p;
                } else {
                    if (childAt.getVisibility() != i29) {
                        if (y.g(i31)) {
                            y.f7014p += y.f7020w;
                        }
                        X x4 = (X) childAt.getLayoutParams();
                        float f5 = ((LinearLayout.LayoutParams) x4).weight;
                        f3 += f5;
                        if (mode2 == i28 && ((LinearLayout.LayoutParams) x4).height == 0 && f5 > 0.0f) {
                            int i34 = y.f7014p;
                            y.f7014p = Math.max(i34, ((LinearLayout.LayoutParams) x4).topMargin + i34 + ((LinearLayout.LayoutParams) x4).bottomMargin);
                            view2 = childAt;
                            i23 = mode2;
                            i24 = i30;
                            z9 = z11;
                            i25 = i31;
                            z12 = true;
                            i26 = i33;
                        } else {
                            if (((LinearLayout.LayoutParams) x4).height != 0 || f5 <= 0.0f) {
                                i22 = Integer.MIN_VALUE;
                            } else {
                                ((LinearLayout.LayoutParams) x4).height = i27;
                                i22 = 0;
                            }
                            i23 = mode2;
                            z9 = z11;
                            i24 = i30;
                            i25 = i31;
                            i26 = i33;
                            y.measureChildWithMargins(childAt, i4, 0, i5, f3 == 0.0f ? y.f7014p : 0);
                            if (i22 != Integer.MIN_VALUE) {
                                ((LinearLayout.LayoutParams) x4).height = i22;
                            }
                            int measuredHeight2 = childAt.getMeasuredHeight();
                            int i35 = y.f7014p;
                            view2 = childAt;
                            y.f7014p = Math.max(i35, i35 + measuredHeight2 + ((LinearLayout.LayoutParams) x4).topMargin + ((LinearLayout.LayoutParams) x4).bottomMargin);
                            if (z9) {
                                iMax6 = Math.max(measuredHeight2, iMax6);
                            }
                        }
                        if (i24 >= 0 && i24 == i25 + 1) {
                            y.f7012m = y.f7014p;
                        }
                        if (i25 < i24 && ((LinearLayout.LayoutParams) x4).weight > 0.0f) {
                            throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                        }
                        if (i26 == 1073741824 || ((LinearLayout.LayoutParams) x4).width != -1) {
                            z10 = false;
                        } else {
                            z10 = true;
                            z13 = true;
                        }
                        int i36 = ((LinearLayout.LayoutParams) x4).leftMargin + ((LinearLayout.LayoutParams) x4).rightMargin;
                        int measuredWidth = view2.getMeasuredWidth() + i36;
                        iMax3 = Math.max(iMax3, measuredWidth);
                        int measuredState = view2.getMeasuredState();
                        boolean z15 = z10;
                        int iCombineMeasuredStates = View.combineMeasuredStates(i32, measuredState);
                        if (z14) {
                            i32 = iCombineMeasuredStates;
                            boolean z16 = ((LinearLayout.LayoutParams) x4).width == -1;
                            if (((LinearLayout.LayoutParams) x4).weight > 0.0f) {
                                if (!z15) {
                                    i36 = measuredWidth;
                                }
                                iMax5 = Math.max(iMax5, i36);
                            } else {
                                if (!z15) {
                                    i36 = measuredWidth;
                                }
                                iMax4 = Math.max(iMax4, i36);
                            }
                            z14 = z16;
                        } else {
                            i32 = iCombineMeasuredStates;
                        }
                        if (((LinearLayout.LayoutParams) x4).weight > 0.0f) {
                            if (!z15) {
                                i36 = measuredWidth;
                            }
                            iMax5 = Math.max(iMax5, i36);
                        } else {
                            if (!z15) {
                                i36 = measuredWidth;
                            }
                            iMax4 = Math.max(iMax4, i36);
                        }
                        z14 = z16;
                    }
                    i31 = i25 + 1;
                    i30 = i24;
                    mode = i26;
                    z11 = z9;
                    mode2 = i23;
                    i27 = -2;
                    i28 = 1073741824;
                    i29 = 8;
                }
                i23 = mode2;
                i24 = i30;
                z9 = z11;
                i25 = i31;
                i26 = i33;
                i31 = i25 + 1;
                i30 = i24;
                mode = i26;
                z11 = z9;
                mode2 = i23;
                i27 = -2;
                i28 = 1073741824;
                i29 = 8;
            }
            int i37 = mode;
            int i38 = mode2;
            boolean z17 = z11;
            int i39 = i32;
            int i40 = i5;
            if (y.f7014p > 0 && y.g(virtualChildCount)) {
                y.f7014p += y.f7020w;
            }
            if (z17 && (i38 == Integer.MIN_VALUE || i38 == 0)) {
                y.f7014p = 0;
                for (int i41 = 0; i41 < virtualChildCount; i41++) {
                    View childAt2 = y.getChildAt(i41);
                    if (childAt2 == null) {
                        y.f7014p = y.f7014p;
                    } else if (childAt2.getVisibility() != 8) {
                        X x5 = (X) childAt2.getLayoutParams();
                        int i42 = y.f7014p;
                        y.f7014p = Math.max(i42, i42 + iMax6 + ((LinearLayout.LayoutParams) x5).topMargin + ((LinearLayout.LayoutParams) x5).bottomMargin);
                    }
                }
            }
            int paddingBottom = y.getPaddingBottom() + y.getPaddingTop() + y.f7014p;
            y.f7014p = paddingBottom;
            int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, y.getSuggestedMinimumHeight()), i40, 0);
            int i43 = (iResolveSizeAndState & 16777215) - y.f7014p;
            if (z12 || (i43 != 0 && f3 > 0.0f)) {
                float f6 = y.f7015q;
                if (f6 > 0.0f) {
                    f3 = f6;
                }
                y.f7014p = 0;
                int iCombineMeasuredStates2 = i39;
                int i44 = 0;
                while (i44 < virtualChildCount) {
                    View childAt3 = y.getChildAt(i44);
                    if (childAt3.getVisibility() == 8) {
                        i44 = i44;
                    } else {
                        X x6 = (X) childAt3.getLayoutParams();
                        float f7 = ((LinearLayout.LayoutParams) x6).weight;
                        if (f7 > 0.0f) {
                            int i45 = (int) ((i43 * f7) / f3);
                            f3 -= f7;
                            i43 -= i45;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i4, y.getPaddingRight() + y.getPaddingLeft() + ((LinearLayout.LayoutParams) x6).leftMargin + ((LinearLayout.LayoutParams) x6).rightMargin, ((LinearLayout.LayoutParams) x6).width);
                            if (((LinearLayout.LayoutParams) x6).height == 0) {
                                i21 = 1073741824;
                                if (i38 == 1073741824) {
                                    if (i45 <= 0) {
                                        i45 = 0;
                                    }
                                    childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i45, 1073741824));
                                }
                                iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, childAt3.getMeasuredState() & (-256));
                            } else {
                                i21 = 1073741824;
                            }
                            int measuredHeight3 = childAt3.getMeasuredHeight() + i45;
                            if (measuredHeight3 < 0) {
                                measuredHeight3 = 0;
                            }
                            childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight3, i21));
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, childAt3.getMeasuredState() & (-256));
                        }
                        int i46 = ((LinearLayout.LayoutParams) x6).leftMargin + ((LinearLayout.LayoutParams) x6).rightMargin;
                        int measuredWidth2 = childAt3.getMeasuredWidth() + i46;
                        iMax3 = Math.max(iMax3, measuredWidth2);
                        if (i37 != 1073741824) {
                            i20 = -1;
                            if (((LinearLayout.LayoutParams) x6).width == -1) {
                                measuredWidth2 = i46;
                            }
                        } else {
                            i20 = -1;
                        }
                        iMax4 = Math.max(iMax4, measuredWidth2);
                        boolean z18 = z14 && ((LinearLayout.LayoutParams) x6).width == i20;
                        int i47 = y.f7014p;
                        y.f7014p = Math.max(i47, childAt3.getMeasuredHeight() + i47 + ((LinearLayout.LayoutParams) x6).topMargin + ((LinearLayout.LayoutParams) x6).bottomMargin);
                        z14 = z18;
                    }
                    i44++;
                }
                y.f7014p = y.getPaddingBottom() + y.getPaddingTop() + y.f7014p;
                i39 = iCombineMeasuredStates2;
            } else {
                iMax4 = Math.max(iMax4, iMax5);
                if (z17 && i38 != 1073741824) {
                    for (int i48 = 0; i48 < virtualChildCount; i48++) {
                        View childAt4 = y.getChildAt(i48);
                        if (childAt4 != null && childAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((X) childAt4.getLayoutParams())).weight > 0.0f) {
                            childAt4.measure(View.MeasureSpec.makeMeasureSpec(childAt4.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(iMax6, 1073741824));
                        }
                    }
                }
            }
            if (z14 || i37 == 1073741824) {
                iMax4 = iMax3;
            }
            y.setMeasuredDimension(View.resolveSizeAndState(Math.max(y.getPaddingRight() + y.getPaddingLeft() + iMax4, y.getSuggestedMinimumWidth()), i4, i39), iResolveSizeAndState);
            if (z13) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(y.getMeasuredWidth(), 1073741824);
                int i49 = 0;
                while (i49 < virtualChildCount) {
                    View childAt5 = y.getChildAt(i49);
                    if (childAt5.getVisibility() != 8) {
                        X x7 = (X) childAt5.getLayoutParams();
                        if (((LinearLayout.LayoutParams) x7).width == -1) {
                            int i50 = ((LinearLayout.LayoutParams) x7).height;
                            ((LinearLayout.LayoutParams) x7).height = childAt5.getMeasuredHeight();
                            y.measureChildWithMargins(childAt5, iMakeMeasureSpec, 0, i40, 0);
                            ((LinearLayout.LayoutParams) x7).height = i50;
                        }
                    }
                    i49++;
                    i40 = i5;
                }
                return;
            }
            return;
        }
        int i51 = i4;
        y.f7014p = 0;
        int virtualChildCount2 = y.getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i51);
        int mode4 = View.MeasureSpec.getMode(i5);
        if (y.f7017s == null || y.f7018t == null) {
            y.f7017s = new int[4];
            y.f7018t = new int[4];
        }
        int[] iArr3 = y.f7017s;
        int[] iArr4 = y.f7018t;
        iArr3[3] = -1;
        char c5 = 2;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        iArr4[3] = -1;
        iArr4[2] = -1;
        iArr4[1] = -1;
        iArr4[0] = -1;
        boolean z19 = y.f7010k;
        boolean z20 = y.f7016r;
        boolean z21 = mode3 == 1073741824;
        float f8 = 0.0f;
        boolean z22 = true;
        int i52 = 0;
        int i53 = 0;
        int i54 = 0;
        int iMax7 = 0;
        int iMax8 = 0;
        int iCombineMeasuredStates3 = 0;
        boolean z23 = false;
        boolean z24 = false;
        while (i52 < virtualChildCount2) {
            char c6 = c5;
            View childAt6 = y.getChildAt(i52);
            if (childAt6 == null) {
                y.f7014p = y.f7014p;
                i13 = i52;
                i18 = i54;
                iArr2 = iArr3;
                iArr = iArr4;
                z4 = z19;
                z5 = z20;
            } else {
                int i55 = i53;
                if (childAt6.getVisibility() == 8) {
                    i51 = i4;
                    i13 = i52;
                    i18 = i54;
                    iArr = iArr4;
                    z4 = z19;
                    z5 = z20;
                    i53 = i55;
                    iArr2 = iArr3;
                } else {
                    if (y.g(i52)) {
                        y.f7014p += y.f7019v;
                    }
                    X x8 = (X) childAt6.getLayoutParams();
                    float f9 = ((LinearLayout.LayoutParams) x8).weight;
                    f8 += f9;
                    int i56 = i52;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) x8).width == 0 && f9 > 0.0f) {
                        if (z21) {
                            y.f7014p = ((LinearLayout.LayoutParams) x8).leftMargin + ((LinearLayout.LayoutParams) x8).rightMargin + y.f7014p;
                        } else {
                            int i57 = y.f7014p;
                            y.f7014p = Math.max(i57, ((LinearLayout.LayoutParams) x8).leftMargin + i57 + ((LinearLayout.LayoutParams) x8).rightMargin);
                        }
                        if (z19) {
                            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt6.measure(iMakeMeasureSpec2, iMakeMeasureSpec2);
                            view = childAt6;
                            z4 = z19;
                            z5 = z20;
                            i14 = i55;
                            i13 = i56;
                            x = x8;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i51 = i4;
                            i15 = i54;
                            i12 = iMax7;
                        } else {
                            view = childAt6;
                            z4 = z19;
                            z5 = z20;
                            z24 = true;
                            i14 = i55;
                            i13 = i56;
                            i16 = 1073741824;
                            x = x8;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i51 = i4;
                            i15 = i54;
                            i12 = iMax7;
                        }
                        if (mode4 == i16 && ((LinearLayout.LayoutParams) x).height == -1) {
                            z6 = true;
                            z23 = true;
                        } else {
                            z6 = false;
                        }
                        i17 = ((LinearLayout.LayoutParams) x).topMargin + ((LinearLayout.LayoutParams) x).bottomMargin;
                        measuredHeight = view.getMeasuredHeight() + i17;
                        iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, view.getMeasuredState());
                        if (z4) {
                            baseline2 = view.getBaseline();
                            z7 = z6;
                            if (baseline2 != -1) {
                                i19 = ((LinearLayout.LayoutParams) x).gravity;
                                if (i19 < 0) {
                                    i19 = y.f7013o;
                                }
                                int i58 = (((i19 & 112) >> 4) & (-2)) >> 1;
                                iArr2[i58] = Math.max(iArr2[i58], baseline2);
                                iArr[i58] = Math.max(iArr[i58], measuredHeight - baseline2);
                            }
                        } else {
                            z7 = z6;
                        }
                        int iMax9 = Math.max(i14, measuredHeight);
                        if (z22 || ((LinearLayout.LayoutParams) x).height != -1) {
                            z8 = false;
                        } else {
                            z8 = true;
                        }
                        if (((LinearLayout.LayoutParams) x).weight > 0.0f) {
                            if (!z7) {
                                i17 = measuredHeight;
                            }
                            iMax7 = Math.max(i12, i17);
                            iMax2 = i15;
                        } else {
                            if (!z7) {
                                i17 = measuredHeight;
                            }
                            iMax2 = Math.max(i15, i17);
                            iMax7 = i12;
                        }
                        int i59 = iMax2;
                        i53 = iMax9;
                        i18 = i59;
                        z22 = z8;
                    } else {
                        if (((LinearLayout.LayoutParams) x8).width != 0 || f9 <= 0.0f) {
                            i11 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) x8).width = -2;
                            i11 = 0;
                        }
                        iArr = iArr4;
                        i12 = iMax7;
                        i13 = i56;
                        z4 = z19;
                        z5 = z20;
                        int i60 = i11;
                        x = x8;
                        view = childAt6;
                        i14 = i55;
                        i51 = i4;
                        iArr2 = iArr3;
                        i15 = i54;
                        y.measureChildWithMargins(view, i51, f8 == 0.0f ? y.f7014p : 0, i5, 0);
                        if (i60 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) x).width = i60;
                        }
                        int measuredWidth3 = view.getMeasuredWidth();
                        if (z21) {
                            y.f7014p = ((LinearLayout.LayoutParams) x).leftMargin + measuredWidth3 + ((LinearLayout.LayoutParams) x).rightMargin + y.f7014p;
                        } else {
                            int i61 = y.f7014p;
                            y.f7014p = Math.max(i61, i61 + measuredWidth3 + ((LinearLayout.LayoutParams) x).leftMargin + ((LinearLayout.LayoutParams) x).rightMargin);
                        }
                        if (z5) {
                            iMax8 = Math.max(measuredWidth3, iMax8);
                        }
                    }
                    i16 = 1073741824;
                    if (mode4 == i16) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    i17 = ((LinearLayout.LayoutParams) x).topMargin + ((LinearLayout.LayoutParams) x).bottomMargin;
                    measuredHeight = view.getMeasuredHeight() + i17;
                    iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, view.getMeasuredState());
                    if (z4) {
                        baseline2 = view.getBaseline();
                        z7 = z6;
                        if (baseline2 != -1) {
                            i19 = ((LinearLayout.LayoutParams) x).gravity;
                            if (i19 < 0) {
                                i19 = y.f7013o;
                            }
                            int i510 = (((i19 & 112) >> 4) & (-2)) >> 1;
                            iArr2[i510] = Math.max(iArr2[i510], baseline2);
                            iArr[i510] = Math.max(iArr[i510], measuredHeight - baseline2);
                        }
                    } else {
                        z7 = z6;
                    }
                    int iMax10 = Math.max(i14, measuredHeight);
                    if (z22) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (((LinearLayout.LayoutParams) x).weight > 0.0f) {
                        if (!z7) {
                            i17 = measuredHeight;
                        }
                        iMax7 = Math.max(i12, i17);
                        iMax2 = i15;
                    } else {
                        if (!z7) {
                            i17 = measuredHeight;
                        }
                        iMax2 = Math.max(i15, i17);
                        iMax7 = i12;
                    }
                    int i511 = iMax2;
                    i53 = iMax10;
                    i18 = i511;
                    z22 = z8;
                }
            }
            i54 = i18;
            i52 = i13 + 1;
            c5 = c6;
            iArr3 = iArr2;
            iArr4 = iArr;
            z19 = z4;
            z20 = z5;
        }
        int[] iArr5 = iArr3;
        int[] iArr6 = iArr4;
        char c7 = c5;
        boolean z25 = z19;
        boolean z26 = z20;
        int i62 = i53;
        int i63 = i54;
        int i64 = iMax7;
        if (y.f7014p > 0 && y.g(virtualChildCount2)) {
            y.f7014p += y.f7019v;
        }
        int i65 = iArr5[1];
        int iMax11 = (i65 == -1 && iArr5[0] == -1 && iArr5[c7] == -1 && iArr5[3] == -1) ? i62 : Math.max(i62, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[c7]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i65, iArr5[c7]))));
        if (z26 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
            y.f7014p = 0;
            for (int i66 = 0; i66 < virtualChildCount2; i66++) {
                View childAt7 = y.getChildAt(i66);
                if (childAt7 == null) {
                    y.f7014p = y.f7014p;
                } else if (childAt7.getVisibility() != 8) {
                    X x9 = (X) childAt7.getLayoutParams();
                    if (z21) {
                        y.f7014p = ((LinearLayout.LayoutParams) x9).leftMargin + iMax8 + ((LinearLayout.LayoutParams) x9).rightMargin + y.f7014p;
                    } else {
                        int i67 = y.f7014p;
                        y.f7014p = Math.max(i67, i67 + iMax8 + ((LinearLayout.LayoutParams) x9).leftMargin + ((LinearLayout.LayoutParams) x9).rightMargin);
                    }
                }
            }
        }
        int paddingRight = y.getPaddingRight() + y.getPaddingLeft() + y.f7014p;
        y.f7014p = paddingRight;
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, y.getSuggestedMinimumWidth()), i51, 0);
        int i68 = (iResolveSizeAndState2 & 16777215) - y.f7014p;
        if (z24 || (i68 != 0 && f8 > 0.0f)) {
            float f10 = y.f7015q;
            if (f10 > 0.0f) {
                f8 = f10;
            }
            iArr5[3] = -1;
            iArr5[c7] = -1;
            iArr5[1] = -1;
            iArr5[0] = -1;
            iArr6[3] = -1;
            iArr6[c7] = -1;
            iArr6[1] = -1;
            iArr6[0] = -1;
            y.f7014p = 0;
            iMax11 = -1;
            int i69 = 0;
            while (i69 < virtualChildCount2) {
                View childAt8 = y.getChildAt(i69);
                if (childAt8 == null || childAt8.getVisibility() == 8) {
                    iResolveSizeAndState2 = iResolveSizeAndState2;
                } else {
                    X x10 = (X) childAt8.getLayoutParams();
                    float f11 = ((LinearLayout.LayoutParams) x10).weight;
                    if (f11 > 0.0f) {
                        int i70 = (int) ((i68 * f11) / f8);
                        f8 -= f11;
                        i68 -= i70;
                        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i5, y.getPaddingBottom() + y.getPaddingTop() + ((LinearLayout.LayoutParams) x10).topMargin + ((LinearLayout.LayoutParams) x10).bottomMargin, ((LinearLayout.LayoutParams) x10).height);
                        if (((LinearLayout.LayoutParams) x10).width == 0) {
                            i10 = 1073741824;
                            if (mode3 == 1073741824) {
                                if (i70 <= 0) {
                                    i70 = 0;
                                }
                                childAt8.measure(View.MeasureSpec.makeMeasureSpec(i70, 1073741824), childMeasureSpec2);
                            }
                            iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, childAt8.getMeasuredState() & (-16777216));
                        } else {
                            i10 = 1073741824;
                        }
                        int measuredWidth4 = childAt8.getMeasuredWidth() + i70;
                        if (measuredWidth4 < 0) {
                            measuredWidth4 = 0;
                        }
                        childAt8.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i10), childMeasureSpec2);
                        iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, childAt8.getMeasuredState() & (-16777216));
                    }
                    if (z21) {
                        y.f7014p = childAt8.getMeasuredWidth() + ((LinearLayout.LayoutParams) x10).leftMargin + ((LinearLayout.LayoutParams) x10).rightMargin + y.f7014p;
                    } else {
                        int i71 = y.f7014p;
                        y.f7014p = Math.max(i71, childAt8.getMeasuredWidth() + i71 + ((LinearLayout.LayoutParams) x10).leftMargin + ((LinearLayout.LayoutParams) x10).rightMargin);
                    }
                    boolean z27 = mode4 != 1073741824 && ((LinearLayout.LayoutParams) x10).height == -1;
                    int i72 = ((LinearLayout.LayoutParams) x10).topMargin + ((LinearLayout.LayoutParams) x10).bottomMargin;
                    int measuredHeight4 = childAt8.getMeasuredHeight() + i72;
                    iMax11 = Math.max(iMax11, measuredHeight4);
                    if (!z27) {
                        i72 = measuredHeight4;
                    }
                    int iMax12 = Math.max(i63, i72);
                    if (z22) {
                        i9 = -1;
                        boolean z28 = ((LinearLayout.LayoutParams) x10).height == -1;
                        if (!z25 && (baseline = childAt8.getBaseline()) != i9) {
                            int i73 = ((LinearLayout.LayoutParams) x10).gravity;
                            if (i73 < 0) {
                                i73 = y.f7013o;
                            }
                            int i74 = (((i73 & 112) >> 4) & (-2)) >> 1;
                            iArr5[i74] = Math.max(iArr5[i74], baseline);
                            iArr6[i74] = Math.max(iArr6[i74], measuredHeight4 - baseline);
                        }
                        z22 = z28;
                        i63 = iMax12;
                    } else {
                        i9 = -1;
                    }
                    if (!z25) {
                    }
                    z22 = z28;
                    i63 = iMax12;
                }
                i69++;
                iResolveSizeAndState2 = iResolveSizeAndState2;
            }
            i6 = iResolveSizeAndState2;
            i7 = -16777216;
            y.f7014p = y.getPaddingRight() + y.getPaddingLeft() + y.f7014p;
            int i75 = iArr5[1];
            if (i75 == -1 && iArr5[0] == -1 && iArr5[c7] == -1 && iArr5[3] == -1) {
                i8 = 0;
            } else {
                i8 = 0;
                iMax11 = Math.max(iMax11, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[c7]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i75, iArr5[c7]))));
            }
            iMax = i63;
        } else {
            iMax = Math.max(i63, i64);
            if (z26 && mode3 != 1073741824) {
                for (int i76 = 0; i76 < virtualChildCount2; i76++) {
                    View childAt9 = y.getChildAt(i76);
                    if (childAt9 != null && childAt9.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((X) childAt9.getLayoutParams())).weight > 0.0f) {
                        childAt9.measure(View.MeasureSpec.makeMeasureSpec(iMax8, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt9.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i6 = iResolveSizeAndState2;
            i7 = -16777216;
            i8 = 0;
        }
        if (!z22 && mode4 != 1073741824) {
            iMax11 = iMax;
        }
        y.setMeasuredDimension(i6 | (iCombineMeasuredStates3 & i7), View.resolveSizeAndState(Math.max(y.getPaddingBottom() + y.getPaddingTop() + iMax11, y.getSuggestedMinimumHeight()), i5, iCombineMeasuredStates3 << 16));
        if (z23) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(y.getMeasuredHeight(), 1073741824);
            int i77 = i8;
            while (i77 < virtualChildCount2) {
                View childAt10 = y.getChildAt(i77);
                if (childAt10.getVisibility() != 8) {
                    X x11 = (X) childAt10.getLayoutParams();
                    if (((LinearLayout.LayoutParams) x11).height == -1) {
                        int i78 = ((LinearLayout.LayoutParams) x11).width;
                        ((LinearLayout.LayoutParams) x11).width = childAt10.getMeasuredWidth();
                        y.measureChildWithMargins(childAt10, i51, 0, iMakeMeasureSpec3, 0);
                        ((LinearLayout.LayoutParams) x11).width = i78;
                    }
                }
                i77++;
                y = this;
                i51 = i4;
            }
        }
    }

    public void setBaselineAligned(boolean z4) {
        this.f7010k = z4;
    }

    public void setBaselineAlignedChildIndex(int i4) {
        if (i4 >= 0 && i4 < getChildCount()) {
            this.f7011l = i4;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.u) {
            return;
        }
        this.u = drawable;
        if (drawable != null) {
            this.f7019v = drawable.getIntrinsicWidth();
            this.f7020w = drawable.getIntrinsicHeight();
        } else {
            this.f7019v = 0;
            this.f7020w = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i4) {
        this.y = i4;
    }

    public void setGravity(int i4) {
        if (this.f7013o != i4) {
            if ((8388615 & i4) == 0) {
                i4 |= 8388611;
            }
            if ((i4 & 112) == 0) {
                i4 |= 48;
            }
            this.f7013o = i4;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i4) {
        int i5 = i4 & 8388615;
        int i6 = this.f7013o;
        if ((8388615 & i6) != i5) {
            this.f7013o = i5 | ((-8388616) & i6);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z4) {
        this.f7016r = z4;
    }

    public void setOrientation(int i4) {
        if (this.n != i4) {
            this.n = i4;
            requestLayout();
        }
    }

    public void setShowDividers(int i4) {
        if (i4 != this.x) {
            requestLayout();
        }
        this.x = i4;
    }

    public void setVerticalGravity(int i4) {
        int i5 = i4 & 112;
        int i6 = this.f7013o;
        if ((i6 & 112) != i5) {
            this.f7013o = i5 | (i6 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f3) {
        this.f7015q = Math.max(0.0f, f3);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
