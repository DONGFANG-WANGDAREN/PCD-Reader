package p038j;

import E.AbstractC0004e;
import E.I;
import S.g;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.widget.ActionMenuView;
import io.sentry.ProfileChunk;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p030g3.n;
import p042k.InterfaceC0251l;
import p042k.L0;

/* JADX INFO: loaded from: classes.dex */
public class i implements Menu {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f6794v = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f6796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6797c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n f6798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f6799f;
    public final ArrayList g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f6801i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f6802j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6803k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f6804l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f6805m;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public j f6811t;
    public boolean n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f6806o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f6807p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f6808q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f6809r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final CopyOnWriteArrayList f6810s = new CopyOnWriteArrayList();
    public boolean u = false;

    public i(Context context) {
        boolean zQ;
        boolean z4 = false;
        this.f6795a = context;
        Resources resources = context.getResources();
        this.f6796b = resources;
        this.f6799f = new ArrayList();
        this.g = new ArrayList();
        this.f6800h = true;
        this.f6801i = new ArrayList();
        this.f6802j = new ArrayList();
        this.f6803k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = I.f252a;
            if (Build.VERSION.SDK_INT >= 28) {
                zQ = AbstractC0004e.q(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", ProfileChunk.PLATFORM_ANDROID);
                zQ = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zQ) {
                z4 = true;
            }
        }
        this.d = z4;
    }

