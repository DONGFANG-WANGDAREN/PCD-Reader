package p047l1;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Executor {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7293k;

    private final void a(Runnable runnable) {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f7293k) {
            case 0:
                runnable.run();
                break;
        }
    }
}
