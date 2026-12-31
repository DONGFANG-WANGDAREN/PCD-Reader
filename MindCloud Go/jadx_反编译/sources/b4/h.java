package b4;

import U3.I;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends I {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f4389m;

    @Override // U3.r
    public final void d(p106z3.h hVar, Runnable runnable) {
        c cVar = this.f4389m;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c.f4378r;
        cVar.b(runnable, false);
    }
}
