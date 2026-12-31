package X;

import L2.b0;
import android.content.Context;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static q f2787f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f2788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f2789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2790c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2791e;

    public q(Context context) {
        Executor executorG = AbstractC0126a.g();
        this.f2788a = executorG;
        this.f2789b = new CopyOnWriteArrayList();
        this.f2790c = new Object();
        this.d = 0;
        executorG.execute(new G2.b(10, this, context));
    }

    public static synchronized q a(Context context) {
        try {
            if (f2787f == null) {
                f2787f = new q(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2787f;
    }

    public final int b() {
        int i4;
        synchronized (this.f2790c) {
            i4 = this.d;
        }
        return i4;
    }

    public final void c(int i4) {
        CopyOnWriteArrayList<p> copyOnWriteArrayList = this.f2789b;
        for (p pVar : copyOnWriteArrayList) {
            if (pVar.f2784a.get() == null) {
                copyOnWriteArrayList.remove(pVar);
            }
        }
        synchronized (this.f2790c) {
            try {
                if (this.f2791e && this.d == i4) {
                    return;
                }
                this.f2791e = true;
                this.d = i4;
                for (p pVar2 : this.f2789b) {
                    pVar2.f2785b.execute(new b0(6, pVar2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
