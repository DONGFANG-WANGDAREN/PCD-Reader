package p038j;

import E.H;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.mindcloudgo.go.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p030g3.n;
import p042k.AbstractC0244h0;
import p042k.AbstractC0246i0;
import p042k.C0250k0;
import p042k.C0252l0;
import p042k.r;

/* JADX INFO: loaded from: classes.dex */
public final class f extends k implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f6768A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f6769B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f6770C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f6771D;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f6773F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public o f6774G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public ViewTreeObserver f6775H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public PopupWindow.OnDismissListener f6776I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f6777J;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Context f6778l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f6779m;
    public final int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f6780o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Handler f6781p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c f6784s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final d f6785t;
    public View x;
    public View y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f6788z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f6782q = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f6783r = new ArrayList();
    public final n u = new n(7, this);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6786v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f6787w = 0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f6772E = false;

    public f(Context context, View view, int i4, boolean z4) {
        int i5 = 0;
        this.f6784s = new c(this, i5);
        this.f6785t = new d(this, i5);
        this.f6778l = context;
        this.x = view;
        this.n = i4;
        this.f6780o = z4;
        Field field = H.f249a;
        this.f6788z = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f6779m = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f6781p = new Handler();
    }

    @Override // p038j.p
    public final void a(i iVar, boolean z4) {
        ArrayList arrayList = this.f6783r;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            } else if (iVar == ((e) arrayList.get(i4)).f6766b) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 < 0) {
            return;
        }
        int i5 = i4 + 1;
        if (i5 < arrayList.size()) {
            ((e) arrayList.get(i5)).f6766b.c(false);
        }
        e eVar = (e) arrayList.remove(i4);
        i iVar2 = eVar.f6766b;
        C0252l0 c0252l0 = eVar.f6765a;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = iVar2.f6810s;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            p pVar = (p) weakReference.get();
            if (pVar == null || pVar == this) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        if (this.f6777J) {
            AbstractC0244h0.b(c0252l0.f7041F, null);
            c0252l0.f7041F.setAnimationStyle(0);
        }
        c0252l0.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f6788z = ((e) arrayList.get(size2 - 1)).f6767c;
        } else {
            View view = this.x;
            Field field = H.f249a;
            this.f6788z = view.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z4) {
                ((e) arrayList.get(0)).f6766b.c(false);
                return;
            }
            return;
        }
        dismiss();
        o oVar = this.f6774G;
        if (oVar != null) {
            oVar.a(iVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f6775H;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f6775H.removeGlobalOnLayoutListener(this.f6784s);
            }
            this.f6775H = null;
        }
        this.y.removeOnAttachStateChangeListener(this.f6785t);
        this.f6776I.onDismiss();
    }

    @Override // p038j.r
    public final void b() {
        if (h()) {
            return;
        }
        ArrayList arrayList = this.f6782q;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            u((i) it.next());
        }
        arrayList.clear();
        View view = this.x;
        this.y = view;
        if (view != null) {
            boolean z4 = this.f6775H == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f6775H = viewTreeObserver;
            if (z4) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f6784s);
            }
            this.y.addOnAttachStateChangeListener(this.f6785t);
        }
    }

    @Override // p038j.p
    public final void d() {
        Iterator it = this.f6783r.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((e) it.next()).f6765a.f7044m.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((g) adapter).notifyDataSetChanged();
        }
    }

    @Override // p038j.r
    public final void dismiss() {
        ArrayList arrayList = this.f6783r;
        int size = arrayList.size();
        if (size > 0) {
            e[] eVarArr = (e[]) arrayList.toArray(new e[size]);
            for (int i4 = size - 1; i4 >= 0; i4--) {
                e eVar = eVarArr[i4];
                if (eVar.f6765a.f7041F.isShowing()) {
                    eVar.f6765a.dismiss();
                }
            }
        }
    }

    @Override // p038j.r
    public final ListView e() {
        ArrayList arrayList = this.f6783r;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((e) arrayList.get(arrayList.size() - 1)).f6765a.f7044m;
    }

    @Override // p038j.p
    public final boolean g() {
        return false;
    }

    @Override // p038j.r
    public final boolean h() {
        ArrayList arrayList = this.f6783r;
        return arrayList.size() > 0 && ((e) arrayList.get(0)).f6765a.f7041F.isShowing();
    }

    @Override // p038j.p
    public final void j(o oVar) {
        this.f6774G = oVar;
    }

    @Override // p038j.p
    public final boolean k(t tVar) {
        for (e eVar : this.f6783r) {
            if (tVar == eVar.f6766b) {
                eVar.f6765a.f7044m.requestFocus();
                return true;
            }
        }
        if (!tVar.hasVisibleItems()) {
            return false;
        }
        l(tVar);
        o oVar = this.f6774G;
        if (oVar != null) {
            oVar.i(tVar);
        }
        return true;
    }

    @Override // p038j.k
    public final void l(i iVar) {
        iVar.b(this, this.f6778l);
        if (h()) {
            u(iVar);
        } else {
            this.f6782q.add(iVar);
        }
    }

    @Override // p038j.k
    public final void n(View view) {
        if (this.x != view) {
            this.x = view;
            int i4 = this.f6786v;
            Field field = H.f249a;
            this.f6787w = Gravity.getAbsoluteGravity(i4, view.getLayoutDirection());
        }
    }

    @Override // p038j.k
    public final void o(boolean z4) {
        this.f6772E = z4;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        e eVar;
        ArrayList arrayList = this.f6783r;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                eVar = null;
                break;
            }
            eVar = (e) arrayList.get(i4);
            if (!eVar.f6765a.f7041F.isShowing()) {
                break;
            } else {
                i4++;
            }
        }
        if (eVar != null) {
            eVar.f6766b.c(false);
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
        if (this.f6786v != i4) {
            this.f6786v = i4;
            View view = this.x;
            Field field = H.f249a;
            this.f6787w = Gravity.getAbsoluteGravity(i4, view.getLayoutDirection());
        }
    }

    @Override // p038j.k
    public final void q(int i4) {
        this.f6768A = true;
        this.f6770C = i4;
    }

    @Override // p038j.k
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.f6776I = onDismissListener;
    }

    @Override // p038j.k
    public final void s(boolean z4) {
        this.f6773F = z4;
    }

    @Override // p038j.k
    public final void t(int i4) {
        this.f6769B = true;
        this.f6771D = i4;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:105:0x0205  */
    /* JADX WARN: Code duplicated, block: B:115:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x011c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0124  */
    /* JADX WARN: Code duplicated, block: B:66:0x013a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0169  */
    /* JADX WARN: Code duplicated, block: B:71:0x0175  */
    /* JADX WARN: Code duplicated, block: B:73:0x0178  */
    /* JADX WARN: Code duplicated, block: B:74:0x017a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0182  */
    /* JADX WARN: Code duplicated, block: B:79:0x0184  */
    /* JADX WARN: Code duplicated, block: B:82:0x018e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0193  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:89:0x01cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:91:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d3 A[PHI: r5
      0x01d3: PHI (r5v17 int) = (r5v9 int), (r5v18 int) binds: [B:93:0x01d5, B:91:0x01cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x01d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ec  */
    public final void u(i iVar) {
        boolean z4;
        int i4;
        e eVar;
        View childAt;
        Rect rect;
        Rect rect2;
        int i5;
        r rVar;
        C0250k0 c0250k0;
        int[] iArr;
        Rect rect3;
        int i6;
        boolean z5;
        int[] iArr2;
        int[] iArr3;
        int i7;
        int i8;
        int width;
        Method method;
        MenuItem item;
        g gVar;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.f6778l;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        g gVar2 = new g(iVar, layoutInflaterFrom, this.f6780o, R.layout.abc_cascading_menu_item_layout);
        if (!h() && this.f6772E) {
            gVar2.f6791m = true;
        } else if (h()) {
            int size = iVar.f6799f.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size) {
                    z4 = false;
                    break;
                }
                MenuItem item2 = iVar.getItem(i9);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z4 = true;
                    break;
                }
                i9++;
            }
            gVar2.f6791m = z4;
        }
        int iM = k.m(gVar2, context, this.f6779m);
        C0252l0 c0252l0 = new C0252l0(context, this.n);
        c0252l0.f7081I = this.u;
        c0252l0.f7052w = this;
        c0252l0.f7041F.setOnDismissListener(this);
        c0252l0.f7051v = this.x;
        c0252l0.f7050t = this.f6787w;
        c0252l0.f7040E = true;
        c0252l0.f7041F.setFocusable(true);
        c0252l0.f7041F.setInputMethodMode(2);
        c0252l0.a(gVar2);
        Drawable background = c0252l0.f7041F.getBackground();
        if (background != null) {
            Rect rect4 = c0252l0.f7038C;
            background.getPadding(rect4);
            c0252l0.n = rect4.left + rect4.right + iM;
        } else {
            c0252l0.n = iM;
        }
        c0252l0.f7050t = this.f6787w;
        ArrayList arrayList = this.f6783r;
        if (arrayList.size() > 0) {
            eVar = (e) arrayList.get(arrayList.size() - 1);
            i iVar2 = eVar.f6766b;
            int size2 = iVar2.f6799f.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size2) {
                    item = null;
                    break;
                }
                item = iVar2.getItem(i10);
                if (item.hasSubMenu() && iVar == item.getSubMenu()) {
                    break;
                } else {
                    i10++;
                }
            }
            if (item != null) {
                C0250k0 c0250k1 = eVar.f6765a.f7044m;
                ListAdapter adapter = c0250k1.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    gVar = (g) headerViewListAdapter.getWrappedAdapter();
                } else {
                    gVar = (g) adapter;
                    headersCount = 0;
                }
                int count = gVar.getCount();
                i4 = 1;
                int i11 = 0;
                while (true) {
                    if (i11 >= count) {
                        i11 = -1;
                        break;
                    } else if (item == gVar.getItem(i11)) {
                        break;
                    } else {
                        i11++;
                    }
                }
                childAt = (i11 != -1 && (firstVisiblePosition = (i11 + headersCount) - c0250k1.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < c0250k1.getChildCount()) ? c0250k1.getChildAt(firstVisiblePosition) : null;
                if (childAt != null) {
                    i5 = Build.VERSION.SDK_INT;
                    rVar = c0252l0.f7041F;
                    if (i5 <= 28) {
                        method = C0252l0.f7080J;
                        if (method != null) {
                            try {
                                method.invoke(rVar, Boolean.FALSE);
                            } catch (Exception unused) {
                                Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                            }
                        }
                    } else {
                        AbstractC0246i0.a(rVar, false);
                    }
                    AbstractC0244h0.a(c0252l0.f7041F, null);
                    c0250k0 = ((e) arrayList.get(arrayList.size() - 1)).f6765a.f7044m;
                    iArr = new int[2];
                    c0250k0.getLocationOnScreen(iArr);
                    rect3 = new Rect();
                    this.y.getWindowVisibleDisplayFrame(rect3);
                    if (this.f6788z == i4) {
                        if (c0250k0.getWidth() + iArr[0] + iM > rect3.right) {
                            i6 = 0;
                        } else {
                            i6 = 1;
                        }
                    } else if (iArr[0] - iM < 0) {
                        i6 = 1;
                    } else {
                        i6 = 0;
                    }
                    if (i6 == 1) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    this.f6788z = i6;
                    if (Build.VERSION.SDK_INT >= 26) {
                        c0252l0.f7051v = childAt;
                        i8 = 0;
                        i7 = 0;
                    } else {
                        iArr2 = new int[2];
                        this.x.getLocationOnScreen(iArr2);
                        iArr3 = new int[2];
                        childAt.getLocationOnScreen(iArr3);
                        if ((this.f6787w & 7) == 5) {
                            iArr2[0] = this.x.getWidth() + iArr2[0];
                            iArr3[0] = childAt.getWidth() + iArr3[0];
                        }
                        i7 = iArr3[0] - iArr2[0];
                        i8 = iArr3[1] - iArr2[1];
                    }
                    if ((this.f6787w & 5) == 5) {
                        if (z5) {
                            width = i7 + iM;
                        } else {
                            iM = childAt.getWidth();
                            width = i7 - iM;
                        }
                    } else if (z5) {
                        width = i7 + childAt.getWidth();
                    } else {
                        width = i7 - iM;
                    }
                    c0252l0.f7045o = width;
                    c0252l0.f7049s = true;
                    c0252l0.f7048r = true;
                    c0252l0.f7046p = i8;
                    c0252l0.f7047q = true;
                } else {
                    if (this.f6768A) {
                        c0252l0.f7045o = this.f6770C;
                    }
                    if (this.f6769B) {
                        c0252l0.f7046p = this.f6771D;
                        c0252l0.f7047q = true;
                    }
                    rect = this.f6834k;
                    if (rect != null) {
                        rect2 = new Rect(rect);
                    } else {
                        rect2 = null;
                    }
                    c0252l0.f7039D = rect2;
                }
                arrayList.add(new e(c0252l0, iVar, this.f6788z));
                c0252l0.b();
                C0250k0 c0250k2 = c0252l0.f7044m;
                c0250k2.setOnKeyListener(this);
                if (eVar == null || !this.f6773F || iVar.f6804l == null) {
                    return;
                }
                FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c0250k2, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                frameLayout.setEnabled(false);
                textView.setText(iVar.f6804l);
                c0250k2.addHeaderView(frameLayout, null, false);
                c0252l0.b();
                return;
            }
            i4 = 1;
        } else {
            i4 = 1;
            eVar = null;
        }
        if (childAt != null) {
            i5 = Build.VERSION.SDK_INT;
            rVar = c0252l0.f7041F;
            if (i5 <= 28) {
                method = C0252l0.f7080J;
                if (method != null) {
                    method.invoke(rVar, Boolean.FALSE);
                }
            } else {
                AbstractC0246i0.a(rVar, false);
            }
            AbstractC0244h0.a(c0252l0.f7041F, null);
            c0250k0 = ((e) arrayList.get(arrayList.size() - 1)).f6765a.f7044m;
            iArr = new int[2];
            c0250k0.getLocationOnScreen(iArr);
            rect3 = new Rect();
            this.y.getWindowVisibleDisplayFrame(rect3);
            if (this.f6788z == i4) {
                if (c0250k0.getWidth() + iArr[0] + iM > rect3.right) {
                    i6 = 0;
                } else {
                    i6 = 1;
                }
            } else if (iArr[0] - iM < 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            if (i6 == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.f6788z = i6;
            if (Build.VERSION.SDK_INT >= 26) {
                c0252l0.f7051v = childAt;
                i8 = 0;
                i7 = 0;
            } else {
                iArr2 = new int[2];
                this.x.getLocationOnScreen(iArr2);
                iArr3 = new int[2];
                childAt.getLocationOnScreen(iArr3);
                if ((this.f6787w & 7) == 5) {
                    iArr2[0] = this.x.getWidth() + iArr2[0];
                    iArr3[0] = childAt.getWidth() + iArr3[0];
                }
                i7 = iArr3[0] - iArr2[0];
                i8 = iArr3[1] - iArr2[1];
            }
            if ((this.f6787w & 5) == 5) {
                if (z5) {
                    width = i7 + iM;
                } else {
                    iM = childAt.getWidth();
                    width = i7 - iM;
                }
            } else if (z5) {
                width = i7 + childAt.getWidth();
            } else {
                width = i7 - iM;
            }
            c0252l0.f7045o = width;
            c0252l0.f7049s = true;
            c0252l0.f7048r = true;
            c0252l0.f7046p = i8;
            c0252l0.f7047q = true;
        } else {
            if (this.f6768A) {
                c0252l0.f7045o = this.f6770C;
            }
            if (this.f6769B) {
                c0252l0.f7046p = this.f6771D;
                c0252l0.f7047q = true;
            }
            rect = this.f6834k;
            if (rect != null) {
                rect2 = new Rect(rect);
            } else {
                rect2 = null;
            }
            c0252l0.f7039D = rect2;
        }
        arrayList.add(new e(c0252l0, iVar, this.f6788z));
        c0252l0.b();
        C0250k0 c0250k3 = c0252l0.f7044m;
        c0250k3.setOnKeyListener(this);
        if (eVar == null) {
        }
    }
}
