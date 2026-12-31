package p094w0;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p088u3.E;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Executor {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Executor f9041k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ E f9042l;

    public a(ExecutorService executorService, E e5) {
        this.f9041k = executorService;
        this.f9042l = e5;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f9041k.execute(runnable);
    }
}
