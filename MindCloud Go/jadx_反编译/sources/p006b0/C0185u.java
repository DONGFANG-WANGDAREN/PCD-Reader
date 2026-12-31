package p006b0;

import E.InterfaceC0014o;
import E.K;
import E.M;
import E.N;
import E.O;
import E.P;
import E.Q;
import E.S;
import E.T;
import E.h0;
import U.L;
import X.k;
import android.os.Build;
import p011c0.a;
import p011c0.l;
import p087u2.d;
import p093w.b;

/* JADX INFO: renamed from: b0.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0185u implements k, d, InterfaceC0014o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4309k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f4310l;

    public /* synthetic */ C0185u(int i4, int i5) {
        this.f4309k = i5;
        this.f4310l = i4;
    }

    @Override // p087u2.d
    public Object apply(Object obj) {
        return Integer.valueOf(this.f4310l);
    }

    @Override // E.InterfaceC0014o
    public h0 b(h0 h0Var) {
        T m4;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 36) {
            m4 = new S(h0Var);
        } else if (i4 >= 35) {
            m4 = new Q(h0Var);
        } else if (i4 >= 34) {
            m4 = new P(h0Var);
        } else if (i4 >= 31) {
            m4 = new O(h0Var);
        } else if (i4 >= 30) {
            m4 = new N(h0Var);
        } else {
            m4 = i4 >= 29 ? new M(h0Var) : new K(h0Var);
        }
        m4.d(this.f4310l, b.f9021e);
        return m4.b();
    }

    @Override // X.k
    public void invoke(Object obj) {
        switch (this.f4309k) {
            case 0:
                ((L) obj).g(this.f4310l);
                break;
            case 1:
                ((L) obj).t(this.f4310l);
                break;
            default:
                l lVar = (l) obj;
                lVar.getClass();
                int i4 = this.f4310l;
                if (i4 == 1) {
                    lVar.f4463v = true;
                }
                lVar.f4455l = i4;
                break;
        }
    }

    public /* synthetic */ C0185u(a aVar, int i4, U.M m4, U.M m5) {
        this.f4309k = 3;
        this.f4310l = i4;
    }
}
