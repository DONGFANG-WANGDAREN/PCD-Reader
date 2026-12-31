package p077s0;

import U.C0091p;
import Z.h;
import Z.k;
import Z.y;
import p000a.a;
import p053n0.n;

/* JADX INFO: loaded from: classes.dex */
public final class l extends f {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final e f8465t;
    public n u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f8466v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public volatile boolean f8467w;

    public l(h hVar, k kVar, C0091p c0091p, int i4, Object obj, e eVar) {
        super(hVar, kVar, 2, c0091p, i4, obj, -9223372036854775807L, -9223372036854775807L);
        this.f8465t = eVar;
    }

    @Override // v0.k
    public final void e() {
        this.f8467w = true;
    }

    @Override // v0.k
    public final void load() {
        if (this.f8466v == 0) {
            this.f8465t.b(this.u, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            k kVarA = this.f8428l.a(this.f8466v);
            y yVar = this.f8434s;
            p104z0.l lVar = new p104z0.l(yVar, kVarA.f3232e, yVar.g(kVarA));
            while (!this.f8467w) {
                try {
                    int iD = this.f8465t.f8418k.d(lVar, e.u);
                    boolean z4 = false;
                    a.u(iD != 1);
                    if (iD == 0) {
                        z4 = true;
                    }
                    if (!z4) {
                        break;
                    }
                } catch (Throwable th) {
                    this.f8466v = lVar.n - this.f8428l.f3232e;
                    this.f8465t.a();
                    throw th;
                }
            }
            this.f8466v = lVar.n - this.f8428l.f3232e;
            this.f8465t.a();
            d4.a.c(this.f8434s);
        } catch (Throwable th2) {
            d4.a.c(this.f8434s);
            throw th2;
        }
    }
}
