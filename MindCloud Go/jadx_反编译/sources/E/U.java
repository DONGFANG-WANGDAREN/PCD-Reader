package E;

import android.annotation.SuppressLint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class U extends d0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static boolean f263m = false;
    public static Method n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static Class f264o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static Field f265p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static Field f266q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets f267c;
    public p093w.b[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p093w.b f268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h0 f269f;
    public p093w.b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f271i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f272j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect[][] f273k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Rect[][] f274l;

    public U(h0 h0Var, WindowInsets windowInsets) {
        super(h0Var);
        this.f268e = null;
        this.f273k = new Rect[10][];
        this.f274l = new Rect[10][];
        this.f267c = windowInsets;
    }

    private C0007h A(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return null;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (this.f291a.f298a.r()) {
            return C0007h.a(point.x, point.y, true, 0, 0, 0, 0);
        }
        C0015p c0015pT = k2.a.t(display, 0);
        C0015p c0015pT2 = k2.a.t(display, 1);
        C0015p c0015pT3 = k2.a.t(display, 2);
        C0015p c0015pT4 = k2.a.t(display, 3);
        return C0007h.a(point.x, point.y, false, c0015pT != null ? c0015pT.f311b : 0, c0015pT2 != null ? c0015pT2.f311b : 0, c0015pT3 != null ? c0015pT3.f311b : 0, c0015pT4 != null ? c0015pT4.f311b : 0);
    }

    private static List<Rect> B(Rect[][] rectArr, int i4) {
        Rect[] rectArr2;
        Rect[] rectArr3 = null;
        for (int i5 = 1; i5 <= 512; i5 <<= 1) {
            if ((i4 & i5) != 0 && (rectArr2 = rectArr[p000a.a.R(i5)]) != null) {
                if (rectArr3 == null) {
                    rectArr3 = rectArr2;
                } else {
                    Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                    System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                    System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                    rectArr3 = rectArr4;
                }
            }
        }
        return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
    }

    private Rect[] C(p093w.b bVar) {
        ArrayList arrayList = new ArrayList();
        int i4 = bVar.f9022a;
        int i5 = bVar.d;
        int i6 = bVar.f9024c;
        int i7 = bVar.f9023b;
        if (i4 != 0) {
            arrayList.add(new Rect(0, 0, bVar.f9022a, this.f271i));
        }
        if (i7 != 0) {
            arrayList.add(new Rect(0, 0, this.f272j, i7));
        }
        if (i6 != 0) {
            int i8 = this.f272j;
            arrayList.add(new Rect(i8 - i6, 0, i8, this.f271i));
        }
        if (i5 != 0) {
            int i9 = this.f271i;
            arrayList.add(new Rect(0, i9 - i5, this.f272j, i9));
        }
        return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
    }

    @SuppressLint({"WrongConstant"})
    private p093w.b D(int i4, boolean z4) {
        p093w.b bVarA = p093w.b.f9021e;
        for (int i5 = 1; i5 <= 512; i5 <<= 1) {
            if ((i4 & i5) != 0) {
                bVarA = p093w.b.a(bVarA, E(i5, z4));
            }
        }
        return bVarA;
    }

    private p093w.b G() {
        h0 h0Var = this.f269f;
        return h0Var != null ? h0Var.f298a.j() : p093w.b.f9021e;
    }

    private p093w.b H(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f263m) {
            J();
        }
        Method method = n;
        if (method != null && f264o != null && f265p != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f265p.get(f266q.get(objInvoke));
                if (rect != null) {
                    return p093w.b.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e5) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e5.getMessage(), e5);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static void J() {
        try {
            n = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f264o = cls;
            f265p = cls.getDeclaredField("mVisibleInsets");
            f266q = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f265p.setAccessible(true);
            f266q.setAccessible(true);
        } catch (ReflectiveOperationException e5) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e5.getMessage(), e5);
        }
        f263m = true;
    }

    public static boolean L(int i4, int i5) {
        return (i4 & 6) == (i5 & 6);
    }

    public p093w.b E(int i4, boolean z4) {
        p093w.b bVarJ;
        int i5;
        p093w.b bVar = p093w.b.f9021e;
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 == 8) {
                    p093w.b[] bVarArr = this.d;
                    bVarJ = bVarArr != null ? bVarArr[p000a.a.R(8)] : null;
                    if (bVarJ != null) {
                        return bVarJ;
                    }
                    p093w.b bVarL = l();
                    p093w.b bVarG = G();
                    int i6 = bVarL.d;
                    if (i6 > bVarG.d) {
                        return p093w.b.b(0, 0, 0, i6);
                    }
                    p093w.b bVar2 = this.g;
                    if (bVar2 != null && !bVar2.equals(bVar) && (i5 = this.g.d) > bVarG.d) {
                        return p093w.b.b(0, 0, 0, i5);
                    }
                } else {
                    if (i4 == 16) {
                        return k();
                    }
                    if (i4 == 32) {
                        return i();
                    }
                    if (i4 == 64) {
                        return m();
                    }
                    if (i4 == 128) {
                        h0 h0Var = this.f269f;
                        C0005f c0005fG = h0Var != null ? h0Var.f298a.g() : g();
                        if (c0005fG != null) {
                            int i7 = Build.VERSION.SDK_INT;
                            return p093w.b.b(i7 >= 28 ? AbstractC0004e.g(c0005fG.f292a) : 0, i7 >= 28 ? AbstractC0004e.i(c0005fG.f292a) : 0, i7 >= 28 ? AbstractC0004e.h(c0005fG.f292a) : 0, i7 >= 28 ? AbstractC0004e.f(c0005fG.f292a) : 0);
                        }
                    }
                }
            } else {
                if (z4) {
                    p093w.b bVarG2 = G();
                    p093w.b bVarJ2 = j();
                    return p093w.b.b(Math.max(bVarG2.f9022a, bVarJ2.f9022a), 0, Math.max(bVarG2.f9024c, bVarJ2.f9024c), Math.max(bVarG2.d, bVarJ2.d));
                }
                if ((this.f270h & 2) == 0) {
                    p093w.b bVarL2 = l();
                    h0 h0Var2 = this.f269f;
                    bVarJ = h0Var2 != null ? h0Var2.f298a.j() : null;
                    int iMin = bVarL2.d;
                    if (bVarJ != null) {
                        iMin = Math.min(iMin, bVarJ.d);
                    }
                    return p093w.b.b(bVarL2.f9022a, 0, bVarL2.f9024c, iMin);
                }
            }
        } else {
            if (z4) {
                return p093w.b.b(0, Math.max(G().f9023b, l().f9023b), 0, 0);
            }
            if ((this.f270h & 4) == 0) {
                return p093w.b.b(0, l().f9023b, 0, 0);
            }
        }
        return bVar;
    }

    public p093w.b F(int i4) {
        return D(i4, true);
    }

    public boolean I(int i4) {
        if (i4 != 1 && i4 != 2) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 8 && i4 != 128) {
                return true;
            }
        }
        return !E(i4, false).equals(p093w.b.f9021e);
    }

    public void K(p093w.b bVar) {
        this.g = bVar;
    }

    @Override // E.d0
    public void d(View view) {
        this.f272j = view.getWidth();
        this.f271i = view.getHeight();
        p093w.b bVarH = H(view);
        if (bVarH == null) {
            bVarH = p093w.b.f9021e;
        }
        K(bVarH);
    }

    @Override // E.d0
    public List<Rect> e(int i4) {
        return B(this.f273k, i4);
    }

    @Override // E.d0
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        U u = (U) obj;
        return Objects.equals(this.g, u.g) && L(this.f270h, u.f270h);
    }

    @Override // E.d0
    public List<Rect> f(int i4) {
        return B(this.f274l, i4);
    }

    @Override // E.d0
    public p093w.b h(int i4) {
        return D(i4, false);
    }

    @Override // E.d0
    public final p093w.b l() {
        if (this.f268e == null) {
            WindowInsets windowInsets = this.f267c;
            this.f268e = p093w.b.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f268e;
    }

    @Override // E.d0
    public void n(View view) {
        A(view);
    }

    @Override // E.d0
    @SuppressLint({"WrongConstant"})
    public void o() {
        for (int i4 = 1; i4 <= 512; i4 <<= 1) {
            int iR = p000a.a.R(i4);
            this.f273k[iR] = C(h(i4));
            if (i4 != 8) {
                this.f274l[iR] = C(F(i4));
            }
        }
    }

    @Override // E.d0
    public h0 p(int i4, int i5, int i6, int i7) {
        T m4;
        h0 h0VarC = h0.c(this.f267c, null);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 36) {
            m4 = new S(h0VarC);
        } else if (i8 >= 35) {
            m4 = new Q(h0VarC);
        } else if (i8 >= 34) {
            m4 = new P(h0VarC);
        } else if (i8 >= 31) {
            m4 = new O(h0VarC);
        } else if (i8 >= 30) {
            m4 = new N(h0VarC);
        } else {
            m4 = i8 >= 29 ? new M(h0VarC) : new K(h0VarC);
        }
        m4.h(h0.a(l(), i4, i5, i6, i7));
        m4.f(h0.a(j(), i4, i5, i6, i7));
        return m4.b();
    }

    @Override // E.d0
    public boolean r() {
        return this.f267c.isRound();
    }

    @Override // E.d0
    @SuppressLint({"WrongConstant"})
    public boolean s(int i4) {
        for (int i5 = 1; i5 <= 512; i5 <<= 1) {
            if ((i4 & i5) != 0 && !I(i5)) {
                return false;
            }
        }
        return true;
    }

    @Override // E.d0
    public void u(p093w.b[] bVarArr) {
        this.d = bVarArr;
    }

    @Override // E.d0
    public void v(h0 h0Var) {
        this.f269f = h0Var;
    }

    @Override // E.d0
    public void x(int i4) {
        this.f270h = i4;
    }

    @Override // E.d0
    public void y(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.f273k = (Rect[][]) rectArr.clone();
    }

    @Override // E.d0
    public void z(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.f274l = (Rect[][]) rectArr.clone();
    }

    @Override // E.d0
    public void t(C0007h c0007h) {
    }
}
