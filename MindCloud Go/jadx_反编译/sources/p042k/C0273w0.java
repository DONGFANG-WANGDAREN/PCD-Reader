package p042k;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: k.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0273w0 implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ SearchView f7117k;

    public C0273w0(SearchView searchView) {
        this.f7117k = searchView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i4, long j4) {
        this.f7117k.l(i4);
    }
}
