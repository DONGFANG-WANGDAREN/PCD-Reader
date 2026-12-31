package p089v;

import T0.g;
import p098x0.C0388c;
import p098x0.r;
import p098x0.x;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8819k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f8820l;

    public /* synthetic */ j(int i4, Object obj) {
        this.f8819k = i4;
        this.f8820l = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8819k) {
            case 0:
                ((g) this.f8820l).getClass();
                break;
            case 1:
                ((C0388c) this.f8820l).f9102h.d();
                break;
            case 2:
                ((r) this.f8820l).f9192m--;
                break;
            default:
                x xVar = (x) this.f8820l;
                xVar.f9210a.postVsyncCallback(xVar);
                break;
        }
    }
}
