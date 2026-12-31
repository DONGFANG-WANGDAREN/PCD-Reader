package p035i0;

import U.C0087l;
import java.util.List;
import java.util.Map;
import p091v2.I;
import p091v2.f0;
import p091v2.r;

/* JADX INFO: loaded from: classes.dex */
public final class l extends p {
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6104f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f6105h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f6106i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f6107j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f6108k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f6109l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f6110m;
    public final long n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f6111o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f6112p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0087l f6113q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final I f6114r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final I f6115s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final f0 f6116t;
    public final long u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final k f6117v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final I f6118w;

    public l(int i4, String str, List list, long j4, boolean z4, long j5, boolean z5, int i5, long j6, int i6, long j7, long j8, boolean z6, boolean z7, boolean z8, C0087l c0087l, List list2, List list3, k kVar, Map map, List list4) {
        super(str, list, z6);
        this.d = i4;
        this.f6105h = j5;
        this.g = z4;
        this.f6106i = z5;
        this.f6107j = i5;
        this.f6108k = j6;
        this.f6109l = i6;
        this.f6110m = j7;
        this.n = j8;
        this.f6111o = z7;
        this.f6112p = z8;
        this.f6113q = c0087l;
        this.f6114r = I.j(list2);
        this.f6115s = I.j(list3);
        this.f6116t = f0.a(map);
        this.f6118w = I.j(list4);
        if (!list3.isEmpty()) {
            g gVar = (g) r.j(list3);
            this.u = gVar.f6093o + gVar.f6092m;
        } else if (list2.isEmpty()) {
            this.u = 0L;
        } else {
            i iVar = (i) r.j(list2);
            this.u = iVar.f6093o + iVar.f6092m;
        }
        this.f6103e = j4 != -9223372036854775807L ? j4 >= 0 ? Math.min(this.u, j4) : Math.max(0L, this.u + j4) : -9223372036854775807L;
        this.f6104f = j4 >= 0;
        this.f6117v = kVar;
    }

    @Override // p050m0.a
    public final Object a(List list) {
        return this;
    }
}
