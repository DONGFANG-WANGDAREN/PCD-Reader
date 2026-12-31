package p028g1;

import A2.j;
import E0.a;
import U.C0090o;
import U.C0091p;
import U.G;
import X.C0128c;
import X.s;
import java.util.List;
import p104z0.F;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f5387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F[] f5388c;
    public final C0128c d;

    public B(int i4, List list) {
        this.f5386a = i4;
        switch (i4) {
            case 1:
                this.f5387b = list;
                this.f5388c = new F[list.size()];
                C0128c c0128c = new C0128c(new a(22, this));
                this.d = c0128c;
                c0128c.h(3);
                break;
            default:
                this.f5387b = list;
                this.f5388c = new F[list.size()];
                this.d = new C0128c(new a(21, this));
                break;
        }
    }

    public void a(long j4, s sVar) {
        if (sVar.a() < 9) {
            return;
        }
        int iM = sVar.m();
        int iM2 = sVar.m();
        int iZ = sVar.z();
        if (iM == 434 && iM2 == 1195456820 && iZ == 3) {
            this.d.a(j4, sVar);
        }
    }

    public final void b(q qVar, E e5) {
        switch (this.f5386a) {
            case 0:
                int i4 = 0;
                while (true) {
                    F[] fArr = this.f5388c;
                    if (i4 < fArr.length) {
                        e5.a();
                        e5.c();
                        F fU = qVar.u(e5.f5410c, 3);
                        C0091p c0091p = (C0091p) this.f5387b.get(i4);
                        String str = c0091p.n;
                        p000a.a.m("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
                        String str2 = c0091p.f2255a;
                        if (str2 == null) {
                            e5.c();
                            str2 = (String) e5.f5411e;
                        }
                        C0090o c0090o = new C0090o();
                        c0090o.f2220a = str2;
                        c0090o.f2229l = G.n("video/mp2t");
                        c0090o.f2230m = G.n(str);
                        c0090o.f2223e = c0091p.f2258e;
                        c0090o.d = c0091p.d;
                        c0090o.f2216J = c0091p.f2250K;
                        c0090o.f2232p = c0091p.f2268q;
                        j.p(c0090o, fU);
                        fArr[i4] = fU;
                        i4++;
                    }
                    break;
                }
                break;
            default:
                int i5 = 0;
                while (true) {
                    F[] fArr2 = this.f5388c;
                    if (i5 < fArr2.length) {
                        e5.a();
                        e5.c();
                        F fU2 = qVar.u(e5.f5410c, 3);
                        C0091p c0091p2 = (C0091p) this.f5387b.get(i5);
                        String str3 = c0091p2.n;
                        p000a.a.m("application/cea-608".equals(str3) || "application/cea-708".equals(str3), "Invalid closed caption MIME type provided: %s", str3);
                        C0090o c0090o2 = new C0090o();
                        e5.c();
                        c0090o2.f2220a = (String) e5.f5411e;
                        c0090o2.f2229l = G.n("video/mp2t");
                        c0090o2.f2230m = G.n(str3);
                        c0090o2.f2223e = c0091p2.f2258e;
                        c0090o2.d = c0091p2.d;
                        c0090o2.f2216J = c0091p2.f2250K;
                        c0090o2.f2232p = c0091p2.f2268q;
                        j.p(c0090o2, fU2);
                        fArr2[i5] = fU2;
                        i5++;
                    }
                    break;
                }
                break;
        }
    }
}
