package b4;

import U3.AbstractC0121v;

/* JADX INFO: loaded from: classes.dex */
public final class j extends i {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Runnable f4392m;

    public j(Runnable runnable, long j4, boolean z4) {
        super(j4, z4);
        this.f4392m = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4392m.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f4392m;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC0121v.c(runnable));
        sb.append(", ");
        sb.append(this.f4390k);
        sb.append(", ");
        sb.append(this.f4391l ? "Blocking" : "Non-blocking");
        sb.append(']');
        return sb.toString();
    }
}
