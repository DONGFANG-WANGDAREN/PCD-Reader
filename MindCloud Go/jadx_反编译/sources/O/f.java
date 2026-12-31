package O;

import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f1312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Object f1313c;

    public f(Looper looper, Object obj, String str) {
        this.f1311a = new p040j2.a(looper);
        p021e2.s.e(obj, "Listener must not be null");
        this.f1312b = obj;
        p021e2.s.c(str);
        this.f1313c = new p017d2.g(obj, str);
    }

    public void a(p030g3.n nVar) {
        ((p040j2.a) this.f1311a).execute(new B.a(9, this, nVar));
    }

    public f(j jVar) {
        this.f1311a = jVar;
    }
}
