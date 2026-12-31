package p038j;

import E.H;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.mindcloudgo.go.R;
import java.lang.reflect.Field;
import p042k.C0250k0;
import p042k.C0252l0;

/* JADX INFO: loaded from: classes.dex */
public final class s extends k implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f6845A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f6846B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f6847C = 0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f6848D;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Context f6849l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f6850m;
    public final g n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f6851o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f6852p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f6853q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0252l0 f6854r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c f6855s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final d f6856t;
    public PopupWindow.OnDismissListener u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public View f6857v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public View f6858w;
    public o x;
    public ViewTreeObserver y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f6859z;

    public s(Context context, i iVar, View view, int i4, boolean z4) {
        int i5 = 1;
        this.f6855s = new c(this, i5);
        this.f6856t = new d(this, i5);
        this.f6849l = context;
        this.f6850m = iVar;
        this.f6851o = z4;
        this.n = new g(iVar, LayoutInflater.from(context), z4, R.layout.abc_popup_menu_item_layout);
        this.f6853q = i4;
        Resources resources = context.getResources();
        this.f6852p = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f6857v = view;
        this.f6854r = new C0252l0(context, i4);
        iVar.b(this, context);
    }

    @Override // p038j.p
    public final void a(i iVar, boolean z4) {
        if (iVar != this.f6850m) {
            return;
        }
        dismiss();
        o oVar = this.x;
        if (oVar != null) {
            oVar.a(iVar, z4);
        }
    }

    @Override // p038j.r
    public final void b() {
        View view;
        if (h()) {
            return;
        }
        if (this.f6859z || (view = this.f6857v) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.f6858w = view;
        C0252l0 c0252l0 = this.f6854r;
        c0252l0.f7041F.setOnDismissListener(this);
        c0252l0.f7052w = this;
        c0252l0.f7040E = true;
        c0252l0.f7041F.setFocusable(true);
        View view2 = this.f6858w;
        boolean z4 = this.y == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.y = viewTreeObserver;
        if (z4) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f6855s);
        }
        view2.addOnAttachStateChangeListener(this.f6856t);
        c0252l0.f7051v = view2;
        c0252l0.f7050t = this.f6847C;
        boolean z5 = this.f6845A;
        Context context = this.f6849l;
        g gVar = this.n;
        if (!z5) {
            this.f6846B = k.m(gVar, context, this.f6852p);
            this.f6845A = true;
        }
        int i4 = this.f6846B;
        Rect rect = c0252l0.f7038C;
        Drawable background = c0252l0.f7041F.getBackground();
        if (background != null) {
            background.getPadding(rect);
            c0252l0.n = rect.left + rect.right + i4;
        } else {
            c0252l0.n = i4;
        }
        c0252l0.f7041F.setInputMethodMode(2);
        Rect rect2 = this.f6834k;
        c0252l0.f7039D = rect2 != null ? new Rect(rect2) : null;
        c0252l0.b();
        C0250k0 c0250k0 = c0252l0.f7044m;
        c0250k0.setOnKeyListener(this);
        if (this.f6848D) {
            i iVar = this.f6850m;
            if (iVar.f6804l != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c0250k0, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(iVar.f6804l);
                }
                frameLayout.setEnabled(false);
                c0250k0.addHeaderView(frameLayout, null, false);
            }
        }
        c0252l0.a(gVar);
        c0252l0.b();
    }

    @Override // p038j.p
    public final void d() {
        this.f6845A = false;
        g gVar = this.n;
        if (gVar != null) {
            gVar.notifyDataSetChanged();
        }
    }

    @Override // p038j.r
    public final void dismiss() {
        if (h()) {
            this.f6854r.dismiss();
        }
    }

    @Override // p038j.r
    public final ListView e() {
        return this.f6854r.f7044m;
    }

    @Override // p038j.p
    public final boolean g() {
        return false;
    }

    @Override // p038j.r
    public final boolean h() {
        return !this.f6859z && this.f6854r.f7041F.isShowing();
    }

    @Override // p038j.p
    public final void j(o oVar) {
        this.x = oVar;
    }

    @Override // p038j.p
    public final boolean k(t tVar) {
        boolean z4;
        if (tVar.hasVisibleItems()) {
            n nVar = new n(this.f6849l, tVar, this.f6858w, this.f6851o, this.f6853q, 0);
            o oVar = this.x;
            nVar.f6841h = oVar;
            k kVar = nVar.f6842i;
            if (kVar != null) {
                kVar.j(oVar);
            }
            int size = tVar.f6799f.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    z4 = false;
                    break;
                }
                MenuItem item = tVar.getItem(i4);
                if (item.isVisible() && item.getIcon() != null) {
                    z4 = true;
                    break;
                }
                i4++;
            }
            nVar.g = z4;
            k kVar2 = nVar.f6842i;
            if (kVar2 != null) {
                kVar2.o(z4);
            }
            nVar.f6843j = this.u;
            this.u = null;
            this.f6850m.c(false);
            C0252l0 c0252l0 = this.f6854r;
            int width = c0252l0.f7045o;
            int i5 = !c0252l0.f7047q ? 0 : c0252l0.f7046p;
            int i6 = this.f6847C;
            View view = this.f6857v;
            Field field = H.f249a;
            if ((Gravity.getAbsoluteGravity(i6, view.getLayoutDirection()) & 7) == 5) {
                width += this.f6857v.getWidth();
            }
            if (!nVar.b()) {
                if (nVar.f6839e != null) {
                    nVar.d(width, i5, true, true);
                }
            }
            o oVar2 = this.x;
            if (oVar2 != null) {
                oVar2.i(tVar);
            }
            return true;
        }
        return false;
    }

    @Override // p038j.k
    public final void n(View view) {
        this.f6857v = view;
    }

    @Override // p038j.k
    public final void o(boolean z4) {
        this.n.f6791m = z4;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f6859z = true;
        this.f6850m.c(true);
        ViewTreeObserver viewTreeObserver = this.y;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.y = this.f6858w.getViewTreeObserver();
            }
            this.y.removeGlobalOnLayoutListener(this.f6855s);
            this.y = null;
        }
        this.f6858w.removeOnAttachStateChangeListener(this.f6856t);
        PopupWindow.OnDismissListener onDismissListener = this.u;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i4 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p038j.k
    public final void p(int i4) {
        this.f6847C = i4;
    }

    @Override // p038j.k
    public final void q(int i4) {
        this.f6854r.f7045o = i4;
    }

    @Override // p038j.k
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.u = onDismissListener;
    }

    @Override // p038j.k
    public final void s(boolean z4) {
        this.f6848D = z4;
    }

    @Override // p038j.k
    public final void t(int i4) {
        C0252l0 c0252l0 = this.f6854r;
        c0252l0.f7046p = i4;
        c0252l0.f7047q = true;
    }

    @Override // p038j.k
    public final void l(i iVar) {
    }
}
