package p020e0;

import G3.c;
import Z.y;
import android.net.Uri;
import h1.e;
import java.io.IOException;
import java.net.BindException;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import p053n0.C0285f;
import p053n0.C0286g;
import p053n0.D;
import p053n0.p;
import p053n0.r;
import p053n0.s;
import p053n0.u;
import p053n0.v;
import p072r0.C0332t;
import p072r0.a0;
import p091v2.I;
import p094w0.b;
import v0.i;
import v0.k;
import v0.n;
import v0.q;

/* JADX INFO: loaded from: classes.dex */
public final class g implements i, a0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f5063k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f5064l;

    public /* synthetic */ g(int i4, Object obj) {
        this.f5063k = i4;
        this.f5064l = obj;
    }

    @Override // p072r0.a0
    public void a() {
        s sVar = (s) this.f5064l;
        sVar.f7474l.post(new p(sVar, 1));
    }

    public void c(c cVar) {
        s sVar = (s) this.f5064l;
        if (!(cVar instanceof u) || sVar.f7472F) {
            sVar.f7482v = cVar;
        } else {
            s.e(sVar);
        }
    }

    @Override // v0.i
    public final e d(k kVar, long j4, long j5, IOException iOException, int i4) {
        switch (this.f5063k) {
            case 0:
                q qVar = (q) kVar;
                h hVar = (h) this.f5064l;
                p027g0.e eVar = hVar.f5065A;
                long j6 = qVar.f8882k;
                Z.k kVar2 = qVar.f8883l;
                y yVar = qVar.n;
                eVar.g(new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l), qVar.f8884m, iOException, true);
                hVar.f5094w.getClass();
                hVar.A(iOException);
                return n.f8877o;
            case 1:
                C0285f c0285f = (C0285f) kVar;
                s sVar = (s) this.f5064l;
                if (!sVar.f7469C) {
                    sVar.u = iOException;
                } else if (iOException.getCause() instanceof BindException) {
                    int i5 = sVar.f7471E;
                    sVar.f7471E = i5 + 1;
                    if (i5 < 3) {
                        return n.n;
                    }
                } else {
                    sVar.f7482v = new c(c0285f.f7400l.f7493b.toString(), iOException);
                }
                return n.f8877o;
            default:
                ((d) this.f5064l).f5053k.A(iOException);
                return n.f8877o;
        }
    }

    public void f(long j4, I i4) {
        C0285f c0285f;
        ArrayList arrayList = new ArrayList(i4.size());
        for (int i5 = 0; i5 < i4.size(); i5++) {
            String path = ((D) i4.get(i5)).f7350c.getPath();
            path.getClass();
            arrayList.add(path);
        }
        for (int i6 = 0; i6 < ((s) this.f5064l).f7477p.size(); i6++) {
            if (!arrayList.contains(((p053n0.q) ((s) this.f5064l).f7477p.get(i6)).f7460b.f7400l.f7493b.getPath())) {
                v vVar = (v) ((s) this.f5064l).f7478q.f5707l;
                vVar.f7490w = false;
                vVar.x();
                if (((s) this.f5064l).f()) {
                    s sVar = (s) this.f5064l;
                    sVar.f7467A = true;
                    sVar.x = -9223372036854775807L;
                    sVar.f7483w = -9223372036854775807L;
                    sVar.y = -9223372036854775807L;
                }
            }
        }
        for (int i7 = 0; i7 < i4.size(); i7++) {
            D d = (D) i4.get(i7);
            s sVar2 = (s) this.f5064l;
            Uri uri = d.f7350c;
            ArrayList arrayList2 = sVar2.f7476o;
            int i8 = 0;
            while (true) {
                if (i8 >= arrayList2.size()) {
                    c0285f = null;
                    break;
                }
                if (!((r) arrayList2.get(i8)).d) {
                    p053n0.q qVar = ((r) arrayList2.get(i8)).f7462a;
                    if (qVar.f7460b.f7400l.f7493b.equals(uri)) {
                        c0285f = qVar.f7460b;
                        break;
                    }
                }
                i8++;
            }
            if (c0285f != null) {
                long j5 = d.f7348a;
                if (j5 != -9223372036854775807L) {
                    C0286g c0286g = c0285f.f7405r;
                    c0286g.getClass();
                    if (!c0286g.f7414h) {
                        c0285f.f7405r.f7415i = j5;
                    }
                }
                int i9 = d.f7349b;
                C0286g c0286g2 = c0285f.f7405r;
                c0286g2.getClass();
                if (!c0286g2.f7414h) {
                    c0285f.f7405r.f7416j = i9;
                }
                if (((s) this.f5064l).f()) {
                    s sVar3 = (s) this.f5064l;
                    if (sVar3.x == sVar3.f7483w) {
                        long j6 = d.f7348a;
                        c0285f.u = j4;
                        c0285f.f7408v = j6;
                    }
                }
            }
        }
        if (!((s) this.f5064l).f()) {
            s sVar4 = (s) this.f5064l;
            long j7 = sVar4.y;
            if (j7 == -9223372036854775807L || !sVar4.f7472F) {
                return;
            }
            sVar4.t(j7);
            ((s) this.f5064l).y = -9223372036854775807L;
            return;
        }
        s sVar5 = (s) this.f5064l;
        long j8 = sVar5.x;
        long j9 = sVar5.f7483w;
        if (j8 == j9) {
            sVar5.x = -9223372036854775807L;
            sVar5.f7483w = -9223372036854775807L;
        } else {
            sVar5.x = -9223372036854775807L;
            sVar5.t(j9);
        }
    }

    @Override // v0.i
    public final void g(k kVar, long j4, long j5, boolean z4) {
        switch (this.f5063k) {
            case 0:
                ((h) this.f5064l).z((q) kVar, j4, j5);
                break;
            case 1:
                break;
        }
    }

    public void h(String str, IOException iOException) {
        ((s) this.f5064l).u = iOException == null ? new IOException(str) : new IOException(str, iOException);
    }

    @Override // v0.i
    public final void w(k kVar, long j4, long j5) {
        boolean z4;
        switch (this.f5063k) {
            case 0:
                q qVar = (q) kVar;
                h hVar = (h) this.f5064l;
                long j6 = qVar.f8882k;
                Z.k kVar2 = qVar.f8883l;
                y yVar = qVar.n;
                C0332t c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
                hVar.f5094w.getClass();
                hVar.f5065A.d(c0332t, qVar.f8884m);
                hVar.f5084U = ((Long) qVar.f8886p).longValue() - j4;
                hVar.B(true);
                return;
            case 1:
                C0285f c0285f = (C0285f) kVar;
                s sVar = (s) this.f5064l;
                long jQ = sVar.q();
                ArrayList arrayList = sVar.f7476o;
                if (jQ == 0) {
                    if (sVar.f7472F) {
                        return;
                    }
                    s.e(sVar);
                    return;
                }
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    r rVar = (r) arrayList.get(i4);
                    if (rVar.f7462a.f7460b == c0285f) {
                        rVar.a();
                        sVar.n.y = 1;
                        return;
                    }
                }
                sVar.n.y = 1;
                return;
            default:
                d dVar = (d) this.f5064l;
                synchronized (b.f9044b) {
                    z4 = b.f9045c;
                    break;
                }
                if (z4) {
                    dVar.b();
                    return;
                } else {
                    dVar.f5053k.A(new IOException(new ConcurrentModificationException()));
                    return;
                }
        }
    }

    private final void b(k kVar, long j4, long j5, boolean z4) {
    }
}
