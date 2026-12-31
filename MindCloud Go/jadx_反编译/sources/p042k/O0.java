package p042k;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import p034i.a;
import p038j.i;
import p038j.j;
import p038j.p;
import p038j.t;

/* JADX INFO: loaded from: classes.dex */
public final class O0 implements p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public i f6956k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public j f6957l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Toolbar f6958m;

    public O0(Toolbar toolbar) {
        this.f6958m = toolbar;
    }

    @Override // p038j.p
    public final boolean c(j jVar) {
        Toolbar toolbar = this.f6958m;
        toolbar.c();
        ViewParent parent = toolbar.f3580r.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f3580r);
            }
            toolbar.addView(toolbar.f3580r);
        }
        View view = jVar.f6833z;
        if (view == null) {
            view = null;
        }
        toolbar.f3581s = view;
        this.f6957l = jVar;
        ViewParent parent2 = view.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f3581s);
            }
            P0 p0G = Toolbar.g();
            p0G.f6962a = (toolbar.x & 112) | 8388611;
            p0G.f6963b = 2;
            toolbar.f3581s.setLayoutParams(p0G);
            toolbar.addView(toolbar.f3581s);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((P0) childAt.getLayoutParams()).f6963b != 2 && childAt != toolbar.f3574k) {
                toolbar.removeViewAt(childCount);
                toolbar.f3562O.add(childAt);
            }
        }
        toolbar.requestLayout();
        jVar.f6813B = true;
        jVar.n.o(false);
        KeyEvent.Callback callback = toolbar.f3581s;
        if (callback instanceof a) {
            SearchView searchView = (SearchView) ((a) callback);
            SearchView.SearchAutoComplete searchAutoComplete = searchView.f3504z;
            if (!searchView.f3497j0) {
                searchView.f3497j0 = true;
                int imeOptions = searchAutoComplete.getImeOptions();
                searchView.f3498k0 = imeOptions;
                searchAutoComplete.setImeOptions(imeOptions | 33554432);
                searchAutoComplete.setText("");
                searchView.setIconified(false);
            }
        }
        toolbar.s();
        return true;
    }

    @Override // p038j.p
    public final void d() {
        if (this.f6957l != null) {
            i iVar = this.f6956k;
            if (iVar != null) {
                int size = iVar.f6799f.size();
                for (int i4 = 0; i4 < size; i4++) {
                    if (this.f6956k.getItem(i4) == this.f6957l) {
                        return;
                    }
                }
            }
            i(this.f6957l);
        }
    }

    @Override // p038j.p
    public final void f(Context context, i iVar) {
        j jVar;
        i iVar2 = this.f6956k;
        if (iVar2 != null && (jVar = this.f6957l) != null) {
            iVar2.d(jVar);
        }
        this.f6956k = iVar;
    }

    @Override // p038j.p
    public final boolean g() {
        return false;
    }

    @Override // p038j.p
    public final boolean i(j jVar) {
        Toolbar toolbar = this.f6958m;
        KeyEvent.Callback callback = toolbar.f3581s;
        if (callback instanceof a) {
            SearchView searchView = (SearchView) ((a) callback);
            SearchView.SearchAutoComplete searchAutoComplete = searchView.f3504z;
            searchAutoComplete.setText("");
            searchAutoComplete.setSelection(searchAutoComplete.length());
            searchView.f3496i0 = "";
            searchView.clearFocus();
            searchView.u(true);
            searchAutoComplete.setImeOptions(searchView.f3498k0);
            searchView.f3497j0 = false;
        }
        toolbar.removeView(toolbar.f3581s);
        toolbar.removeView(toolbar.f3580r);
        toolbar.f3581s = null;
        ArrayList arrayList = toolbar.f3562O;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f6957l = null;
        toolbar.requestLayout();
        jVar.f6813B = false;
        jVar.n.o(false);
        toolbar.s();
        return true;
    }

    @Override // p038j.p
    public final boolean k(t tVar) {
        return false;
    }

    @Override // p038j.p
    public final void a(i iVar, boolean z4) {
    }
}
