package I1;

import h3.o;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f579k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f580l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ o f581m;

    public /* synthetic */ g(o oVar, boolean z4, int i4) {
        this.f579k = i4;
        this.f581m = oVar;
        this.f580l = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f579k) {
            case 0:
                ((M2.f) this.f581m).c(Boolean.valueOf(this.f580l));
                break;
            default:
                this.f581m.c(Boolean.valueOf(this.f580l));
                break;
        }
    }
}