    public final j a(int i4, int i5, int i6, CharSequence charSequence) {
        int i7;
        int i8 = ((-65536) & i6) >> 16;
        if (i8 < 0 || i8 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i9 = (f6794v[i8] << 16) | (65535 & i6);
        j jVar = new j(this, i4, i5, i6, i9, charSequence);
        ArrayList arrayList = this.f6799f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((j) arrayList.get(size)).d <= i9) {
                i7 = size + 1;
                arrayList.add(i7, jVar);
                o(true);
                return jVar;
            }
        }
        i7 = 0;
        arrayList.add(i7, jVar);
        o(true);
        return jVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i4, int i5, int i6, ComponentName componentName, Intent[] intentArr, Intent intent, int i7, MenuItem[] menuItemArr) {
        int i8;
        PackageManager packageManager = this.f6795a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i7 & 1) == 0) {
            removeGroup(i4);
        }
        for (int i9 = 0; i9 < size; i9++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i9);
            int i10 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i10 < 0 ? intent : intentArr[i10]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            j jVarA = a(i4, i5, i6, resolveInfo.loadLabel(packageManager));
            jVarA.setIcon(resolveInfo.loadIcon(packageManager));
            jVarA.g = intent2;
            if (menuItemArr != null && (i8 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i8] = jVarA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(p pVar, Context context) {
        this.f6810s.add(new WeakReference(pVar));
        pVar.f(context, this);
        this.f6803k = true;
    }

    public final void c(boolean z4) {
        if (this.f6808q) {
            return;
        }
        this.f6808q = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f6810s;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            p pVar = (p) weakReference.get();
            if (pVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                pVar.a(this, z4);
            }
        }
        this.f6808q = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        j jVar = this.f6811t;
        if (jVar != null) {
            d(jVar);
        }
        this.f6799f.clear();
        o(true);
    }

    public final void clearHeader() {
        this.f6804l = null;
        o(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(j jVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f6810s;
        boolean zI = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f6811t == jVar) {
            s();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                p pVar = (p) weakReference.get();
                if (pVar != null) {
                    zI = pVar.i(jVar);
                    if (zI) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            r();
            if (zI) {
                this.f6811t = null;
            }
        }
        return zI;
    }

    public boolean e(i iVar, MenuItem menuItem) {
        InterfaceC0251l interfaceC0251l;
        n nVar = this.f6798e;
        if (nVar == null || (interfaceC0251l = ((ActionMenuView) nVar.f5707l).f3453I) == null) {
            return false;
        }
        Iterator it = ((L0) interfaceC0251l).f6950a.f3564Q.f299a.iterator();
        if (!it.hasNext()) {
            return false;
        }
        ((g) it.next()).getClass();
        throw null;
    }

    public boolean f(j jVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f6810s;
        boolean zC = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        s();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            p pVar = (p) weakReference.get();
            if (pVar != null) {
                zC = pVar.c(jVar);
                if (zC) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        r();
        if (zC) {
            this.f6811t = jVar;
        }
        return zC;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i4) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f6799f;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            j jVar = (j) arrayList.get(i5);
            if (jVar.f6814a == i4) {
                return jVar;
            }
            if (jVar.hasSubMenu() && (menuItemFindItem = jVar.f6825o.findItem(i4)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public final j g(int i4, KeyEvent keyEvent) {
        ArrayList arrayList = this.f6809r;
        arrayList.clear();
        h(arrayList, i4, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (j) arrayList.get(0);
        }
        boolean zM = m();
        for (int i5 = 0; i5 < size; i5++) {
            j jVar = (j) arrayList.get(i5);
            char c5 = zM ? jVar.f6821j : jVar.f6819h;
            char[] cArr = keyData.meta;
            if ((c5 == cArr[0] && (metaState & 2) == 0) || ((c5 == cArr[2] && (metaState & 2) != 0) || (zM && c5 == '\b' && i4 == 67))) {
                return jVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i4) {
        return (MenuItem) this.f6799f.get(i4);
    }

    public final void h(List list, int i4, KeyEvent keyEvent) {
        boolean zM = m();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i4 == 67) {
            ArrayList arrayList = this.f6799f;
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                j jVar = (j) arrayList.get(i5);
                if (jVar.hasSubMenu()) {
                    jVar.f6825o.h(list, i4, keyEvent);
                }
                char c5 = zM ? jVar.f6821j : jVar.f6819h;
                if ((modifiers & 69647) == ((zM ? jVar.f6822k : jVar.f6820i) & 69647) && c5 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c5 == cArr[0] || c5 == cArr[2] || (zM && c5 == '\b' && i4 == 67)) && jVar.isEnabled()) {
                        list.add(jVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        ArrayList arrayList = this.f6799f;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((j) arrayList.get(i4)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList arrayListK = k();
        if (this.f6803k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f6810s;
            boolean zG = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                p pVar = (p) weakReference.get();
                if (pVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zG |= pVar.g();
                }
            }
            ArrayList arrayList = this.f6801i;
            ArrayList arrayList2 = this.f6802j;
            if (zG) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListK.size();
                for (int i4 = 0; i4 < size; i4++) {
                    j jVar = (j) arrayListK.get(i4);
                    if ((jVar.x & 32) == 32) {
                        arrayList.add(jVar);
                    } else {
                        arrayList2.add(jVar);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(k());
            }
            this.f6803k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i4, KeyEvent keyEvent) {
        return g(i4, keyEvent) != null;
    }

    public final ArrayList k() {
        boolean z4 = this.f6800h;
        ArrayList arrayList = this.g;
        if (!z4) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f6799f;
        int size = arrayList2.size();
        for (int i4 = 0; i4 < size; i4++) {
            j jVar = (j) arrayList2.get(i4);
            if (jVar.isVisible()) {
                arrayList.add(jVar);
            }
        }
        this.f6800h = false;
        this.f6803k = true;
        return arrayList;
    }

    public boolean l() {
        return this.u;
    }

    public boolean m() {
        return this.f6797c;
    }

    public boolean n() {
        return this.d;
    }

    public final void o(boolean z4) {
        if (this.n) {
            this.f6806o = true;
            if (z4) {
                this.f6807p = true;
                return;
            }
            return;
        }
        if (z4) {
            this.f6800h = true;
            this.f6803k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f6810s;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        s();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            p pVar = (p) weakReference.get();
            if (pVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                pVar.d();
            }
        }
        r();
    }

    public final boolean p(MenuItem menuItem, k kVar, int i4) {
        boolean zExpandActionView;
        j jVar = (j) menuItem;
        boolean zK = false;
        if (jVar == null || !jVar.isEnabled()) {
            return false;
        }
        i iVar = jVar.n;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = jVar.f6826p;
        if ((onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(jVar)) && !iVar.e(iVar, jVar)) {
            Intent intent = jVar.g;
            if (intent != null) {
                try {
                    iVar.f6795a.startActivity(intent);
                    zExpandActionView = true;
                } catch (ActivityNotFoundException e5) {
                    Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e5);
                    zExpandActionView = false;
                }
            }
            zExpandActionView = false;
        } else {
            zExpandActionView = true;
        }
        if ((jVar.y & 8) != 0 && jVar.f6833z != null) {
            zExpandActionView |= jVar.expandActionView();
            if (zExpandActionView) {
                c(true);
            }
        } else if (jVar.hasSubMenu()) {
            if ((i4 & 4) == 0) {
                c(false);
            }
            if (!jVar.hasSubMenu()) {
                t tVar = new t(this.f6795a, this, jVar);
                jVar.f6825o = tVar;
                tVar.setHeaderTitle(jVar.f6817e);
            }
            t tVar2 = jVar.f6825o;
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f6810s;
            if (!copyOnWriteArrayList.isEmpty()) {
                zK = kVar != null ? kVar.k(tVar2) : false;
                for (WeakReference weakReference : copyOnWriteArrayList) {
                    p pVar = (p) weakReference.get();
                    if (pVar == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zK) {
                        zK = pVar.k(tVar2);
                    }
                }
            }
            zExpandActionView |= zK;
            if (!zExpandActionView) {
                c(true);
            }
        } else if ((i4 & 1) == 0) {
            c(true);
        }
        return zExpandActionView;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i4, int i5) {
        return p(findItem(i4), null, i5);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i4, KeyEvent keyEvent, int i5) {
        j jVarG = g(i4, keyEvent);
        boolean zP = jVarG != null ? p(jVarG, null, i5) : false;
        if ((i5 & 2) != 0) {
            c(true);
        }
        return zP;
    }

    public final void q(int i4, CharSequence charSequence, int i5, View view) {
        if (view != null) {
            this.f6805m = view;
            this.f6804l = null;
        } else {
            if (i4 > 0) {
                this.f6804l = this.f6796b.getText(i4);
            } else if (charSequence != null) {
                this.f6804l = charSequence;
            }
            if (i5 > 0) {
                this.f6795a.getDrawable(i5);
            }
        }
        o(false);
    }

    public final void r() {
        this.n = false;
        if (this.f6806o) {
            this.f6806o = false;
            o(this.f6807p);
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i4) {
        ArrayList arrayList = this.f6799f;
        int size = arrayList.size();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                i6 = -1;
                break;
            } else if (((j) arrayList.get(i6)).f6815b == i4) {
                break;
            } else {
                i6++;
            }
        }
        if (i6 >= 0) {
            int size2 = arrayList.size() - i6;
            while (true) {
                int i7 = i5 + 1;
                if (i5 >= size2 || ((j) arrayList.get(i6)).f6815b != i4) {
                    break;
                }
                if (i6 >= 0) {
                    ArrayList arrayList2 = this.f6799f;
                    if (i6 < arrayList2.size()) {
                        arrayList2.remove(i6);
                    }
                }
                i5 = i7;
            }
            o(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i4) {
        ArrayList arrayList = this.f6799f;
        int size = arrayList.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                i5 = -1;
                break;
            } else if (((j) arrayList.get(i5)).f6814a == i4) {
                break;
            } else {
                i5++;
            }
        }
        if (i5 >= 0) {
            ArrayList arrayList2 = this.f6799f;
            if (i5 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i5);
            o(true);
        }
    }

    public final void s() {
        if (this.n) {
            return;
        }
        this.n = true;
        this.f6806o = false;
        this.f6807p = false;
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i4, boolean z4, boolean z5) {
        ArrayList arrayList = this.f6799f;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            j jVar = (j) arrayList.get(i5);
            if (jVar.f6815b == i4) {
                jVar.x = (jVar.x & (-5)) | (z5 ? 4 : 0);
                jVar.setCheckable(z4);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z4) {
        this.u = z4;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i4, boolean z4) {
        ArrayList arrayList = this.f6799f;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            j jVar = (j) arrayList.get(i5);
            if (jVar.f6815b == i4) {
                jVar.setEnabled(z4);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i4, boolean z4) {
        ArrayList arrayList = this.f6799f;
        int size = arrayList.size();
        boolean z5 = false;
        for (int i5 = 0; i5 < size; i5++) {
            j jVar = (j) arrayList.get(i5);
            if (jVar.f6815b == i4) {
                int i6 = jVar.x;
                int i7 = (i6 & (-9)) | (z4 ? 0 : 8);
                jVar.x = i7;
                if (i6 != i7) {
                    z5 = true;
                }
            }
        }
        if (z5) {
            o(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z4) {
        this.f6797c = z4;
        o(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f6799f.size();
    }

    @Override // android.view.Menu
    public final MenuItem add(int i4) {
        return a(0, 0, 0, this.f6796b.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i4) {
        return addSubMenu(0, 0, 0, this.f6796b.getString(i4));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i4, int i5, int i6, CharSequence charSequence) {
        return a(i4, i5, i6, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i4, int i5, int i6, CharSequence charSequence) {
        j jVarA = a(i4, i5, i6, charSequence);
        t tVar = new t(this.f6795a, this, jVarA);
        jVarA.f6825o = tVar;
        tVar.setHeaderTitle(jVarA.f6817e);
        return tVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i4, int i5, int i6, int i7) {
        return a(i4, i5, i6, this.f6796b.getString(i7));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i4, int i5, int i6, int i7) {
        return addSubMenu(i4, i5, i6, this.f6796b.getString(i7));
    }

    public i j() {
        return this;
    }
}
