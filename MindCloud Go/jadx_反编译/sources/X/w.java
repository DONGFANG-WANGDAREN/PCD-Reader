package X;

import U.T;
import android.os.SystemClock;
import java.util.Objects;
import p006b0.C0175j;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2814c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2816f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z f2817h;

    public w(z zVar, int i4) {
        this.f2817h = zVar;
        this.f2812a = i4;
    }

    public final void a() {
        z zVar = this.f2817h;
        D d = zVar.f2831f;
        p006b0.E e5 = zVar.f2827a;
        if (e5.w() == 3 && e5.v()) {
            e5.N();
            if (e5.f3991i0.n == 0) {
                T tS = e5.s();
                Object objL = tS.p() ? null : tS.l(e5.p());
                int iM = e5.m();
                int iN = e5.n();
                long jQ = e5.q();
                if (objL != null && iM == -1) {
                    jQ -= G.Z(tS.g(objL, zVar.f2830e).f2099e);
                }
                zVar.d.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                boolean z4 = this.f2816f;
                int i4 = this.f2812a;
                if (z4 && Objects.equals(objL, this.f2813b) && iM == this.f2814c && iN == this.d && jQ == this.f2815e) {
                    if (jElapsedRealtime - this.g >= i4) {
                        zVar.f2829c.f4322k.I(new C0175j(2, new A(2, i4), 1003));
                        return;
                    }
                    return;
                }
                this.f2816f = true;
                this.g = jElapsedRealtime;
                this.f2813b = objL;
                this.f2814c = iM;
                this.d = iN;
                this.f2815e = jQ;
                d.d(2);
                d.f2726a.sendEmptyMessageDelayed(2, i4);
                return;
            }
        }
        if (this.f2816f) {
            d.d(2);
        }
        this.f2816f = false;
    }
}
