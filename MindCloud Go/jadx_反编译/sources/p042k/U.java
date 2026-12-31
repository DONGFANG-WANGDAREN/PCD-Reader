package p042k;

import B.b;
import H.c;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.mindcloudgo.go.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public abstract class U extends ListView {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Rect f6979k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6980l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6981m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6982o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f6983p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public S f6984q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f6985r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f6986s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f6987t;
    public c u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public b f6988v;

    public U(Context context, boolean z4) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f6979k = new Rect();
        this.f6980l = 0;
        this.f6981m = 0;
        this.n = 0;
        this.f6982o = 0;
        this.f6986s = z4;
        setCacheColorHint(0);
    }

    public final int a(int i4, int i5) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i6 = 0;
        View view = null;
        for (int i7 = 0; i7 < count; i7++) {
            int itemViewType = adapter.getItemViewType(i7);
            if (itemViewType != i6) {
                view = null;
                i6 = itemViewType;
            }
            view = adapter.getView(i7, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i8 = layoutParams.height;
            view.measure(i4, i8 > 0 ? View.MeasureSpec.makeMeasureSpec(i8, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i7 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i5) {
                return i5;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x014f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0164  */
    /* JADX WARN: Code duplicated, block: B:86:0x0169  */
    /* JADX WARN: Code duplicated, block: B:88:0x016d  */
    /* JADX WARN: Code duplicated, block: B:90:0x017f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0183  */
    /* JADX WARN: Code duplicated, block: B:94:0x0187  */
    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    public final boolean b(int i4, MotionEvent motionEvent) {
        boolean z4;
        boolean zA;
        View childAt;
        View childAt2;
        c cVar;
        int actionMasked = motionEvent.getActionMasked();
        boolean z5 = true;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z4 = true;
            } else if (actionMasked != 3) {
                z4 = true;
                z5 = false;
            } else {
                z5 = false;
                z4 = false;
            }
            if (z4 || z5) {
                this.f6987t = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f6983p - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            if (z4) {
                if (this.u == null) {
                    this.u = new c(this);
                }
                c cVar2 = this.u;
                boolean z6 = cVar2.f521z;
                cVar2.f521z = true;
                cVar2.onTouch(this, motionEvent);
            } else {
                cVar = this.u;
                if (cVar != null) {
                    if (cVar.f521z) {
                        cVar.d();
                    }
                    cVar.f521z = false;
                }
            }
            return z4;
        }
        z4 = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i4);
        if (iFindPointerIndex < 0) {
            z5 = false;
            z4 = false;
        } else {
            int x = (int) motionEvent.getX(iFindPointerIndex);
            int y = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x, y);
            if (iPointToPosition != -1) {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f3 = x;
                float f5 = y;
                this.f6987t = true;
                O.a(this, f3, f5);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i5 = this.f6983p;
                if (i5 != -1 && (childAt = getChildAt(i5 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f6983p = iPointToPosition;
                O.a(childAt3, f3 - childAt3.getLeft(), f5 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z7 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z7) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f6979k;
                rect.set(left, top, right, bottom);
                rect.left -= this.f6980l;
                rect.top -= this.f6981m;
                rect.right += this.n;
                rect.bottom += this.f6982o;
                if (A.c.a()) {
                    zA = Q.a(this);
                } else {
                    Field field = T.f6978a;
                    if (field != null) {
                        try {
                            zA = field.getBoolean(this);
                        } catch (IllegalAccessException e5) {
                            e5.printStackTrace();
                            zA = false;
                        }
                    } else {
                        zA = false;
                    }
                }
                if (childAt3.isEnabled() != zA) {
                    boolean z8 = !zA;
                    if (A.c.a()) {
                        Q.b(this, z8);
                    } else {
                        Field field2 = T.f6978a;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z8));
                            } catch (IllegalAccessException e6) {
                                e6.printStackTrace();
                            }
                        }
                    }
                    if (iPointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z7) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    selector.setHotspot(fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    selector2.setHotspot(f3, f5);
                }
                S s4 = this.f6984q;
                if (s4 != null) {
                    s4.f6966l = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z5 = false;
                z4 = true;
            }
        }
        if (z4) {
            this.f6987t = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f6983p - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.f6987t = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f6983p - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        if (z4) {
            if (this.u == null) {
                this.u = new c(this);
            }
            c cVar3 = this.u;
            boolean z9 = cVar3.f521z;
            cVar3.f521z = true;
            cVar3.onTouch(this, motionEvent);
        } else {
            cVar = this.u;
            if (cVar != null) {
                if (cVar.f521z) {
                    cVar.d();
                }
                cVar.f521z = false;
            }
        }
        return z4;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f6979k;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f6988v != null) {
            return;
        }
        super.drawableStateChanged();
        S s4 = this.f6984q;
        if (s4 != null) {
            s4.f6966l = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.f6987t && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f6986s || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f6986s || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f6986s || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f6986s && this.f6985r) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f6988v = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f6988v == null) {
            b bVar = new b(8, this);
            this.f6988v = bVar;
            post(bVar);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i4 < 30 || !P.d) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    try {
                        P.f6959a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                        P.f6960b.invoke(this, Integer.valueOf(iPointToPosition));
                        P.f6961c.invoke(this, Integer.valueOf(iPointToPosition));
                    } catch (IllegalAccessException e5) {
                        e5.printStackTrace();
                    } catch (InvocationTargetException e6) {
                        e6.printStackTrace();
                    }
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.f6987t && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f6983p = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        b bVar = this.f6988v;
        if (bVar != null) {
            U u = (U) bVar.f73l;
            u.f6988v = null;
            u.removeCallbacks(bVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z4) {
        this.f6985r = z4;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        S s4 = null;
        if (drawable != null) {
            S s5 = new S();
            Drawable drawable2 = s5.f6965k;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            s5.f6965k = drawable;
            drawable.setCallback(s5);
            s5.f6966l = true;
            s4 = s5;
        }
        this.f6984q = s4;
        super.setSelector(s4);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f6980l = rect.left;
        this.f6981m = rect.top;
        this.n = rect.right;
        this.f6982o = rect.bottom;
    }
}
