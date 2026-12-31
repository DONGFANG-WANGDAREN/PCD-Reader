package p006b0;

import U.C0090o;
import U.C0091p;
import U.L;
import U.e0;
import X.k;
import p011c0.a;
import p011c0.l;

/* JADX INFO: renamed from: b0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0188x implements k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4318k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ e0 f4319l;

    public /* synthetic */ C0188x(e0 e0Var) {
        this.f4319l = e0Var;
    }

    @Override // X.k
    public final void invoke(Object obj) {
        switch (this.f4318k) {
            case 0:
                ((L) obj).a(this.f4319l);
                break;
            default:
                l lVar = (l) obj;
                p011c0.k kVar = lVar.f4458p;
                e0 e0Var = this.f4319l;
                if (kVar != null) {
                    C0091p c0091p = (C0091p) kVar.f4442l;
                    if (c0091p.f2272v == -1) {
                        C0090o c0090oA = c0091p.a();
                        c0090oA.f2236t = e0Var.f2180a;
                        c0090oA.u = e0Var.f2181b;
                        lVar.f4458p = new p011c0.k(new C0091p(c0090oA), kVar.f4441k, (String) kVar.f4443m);
                    }
                }
                int i4 = e0Var.f2180a;
                break;
        }
    }

    public /* synthetic */ C0188x(a aVar, e0 e0Var) {
        this.f4319l = e0Var;
    }
}
