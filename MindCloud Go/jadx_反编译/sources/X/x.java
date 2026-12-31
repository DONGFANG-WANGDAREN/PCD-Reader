package X;

import U.Q;
import U.T;
import android.os.SystemClock;
import java.util.Objects;
import p006b0.C0175j;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2820c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2822f;
    public final /* synthetic */ z g;

    public x(z zVar, int i4) {
        this.g = zVar;
        this.f2818a = i4;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006b  */
    public final void a() {
        long jU;
        boolean z4;
        z zVar = this.g;
        Q q4 = zVar.f2830e;
        D d = zVar.f2831f;
        p006b0.E e5 = zVar.f2827a;
        T tS = e5.s();
        Object objL = tS.p() ? null : tS.l(e5.p());
        int iM = e5.m();
        int iN = e5.n();
        long jQ = e5.q();
        if (objL == null || iM != -1) {
            jU = iM != -1 ? e5.u() : -9223372036854775807L;
        } else {
            tS.g(objL, q4);
            jQ -= G.Z(q4.f2099e);
            jU = G.Z(q4.d);
        }
        if (e5.w() == 3 && e5.v()) {
            e5.N();
            if (e5.f3991i0.n == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        if (!z4 || jU == -9223372036854775807L || jQ < jU) {
            d.d(3);
            if (z4 && jU != -9223372036854775807L) {
                e5.N();
                d.f2726a.sendEmptyMessageDelayed(3, (int) Math.ceil((jU - jQ) / e5.f3991i0.f4208o.f2082a));
            }
            this.f2821e = false;
            return;
        }
        zVar.d.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z5 = this.f2821e;
        int i4 = this.f2818a;
        if (z5 && Objects.equals(objL, this.f2819b) && iM == this.f2820c && iN == this.d) {
            if (jElapsedRealtime - this.f2822f >= i4) {
                zVar.f2829c.f4322k.I(new C0175j(2, new A(3, i4), 1003));
                return;
            }
            return;
        }
        this.f2821e = true;
        this.f2822f = jElapsedRealtime;
        this.f2819b = objL;
        this.f2820c = iM;
        this.d = iN;
        d.d(3);
        d.f2726a.sendEmptyMessageDelayed(3, i4);
    }
}
