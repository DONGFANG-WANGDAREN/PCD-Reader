package p038j;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import d4.a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j implements MenuItem {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public MenuItem.OnActionExpandListener f6812A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6816c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f6817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f6818f;
    public Intent g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char f6819h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public char f6821j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f6823l;
    public final i n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public t f6825o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f6826p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f6827q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f6828r;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public View f6833z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6820i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6822k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6824m = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f6829s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f6830t = null;
    public boolean u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f6831v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f6832w = false;
    public int x = 16;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f6813B = false;
    public int y = 0;

    public j(i iVar, int i4, int i5, int i6, int i7, CharSequence charSequence) {
        this.n = iVar;
        this.f6814a = i5;
        this.f6815b = i4;
        this.f6816c = i6;
        this.d = i7;
        this.f6817e = charSequence;
    }

    public static void a(StringBuilder sb, int i4, int i5, String str) {
        if ((i4 & i5) == i5) {
            sb.append(str);
        }
    }

    public final Drawable b(Drawable drawable) {
        if (drawable != null && this.f6832w && (this.u || this.f6831v)) {
            drawable = drawable.mutate();
            if (this.u) {
                drawable.setTintList(this.f6829s);
            }
            if (this.f6831v) {
                drawable.setTintMode(this.f6830t);
            }
            this.f6832w = false;
        }
        return drawable;
    }

    public final j c(CharSequence charSequence) {
        this.f6827q = charSequence;
        this.n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.y & 8) == 0) {
            return false;
        }
        if (this.f6833z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f6812A;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.n.d(this);
        }
        return false;
    }

    public final void d(boolean z4) {
        if (z4) {
            this.x |= 32;
        } else {
            this.x &= -33;
        }
    }

    public final j e(CharSequence charSequence) {
        this.f6828r = charSequence;
        this.n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if ((this.y & 8) == 0 || this.f6833z == null) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f6812A;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.n.f(this);
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f6833z;
        if (view != null) {
            return view;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f6822k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f6821j;
    }

    @Override // android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f6827q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f6815b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f6823l;
        if (drawable != null) {
            return b(drawable);
        }
        int i4 = this.f6824m;
        if (i4 == 0) {
            return null;
        }
        Drawable drawableU = a.u(this.n.f6795a, i4);
        this.f6824m = 0;
        this.f6823l = drawableU;
        return b(drawableU);
    }

    @Override // android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f6829s;
    }

    @Override // android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f6830t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f6814a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f6820i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f6819h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f6816c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f6825o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f6817e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f6818f;
        return charSequence != null ? charSequence : this.f6817e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f6828r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f6825o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f6813B;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.x & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i4;
        this.f6833z = view;
        if (view != null && view.getId() == -1 && (i4 = this.f6814a) > 0) {
            view.setId(i4);
        }
        i iVar = this.n;
        iVar.f6803k = true;
        iVar.o(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c5) {
        if (this.f6821j == c5) {
            return this;
        }
        this.f6821j = Character.toLowerCase(c5);
        this.n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z4) {
        int i4 = this.x;
        int i5 = (z4 ? 1 : 0) | (i4 & (-2));
        this.x = i5;
        if (i4 != i5) {
            this.n.o(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z4) {
        int i4 = this.x;
        if ((i4 & 4) == 0) {
            int i5 = (i4 & (-3)) | (z4 ? 2 : 0);
            this.x = i5;
            if (i4 != i5) {
                this.n.o(false);
            }
            return this;
        }
        i iVar = this.n;
        ArrayList arrayList = iVar.f6799f;
        int size = arrayList.size();
        iVar.s();
        for (int i6 = 0; i6 < size; i6++) {
            j jVar = (j) arrayList.get(i6);
            if (jVar.f6815b == this.f6815b && (jVar.x & 4) != 0 && jVar.isCheckable()) {
                boolean z5 = jVar == this;
                int i7 = jVar.x;
                int i8 = (z5 ? 2 : 0) | (i7 & (-3));
                jVar.x = i8;
                if (i7 != i8) {
                    jVar.n.o(false);
                }
            }
        }
        iVar.r();
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        c(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z4) {
        if (z4) {
            this.x |= 16;
        } else {
            this.x &= -17;
        }
        this.n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f6824m = 0;
        this.f6823l = drawable;
        this.f6832w = true;
        this.n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f6829s = colorStateList;
        this.u = true;
        this.f6832w = true;
        this.n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f6830t = mode;
        this.f6831v = true;
        this.f6832w = true;
        this.n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c5) {
        if (this.f6819h == c5) {
            return this;
        }
        this.f6819h = c5;
        this.n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f6812A = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f6826p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c5, char c6) {
        this.f6819h = c5;
        this.f6821j = Character.toLowerCase(c6);
        this.n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i4) {
        int i5 = i4 & 3;
        if (i5 != 0 && i5 != 1 && i5 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.y = i4;
        i iVar = this.n;
        iVar.f6803k = true;
        iVar.o(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i4) {
        setShowAsAction(i4);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f6817e = charSequence;
        this.n.o(false);
        t tVar = this.f6825o;
        if (tVar != null) {
            tVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f6818f = charSequence;
        this.n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        e(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z4) {
        int i4 = this.x;
        int i5 = (z4 ? 0 : 8) | (i4 & (-9));
        this.x = i5;
        if (i4 != i5) {
            i iVar = this.n;
            iVar.f6800h = true;
            iVar.o(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f6817e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c5, int i4) {
        if (this.f6821j == c5 && this.f6822k == i4) {
            return this;
        }
        this.f6821j = Character.toLowerCase(c5);
        this.f6822k = KeyEvent.normalizeMetaState(i4);
        this.n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c5, int i4) {
        if (this.f6819h == c5 && this.f6820i == i4) {
            return this;
        }
        this.f6819h = c5;
        this.f6820i = KeyEvent.normalizeMetaState(i4);
        this.n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c5, char c6, int i4, int i5) {
        this.f6819h = c5;
        this.f6820i = KeyEvent.normalizeMetaState(i4);
        this.f6821j = Character.toLowerCase(c6);
        this.f6822k = KeyEvent.normalizeMetaState(i5);
        this.n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i4) {
        this.f6823l = null;
        this.f6824m = i4;
        this.f6832w = true;
        this.n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i4) {
        setTitle(this.n.f6795a.getString(i4));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i4) {
        int i5;
        Context context = this.n.f6795a;
        View viewInflate = LayoutInflater.from(context).inflate(i4, (ViewGroup) new LinearLayout(context), false);
        this.f6833z = viewInflate;
        if (viewInflate != null && viewInflate.getId() == -1 && (i5 = this.f6814a) > 0) {
            viewInflate.setId(i5);
        }
        i iVar = this.n;
        iVar.f6803k = true;
        iVar.o(true);
        return this;
    }
}
