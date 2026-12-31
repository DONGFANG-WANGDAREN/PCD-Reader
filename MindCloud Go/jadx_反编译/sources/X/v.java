package X;

import U.T;
import android.os.SystemClock;
import java.util.Objects;
import p006b0.C0175j;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2807c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2809f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ z f2811i;

    public v(z zVar, int i4) {
        this.f2811i = zVar;
        this.f2805a = i4;
    }

    public final void a() {
        int i4 = this.f2805a;
        z zVar = this.f2811i;
        if (zVar.f2827a.w() == 2 && zVar.f2827a.v()) {
            p006b0.E e5 = zVar.f2827a;
            e5.N();
            if (e5.f3991i0.n == 0) {
                T tS = zVar.f2827a.s();
                Object objL = tS.p() ? null : tS.l(zVar.f2827a.p());
                int iM = zVar.f2827a.m();
                int iN = zVar.f2827a.n();
                long jK = zVar.f2827a.k();
                long jMax = Math.max(0L, jK - zVar.f2827a.q());
                p006b0.E e6 = zVar.f2827a;
                e6.N();
                long jMax2 = Math.max(0L, G.Z(e6.f3991i0.f4211r) - jMax);
                if (objL != null && iM == -1) {
                    jK -= G.Z(tS.g(objL, zVar.f2830e).f2099e);
                }
                zVar.d.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (this.g && Objects.equals(objL, this.f2806b) && iM == this.f2807c && iN == this.d && jK == this.f2808e && jMax2 == this.f2809f) {
                    if (jElapsedRealtime - this.f2810h >= i4) {
                        zVar.f2829c.f4322k.I(new C0175j(2, new A(1, i4), 1003));
                        return;
                    }
                    return;
                }
                this.g = true;
                this.f2810h = jElapsedRealtime;
                this.f2806b = objL;
                this.f2807c = iM;
                this.d = iN;
                this.f2808e = jK;
                this.f2809f = jMax2;
                zVar.f2831f.d(1);
                zVar.f2831f.f2726a.sendEmptyMessageDelayed(1, i4);
                return;
            }
        }
        if (this.g) {
            zVar.f2831f.d(1);
        }
        this.g = false;
    }
}
