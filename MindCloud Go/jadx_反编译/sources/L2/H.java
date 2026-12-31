package L2;

import com.mindcloudgo.go.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f979k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ M2.f f980l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f981m;

    public /* synthetic */ H(M2.f fVar, int i4, int i5) {
        this.f979k = i5;
        this.f980l = fVar;
        this.f981m = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f979k;
        int i5 = this.f981m;
        M2.f fVar = this.f980l;
        switch (i4) {
            case 0:
                MainActivity.Companion companion = MainActivity.f4623n0;
                fVar.c(Integer.valueOf(i5));
                break;
            case 1:
                MainActivity.Companion companion2 = MainActivity.f4623n0;
                fVar.c(Integer.valueOf(i5));
                break;
            case 2:
                MainActivity.Companion companion3 = MainActivity.f4623n0;
                fVar.c(Integer.valueOf(i5));
                break;
            default:
                MainActivity.Companion companion4 = MainActivity.f4623n0;
                fVar.c(Integer.valueOf(i5));
                break;
        }
    }
}
