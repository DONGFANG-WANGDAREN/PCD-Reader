package p042k;

import B.a;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.mindcloudgo.go.R;
import java.util.ArrayList;
import p030g3.n;
import p038j.i;
import p038j.j;
import p038j.k;
import p038j.o;
import p038j.p;
import p038j.q;
import p038j.t;

/* JADX INFO: renamed from: k.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0245i implements p {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public C0239f f7056B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public C0239f f7057C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public a f7058D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public C0241g f7059E;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f7061k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Context f7062l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public i f7063m;
    public final LayoutInflater n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public o f7064o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ActionMenuView f7066q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0243h f7067r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Drawable f7068s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f7069t;
    public boolean u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f7070v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f7071w;
    public int x;
    public int y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f7072z;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f7065p = R.layout.abc_action_menu_item_layout;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final SparseBooleanArray f7055A = new SparseBooleanArray();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final n f7060F = new n(9, this);

    public C0245i(Context context) {
        this.f7061k = context;
        this.n = LayoutInflater.from(context);
    }

    @Override // p038j.p
    public final void a(i iVar, boolean z4) {
        e();
        C0239f c0239f = this.f7057C;
        if (c0239f != null && c0239f.b()) {
            c0239f.f6842i.dismiss();
        }
        o oVar = this.f7064o;
        if (oVar != null) {
            oVar.a(iVar, z4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b(j jVar, View view, ActionMenuView actionMenuView) {
        View view2 = jVar.f6833z;
        View view3 = view2 != null ? view2 : null;
        if (view3 == null || ((jVar.y & 8) != 0 && view2 != null)) {
            q qVar = view instanceof q ? (q) view : (q) this.n.inflate(this.f7065p, (ViewGroup) actionMenuView, false);
            qVar.a(jVar);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) qVar;
            actionMenuItemView.setItemInvoker(this.f7066q);
            if (this.f7059E == null) {
                this.f7059E = new C0241g(this);
            }
            actionMenuItemView.setPopupCallback(this.f7059E);
            view3 = (View) qVar;
        }
        view3.setVisibility(jVar.f6813B ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        actionMenuView.getClass();
        if (!(layoutParams instanceof C0249k)) {
            view3.setLayoutParams(ActionMenuView.i(layoutParams));
        }
        return view3;
    }

    @Override // p038j.p
    public final boolean c(j jVar) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p038j.p
    public final void d() {
        int i4;
        ActionMenuView actionMenuView = this.f7066q;
        ArrayList arrayList = null;
        boolean z4 = false;
        if (actionMenuView != null) {
            i iVar = this.f7063m;
            if (iVar != null) {
                iVar.i();
                ArrayList arrayListK = this.f7063m.k();
                int size = arrayListK.size();
                i4 = 0;
                for (int i5 = 0; i5 < size; i5++) {
                    j jVar = (j) arrayListK.get(i5);
                    if ((jVar.x & 32) == 32) {
                        View childAt = actionMenuView.getChildAt(i4);
                        j itemData = childAt instanceof q ? ((q) childAt).getItemData() : null;
                        View viewB = b(jVar, childAt, actionMenuView);
                        if (jVar != itemData) {
                            viewB.setPressed(false);
                            viewB.jumpDrawablesToCurrentState();
                        }
                        if (viewB != childAt) {
                            ViewGroup viewGroup = (ViewGroup) viewB.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(viewB);
                            }
                            this.f7066q.addView(viewB, i4);
                        }
                        i4++;
                    }
                }
            } else {
                i4 = 0;
            }
            while (i4 < actionMenuView.getChildCount()) {
                if (actionMenuView.getChildAt(i4) == this.f7067r) {
                    i4++;
                } else {
                    actionMenuView.removeViewAt(i4);
                }
            }
        }
        this.f7066q.requestLayout();
        i iVar2 = this.f7063m;
        if (iVar2 != null) {
            iVar2.i();
            ArrayList arrayList2 = iVar2.f6801i;
            int size2 = arrayList2.size();
            for (int i6 = 0; i6 < size2; i6++) {
                ((j) arrayList2.get(i6)).getClass();
            }
        }
        i iVar3 = this.f7063m;
        if (iVar3 != null) {
            iVar3.i();
            arrayList = iVar3.f6802j;
        }
        if (this.u && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z4 = !((j) arrayList.get(0)).f6813B;
            } else if (size3 > 0) {
                z4 = true;
            }
        }
        if (z4) {
            if (this.f7067r == null) {
                this.f7067r = new C0243h(this, this.f7061k);
            }
            ViewGroup viewGroup2 = (ViewGroup) this.f7067r.getParent();
            if (viewGroup2 != this.f7066q) {
                if (viewGroup2 != null) {
                    viewGroup2.removeView(this.f7067r);
                }
                ActionMenuView actionMenuView2 = this.f7066q;
                C0243h c0243h = this.f7067r;
                actionMenuView2.getClass();
                C0249k c0249kH = ActionMenuView.h();
                c0249kH.f7073a = true;
                actionMenuView2.addView(c0243h, c0249kH);
            }
        } else {
            C0243h c0243h2 = this.f7067r;
            if (c0243h2 != null) {
                ViewParent parent = c0243h2.getParent();
                ActionMenuView actionMenuView3 = this.f7066q;
                if (parent == actionMenuView3) {
                    actionMenuView3.removeView(this.f7067r);
                }
            }
        }
        this.f7066q.setOverflowReserved(this.u);
    }

    public final boolean e() {
        ActionMenuView actionMenuView;
        a aVar = this.f7058D;
        if (aVar != null && (actionMenuView = this.f7066q) != null) {
            actionMenuView.removeCallbacks(aVar);
            this.f7058D = null;
            return true;
        }
        C0239f c0239f = this.f7056B;
        if (c0239f == null) {
            return false;
        }
        if (c0239f.b()) {
            c0239f.f6842i.dismiss();
        }
        return true;
    }

    @Override // p038j.p
    public final void f(Context context, i iVar) {
        this.f7062l = context;
        LayoutInflater.from(context);
        this.f7063m = iVar;
        Resources resources = context.getResources();
        if (!this.f7070v) {
            this.u = true;
        }
        int i4 = 2;
        this.f7071w = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i5 = configuration.screenWidthDp;
        int i6 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i5 > 600 || ((i5 > 960 && i6 > 720) || (i5 > 720 && i6 > 960))) {
            i4 = 5;
        } else if (i5 >= 500 || ((i5 > 640 && i6 > 480) || (i5 > 480 && i6 > 640))) {
            i4 = 4;
        } else if (i5 >= 360) {
            i4 = 3;
        }
        this.y = i4;
        int measuredWidth = this.f7071w;
        if (this.u) {
            if (this.f7067r == null) {
                C0243h c0243h = new C0243h(this, this.f7061k);
                this.f7067r = c0243h;
                if (this.f7069t) {
                    c0243h.setImageDrawable(this.f7068s);
                    this.f7068s = null;
                    this.f7069t = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f7067r.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f7067r.getMeasuredWidth();
        } else {
            this.f7067r = null;
        }
        this.x = measuredWidth;
        float f3 = resources.getDisplayMetrics().density;
    }

    @Override // p038j.p
    public final boolean g() {
        int size;
        ArrayList arrayListK;
        int i4;
        boolean z4;
        C0245i c0245i = this;
        i iVar = c0245i.f7063m;
        if (iVar != null) {
            arrayListK = iVar.k();
            size = arrayListK.size();
        } else {
            size = 0;
            arrayListK = null;
        }
        int i5 = c0245i.y;
        int i6 = c0245i.x;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ActionMenuView actionMenuView = c0245i.f7066q;
        int i7 = 0;
        boolean z5 = false;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i4 = 2;
            z4 = true;
            if (i7 >= size) {
                break;
            }
            j jVar = (j) arrayListK.get(i7);
            int i10 = jVar.y;
            if ((i10 & 2) == 2) {
                i8++;
            } else if ((i10 & 1) == 1) {
                i9++;
            } else {
                z5 = true;
            }
            if (c0245i.f7072z && jVar.f6813B) {
                i5 = 0;
            }
            i7++;
        }
        if (c0245i.u && (z5 || i9 + i8 > i5)) {
            i5--;
        }
        int i11 = i5 - i8;
        SparseBooleanArray sparseBooleanArray = c0245i.f7055A;
        sparseBooleanArray.clear();
        int i12 = 0;
        int i13 = 0;
        while (i12 < size) {
            j jVar2 = (j) arrayListK.get(i12);
            int i14 = jVar2.y;
            boolean z6 = (i14 & 2) == i4 ? z4 : false;
            int i15 = jVar2.f6815b;
            if (z6) {
                View viewB = c0245i.b(jVar2, null, actionMenuView);
                viewB.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewB.getMeasuredWidth();
                i6 -= measuredWidth;
                if (i13 == 0) {
                    i13 = measuredWidth;
                }
                if (i15 != 0) {
                    sparseBooleanArray.put(i15, z4);
                }
                jVar2.d(z4);
            } else {
                if ((i14 & 1) == z4) {
                    boolean z7 = sparseBooleanArray.get(i15);
                    boolean z8 = ((i11 > 0 || z7) && i6 > 0) ? z4 : false;
                    if (z8) {
                        View viewB2 = c0245i.b(jVar2, null, actionMenuView);
                        viewB2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewB2.getMeasuredWidth();
                        i6 -= measuredWidth2;
                        if (i13 == 0) {
                            i13 = measuredWidth2;
                        }
                        z8 &= i6 + i13 > 0;
                    }
                    if (z8 && i15 != 0) {
                        sparseBooleanArray.put(i15, true);
                    } else if (z7) {
                        sparseBooleanArray.put(i15, false);
                        for (int i16 = 0; i16 < i12; i16++) {
                            j jVar3 = (j) arrayListK.get(i16);
                            if (jVar3.f6815b == i15) {
                                if ((jVar3.x & 32) == 32) {
                                    i11++;
                                }
                                jVar3.d(false);
                            }
                        }
                    }
                    if (z8) {
                        i11--;
                    }
                    jVar2.d(z8);
                } else {
                    jVar2.d(false);
                }
                i12++;
                i4 = 2;
                c0245i = this;
                z4 = true;
            }
            i12++;
            i4 = 2;
            c0245i = this;
            z4 = true;
        }
        return z4;
    }

    public final boolean h() {
        i iVar;
        if (!this.u) {
            return false;
        }
        C0239f c0239f = this.f7056B;
        if ((c0239f != null && c0239f.b()) || (iVar = this.f7063m) == null || this.f7066q == null || this.f7058D != null) {
            return false;
        }
        iVar.i();
        if (iVar.f6802j.isEmpty()) {
            return false;
        }
        a aVar = new a(this, new C0239f(this, this.f7062l, this.f7063m, this.f7067r), 11, false);
        this.f7058D = aVar;
        this.f7066q.post(aVar);
        return true;
    }

    @Override // p038j.p
    public final boolean i(j jVar) {
        return false;
    }

    @Override // p038j.p
    public final void j(o oVar) {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p038j.p
    public final boolean k(t tVar) {
        boolean z4;
        if (tVar.hasVisibleItems()) {
            t tVar2 = tVar;
            while (true) {
                i iVar = tVar2.f6860w;
                if (iVar == this.f7063m) {
                    break;
                }
                tVar2 = (t) iVar;
            }
            j jVar = tVar2.x;
            ActionMenuView actionMenuView = this.f7066q;
            View view = null;
            view = null;
            if (actionMenuView != null) {
                int childCount = actionMenuView.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = actionMenuView.getChildAt(i4);
                    if ((childAt instanceof q) && ((q) childAt).getItemData() == jVar) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                tVar.x.getClass();
                int size = tVar.f6799f.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size) {
                        z4 = false;
                        break;
                    }
                    MenuItem item = tVar.getItem(i5);
                    if (item.isVisible() && item.getIcon() != null) {
                        z4 = true;
                        break;
                    }
                    i5++;
                }
                C0239f c0239f = new C0239f(this, this.f7062l, tVar, view);
                this.f7057C = c0239f;
                c0239f.g = z4;
                k kVar = c0239f.f6842i;
                if (kVar != null) {
                    kVar.o(z4);
                }
                C0239f c0239f2 = this.f7057C;
                if (!c0239f2.b()) {
                    if (c0239f2.f6839e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    c0239f2.d(0, 0, false, false);
                }
                o oVar = this.f7064o;
                if (oVar != null) {
                    oVar.i(tVar);
                }
                return true;
            }
        }
        return false;
    }
}
