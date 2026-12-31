package androidx.appcompat.widget;

import C1.i;
import E.C0008i;
import E.H;
import S.g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.mindcloudgo.go.R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import p038j.j;
import p042k.B;
import p042k.C0239f;
import p042k.C0245i;
import p042k.C0259p;
import p042k.C0260p0;
import p042k.C0261q;
import p042k.K;
import p042k.K0;
import p042k.L0;
import p042k.M0;
import p042k.N0;
import p042k.O0;
import p042k.P0;
import p042k.Q0;
import p042k.R0;
import p042k.S0;
import p042k.Z0;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f3549A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f3550B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f3551C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public C0260p0 f3552D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f3553E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f3554F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final int f3555G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public CharSequence f3556H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public CharSequence f3557I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public ColorStateList f3558J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public ColorStateList f3559K;
    public boolean L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f3560M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final ArrayList f3561N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final ArrayList f3562O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final int[] f3563P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final C0008i f3564Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public ArrayList f3565R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final L0 f3566S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public S0 f3567T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public O0 f3568U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f3569V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public OnBackInvokedCallback f3570W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public OnBackInvokedDispatcher f3571a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f3572b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final B.b f3573c0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ActionMenuView f3574k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public B f3575l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public B f3576m;
    public C0259p n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C0261q f3577o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Drawable f3578p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final CharSequence f3579q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0259p f3580r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public View f3581s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Context f3582t;
    public int u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f3583v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f3584w;
    public final int x;
    public final int y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f3585z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.f3555G = 8388627;
        this.f3561N = new ArrayList();
        this.f3562O = new ArrayList();
        this.f3563P = new int[2];
        this.f3564Q = new C0008i(new K0(this, 1));
        this.f3565R = new ArrayList();
        this.f3566S = new L0(this);
        this.f3573c0 = new B.b(9, this);
        Context context2 = getContext();
        int[] iArr = p023f.a.f5243t;
        i iVarR = i.R(context2, attributeSet, iArr, R.attr.toolbarStyle);
        H.c(this, context, iArr, attributeSet, (TypedArray) iVarR.f206m, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) iVarR.f206m;
        this.f3583v = typedArray.getResourceId(28, 0);
        this.f3584w = typedArray.getResourceId(19, 0);
        this.f3555G = typedArray.getInteger(0, 8388627);
        this.x = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f3551C = dimensionPixelOffset;
        this.f3550B = dimensionPixelOffset;
        this.f3549A = dimensionPixelOffset;
        this.f3585z = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f3585z = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f3549A = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f3550B = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f3551C = dimensionPixelOffset5;
        }
        this.y = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        C0260p0 c0260p0 = this.f3552D;
        c0260p0.f7104h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            c0260p0.f7102e = dimensionPixelSize;
            c0260p0.f7099a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            c0260p0.f7103f = dimensionPixelSize2;
            c0260p0.f7100b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            c0260p0.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f3553E = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f3554F = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f3578p = iVarR.H(4);
        this.f3579q = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f3582t = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableH = iVarR.H(16);
        if (drawableH != null) {
            setNavigationIcon(drawableH);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableH2 = iVarR.H(11);
        if (drawableH2 != null) {
            setLogo(drawableH2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(iVarR.F(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(iVarR.F(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        iVarR.V();
    }

    public static P0 g() {
        P0 p2 = new P0(-2, -2);
        p2.f6963b = 0;
        p2.f6962a = 8388627;
        return p2;
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i4 = 0; i4 < menu.size(); i4++) {
            arrayList.add(menu.getItem(i4));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new p034i.d(getContext());
    }

    public static P0 h(ViewGroup.LayoutParams layoutParams) {
        boolean z4 = layoutParams instanceof P0;
        if (z4) {
            P0 p2 = (P0) layoutParams;
            P0 p4 = new P0(p2);
            p4.f6963b = 0;
            p4.f6963b = p2.f6963b;
            return p4;
        }
        if (z4) {
            P0 p5 = new P0((P0) layoutParams);
            p5.f6963b = 0;
            return p5;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            P0 p6 = new P0(layoutParams);
            p6.f6963b = 0;
            return p6;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        P0 p7 = new P0(marginLayoutParams);
        p7.f6963b = 0;
        ((ViewGroup.MarginLayoutParams) p7).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) p7).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) p7).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) p7).bottomMargin = marginLayoutParams.bottomMargin;
        return p7;
    }

    public static int j(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i4, ArrayList arrayList) {
        Field field = H.f249a;
        boolean z4 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, getLayoutDirection());
        arrayList.clear();
        if (!z4) {
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                P0 p2 = (P0) childAt.getLayoutParams();
                if (p2.f6963b == 0 && r(childAt)) {
                    int i6 = p2.f6962a;
                    Field field2 = H.f249a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i6, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i7 = childCount - 1; i7 >= 0; i7--) {
            View childAt2 = getChildAt(i7);
            P0 p4 = (P0) childAt2.getLayoutParams();
            if (p4.f6963b == 0 && r(childAt2)) {
                int i8 = p4.f6962a;
                Field field3 = H.f249a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i8, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z4) {
        P0 p0H;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            p0H = g();
        } else {
            p0H = !checkLayoutParams(layoutParams) ? h(layoutParams) : (P0) layoutParams;
        }
        p0H.f6963b = 1;
        if (!z4 || this.f3581s == null) {
            addView(view, p0H);
        } else {
            view.setLayoutParams(p0H);
            this.f3562O.add(view);
        }
    }

    public final void c() {
        if (this.f3580r == null) {
            C0259p c0259p = new C0259p(getContext());
            this.f3580r = c0259p;
            c0259p.setImageDrawable(this.f3578p);
            this.f3580r.setContentDescription(this.f3579q);
            P0 p0G = g();
            p0G.f6962a = (this.x & 112) | 8388611;
            p0G.f6963b = 2;
            this.f3580r.setLayoutParams(p0G);
            this.f3580r.setOnClickListener(new M0(this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof P0);
    }

    public final void d() {
        if (this.f3552D == null) {
            C0260p0 c0260p0 = new C0260p0();
            c0260p0.f7099a = 0;
            c0260p0.f7100b = 0;
            c0260p0.f7101c = Integer.MIN_VALUE;
            c0260p0.d = Integer.MIN_VALUE;
            c0260p0.f7102e = 0;
            c0260p0.f7103f = 0;
            c0260p0.g = false;
            c0260p0.f7104h = false;
            this.f3552D = c0260p0;
        }
    }

    public final void e() {
        if (this.f3574k == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f3574k = actionMenuView;
            actionMenuView.setPopupTheme(this.u);
            this.f3574k.setOnMenuItemClickListener(this.f3566S);
            ActionMenuView actionMenuView2 = this.f3574k;
            L0 l3 = new L0(this);
            actionMenuView2.getClass();
            actionMenuView2.f3448D = l3;
            P0 p0G = g();
            p0G.f6962a = (this.x & 112) | 8388613;
            this.f3574k.setLayoutParams(p0G);
            b(this.f3574k, false);
        }
        ActionMenuView actionMenuView3 = this.f3574k;
        if (actionMenuView3.f3454z == null) {
            p038j.i iVar = (p038j.i) actionMenuView3.getMenu();
            if (this.f3568U == null) {
                this.f3568U = new O0(this);
            }
            this.f3574k.setExpandedActionViewsExclusive(true);
            iVar.b(this.f3568U, this.f3582t);
            s();
        }
    }

    public final void f() {
        if (this.n == null) {
            this.n = new C0259p(getContext());
            P0 p0G = g();
            p0G.f6962a = (this.x & 112) | 8388611;
            this.n.setLayoutParams(p0G);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return g();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return h(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C0259p c0259p = this.f3580r;
        if (c0259p != null) {
            return c0259p.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C0259p c0259p = this.f3580r;
        if (c0259p != null) {
            return c0259p.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C0260p0 c0260p0 = this.f3552D;
        if (c0260p0 != null) {
            return c0260p0.g ? c0260p0.f7099a : c0260p0.f7100b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i4 = this.f3554F;
        return i4 != Integer.MIN_VALUE ? i4 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C0260p0 c0260p0 = this.f3552D;
        if (c0260p0 != null) {
            return c0260p0.f7099a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        C0260p0 c0260p0 = this.f3552D;
        if (c0260p0 != null) {
            return c0260p0.f7100b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        C0260p0 c0260p0 = this.f3552D;
        if (c0260p0 != null) {
            return c0260p0.g ? c0260p0.f7100b : c0260p0.f7099a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i4 = this.f3553E;
        return i4 != Integer.MIN_VALUE ? i4 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        p038j.i iVar;
        ActionMenuView actionMenuView = this.f3574k;
        return (actionMenuView == null || (iVar = actionMenuView.f3454z) == null || !iVar.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f3554F, 0));
    }

    public int getCurrentContentInsetLeft() {
        Field field = H.f249a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        Field field = H.f249a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f3553E, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        C0261q c0261q = this.f3577o;
        if (c0261q != null) {
            return c0261q.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        C0261q c0261q = this.f3577o;
        if (c0261q != null) {
            return c0261q.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f3574k.getMenu();
    }

    public View getNavButtonView() {
        return this.n;
    }

    public CharSequence getNavigationContentDescription() {
        C0259p c0259p = this.n;
        if (c0259p != null) {
            return c0259p.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C0259p c0259p = this.n;
        if (c0259p != null) {
            return c0259p.getDrawable();
        }
        return null;
    }

    public C0245i getOuterActionMenuPresenter() {
        return null;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f3574k.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f3582t;
    }

    public int getPopupTheme() {
        return this.u;
    }

    public CharSequence getSubtitle() {
        return this.f3557I;
    }

    public final TextView getSubtitleTextView() {
        return this.f3576m;
    }

    public CharSequence getTitle() {
        return this.f3556H;
    }

    public int getTitleMarginBottom() {
        return this.f3551C;
    }

    public int getTitleMarginEnd() {
        return this.f3549A;
    }

    public int getTitleMarginStart() {
        return this.f3585z;
    }

    public int getTitleMarginTop() {
        return this.f3550B;
    }

    public final TextView getTitleTextView() {
        return this.f3575l;
    }

    public K getWrapper() {
        Drawable drawable;
        if (this.f3567T == null) {
            S0 s4 = new S0();
            s4.f6976l = 0;
            s4.f6967a = this;
            s4.f6972h = getTitle();
            s4.f6973i = getSubtitle();
            s4.g = s4.f6972h != null;
            s4.f6971f = getNavigationIcon();
            i iVarR = i.R(getContext(), null, p023f.a.f5227a, R.attr.actionBarStyle);
            TypedArray typedArray = (TypedArray) iVarR.f206m;
            s4.f6977m = iVarR.H(15);
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                s4.g = true;
                Toolbar toolbar = s4.f6967a;
                s4.f6972h = text;
                if ((s4.f6968b & 8) != 0) {
                    toolbar.setTitle(text);
                    if (s4.g) {
                        H.e(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                s4.f6973i = text2;
                if ((s4.f6968b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable drawableH = iVarR.H(20);
            if (drawableH != null) {
                s4.f6970e = drawableH;
                s4.c();
            }
            Drawable drawableH2 = iVarR.H(17);
            if (drawableH2 != null) {
                s4.d = drawableH2;
                s4.c();
            }
            if (s4.f6971f == null && (drawable = s4.f6977m) != null) {
                s4.f6971f = drawable;
                Toolbar toolbar2 = s4.f6967a;
                if ((s4.f6968b & 4) != 0) {
                    toolbar2.setNavigationIcon(drawable);
                } else {
                    toolbar2.setNavigationIcon((Drawable) null);
                }
            }
            s4.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = s4.f6969c;
                if (view != null && (s4.f6968b & 16) != 0) {
                    removeView(view);
                }
                s4.f6969c = viewInflate;
                if (viewInflate != null && (s4.f6968b & 16) != 0) {
                    addView(viewInflate);
                }
                s4.a(s4.f6968b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.f3552D.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.f3583v = resourceId2;
                B b5 = this.f3575l;
                if (b5 != null) {
                    b5.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.f3584w = resourceId3;
                B b6 = this.f3576m;
                if (b6 != null) {
                    b6.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            iVarR.V();
            if (R.string.abc_action_bar_up_description != s4.f6976l) {
                s4.f6976l = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i4 = s4.f6976l;
                    s4.f6974j = i4 != 0 ? getContext().getString(i4) : null;
                    s4.b();
                }
            }
            s4.f6974j = getNavigationContentDescription();
            setNavigationOnClickListener(new M0(s4));
            this.f3567T = s4;
        }
        return this.f3567T;
    }

    public final int i(View view, int i4) {
        P0 p2 = (P0) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i5 = i4 > 0 ? (measuredHeight - i4) / 2 : 0;
        int i6 = p2.f6962a & 112;
        if (i6 != 16 && i6 != 48 && i6 != 80) {
            i6 = this.f3555G & 112;
        }
        if (i6 == 48) {
            return getPaddingTop() - i5;
        }
        if (i6 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) p2).bottomMargin) - i5;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i7 = ((ViewGroup.MarginLayoutParams) p2).topMargin;
        if (iMax < i7) {
            iMax = i7;
        } else {
            int i8 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i9 = ((ViewGroup.MarginLayoutParams) p2).bottomMargin;
            if (i8 < i9) {
                iMax = Math.max(0, iMax - (i9 - i8));
            }
        }
        return paddingTop + iMax;
    }

    public final void l() {
        Iterator it = this.f3565R.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it2 = this.f3564Q.f299a.iterator();
        if (it2.hasNext()) {
            ((g) it2.next()).getClass();
            throw null;
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f3565R = currentMenuItems2;
    }

    public final boolean m(View view) {
        return view.getParent() == this || this.f3562O.contains(view);
    }

    public final int n(View view, int i4, int i5, int[] iArr) {
        P0 p2 = (P0) view.getLayoutParams();
        int i6 = ((ViewGroup.MarginLayoutParams) p2).leftMargin - iArr[0];
        int iMax = Math.max(0, i6) + i4;
        iArr[0] = Math.max(0, -i6);
        int i7 = i(view, i5);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, i7, iMax + measuredWidth, view.getMeasuredHeight() + i7);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) p2).rightMargin + iMax;
    }

    public final int o(View view, int i4, int i5, int[] iArr) {
        P0 p2 = (P0) view.getLayoutParams();
        int i6 = ((ViewGroup.MarginLayoutParams) p2).rightMargin - iArr[1];
        int iMax = i4 - Math.max(0, i6);
        iArr[1] = Math.max(0, -i6);
        int i7 = i(view, i5);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, i7, iMax, view.getMeasuredHeight() + i7);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) p2).leftMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        s();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f3573c0);
        s();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f3560M = false;
        }
        if (!this.f3560M) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f3560M = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f3560M = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027d  */
    /* JADX WARN: Code duplicated, block: B:103:0x028f A[LOOP:0: B:102:0x028d->B:103:0x028f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x02a7 A[LOOP:1: B:105:0x02a5->B:106:0x02a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x02c7 A[LOOP:2: B:108:0x02c5->B:109:0x02c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x030d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x030f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0313  */
    /* JADX WARN: Code duplicated, block: B:118:0x031a A[LOOP:3: B:117:0x0318->B:118:0x031a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:42:0x0106  */
    /* JADX WARN: Code duplicated, block: B:43:0x011f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0127  */
    /* JADX WARN: Code duplicated, block: B:48:0x012a  */
    /* JADX WARN: Code duplicated, block: B:50:0x012e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0131  */
    /* JADX WARN: Code duplicated, block: B:54:0x0143  */
    /* JADX WARN: Code duplicated, block: B:56:0x014b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x0164  */
    /* JADX WARN: Code duplicated, block: B:65:0x0168  */
    /* JADX WARN: Code duplicated, block: B:67:0x0179  */
    /* JADX WARN: Code duplicated, block: B:68:0x017b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0187  */
    /* JADX WARN: Code duplicated, block: B:72:0x0193  */
    /* JADX WARN: Code duplicated, block: B:73:0x019d  */
    /* JADX WARN: Code duplicated, block: B:75:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:77:0x01af  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x020d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0210  */
    /* JADX WARN: Code duplicated, block: B:88:0x0218 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x021a  */
    /* JADX WARN: Code duplicated, block: B:91:0x021e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0232  */
    /* JADX WARN: Code duplicated, block: B:95:0x0255  */
    /* JADX WARN: Code duplicated, block: B:97:0x0258  */
    /* JADX WARN: Code duplicated, block: B:98:0x027a  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        int iN;
        int iO;
        int iMax;
        int iMin;
        boolean zR;
        boolean zR2;
        int measuredHeight;
        B b5;
        B b6;
        P0 p2;
        P0 p4;
        int i8;
        boolean z5;
        int i9;
        int i10;
        int paddingTop;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int iMax2;
        int i17;
        int i18;
        int i19;
        int i20;
        ArrayList arrayList;
        int size;
        int iN2;
        int i21;
        int size2;
        int i22;
        int i23;
        int size3;
        int i24;
        int i25;
        int measuredWidth;
        int i26;
        int i27;
        int i28;
        int size4;
        Field field = H.f249a;
        boolean z6 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i29 = width - paddingRight;
        int[] iArr = this.f3563P;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i7 - i5) : 0;
        if (r(this.n)) {
            if (z6) {
                iO = o(this.n, i29, iMin2, iArr);
                iN = paddingLeft;
            } else {
                iN = n(this.n, paddingLeft, iMin2, iArr);
            }
            if (r(this.f3580r)) {
                if (z6) {
                    iO = o(this.f3580r, iO, iMin2, iArr);
                } else {
                    iN = n(this.f3580r, iN, iMin2, iArr);
                }
            }
            if (r(this.f3574k)) {
                if (z6) {
                    iN = n(this.f3574k, iN, iMin2, iArr);
                } else {
                    iO = o(this.f3574k, iO, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iN);
            iArr[1] = Math.max(0, currentContentInsetRight - (i29 - iO));
            iMax = Math.max(iN, currentContentInsetLeft);
            iMin = Math.min(iO, i29 - currentContentInsetRight);
            if (r(this.f3581s)) {
                if (z6) {
                    iMin = o(this.f3581s, iMin, iMin2, iArr);
                } else {
                    iMax = n(this.f3581s, iMax, iMin2, iArr);
                }
            }
            if (r(this.f3577o)) {
                if (z6) {
                    iMin = o(this.f3577o, iMin, iMin2, iArr);
                } else {
                    iMax = n(this.f3577o, iMax, iMin2, iArr);
                }
            }
            zR = r(this.f3575l);
            zR2 = r(this.f3576m);
            if (zR) {
                P0 p5 = (P0) this.f3575l.getLayoutParams();
                measuredHeight = this.f3575l.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) p5).topMargin + ((ViewGroup.MarginLayoutParams) p5).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zR2) {
                P0 p6 = (P0) this.f3576m.getLayoutParams();
                measuredHeight = this.f3576m.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) p6).topMargin + ((ViewGroup.MarginLayoutParams) p6).bottomMargin + measuredHeight;
            }
            if (zR || zR2) {
                if (zR) {
                    b5 = this.f3575l;
                } else {
                    b5 = this.f3576m;
                }
                if (zR2) {
                    b6 = this.f3576m;
                } else {
                    b6 = this.f3575l;
                }
                p2 = (P0) b5.getLayoutParams();
                p4 = (P0) b6.getLayoutParams();
                i8 = measuredHeight;
                z5 = (!zR && this.f3575l.getMeasuredWidth() > 0) || (zR2 && this.f3576m.getMeasuredWidth() > 0);
                i9 = this.f3555G & 112;
                i10 = iMax;
                if (i9 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) p2).topMargin + this.f3550B;
                } else if (i9 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i8) / 2;
                    i17 = ((ViewGroup.MarginLayoutParams) p2).topMargin + this.f3550B;
                    if (iMax2 < i17) {
                        iMax2 = i17;
                    } else {
                        i18 = (((height - paddingBottom) - i8) - iMax2) - paddingTop2;
                        i19 = ((ViewGroup.MarginLayoutParams) p2).bottomMargin;
                        i20 = this.f3551C;
                        if (i18 < i19 + i20) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) p4).bottomMargin + i20) - i18));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) p4).bottomMargin) - this.f3551C) - i8;
                }
                if (z6) {
                    if (z5) {
                        i14 = this.f3585z;
                    } else {
                        i14 = 0;
                    }
                    int i30 = i14 - iArr[1];
                    iMin -= Math.max(0, i30);
                    iArr[1] = Math.max(0, -i30);
                    if (zR) {
                        P0 p7 = (P0) this.f3575l.getLayoutParams();
                        int measuredWidth2 = iMin - this.f3575l.getMeasuredWidth();
                        int measuredHeight2 = this.f3575l.getMeasuredHeight() + paddingTop;
                        this.f3575l.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i15 = measuredWidth2 - this.f3549A;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) p7).bottomMargin;
                    } else {
                        i15 = iMin;
                    }
                    if (zR2) {
                        int i31 = paddingTop + ((ViewGroup.MarginLayoutParams) ((P0) this.f3576m.getLayoutParams())).topMargin;
                        this.f3576m.layout(iMin - this.f3576m.getMeasuredWidth(), i31, iMin, this.f3576m.getMeasuredHeight() + i31);
                        i16 = iMin - this.f3549A;
                    } else {
                        i16 = iMin;
                    }
                    if (z5) {
                        iMin = Math.min(i15, i16);
                    }
                    iMax = i10;
                } else {
                    if (z5) {
                        i11 = this.f3585z;
                    } else {
                        i11 = 0;
                    }
                    int i32 = i11 - iArr[0];
                    iMax = Math.max(0, i32) + i10;
                    iArr[0] = Math.max(0, -i32);
                    if (zR) {
                        P0 p8 = (P0) this.f3575l.getLayoutParams();
                        int measuredWidth3 = this.f3575l.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f3575l.getMeasuredHeight() + paddingTop;
                        this.f3575l.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i12 = measuredWidth3 + this.f3549A;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) p8).bottomMargin;
                    } else {
                        i12 = iMax;
                    }
                    if (zR2) {
                        int i33 = paddingTop + ((ViewGroup.MarginLayoutParams) ((P0) this.f3576m.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.f3576m.getMeasuredWidth() + iMax;
                        this.f3576m.layout(iMax, i33, measuredWidth4, this.f3576m.getMeasuredHeight() + i33);
                        i13 = measuredWidth4 + this.f3549A;
                    } else {
                        i13 = iMax;
                    }
                    if (z5) {
                        iMax = Math.max(i12, i13);
                    }
                }
            }
            arrayList = this.f3561N;
            a(3, arrayList);
            size = arrayList.size();
            iN2 = iMax;
            for (i21 = 0; i21 < size; i21++) {
                iN2 = n((View) arrayList.get(i21), iN2, iMin2, iArr);
            }
            a(5, arrayList);
            size2 = arrayList.size();
            for (i22 = 0; i22 < size2; i22++) {
                iMin = o((View) arrayList.get(i22), iMin, iMin2, iArr);
            }
            a(1, arrayList);
            int i34 = iArr[0];
            i23 = iArr[1];
            size3 = arrayList.size();
            i24 = i34;
            i25 = 0;
            measuredWidth = 0;
            while (i25 < size3) {
                View view = (View) arrayList.get(i25);
                P0 p9 = (P0) view.getLayoutParams();
                int i35 = i23;
                int i36 = ((ViewGroup.MarginLayoutParams) p9).leftMargin - i24;
                int i37 = ((ViewGroup.MarginLayoutParams) p9).rightMargin - i35;
                int iMax3 = Math.max(0, i36);
                int iMax4 = Math.max(0, i37);
                int iMax5 = Math.max(0, -i36);
                int iMax6 = Math.max(0, -i37);
                measuredWidth += view.getMeasuredWidth() + iMax3 + iMax4;
                i25++;
                i24 = iMax5;
                i23 = iMax6;
            }
            i27 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i28 = measuredWidth + i27;
            if (i27 >= iN2) {
                if (i28 > iMin) {
                    iN2 = i27 - (i28 - iMin);
                } else {
                    iN2 = i27;
                }
            }
            size4 = arrayList.size();
            for (i26 = 0; i26 < size4; i26++) {
                iN2 = n((View) arrayList.get(i26), iN2, iMin2, iArr);
            }
            arrayList.clear();
        }
        iN = paddingLeft;
        iO = i29;
        if (r(this.f3580r)) {
            if (z6) {
                iO = o(this.f3580r, iO, iMin2, iArr);
            } else {
                iN = n(this.f3580r, iN, iMin2, iArr);
            }
        }
        if (r(this.f3574k)) {
            if (z6) {
                iN = n(this.f3574k, iN, iMin2, iArr);
            } else {
                iO = o(this.f3574k, iO, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iN);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i29 - iO));
        iMax = Math.max(iN, currentContentInsetLeft2);
        iMin = Math.min(iO, i29 - currentContentInsetRight2);
        if (r(this.f3581s)) {
            if (z6) {
                iMin = o(this.f3581s, iMin, iMin2, iArr);
            } else {
                iMax = n(this.f3581s, iMax, iMin2, iArr);
            }
        }
        if (r(this.f3577o)) {
            if (z6) {
                iMin = o(this.f3577o, iMin, iMin2, iArr);
            } else {
                iMax = n(this.f3577o, iMax, iMin2, iArr);
            }
        }
        zR = r(this.f3575l);
        zR2 = r(this.f3576m);
        if (zR) {
            P0 p10 = (P0) this.f3575l.getLayoutParams();
            measuredHeight = this.f3575l.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) p10).topMargin + ((ViewGroup.MarginLayoutParams) p10).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zR2) {
            P0 p11 = (P0) this.f3576m.getLayoutParams();
            measuredHeight = this.f3576m.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) p11).topMargin + ((ViewGroup.MarginLayoutParams) p11).bottomMargin + measuredHeight;
        }
        if (zR) {
            if (zR) {
                b5 = this.f3575l;
            } else {
                b5 = this.f3576m;
            }
            if (zR2) {
                b6 = this.f3576m;
            } else {
                b6 = this.f3575l;
            }
            p2 = (P0) b5.getLayoutParams();
            p4 = (P0) b6.getLayoutParams();
            i8 = measuredHeight;
            if (zR) {
            }
            i9 = this.f3555G & 112;
            i10 = iMax;
            if (i9 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) p2).topMargin + this.f3550B;
            } else if (i9 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i8) / 2;
                i17 = ((ViewGroup.MarginLayoutParams) p2).topMargin + this.f3550B;
                if (iMax2 < i17) {
                    iMax2 = i17;
                } else {
                    i18 = (((height - paddingBottom) - i8) - iMax2) - paddingTop2;
                    i19 = ((ViewGroup.MarginLayoutParams) p2).bottomMargin;
                    i20 = this.f3551C;
                    if (i18 < i19 + i20) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) p4).bottomMargin + i20) - i18));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) p4).bottomMargin) - this.f3551C) - i8;
            }
            if (z6) {
                if (z5) {
                    i14 = this.f3585z;
                } else {
                    i14 = 0;
                }
                int i38 = i14 - iArr[1];
                iMin -= Math.max(0, i38);
                iArr[1] = Math.max(0, -i38);
                if (zR) {
                    P0 p12 = (P0) this.f3575l.getLayoutParams();
                    int measuredWidth5 = iMin - this.f3575l.getMeasuredWidth();
                    int measuredHeight4 = this.f3575l.getMeasuredHeight() + paddingTop;
                    this.f3575l.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i15 = measuredWidth5 - this.f3549A;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) p12).bottomMargin;
                } else {
                    i15 = iMin;
                }
                if (zR2) {
                    int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((P0) this.f3576m.getLayoutParams())).topMargin;
                    this.f3576m.layout(iMin - this.f3576m.getMeasuredWidth(), i39, iMin, this.f3576m.getMeasuredHeight() + i39);
                    i16 = iMin - this.f3549A;
                } else {
                    i16 = iMin;
                }
                if (z5) {
                    iMin = Math.min(i15, i16);
                }
                iMax = i10;
            } else {
                if (z5) {
                    i11 = this.f3585z;
                } else {
                    i11 = 0;
                }
                int i310 = i11 - iArr[0];
                iMax = Math.max(0, i310) + i10;
                iArr[0] = Math.max(0, -i310);
                if (zR) {
                    P0 p13 = (P0) this.f3575l.getLayoutParams();
                    int measuredWidth6 = this.f3575l.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f3575l.getMeasuredHeight() + paddingTop;
                    this.f3575l.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i12 = measuredWidth6 + this.f3549A;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) p13).bottomMargin;
                } else {
                    i12 = iMax;
                }
                if (zR2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((P0) this.f3576m.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.f3576m.getMeasuredWidth() + iMax;
                    this.f3576m.layout(iMax, i311, measuredWidth7, this.f3576m.getMeasuredHeight() + i311);
                    i13 = measuredWidth7 + this.f3549A;
                } else {
                    i13 = iMax;
                }
                if (z5) {
                    iMax = Math.max(i12, i13);
                }
            }
        } else {
            if (zR) {
                b5 = this.f3575l;
            } else {
                b5 = this.f3576m;
            }
            if (zR2) {
                b6 = this.f3576m;
            } else {
                b6 = this.f3575l;
            }
            p2 = (P0) b5.getLayoutParams();
            p4 = (P0) b6.getLayoutParams();
            i8 = measuredHeight;
            if (zR) {
            }
            i9 = this.f3555G & 112;
            i10 = iMax;
            if (i9 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) p2).topMargin + this.f3550B;
            } else if (i9 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i8) / 2;
                i17 = ((ViewGroup.MarginLayoutParams) p2).topMargin + this.f3550B;
                if (iMax2 < i17) {
                    iMax2 = i17;
                } else {
                    i18 = (((height - paddingBottom) - i8) - iMax2) - paddingTop2;
                    i19 = ((ViewGroup.MarginLayoutParams) p2).bottomMargin;
                    i20 = this.f3551C;
                    if (i18 < i19 + i20) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) p4).bottomMargin + i20) - i18));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) p4).bottomMargin) - this.f3551C) - i8;
            }
            if (z6) {
                if (z5) {
                    i14 = this.f3585z;
                } else {
                    i14 = 0;
                }
                int i312 = i14 - iArr[1];
                iMin -= Math.max(0, i312);
                iArr[1] = Math.max(0, -i312);
                if (zR) {
                    P0 p14 = (P0) this.f3575l.getLayoutParams();
                    int measuredWidth8 = iMin - this.f3575l.getMeasuredWidth();
                    int measuredHeight6 = this.f3575l.getMeasuredHeight() + paddingTop;
                    this.f3575l.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i15 = measuredWidth8 - this.f3549A;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) p14).bottomMargin;
                } else {
                    i15 = iMin;
                }
                if (zR2) {
                    int i313 = paddingTop + ((ViewGroup.MarginLayoutParams) ((P0) this.f3576m.getLayoutParams())).topMargin;
                    this.f3576m.layout(iMin - this.f3576m.getMeasuredWidth(), i313, iMin, this.f3576m.getMeasuredHeight() + i313);
                    i16 = iMin - this.f3549A;
                } else {
                    i16 = iMin;
                }
                if (z5) {
                    iMin = Math.min(i15, i16);
                }
                iMax = i10;
            } else {
                if (z5) {
                    i11 = this.f3585z;
                } else {
                    i11 = 0;
                }
                int i314 = i11 - iArr[0];
                iMax = Math.max(0, i314) + i10;
                iArr[0] = Math.max(0, -i314);
                if (zR) {
                    P0 p15 = (P0) this.f3575l.getLayoutParams();
                    int measuredWidth9 = this.f3575l.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f3575l.getMeasuredHeight() + paddingTop;
                    this.f3575l.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i12 = measuredWidth9 + this.f3549A;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) p15).bottomMargin;
                } else {
                    i12 = iMax;
                }
                if (zR2) {
                    int i315 = paddingTop + ((ViewGroup.MarginLayoutParams) ((P0) this.f3576m.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.f3576m.getMeasuredWidth() + iMax;
                    this.f3576m.layout(iMax, i315, measuredWidth10, this.f3576m.getMeasuredHeight() + i315);
                    i13 = measuredWidth10 + this.f3549A;
                } else {
                    i13 = iMax;
                }
                if (z5) {
                    iMax = Math.max(i12, i13);
                }
            }
        }
        arrayList = this.f3561N;
        a(3, arrayList);
        size = arrayList.size();
        iN2 = iMax;
        while (i21 < size) {
            iN2 = n((View) arrayList.get(i21), iN2, iMin2, iArr);
        }
        a(5, arrayList);
        size2 = arrayList.size();
        while (i22 < size2) {
            iMin = o((View) arrayList.get(i22), iMin, iMin2, iArr);
        }
        a(1, arrayList);
        int i316 = iArr[0];
        i23 = iArr[1];
        size3 = arrayList.size();
        i24 = i316;
        i25 = 0;
        measuredWidth = 0;
        while (i25 < size3) {
            View view2 = (View) arrayList.get(i25);
            P0 p16 = (P0) view2.getLayoutParams();
            int i317 = i23;
            int i318 = ((ViewGroup.MarginLayoutParams) p16).leftMargin - i24;
            int i319 = ((ViewGroup.MarginLayoutParams) p16).rightMargin - i317;
            int iMax7 = Math.max(0, i318);
            int iMax8 = Math.max(0, i319);
            int iMax9 = Math.max(0, -i318);
            int iMax10 = Math.max(0, -i319);
            measuredWidth += view2.getMeasuredWidth() + iMax7 + iMax8;
            i25++;
            i24 = iMax9;
            i23 = iMax10;
        }
        i27 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i28 = measuredWidth + i27;
        if (i27 >= iN2) {
            if (i28 > iMin) {
                iN2 = i27 - (i28 - iMin);
            } else {
                iN2 = i27;
            }
        }
        size4 = arrayList.size();
        while (i26 < size4) {
            iN2 = n((View) arrayList.get(i26), iN2, iMin2, iArr);
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        int iJ;
        int iMax;
        int iCombineMeasuredStates;
        int iJ2;
        int iK;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean zA = Z0.a(this);
        int i6 = !zA ? 1 : 0;
        int i7 = 0;
        if (r(this.n)) {
            q(this.n, i4, 0, i5, this.y);
            iJ = j(this.n) + this.n.getMeasuredWidth();
            iMax = Math.max(0, k(this.n) + this.n.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.n.getMeasuredState());
        } else {
            iJ = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (r(this.f3580r)) {
            q(this.f3580r, i4, 0, i5, this.y);
            iJ = j(this.f3580r) + this.f3580r.getMeasuredWidth();
            iMax = Math.max(iMax, k(this.f3580r) + this.f3580r.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f3580r.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iJ);
        int iMax4 = Math.max(0, currentContentInsetStart - iJ);
        int[] iArr = this.f3563P;
        iArr[zA ? 1 : 0] = iMax4;
        if (r(this.f3574k)) {
            q(this.f3574k, i4, iMax3, i5, this.y);
            iJ2 = j(this.f3574k) + this.f3574k.getMeasuredWidth();
            iMax = Math.max(iMax, k(this.f3574k) + this.f3574k.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f3574k.getMeasuredState());
        } else {
            iJ2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iJ2);
        iArr[i6] = Math.max(0, currentContentInsetEnd - iJ2);
        if (r(this.f3581s)) {
            iMax5 += p(this.f3581s, i4, iMax5, i5, 0, iArr);
            iMax = Math.max(iMax, k(this.f3581s) + this.f3581s.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f3581s.getMeasuredState());
        }
        if (r(this.f3577o)) {
            iMax5 += p(this.f3577o, i4, iMax5, i5, 0, iArr);
            iMax = Math.max(iMax, k(this.f3577o) + this.f3577o.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f3577o.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (((P0) childAt.getLayoutParams()).f6963b == 0 && r(childAt)) {
                iMax5 += p(childAt, i4, iMax5, i5, 0, iArr);
                int iMax6 = Math.max(iMax, k(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i9 = iMax5;
        int i10 = this.f3550B + this.f3551C;
        int i11 = this.f3585z + this.f3549A;
        if (r(this.f3575l)) {
            p(this.f3575l, i4, i9 + i11, i5, i10, iArr);
            int iJ3 = j(this.f3575l) + this.f3575l.getMeasuredWidth();
            iK = k(this.f3575l) + this.f3575l.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f3575l.getMeasuredState());
            iMax2 = iJ3;
        } else {
            iK = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (r(this.f3576m)) {
            iMax2 = Math.max(iMax2, p(this.f3576m, i4, i9 + i11, i5, i10 + iK, iArr));
            iK += k(this.f3576m) + this.f3576m.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f3576m.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, iK);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i9 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i4, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i5, iCombineMeasuredStates2 << 16);
        if (!this.f3569V) {
            i7 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (r(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i7 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i7);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof R0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        R0 r4 = (R0) parcelable;
        super.onRestoreInstanceState(r4.f631k);
        ActionMenuView actionMenuView = this.f3574k;
        p038j.i iVar = actionMenuView != null ? actionMenuView.f3454z : null;
        int i4 = r4.f6964m;
        if (i4 != 0 && this.f3568U != null && iVar != null && (menuItemFindItem = iVar.findItem(i4)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (r4.n) {
            B.b bVar = this.f3573c0;
            removeCallbacks(bVar);
            post(bVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i4) {
        super.onRtlPropertiesChanged(i4);
        d();
        C0260p0 c0260p0 = this.f3552D;
        boolean z4 = i4 == 1;
        if (z4 == c0260p0.g) {
            return;
        }
        c0260p0.g = z4;
        if (!c0260p0.f7104h) {
            c0260p0.f7099a = c0260p0.f7102e;
            c0260p0.f7100b = c0260p0.f7103f;
            return;
        }
        if (z4) {
            int i5 = c0260p0.d;
            if (i5 == Integer.MIN_VALUE) {
                i5 = c0260p0.f7102e;
            }
            c0260p0.f7099a = i5;
            int i6 = c0260p0.f7101c;
            if (i6 == Integer.MIN_VALUE) {
                i6 = c0260p0.f7103f;
            }
            c0260p0.f7100b = i6;
            return;
        }
        int i7 = c0260p0.f7101c;
        if (i7 == Integer.MIN_VALUE) {
            i7 = c0260p0.f7102e;
        }
        c0260p0.f7099a = i7;
        int i8 = c0260p0.d;
        if (i8 == Integer.MIN_VALUE) {
            i8 = c0260p0.f7103f;
        }
        c0260p0.f7100b = i8;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0245i c0245i;
        C0239f c0239f;
        j jVar;
        R0 r4 = new R0(super.onSaveInstanceState());
        O0 o4 = this.f3568U;
        if (o4 != null && (jVar = o4.f6957l) != null) {
            r4.f6964m = jVar.f6814a;
        }
        ActionMenuView actionMenuView = this.f3574k;
        r4.n = (actionMenuView == null || (c0245i = actionMenuView.f3447C) == null || (c0239f = c0245i.f7056B) == null || !c0239f.b()) ? false : true;
        return r4;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.L = false;
        }
        if (!this.L) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.L = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.L = false;
        return true;
    }

    public final int p(View view, int i4, int i5, int i6, int i7, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i8 = marginLayoutParams.leftMargin - iArr[0];
        int i9 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i9) + Math.max(0, i8);
        iArr[0] = Math.max(0, -i8);
        iArr[1] = Math.max(0, -i9);
        view.measure(ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft() + iMax + i5, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i6, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i7, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void q(View view, int i4, int i5, int i6, int i7) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i4, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i5, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i6, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i7 >= 0) {
            if (mode != 0) {
                i7 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i7);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean r(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    public final void s() {
        boolean z4;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = N0.a(this);
            O0 o4 = this.f3568U;
            if (o4 == null || o4.f6957l == null || onBackInvokedDispatcherA == null) {
                z4 = false;
            } else {
                Field field = H.f249a;
                if (isAttachedToWindow() && this.f3572b0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
            if (z4 && this.f3571a0 == null) {
                if (this.f3570W == null) {
                    this.f3570W = N0.b(new K0(this, 0));
                }
                N0.c(onBackInvokedDispatcherA, this.f3570W);
                this.f3571a0 = onBackInvokedDispatcherA;
                return;
            }
            if (z4 || (onBackInvokedDispatcher = this.f3571a0) == null) {
                return;
            }
            N0.d(onBackInvokedDispatcher, this.f3570W);
            this.f3571a0 = null;
        }
    }

    public void setBackInvokedCallbackEnabled(boolean z4) {
        if (this.f3572b0 != z4) {
            this.f3572b0 = z4;
            s();
        }
    }

    public void setCollapseContentDescription(int i4) {
        setCollapseContentDescription(i4 != 0 ? getContext().getText(i4) : null);
    }

    public void setCollapseIcon(int i4) {
        setCollapseIcon(d4.a.u(getContext(), i4));
    }

    public void setCollapsible(boolean z4) {
        this.f3569V = z4;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i4) {
        if (i4 < 0) {
            i4 = Integer.MIN_VALUE;
        }
        if (i4 != this.f3554F) {
            this.f3554F = i4;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i4) {
        if (i4 < 0) {
            i4 = Integer.MIN_VALUE;
        }
        if (i4 != this.f3553E) {
            this.f3553E = i4;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i4) {
        setLogo(d4.a.u(getContext(), i4));
    }

    public void setLogoDescription(int i4) {
        setLogoDescription(getContext().getText(i4));
    }

    public void setNavigationContentDescription(int i4) {
        setNavigationContentDescription(i4 != 0 ? getContext().getText(i4) : null);
    }

    public void setNavigationIcon(int i4) {
        setNavigationIcon(d4.a.u(getContext(), i4));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        f();
        this.n.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f3574k.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i4) {
        if (this.u != i4) {
            this.u = i4;
            if (i4 == 0) {
                this.f3582t = getContext();
            } else {
                this.f3582t = new ContextThemeWrapper(getContext(), i4);
            }
        }
    }

    public void setSubtitle(int i4) {
        setSubtitle(getContext().getText(i4));
    }

    public void setSubtitleTextColor(int i4) {
        setSubtitleTextColor(ColorStateList.valueOf(i4));
    }

    public void setTitle(int i4) {
        setTitle(getContext().getText(i4));
    }

    public void setTitleMarginBottom(int i4) {
        this.f3551C = i4;
        requestLayout();
    }

    public void setTitleMarginEnd(int i4) {
        this.f3549A = i4;
        requestLayout();
    }

    public void setTitleMarginStart(int i4) {
        this.f3585z = i4;
        requestLayout();
    }

    public void setTitleMarginTop(int i4) {
        this.f3550B = i4;
        requestLayout();
    }

    public void setTitleTextColor(int i4) {
        setTitleTextColor(ColorStateList.valueOf(i4));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        P0 p2 = new P0(context, attributeSet);
        p2.f6962a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p023f.a.f5228b);
        p2.f6962a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        p2.f6963b = 0;
        return p2;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        C0259p c0259p = this.f3580r;
        if (c0259p != null) {
            c0259p.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f3580r.setImageDrawable(drawable);
        } else {
            C0259p c0259p = this.f3580r;
            if (c0259p != null) {
                c0259p.setImageDrawable(this.f3578p);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f3577o == null) {
                this.f3577o = new C0261q(getContext(), 0);
            }
            if (!m(this.f3577o)) {
                b(this.f3577o, true);
            }
        } else {
            C0261q c0261q = this.f3577o;
            if (c0261q != null && m(c0261q)) {
                removeView(this.f3577o);
                this.f3562O.remove(this.f3577o);
            }
        }
        C0261q c0261q2 = this.f3577o;
        if (c0261q2 != null) {
            c0261q2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f3577o == null) {
            this.f3577o = new C0261q(getContext(), 0);
        }
        C0261q c0261q = this.f3577o;
        if (c0261q != null) {
            c0261q.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            f();
        }
        C0259p c0259p = this.n;
        if (c0259p != null) {
            c0259p.setContentDescription(charSequence);
            V.i.F(this.n, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            f();
            if (!m(this.n)) {
                b(this.n, true);
            }
        } else {
            C0259p c0259p = this.n;
            if (c0259p != null && m(c0259p)) {
                removeView(this.n);
                this.f3562O.remove(this.n);
            }
        }
        C0259p c0259p2 = this.n;
        if (c0259p2 != null) {
            c0259p2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            B b5 = this.f3576m;
            if (b5 != null && m(b5)) {
                removeView(this.f3576m);
                this.f3562O.remove(this.f3576m);
            }
        } else {
            if (this.f3576m == null) {
                Context context = getContext();
                B b6 = new B(context, null);
                this.f3576m = b6;
                b6.setSingleLine();
                this.f3576m.setEllipsize(TextUtils.TruncateAt.END);
                int i4 = this.f3584w;
                if (i4 != 0) {
                    this.f3576m.setTextAppearance(context, i4);
                }
                ColorStateList colorStateList = this.f3559K;
                if (colorStateList != null) {
                    this.f3576m.setTextColor(colorStateList);
                }
            }
            if (!m(this.f3576m)) {
                b(this.f3576m, true);
            }
        }
        B b7 = this.f3576m;
        if (b7 != null) {
            b7.setText(charSequence);
        }
        this.f3557I = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f3559K = colorStateList;
        B b5 = this.f3576m;
        if (b5 != null) {
            b5.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            B b5 = this.f3575l;
            if (b5 != null && m(b5)) {
                removeView(this.f3575l);
                this.f3562O.remove(this.f3575l);
            }
        } else {
            if (this.f3575l == null) {
                Context context = getContext();
                B b6 = new B(context, null);
                this.f3575l = b6;
                b6.setSingleLine();
                this.f3575l.setEllipsize(TextUtils.TruncateAt.END);
                int i4 = this.f3583v;
                if (i4 != 0) {
                    this.f3575l.setTextAppearance(context, i4);
                }
                ColorStateList colorStateList = this.f3558J;
                if (colorStateList != null) {
                    this.f3575l.setTextColor(colorStateList);
                }
            }
            if (!m(this.f3575l)) {
                b(this.f3575l, true);
            }
        }
        B b7 = this.f3575l;
        if (b7 != null) {
            b7.setText(charSequence);
        }
        this.f3556H = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f3558J = colorStateList;
        B b5 = this.f3575l;
        if (b5 != null) {
            b5.setTextColor(colorStateList);
        }
    }

    public void setOnMenuItemClickListener(Q0 q4) {
    }
}
