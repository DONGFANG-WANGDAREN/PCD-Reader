package p042k;

import androidx.appcompat.widget.Toolbar;
import p038j.j;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K0 implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6943k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Toolbar f6944l;

    public /* synthetic */ K0(Toolbar toolbar, int i4) {
        this.f6943k = i4;
        this.f6944l = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6943k) {
            case 0:
                O0 o4 = this.f6944l.f3568U;
                j jVar = o4 == null ? null : o4.f6957l;
                if (jVar != null) {
                    jVar.collapseActionView();
                }
                break;
            default:
                this.f6944l.l();
                break;
        }
    }
}
