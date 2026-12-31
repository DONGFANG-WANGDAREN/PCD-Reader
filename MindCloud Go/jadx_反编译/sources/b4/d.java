package b4;

import U3.I;
import U3.r;
import Z3.t;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class d extends I implements Executor {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d f4387m = new d();
    public static final r n;

    static {
        l lVar = l.f4398m;
        int i4 = t.f3312a;
        if (64 >= i4) {
            i4 = 64;
        }
        n = lVar.g(Z3.a.j(i4, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // U3.r
    public final void d(p106z3.h hVar, Runnable runnable) {
        n.d(hVar, runnable);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        d(p106z3.i.f9439k, runnable);
    }

    @Override // U3.r
    public final String toString() {
        return "Dispatchers.IO";
    }
}
