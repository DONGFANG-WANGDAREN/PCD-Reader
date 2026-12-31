package p084t2;

import E0.a;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class g implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f8529b;
    public final Object d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8528a = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8530c = new Object();

    public g(Executor executor, a aVar) {
        this.f8529b = executor;
        this.d = aVar;
    }

    @Override // p084t2.h
    public final void a(i iVar) {
        switch (this.f8528a) {
            case 0:
                synchronized (this.f8530c) {
                    break;
                }
                this.f8529b.execute(new B.a(this, iVar, 13, false));
                return;
            case 1:
                if (iVar.b() || iVar.d) {
                    return;
                }
                synchronized (this.f8530c) {
                    break;
                }
                this.f8529b.execute(new B.a(this, iVar, 14, false));
                return;
            default:
                if (iVar.b()) {
                    synchronized (this.f8530c) {
                        break;
                    }
                    this.f8529b.execute(new B.a(this, iVar, 15, false));
                    return;
                }
                return;
        }
    }

    public g(Executor executor, a aVar) {
        this.f8529b = executor;
        this.d = aVar;
    }

    public g(Executor executor, b bVar) {
        this.f8529b = executor;
        this.d = bVar;
    }
}
