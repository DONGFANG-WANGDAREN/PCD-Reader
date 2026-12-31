package L2;

import java.util.concurrent.CopyOnWriteArraySet;
import p042k.W0;

/* JADX INFO: renamed from: L2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0051b implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1042k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1043l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f1044m;
    public final /* synthetic */ Object n;

    public /* synthetic */ RunnableC0051b(Object obj, int i4, Object obj2, int i5) {
        this.f1042k = i5;
        this.f1043l = obj;
        this.f1044m = i4;
        this.n = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1042k) {
            case 0:
                W0 w4 = (W0) this.f1043l;
                byte[] bArr = (byte[]) this.n;
                h3.g gVar = (h3.g) w4.f7008q;
                if (gVar != null) {
                    gVar.c(p100x3.r.q(new p097w3.c("socketId", Integer.valueOf(this.f1044m)), new p097w3.c("data", bArr)));
                }
                break;
            case 1:
                W0 w5 = (W0) this.f1043l;
                Exception exc = (Exception) this.n;
                h3.g gVar2 = (h3.g) w5.f7008q;
                if (gVar2 != null) {
                    gVar2.c(p100x3.r.q(new p097w3.c("socketId", Integer.valueOf(this.f1044m)), new p097w3.c("error", exc.getMessage())));
                }
                break;
            case 2:
                CopyOnWriteArraySet<X.m> copyOnWriteArraySet = (CopyOnWriteArraySet) this.f1043l;
                X.k kVar = (X.k) this.n;
                for (X.m mVar : copyOnWriteArraySet) {
                    if (!mVar.d) {
                        int i4 = this.f1044m;
                        if (i4 != -1) {
                            mVar.f2774b.a(i4);
                        }
                        mVar.f2775c = true;
                        kVar.invoke(mVar.f2773a);
                    }
                }
                break;
            default:
                ((p047l1.c) ((X2.d) this.f1043l).f2931c).l(this.f1044m, this.n);
                break;
        }
    }
}
