package p042k;

import E.H;
import I.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p023f.a;
import p038j.k;
import p038j.r;

/* JADX INFO: renamed from: k.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0240f0 implements r {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final Method f7034G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final Method f7035H;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final Handler f7037B;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Rect f7039D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f7040E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final r f7041F;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f7042k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ListAdapter f7043l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0250k0 f7044m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7045o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7046p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f7047q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f7048r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f7049s;
    public b u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public View f7051v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public k f7052w;
    public int n = -2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7050t = 0;
    public final RunnableC0234c0 x = new RunnableC0234c0(this, 1);
    public final ViewOnTouchListenerC0238e0 y = new ViewOnTouchListenerC0238e0(this);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final C0236d0 f7053z = new C0236d0(this);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final RunnableC0234c0 f7036A = new RunnableC0234c0(this, 0);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final Rect f7038C = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f7034G = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f7035H = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public AbstractC0240f0(Context context, int i4) {
        int resourceId;
        this.f7042k = context;
        this.f7037B = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, a.f5235k, i4, 0);
        this.f7045o = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f7046p = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f7047q = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        r rVar = new r(context, null, i4, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(null, a.f5238o, i4, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            rVar.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        rVar.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : d4.a.u(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.f7041F = rVar;
        rVar.setInputMethodMode(1);
    }

    public final void a(ListAdapter listAdapter) {
        b bVar = this.u;
        if (bVar == null) {
            this.u = new b(1, this);
        } else {
            ListAdapter listAdapter2 = this.f7043l;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(bVar);
            }
        }
        this.f7043l = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.u);
        }
        C0250k0 c0250k0 = this.f7044m;
        if (c0250k0 != null) {
            c0250k0.setAdapter(this.f7043l);
        }
    }

    @Override // p038j.r
    public final void b() {
        int i4;
        int iMakeMeasureSpec;
        C0250k0 c0250k0;
        C0250k0 c0250k1 = this.f7044m;
        Context context = this.f7042k;
        r rVar = this.f7041F;
        int i5 = 0;
        if (c0250k1 == null) {
            C0250k0 c0250k2 = new C0250k0(context, !this.f7040E);
            c0250k2.setHoverListener((C0252l0) this);
            this.f7044m = c0250k2;
            c0250k2.setAdapter(this.f7043l);
            this.f7044m.setOnItemClickListener(this.f7052w);
            this.f7044m.setFocusable(true);
            this.f7044m.setFocusableInTouchMode(true);
            this.f7044m.setOnItemSelectedListener(new Z(i5, this));
            this.f7044m.setOnScrollListener(this.f7053z);
            rVar.setContentView(this.f7044m);
        }
        Drawable background = rVar.getBackground();
        Rect rect = this.f7038C;
        if (background != null) {
            background.getPadding(rect);
            int i6 = rect.top;
            i4 = rect.bottom + i6;
            if (!this.f7047q) {
                this.f7046p = -i6;
            }
        } else {
            rect.setEmpty();
            i4 = 0;
        }
        int iA = AbstractC0230a0.a(rVar, this.f7051v, this.f7046p, rVar.getInputMethodMode() == 2);
        int i7 = this.n;
        if (i7 != -2) {
            iMakeMeasureSpec = i7 != -1 ? View.MeasureSpec.makeMeasureSpec(i7, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
        }
        int iA2 = this.f7044m.a(iMakeMeasureSpec, iA);
        int paddingBottom = iA2 + (iA2 > 0 ? this.f7044m.getPaddingBottom() + this.f7044m.getPaddingTop() + i4 : 0);
        this.f7041F.getInputMethodMode();
        rVar.setWindowLayoutType(1002);
        if (rVar.isShowing()) {
            View view = this.f7051v;
            Field field = H.f249a;
            if (view.isAttachedToWindow()) {
                int width = this.n;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f7051v.getWidth();
                }
                rVar.setOutsideTouchable(true);
                rVar.update(this.f7051v, this.f7045o, this.f7046p, width < 0 ? -1 : width, paddingBottom < 0 ? -1 : paddingBottom);
                return;
            }
            return;
        }
        int width2 = this.n;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f7051v.getWidth();
        }
        rVar.setWidth(width2);
        rVar.setHeight(paddingBottom);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f7034G;
            if (method != null) {
                try {
                    method.invoke(rVar, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            AbstractC0232b0.b(rVar, true);
        }
        rVar.setOutsideTouchable(true);
        rVar.setTouchInterceptor(this.y);
        if (this.f7049s) {
            rVar.setOverlapAnchor(this.f7048r);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = f7035H;
            if (method2 != null) {
                try {
                    method2.invoke(rVar, this.f7039D);
                } catch (Exception e5) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e5);
                }
            }
        } else {
            AbstractC0232b0.a(rVar, this.f7039D);
        }
        rVar.showAsDropDown(this.f7051v, this.f7045o, this.f7046p, this.f7050t);
        this.f7044m.setSelection(-1);
        if ((!this.f7040E || this.f7044m.isInTouchMode()) && (c0250k0 = this.f7044m) != null) {
            c0250k0.setListSelectionHidden(true);
            c0250k0.requestLayout();
        }
        if (this.f7040E) {
            return;
        }
        this.f7037B.post(this.f7036A);
    }

    @Override // p038j.r
    public final void dismiss() {
        r rVar = this.f7041F;
        rVar.dismiss();
        rVar.setContentView(null);
        this.f7044m = null;
        this.f7037B.removeCallbacks(this.x);
    }

    @Override // p038j.r
    public final ListView e() {
        return this.f7044m;
    }

    @Override // p038j.r
    public final boolean h() {
        return this.f7041F.isShowing();
    }
}
