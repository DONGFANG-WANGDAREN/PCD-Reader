package p053n0;

import X.G;
import android.os.Handler;
import java.io.Closeable;
import p011c0.k;
import p091v2.f0;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Runnable, Closeable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Handler f7436k = G.o(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f7437l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7438m;
    public final /* synthetic */ m n;

    public l(m mVar, long j4) {
        this.n = mVar;
        this.f7437l = j4;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f7438m = false;
        this.f7436k.removeCallbacks(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.n;
        k kVar = mVar.f7447q;
        kVar.j(kVar.e(4, mVar.u, f0.f8960q, mVar.f7448r));
        this.f7436k.postDelayed(this, this.f7437l);
    }
}
