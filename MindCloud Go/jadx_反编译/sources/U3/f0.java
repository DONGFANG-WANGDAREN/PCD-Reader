package U3;

/* JADX INFO: loaded from: classes.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f2374a = new ThreadLocal();

    public static H a() {
        ThreadLocal threadLocal = f2374a;
        H h5 = (H) threadLocal.get();
        if (h5 != null) {
            return h5;
        }
        C0104d c0104d = new C0104d(Thread.currentThread());
        threadLocal.set(c0104d);
        return c0104d;
    }
}
