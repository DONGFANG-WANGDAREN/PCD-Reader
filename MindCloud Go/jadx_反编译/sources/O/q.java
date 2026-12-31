package O;

import L2.b0;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class q implements i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f1334k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final B.f f1335l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p008b2.g f1336m;
    public final Object n = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Handler f1337o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ThreadPoolExecutor f1338p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ThreadPoolExecutor f1339q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public d4.a f1340r;

    public q(Context context, B.f fVar) {
        D.c.c(context, "Context cannot be null");
        this.f1334k = context.getApplicationContext();
        this.f1335l = fVar;
        this.f1336m = r.d;
    }

    public final void a() {
        synchronized (this.n) {
            try {
                this.f1340r = null;
                Handler handler = this.f1337o;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f1337o = null;
                ThreadPoolExecutor threadPoolExecutor = this.f1339q;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f1338p = null;
                this.f1339q = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // O.i
    public final void b(d4.a aVar) {
        synchronized (this.n) {
            this.f1340r = aVar;
        }
        synchronized (this.n) {
            try {
                if (this.f1340r == null) {
                    return;
                }
                if (this.f1338p == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("emojiCompat", 0));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f1339q = threadPoolExecutor;
                    this.f1338p = threadPoolExecutor;
                }
                this.f1338p.execute(new b0(3, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final B.l c() {
        try {
            p008b2.g gVar = this.f1336m;
            Context context = this.f1334k;
            B.f fVar = this.f1335l;
            gVar.getClass();
            Object[] objArr = {fVar};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            B.k kVarA = B.e.a(context, Collections.unmodifiableList(arrayList));
            int i4 = kVarA.f96a;
            if (i4 != 0) {
                throw new RuntimeException(A2.j.j("fetchFonts failed (", i4, ")"));
            }
            B.l[] lVarArr = (B.l[]) kVarA.f97b.get(0);
            if (lVarArr == null || lVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return lVarArr[0];
        } catch (PackageManager.NameNotFoundException e5) {
            throw new RuntimeException("provider not found", e5);
        }
    }
}
