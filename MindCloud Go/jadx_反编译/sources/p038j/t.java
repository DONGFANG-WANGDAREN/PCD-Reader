package p038j;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class t extends i implements SubMenu {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final i f6860w;
    public final j x;

    public t(Context context, i iVar, j jVar) {
        super(context);
        this.f6860w = iVar;
        this.x = jVar;
    }

    @Override // p038j.i
    public final boolean d(j jVar) {
        return this.f6860w.d(jVar);
    }

    @Override // p038j.i
    public final boolean e(i iVar, MenuItem menuItem) {
        return super.e(iVar, menuItem) || this.f6860w.e(iVar, menuItem);
    }

    @Override // p038j.i
    public final boolean f(j jVar) {
        return this.f6860w.f(jVar);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.x;
    }

    @Override // p038j.i
    public final i j() {
        return this.f6860w.j();
    }

    @Override // p038j.i
    public final boolean l() {
        return this.f6860w.l();
    }

    @Override // p038j.i
    public final boolean m() {
        return this.f6860w.m();
    }

    @Override // p038j.i
    public final boolean n() {
        return this.f6860w.n();
    }

    @Override // p038j.i, android.view.Menu
    public final void setGroupDividerEnabled(boolean z4) {
        this.f6860w.setGroupDividerEnabled(z4);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        q(0, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        q(0, charSequence, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        q(0, null, 0, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.x.setIcon(drawable);
        return this;
    }

    @Override // p038j.i, android.view.Menu
    public final void setQwertyMode(boolean z4) {
        this.f6860w.setQwertyMode(z4);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i4) {
        q(0, null, i4, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i4) {
        q(i4, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i4) {
        this.x.setIcon(i4);
        return this;
    }
}
