package X;

import android.os.SystemClock;
import p006b0.C0175j;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2825c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f2826e;

    public y(z zVar, int i4) {
        this.f2826e = zVar;
        this.f2823a = i4;
    }

    public final void a() {
        z zVar = this.f2826e;
        D d = zVar.f2831f;
        p006b0.E e5 = zVar.f2827a;
        e5.N();
        int i4 = e5.f3991i0.n;
        if (!e5.v() || e5.w() == 1 || e5.w() == 4 || i4 == 0 || i4 == 1) {
            if (this.f2825c) {
                d.d(4);
            }
            this.f2825c = false;
            return;
        }
        zVar.d.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z4 = this.f2825c;
        int i5 = this.f2823a;
        if (z4 && this.f2824b == i4) {
            if (jElapsedRealtime - this.d >= i5) {
                zVar.f2829c.f4322k.I(new C0175j(2, new A(4, i5), 1003));
                return;
            }
            return;
        }
        this.f2825c = true;
        this.d = jElapsedRealtime;
        this.f2824b = i4;
        d.d(4);
        d.f2726a.sendEmptyMessageDelayed(4, i5);
    }
}
