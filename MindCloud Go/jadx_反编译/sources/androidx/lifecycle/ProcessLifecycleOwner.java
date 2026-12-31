package androidx.lifecycle;

import L2.b0;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleOwner implements q {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ProcessLifecycleOwner f3787s = new ProcessLifecycleOwner();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3788k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3789l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Handler f3791o;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3790m = true;
    public boolean n = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final s f3792p = new s(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b0 f3793q = new b0(8, this);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final p004a3.b f3794r = new p004a3.b(1, this);

    private ProcessLifecycleOwner() {
    }

    @Override // androidx.lifecycle.q
    public final s b() {
        return this.f3792p;
    }

    public final void c() {
        int i4 = this.f3789l + 1;
        this.f3789l = i4;
        if (i4 == 1) {
            if (this.f3790m) {
                this.f3792p.e(j.ON_RESUME);
                this.f3790m = false;
            } else {
                Handler handler = this.f3791o;
                K3.i.b(handler);
                handler.removeCallbacks(this.f3793q);
            }
        }
    }
}
