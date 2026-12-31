package L2;

import com.mindcloudgo.go.McgNative;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a0 implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1040k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ d0 f1041l;

    public /* synthetic */ a0(d0 d0Var, int i4) {
        this.f1040k = i4;
        this.f1041l = d0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1040k) {
            case 0:
                d0 d0Var = this.f1041l;
                if (d0Var.f1064p) {
                    d0Var.f1065q = true;
                    McgNative.nativeSetMagnifierMode(true);
                    synchronized (d0Var.f1058D) {
                        d0Var.f1057C = true;
                    }
                    d0Var.requestRender();
                    d0Var.invalidate();
                    return;
                }
                return;
            default:
                this.f1041l.invalidate();
                return;
        }
    }
}
