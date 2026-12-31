package p075r3;

import F0.e;
import U.I;
import U.L;
import U.N;
import U.U;
import U.Z;
import U.a0;
import java.util.ArrayList;
import p006b0.E;
import p006b0.InterfaceC0180o;
import p053n0.n;
import p091v2.G;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8332a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0180o f8333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f8334c;

    public h(InterfaceC0180o interfaceC0180o, x xVar) {
        this.f8333b = interfaceC0180o;
        this.f8334c = xVar;
    }

    @Override // U.L
    public final void F(boolean z4) {
        n nVar = this.f8334c.f8365a;
        ((ArrayList) nVar.f7455l).add(new k(z4));
        nVar.c();
    }

    public abstract void e();

    @Override // U.L
    public final void m(a0 a0Var) {
        String str;
        G gListIterator = a0Var.f2171a.listIterator(0);
        int i4 = 0;
        while (gListIterator.hasNext()) {
            Z z4 = (Z) gListIterator.next();
            U u = z4.f2161b;
            boolean[] zArr = z4.f2163e;
            if (u.f2119c == 1) {
                for (boolean z5 : zArr) {
                    if (z5) {
                        for (int i5 = 0; i5 < z4.f2160a; i5++) {
                            if (zArr[i5]) {
                                str = i4 + "_" + i5;
                                n nVar = this.f8334c.f8365a;
                                ((ArrayList) nVar.f7455l).add(new d(str));
                                nVar.c();
                            }
                        }
                        break;
                    }
                }
            }
            i4++;
        }
        str = null;
        n nVar2 = this.f8334c.f8365a;
        ((ArrayList) nVar2.f7455l).add(new d(str));
        nVar2.c();
    }

    @Override // U.L
    public final void r(I i4) {
        if (i4.f2080k == 1002) {
            N n = this.f8333b;
            e eVar = (e) n;
            eVar.getClass();
            eVar.i(-9223372036854775807L, ((E) eVar).o());
            ((E) n).D();
            return;
        }
        n nVar = this.f8334c.f8365a;
        u uVar = new u();
        uVar.f8358a = "Video player had error " + i4;
        ((ArrayList) nVar.f7455l).add(uVar);
        nVar.c();
    }

    @Override // U.L
    public final void u(int i4) {
        o oVar = o.UNKNOWN;
        if (i4 == 1) {
            oVar = o.IDLE;
        } else if (i4 == 2) {
            oVar = o.BUFFERING;
        } else if (i4 == 3) {
            oVar = o.READY;
            if (!this.f8332a) {
                this.f8332a = true;
                e();
            }
        } else if (i4 == 4) {
            oVar = o.ENDED;
        }
        n nVar = this.f8334c.f8365a;
        ((ArrayList) nVar.f7455l).add(new t(oVar));
        nVar.c();
    }
}
