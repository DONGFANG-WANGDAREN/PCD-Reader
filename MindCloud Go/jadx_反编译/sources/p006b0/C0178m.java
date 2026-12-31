package p006b0;

import U.C0079d;
import V.d;
import X.B;
import X.G;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import p087u2.m;

/* JADX INFO: renamed from: b0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0178m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f4266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f4267c;
    public m d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f4268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f4269f;
    public final Looper g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0079d f4271i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4272j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f4273k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final o0 f4274l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final n0 f4275m;
    public final C0170e n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f4276o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f4277p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f4278q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f4279r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f4280s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4281t;
    public final boolean u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4282v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f4283w;
    public final boolean x;

    public C0178m(Context context) {
        d dVar = new d(context, 1);
        d dVar2 = new d(context, 2);
        d dVar3 = new d(context, 3);
        d dVar4 = new d(context, 4);
        context.getClass();
        this.f4265a = context;
        this.f4267c = dVar;
        this.d = dVar2;
        this.f4268e = dVar3;
        this.f4269f = dVar4;
        String str = G.f2730a;
        Looper looperMyLooper = Looper.myLooper();
        this.g = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
        this.f4271i = C0079d.f2176c;
        this.f4272j = 1;
        this.f4273k = true;
        this.f4274l = o0.d;
        this.f4275m = n0.f4290b;
        this.n = new C0170e(G.M(20L), G.M(500L));
        this.f4266b = B.f2723a;
        this.f4276o = 500L;
        this.f4277p = 2000L;
        this.f4278q = 600000;
        this.f4279r = InterfaceC0180o.f4292a;
        this.f4280s = 60000;
        this.f4281t = 600000;
        this.u = true;
        this.f4283w = "";
        this.f4270h = -1000;
        if (Build.VERSION.SDK_INT >= 35) {
        }
        this.x = true;
    }
}
