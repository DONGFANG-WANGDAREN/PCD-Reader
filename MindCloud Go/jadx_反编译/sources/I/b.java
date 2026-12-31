package I;

import android.database.DataSetObserver;
import p042k.AbstractC0240f0;
import p042k.D0;

/* JADX INFO: loaded from: classes.dex */
public final class b extends DataSetObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f552b;

    public /* synthetic */ b(int i4, Object obj) {
        this.f551a = i4;
        this.f552b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.f551a) {
            case 0:
                D0 d5 = (D0) this.f552b;
                d5.f553k = true;
                d5.notifyDataSetChanged();
                break;
            default:
                AbstractC0240f0 abstractC0240f0 = (AbstractC0240f0) this.f552b;
                if (abstractC0240f0.f7041F.isShowing()) {
                    abstractC0240f0.b();
                }
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        switch (this.f551a) {
            case 0:
                D0 d5 = (D0) this.f552b;
                d5.f553k = false;
                d5.notifyDataSetInvalidated();
                break;
            default:
                ((AbstractC0240f0) this.f552b).dismiss();
                break;
        }
    }
}
