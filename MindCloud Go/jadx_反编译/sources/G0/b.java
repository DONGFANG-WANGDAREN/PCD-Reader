package G0;

import U.C0093s;
import p104z0.A;
import p104z0.l;
import p104z0.o;
import p104z0.p;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class b implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f445b;

    public b(int i4) {
        boolean z4 = (i4 & 1) != 0;
        this.f445b = z4;
        if (z4) {
            this.f444a = new A(-1, -1, "image/heif");
        } else {
            this.f444a = new a();
        }
    }

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        this.f444a.a(j4, j5);
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        return this.f445b ? d4.a.S((l) pVar, false) : this.f444a.c(pVar);
    }

    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) {
        return this.f444a.d(pVar, c0093s);
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        this.f444a.e(qVar);
    }

    @Override // p104z0.o
    public final void release() {
        this.f444a.release();
    }
}
