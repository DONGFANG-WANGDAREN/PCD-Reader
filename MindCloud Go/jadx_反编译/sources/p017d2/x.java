package p017d2;

import O.f;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p006b0.f0;
import p008b2.c;
import p053n0.n;
import p084t2.d;
import p084t2.i;

/* JADX INFO: loaded from: classes.dex */
public final class x extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f5005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5006c;
    public final Object d;

    public x(int i4, d dVar) {
        super(i4);
        this.f5005b = dVar;
    }

    @Override // p017d2.q
    public final boolean a(m mVar) {
        switch (this.f5006c) {
            case 0:
                ((u) this.d).f4996a.getClass();
                return true;
            default:
                return ((u) mVar.g.get((g) this.d)) != null;
        }
    }

    @Override // p017d2.q
    public final c[] b(m mVar) {
        switch (this.f5006c) {
            case 0:
                ((u) this.d).f4996a.getClass();
                break;
            default:
                break;
        }
        return null;
    }

    @Override // p017d2.q
    public final void c(Status status) {
        this.f5005b.b(new p013c2.d(status));
    }

    @Override // p017d2.q
    public final void d(Exception exc) {
        this.f5005b.b(exc);
    }

    @Override // p017d2.q
    public final void e(m mVar) throws DeadObjectException {
        try {
            h(mVar);
        } catch (DeadObjectException e5) {
            c(q.g(e5));
            throw e5;
        } catch (RemoteException e6) {
            c(q.g(e6));
        } catch (RuntimeException e7) {
            this.f5005b.b(e7);
        }
    }

    @Override // p017d2.q
    public final /* bridge */ /* synthetic */ void f(j jVar, boolean z4) {
        int i4 = this.f5006c;
    }

    public final void h(m mVar) {
        switch (this.f5006c) {
            case 0:
                j jVar = ((u) this.d).f4996a;
                ((n) ((f0) jVar.f4966m).f4220b).accept(mVar.f4969c, this.f5005b);
                g gVar = (g) ((f) ((u) this.d).f4996a.f4965l).f1313c;
                if (gVar != null) {
                    mVar.g.put(gVar, (u) this.d);
                    return;
                }
                return;
            default:
                u uVar = (u) mVar.g.remove((g) this.d);
                if (uVar != null) {
                    ((p032h0.f) ((f0) uVar.f4997b.f3376l).f4221c).accept(mVar.f4969c, this.f5005b);
                    f fVar = (f) uVar.f4996a.f4965l;
                    fVar.f1312b = null;
                    fVar.f1313c = null;
                    return;
                }
                d dVar = this.f5005b;
                Boolean bool = Boolean.FALSE;
                i iVar = dVar.f8525a;
                synchronized (iVar.f8531a) {
                    try {
                        if (!iVar.f8533c) {
                            iVar.f8533c = true;
                            iVar.f8534e = bool;
                            iVar.f8532b.g(iVar);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x(g gVar, d dVar) {
        this(4, dVar);
        this.f5006c = 1;
        this.d = gVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x(u uVar, d dVar) {
        this(3, dVar);
        this.f5006c = 0;
        this.d = uVar;
    }

    private final /* bridge */ /* synthetic */ void i(j jVar, boolean z4) {
    }

    private final /* bridge */ /* synthetic */ void j(j jVar, boolean z4) {
    }
}
