package p034i;

import E.AbstractC0009j;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import p038j.j;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public CharSequence f5995A;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final /* synthetic */ d f5998D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Menu f5999a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6004h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6005i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6006j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f6007k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f6008l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6009m;
    public char n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6010o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public char f6011p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f6012q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f6013r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f6014s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f6015t;
    public boolean u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6016v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f6017w;
    public String x;
    public String y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CharSequence f6018z;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public ColorStateList f5996B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public PorterDuff.Mode f5997C = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6000b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6001c = 0;
    public int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6002e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6003f = true;
    public boolean g = true;

    public c(d dVar, Menu menu) {
        this.f5998D = dVar;
        this.f5999a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f5998D.f6023c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e5) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e5);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        boolean z4 = false;
        menuItem.setChecked(this.f6014s).setVisible(this.f6015t).setEnabled(this.u).setCheckable(this.f6013r >= 1).setTitleCondensed(this.f6008l).setIcon(this.f6009m);
        int i4 = this.f6016v;
        if (i4 >= 0) {
            menuItem.setShowAsAction(i4);
        }
        String str = this.y;
        d dVar = this.f5998D;
        if (str != null) {
            if (dVar.f6023c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (dVar.d == null) {
                dVar.d = d.a(dVar.f6023c);
            }
            Object obj = dVar.d;
            String str2 = this.y;
            b bVar = new b();
            bVar.f5993a = obj;
            Class<?> cls = obj.getClass();
            try {
                bVar.f5994b = cls.getMethod(str2, b.f5992c);
                menuItem.setOnMenuItemClickListener(bVar);
            } catch (Exception e5) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str2 + " in class " + cls.getName());
                inflateException.initCause(e5);
                throw inflateException;
            }
        }
        if (this.f6013r >= 2 && (menuItem instanceof j)) {
            j jVar = (j) menuItem;
            jVar.x = (jVar.x & (-5)) | 4;
        }
        String str3 = this.x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, d.f6019e, dVar.f6021a));
            z4 = true;
        }
        int i5 = this.f6017w;
        if (i5 > 0) {
            if (z4) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i5);
            }
        }
        CharSequence charSequence = this.f6018z;
        boolean z5 = menuItem instanceof j;
        if (z5) {
            ((j) menuItem).c(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0009j.q(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.f5995A;
        if (z5) {
            ((j) menuItem).e(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0009j.y(menuItem, charSequence2);
        }
        char c5 = this.n;
        int i6 = this.f6010o;
        if (z5) {
            ((j) menuItem).setAlphabeticShortcut(c5, i6);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0009j.o(menuItem, c5, i6);
        }
        char c6 = this.f6011p;
        int i7 = this.f6012q;
        if (z5) {
            ((j) menuItem).setNumericShortcut(c6, i7);
        } else if (Build.VERSION.SDK_INT >= 26) {
            AbstractC0009j.u(menuItem, c6, i7);
        }
        PorterDuff.Mode mode = this.f5997C;
        if (mode != null) {
            if (z5) {
                ((j) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                AbstractC0009j.t(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f5996B;
        if (colorStateList != null) {
            if (z5) {
                ((j) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                AbstractC0009j.s(menuItem, colorStateList);
            }
        }
    }
}
