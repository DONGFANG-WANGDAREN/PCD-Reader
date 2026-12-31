package p020e0;

import L1.g;
import U.H;
import X.AbstractC0126a;
import X.G;
import Z.r;
import Z.y;
import android.net.Uri;
import h1.e;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Objects;
import k2.a;
import p024f0.c;
import p072r0.C0332t;
import p094w0.b;
import v0.i;
import v0.k;
import v0.m;
import v0.n;
import v0.o;
import v0.q;

/* JADX INFO: loaded from: classes.dex */
public final class d implements i, o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ h f5053k;

    @Override // v0.o
    public void a() throws IOException {
        h hVar = this.f5053k;
        hVar.f5075K.a();
        IOException iOException = hVar.f5076M;
        if (iOException != null) {
            throw iOException;
        }
    }

    public void b() {
        long j4;
        h hVar = this.f5053k;
        synchronized (b.f9044b) {
            try {
                j4 = b.f9045c ? b.d : -9223372036854775807L;
            } catch (Throwable th) {
                throw th;
            }
        }
        hVar.f5084U = j4;
        hVar.B(true);
    }

    @Override // v0.i
    public e d(k kVar, long j4, long j5, IOException iOException, int i4) {
        long jMin;
        q qVar = (q) kVar;
        long j6 = qVar.f8882k;
        Z.k kVar2 = qVar.f8883l;
        y yVar = qVar.n;
        C0332t c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        int i5 = qVar.f8884m;
        h hVar = this.f5053k;
        hVar.f5094w.getClass();
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i4 - 1) * 1000, 5000);
                break;
            }
            if ((cause instanceof H) || (cause instanceof FileNotFoundException) || (cause instanceof r) || (cause instanceof m) || ((cause instanceof Z.i) && ((Z.i) cause).f3223k == 2008)) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        e eVar = jMin == -9223372036854775807L ? n.f8878p : new e(0, jMin, false);
        hVar.f5065A.g(c0332t, i5, iOException, !eVar.a());
        return eVar;
    }

    @Override // v0.i
    public void e(k kVar, long j4, long j5, int i4) {
        C0332t c0332t;
        q qVar = (q) kVar;
        if (i4 == 0) {
            long j6 = qVar.f8882k;
            c0332t = new C0332t(qVar.f8883l, j4);
        } else {
            long j7 = qVar.f8882k;
            Z.k kVar2 = qVar.f8883l;
            y yVar = qVar.n;
            c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        }
        this.f5053k.f5065A.h(c0332t, qVar.f8884m, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i4);
    }

    @Override // v0.i
    public void g(k kVar, long j4, long j5, boolean z4) {
        this.f5053k.z((q) kVar, j4, j5);
    }

    @Override // v0.i
    public void w(k kVar, long j4, long j5) {
        q qVar = (q) kVar;
        h hVar = this.f5053k;
        long j6 = qVar.f8882k;
        Z.k kVar2 = qVar.f8883l;
        y yVar = qVar.n;
        C0332t c0332t = new C0332t(kVar2, yVar.f3272m, yVar.n, j4, j5, yVar.f3271l);
        hVar.f5094w.getClass();
        hVar.f5065A.d(c0332t, qVar.f8884m);
        c cVar = (c) qVar.f8886p;
        c cVar2 = hVar.f5080Q;
        int size = cVar2 == null ? 0 : cVar2.f5263m.size();
        long j7 = cVar.b(0).f5281b;
        int i4 = 0;
        while (i4 < size && hVar.f5080Q.b(i4).f5281b < j7) {
            i4++;
        }
        if (cVar.d) {
            if (size - i4 > cVar.f5263m.size()) {
                AbstractC0126a.s("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j8 = hVar.f5086W;
                if (j8 == -9223372036854775807L || cVar.f5258h * 1000 > j8) {
                    hVar.f5085V = 0;
                } else {
                    AbstractC0126a.s("DashMediaSource", "Loaded stale dynamic manifest: " + cVar.f5258h + ", " + hVar.f5086W);
                }
            }
            int i5 = hVar.f5085V;
            hVar.f5085V = i5 + 1;
            if (i5 < hVar.f5094w.j(qVar.f8884m)) {
                hVar.f5077N.postDelayed(hVar.f5070F, Math.min((hVar.f5085V - 1) * 1000, 5000));
                return;
            } else {
                hVar.f5076M = new G3.c();
                return;
            }
        }
        hVar.f5080Q = cVar;
        hVar.f5081R = cVar.d & hVar.f5081R;
        hVar.f5082S = j4 - j5;
        hVar.f5083T = j4;
        hVar.f5087X += i4;
        synchronized (hVar.f5068D) {
            if (qVar.f8883l.f3229a.equals(hVar.f5078O)) {
                Uri uriD = hVar.f5080Q.f5261k;
                if (uriD == null) {
                    uriD = a.D(qVar.n.f3272m);
                }
                hVar.f5078O = uriD;
            }
        }
        c cVar3 = hVar.f5080Q;
        if (!cVar3.d || hVar.f5084U != -9223372036854775807) {
            hVar.B(true);
            return;
        }
        L1.a aVar = cVar3.f5259i;
        if (aVar == null) {
            hVar.y();
            return;
        }
        String str = aVar.f909b;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            try {
                hVar.f5084U = G.P(aVar.f910c) - hVar.f5083T;
                hVar.B(true);
                return;
            } catch (H e5) {
                hVar.A(e5);
                return;
            }
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            hVar.C(aVar, new f());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            hVar.C(aVar, new g());
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            hVar.y();
        } else {
            hVar.A(new IOException("Unsupported UTC timing scheme"));
        }
    }
}
