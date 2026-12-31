package p042k;

import android.view.View;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: k.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnFocusChangeListenerC0267t0 implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchView f7114a;

    public ViewOnFocusChangeListenerC0267t0(SearchView searchView) {
        this.f7114a = searchView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z4) {
        SearchView searchView = this.f7114a;
        View.OnFocusChangeListener onFocusChangeListener = searchView.f3485U;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(searchView, z4);
        }
    }
}
