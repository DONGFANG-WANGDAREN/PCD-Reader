package Y2;

import L2.b0;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class h implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f3151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue f3152b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f3153c = new AtomicBoolean(false);

    public h(ExecutorService executorService) {
        this.f3151a = executorService;
    }

    @Override // Y2.e
    public final void a(c cVar) {
        this.f3152b.add(cVar);
        this.f3151a.execute(new b0(7, this));
    }
}
