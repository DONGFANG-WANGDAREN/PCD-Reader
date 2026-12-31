package p042k;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: k.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0263r0 implements TextWatcher {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ SearchView f7108k;

    public C0263r0(SearchView searchView) {
        this.f7108k = searchView;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        SearchView searchView = this.f7108k;
        Editable text = searchView.f3504z.getText();
        searchView.f3496i0 = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        searchView.t(!zIsEmpty);
        int i7 = 8;
        if (searchView.f3495h0 && !searchView.f3488a0 && zIsEmpty) {
            searchView.f3470E.setVisibility(8);
            i7 = 0;
        }
        searchView.f3472G.setVisibility(i7);
        searchView.p();
        searchView.s();
        charSequence.toString();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
    }
}
