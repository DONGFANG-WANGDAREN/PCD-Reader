package O;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class l extends d4.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d4.a f1323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f1324c;

    public l(d4.a aVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f1323b = aVar;
        this.f1324c = threadPoolExecutor;
    }

    @Override // d4.a
    public final void B(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f1324c;
        try {
            this.f1323b.B(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // d4.a
    public final void C(B2.b bVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f1324c;
        try {
            this.f1323b.C(bVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
