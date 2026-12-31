package p042k;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes.dex */
public final class Z implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7021k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f7022l;

    public /* synthetic */ Z(int i4, Object obj) {
        this.f7021k = i4;
        this.f7022l = obj;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i4, long j4) {
        C0250k0 c0250k0;
        switch (this.f7021k) {
            case 0:
                if (i4 != -1 && (c0250k0 = ((AbstractC0240f0) this.f7022l).f7044m) != null) {
                    c0250k0.setListSelectionHidden(false);
                    break;
                }
                break;
            default:
                ((SearchView) this.f7022l).m(i4);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        int i4 = this.f7021k;
    }

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }
}
