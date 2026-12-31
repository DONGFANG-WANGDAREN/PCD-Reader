package U3;

/* JADX INFO: renamed from: U3.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0123x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2409a = 0;

    static {
        String property;
        int i4 = Z3.t.f3312a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (!(property != null ? Boolean.parseBoolean(property) : false)) {
            RunnableC0122w runnableC0122w = RunnableC0122w.f2408t;
            return;
        }
        b4.e eVar = B.f2342a;
        V3.c cVar = Z3.n.f3308a;
        V3.c cVar2 = cVar.f2500o;
        if (cVar == null) {
            RunnableC0122w runnableC0122w2 = RunnableC0122w.f2408t;
        }
    }
}
