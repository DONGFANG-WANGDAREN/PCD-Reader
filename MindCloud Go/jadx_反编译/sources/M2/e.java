package M2;

import p030g3.n;
import p038j.i;
import p038j.j;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1225k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1226l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f1227m;
    public final /* synthetic */ Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f1228o;

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f1225k = i4;
        this.f1228o = obj;
        this.f1226l = obj2;
        this.f1227m = obj3;
        this.n = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1225k) {
            case 0:
                ((f) ((f) this.f1228o).f1230b).b((String) this.f1226l, (String) this.f1227m, this.n);
                break;
            default:
                p038j.f fVar = (p038j.f) ((n) this.f1228o).f5707l;
                j jVar = (j) this.f1227m;
                p038j.e eVar = (p038j.e) this.f1226l;
                if (eVar != null) {
                    fVar.f6777J = true;
                    eVar.f6766b.c(false);
                    fVar.f6777J = false;
                }
                if (jVar.isEnabled() && jVar.hasSubMenu()) {
                    ((i) this.n).p(jVar, null, 4);
                    break;
                }
                break;
        }
    }
}
