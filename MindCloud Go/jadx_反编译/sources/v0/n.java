package v0;

import X.G;
import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.Executors;
import p088u3.E;

/* JADX INFO: loaded from: classes.dex */
public final class n implements o {
    public static final h1.e n = new h1.e(0, -9223372036854775807L, false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final h1.e f8877o = new h1.e(2, -9223372036854775807L, false);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final h1.e f8878p = new h1.e(3, -9223372036854775807L, false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p094w0.a f8879k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public j f8880l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public IOException f8881m;

    /* JADX WARN: Illegal instructions before constructor call */
    public n(String str) {
        String strK = A2.j.k("ExoPlayer:Loader:", str);
        String str2 = G.f2730a;
        this(new p094w0.a(Executors.newSingleThreadExecutor(new O.a(strK, 1)), new E(12)));
    }

    @Override // v0.o
    public final void a() throws IOException {
        IOException iOException = this.f8881m;
        if (iOException != null) {
            throw iOException;
        }
        j jVar = this.f8880l;
        if (jVar != null) {
            int i4 = jVar.f8868k;
            IOException iOException2 = jVar.f8871o;
            if (iOException2 != null && jVar.f8872p > i4) {
                throw iOException2;
            }
        }
    }

    public final void b() {
        j jVar = this.f8880l;
        jVar.getClass();
        jVar.a(false);
    }

    public final boolean c() {
        return this.f8881m != null;
    }

    public final boolean d() {
        return this.f8880l != null;
    }

    public final void e(l lVar) {
        j jVar = this.f8880l;
        if (jVar != null) {
            jVar.a(true);
        }
        p094w0.a aVar = this.f8879k;
        if (lVar != null) {
            aVar.execute(new B.b(13, lVar));
        }
        aVar.f9042l.accept(aVar.f9041k);
    }

    public final void f(k kVar, i iVar, int i4) {
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        this.f8881m = null;
        j jVar = new j(this, looperMyLooper, kVar, iVar, i4, SystemClock.elapsedRealtime());
        p000a.a.u(this.f8880l == null);
        this.f8880l = jVar;
        jVar.b();
    }

    public n(p094w0.a aVar) {
        this.f8879k = aVar;
    }
}
