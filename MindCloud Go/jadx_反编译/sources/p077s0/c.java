package p077s0;

import U.C0091p;
import U.InterfaceC0083h;
import X.G;
import X.s;
import p104z0.E;
import p104z0.F;
import p104z0.n;

/* JADX INFO: loaded from: classes.dex */
public final class c implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0091p f8413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f8414c = new n();
    public final d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0091p f8415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F f8416f;
    public long g;

    public c(int i4, int i5, C0091p c0091p, d dVar) {
        this.f8412a = i5;
        this.f8413b = c0091p;
        this.d = dVar;
    }

    @Override // p104z0.F
    public final void a(C0091p c0091p) {
        this.d.getClass();
        C0091p c0091p2 = this.f8413b;
        if (c0091p2 != null) {
            c0091p = c0091p.d(c0091p2);
        }
        this.f8415e = c0091p;
        F f3 = this.f8416f;
        String str = G.f2730a;
        f3.a(c0091p);
    }

    @Override // p104z0.F
    public final void c(s sVar, int i4, int i5) {
        F f3 = this.f8416f;
        String str = G.f2730a;
        f3.e(i4, sVar);
    }

    @Override // p104z0.F
    public final int d(InterfaceC0083h interfaceC0083h, int i4, boolean z4) {
        F f3 = this.f8416f;
        String str = G.f2730a;
        return f3.b(interfaceC0083h, i4, z4);
    }

    @Override // p104z0.F
    public final void g(long j4, int i4, int i5, int i6, E e5) {
        long j5 = this.g;
        if (j5 != -9223372036854775807L && j4 >= j5) {
            this.f8416f = this.f8414c;
        }
        F f3 = this.f8416f;
        String str = G.f2730a;
        f3.g(j4, i4, i5, i6, e5);
    }
}
