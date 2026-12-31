package p042k;

import android.view.KeyEvent;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: k.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0271v0 implements TextView.OnEditorActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchView f7116a;

    public C0271v0(SearchView searchView) {
        this.f7116a = searchView;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
        this.f7116a.o();
        return true;
    }
}
