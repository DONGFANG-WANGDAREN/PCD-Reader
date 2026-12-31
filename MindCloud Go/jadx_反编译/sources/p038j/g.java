package p038j;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g extends BaseAdapter {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f6789k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6790l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f6791m;
    public final boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final LayoutInflater f6792o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f6793p;

    public g(i iVar, LayoutInflater layoutInflater, boolean z4, int i4) {
        this.n = z4;
        this.f6792o = layoutInflater;
        this.f6789k = iVar;
        this.f6793p = i4;
        a();
    }

    public final void a() {
        i iVar = this.f6789k;
        j jVar = iVar.f6811t;
        if (jVar != null) {
            iVar.i();
            ArrayList arrayList = iVar.f6802j;
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                if (((j) arrayList.get(i4)) == jVar) {
                    this.f6790l = i4;
                    return;
                }
            }
        }
        this.f6790l = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final j getItem(int i4) {
        ArrayList arrayListK;
        boolean z4 = this.n;
        i iVar = this.f6789k;
        if (z4) {
            iVar.i();
            arrayListK = iVar.f6802j;
        } else {
            arrayListK = iVar.k();
        }
        int i5 = this.f6790l;
        if (i5 >= 0 && i4 >= i5) {
            i4++;
        }
        return (j) arrayListK.get(i4);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListK;
        boolean z4 = this.n;
        i iVar = this.f6789k;
        if (z4) {
            iVar.i();
            arrayListK = iVar.f6802j;
        } else {
            arrayListK = iVar.k();
        }
        return this.f6790l < 0 ? arrayListK.size() : arrayListK.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i4) {
        return i4;
    }

    @Override // android.widget.Adapter
    public final View getView(int i4, View view, ViewGroup viewGroup) {
        boolean z4 = false;
        if (view == null) {
            view = this.f6792o.inflate(this.f6793p, viewGroup, false);
        }
        int i5 = getItem(i4).f6815b;
        int i6 = i4 - 1;
        int i7 = i6 >= 0 ? getItem(i6).f6815b : i5;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f6789k.l() && i5 != i7) {
            z4 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z4);
        q qVar = (q) view;
        if (this.f6791m) {
            listMenuItemView.setForceShowIcon(true);
        }
        qVar.a(getItem(i4));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
