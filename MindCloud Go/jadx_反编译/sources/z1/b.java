package z1;

/* JADX INFO: loaded from: classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f9402m;
    public static final b n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f9403o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f9404p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f9405q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b f9406r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9407k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f9408l;

    static {
        int i4 = 0;
        f9402m = new b("NONE", i4);
        n = new b("FULL", i4);
        int i5 = 1;
        f9403o = new b("FLAT", i5);
        f9404p = new b("HALF_OPENED", i5);
        int i6 = 2;
        f9405q = new b("FOLD", i6);
        f9406r = new b("HINGE", i6);
    }

    public /* synthetic */ b(String str, int i4) {
        this.f9407k = i4;
        this.f9408l = str;
    }

    public String toString() {
        switch (this.f9407k) {
            case 0:
                return (String) this.f9408l;
            case 1:
                return (String) this.f9408l;
            case 2:
                return (String) this.f9408l;
            default:
                return super.toString();
        }
    }

    public b(A1.a aVar) {
        this.f9407k = 3;
        int i4 = n.f9432b;
        this.f9408l = aVar;
    }
}
