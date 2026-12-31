package androidx.appcompat.view.menu;

import C1.i;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import p038j.h;
import p038j.j;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements h, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f3392k = {R.attr.background, R.attr.divider};

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        i iVarR = i.R(context, attributeSet, f3392k, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) iVarR.f206m;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(iVarR.H(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(iVarR.H(1));
        }
        iVarR.V();
    }

    @Override // p038j.h
    public final boolean a(j jVar) {
        throw null;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i4, long j4) {
        throw null;
    }
}
