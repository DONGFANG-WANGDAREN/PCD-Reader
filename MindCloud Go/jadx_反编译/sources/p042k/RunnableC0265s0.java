package p042k;

import I.c;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: renamed from: k.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0265s0 implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7109k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ SearchView f7110l;

    public /* synthetic */ RunnableC0265s0(SearchView searchView, int i4) {
        this.f7109k = i4;
        this.f7110l = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7109k) {
            case 0:
                this.f7110l.q();
                break;
            default:
                c cVar = this.f7110l.f3489b0;
                if (cVar instanceof D0) {
                    cVar.b(null);
                }
                break;
        }
    }
}
