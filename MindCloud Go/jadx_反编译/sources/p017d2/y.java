package p017d2;

import F2.e;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;
import p008b2.c;
import p013c2.j;
import p084t2.d;
import p084t2.g;
import p084t2.i;

/* JADX INFO: loaded from: classes.dex */
public final class y extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f5007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f5008c;
    public final a d;

    public y(int i4, e eVar, d dVar, a aVar) {
        super(i4);
        this.f5008c = dVar;
        this.f5007b = eVar;
        this.d = aVar;
        if (i4 == 2 && eVar.f424b) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // p017d2.q
    public final boolean a(m mVar) {
        return this.f5007b.f424b;
    }

    @Override // p017d2.q
    public final c[] b(m mVar) {
        return (c[]) this.f5007b.d;
    }

    @Override // p017d2.q
    public final void c(Status status) {
        this.d.getClass();
        this.f5008c.b(status.f4585m != null ? new j(status) : new p013c2.d(status));
    }

    @Override // p017d2.q
    public final void d(Exception exc) {
        this.f5008c.b(exc);
    }

    @Override // p017d2.q
    public final void e(m mVar) throws DeadObjectException {
        d dVar = this.f5008c;
        try {
            e eVar = this.f5007b;
            ((i) ((e) eVar.f426e).d).accept(mVar.f4969c, dVar);
        } catch (DeadObjectException e5) {
            throw e5;
        } catch (RemoteException e6) {
            c(q.g(e6));
        } catch (RuntimeException e7) {
            dVar.b(e7);
        }
    }

    @Override // p017d2.q
    public final void f(j jVar, boolean z4) {
        Boolean boolValueOf = Boolean.valueOf(z4);
        Map map = (Map) jVar.f4966m;
        d dVar = this.f5008c;
        map.put(dVar, boolValueOf);
        i iVar = dVar.f8525a;
        j jVar2 = new j(0, jVar, dVar);
        iVar.getClass();
        iVar.f8532b.f(new g(p084t2.e.f8526a, jVar2));
        iVar.f();
    }
}
