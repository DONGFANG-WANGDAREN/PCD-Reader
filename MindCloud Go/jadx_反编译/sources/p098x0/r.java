package p098x0;

import T0.g;
import U.C0090o;
import X.B;
import X.D;
import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;
import p009b3.c;
import p047l1.b;
import p091v2.G;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b f9181r = new b(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f9183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray f9184c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0388c f9185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B f9186f;
    public final CopyOnWriteArraySet g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f9187h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u f9188i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public g f9189j = new g();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public D f9190k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Pair f9191l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9192m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f9193o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f9194p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f9195q;

    public r(c cVar) {
        this.f9182a = (Context) cVar.d;
        p pVar = (p) cVar.f4363f;
        pVar.getClass();
        this.f9183b = pVar;
        this.f9184c = new SparseArray();
        G g = I.f8912l;
        a0 a0Var = a0.f8942o;
        this.d = cVar.f4359a;
        B b5 = (B) cVar.g;
        this.f9186f = b5;
        long j4 = cVar.f4361c;
        this.f9187h = j4 != -9223372036854775807L ? -j4 : -9223372036854775807L;
        u uVar = (u) cVar.f4364h;
        this.f9188i = uVar;
        this.f9185e = new C0388c((t) cVar.f4362e, uVar, b5);
        this.g = new CopyOnWriteArraySet();
        new C0090o().a();
        this.f9193o = -9223372036854775807L;
        this.f9195q = -1;
        this.n = 0;
    }
}
