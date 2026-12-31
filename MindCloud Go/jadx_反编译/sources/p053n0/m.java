package p053n0;

import G3.c;
import L1.a;
import X.G;
import android.net.Uri;
import android.util.SparseArray;
import java.io.Closeable;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.SocketFactory;
import p006b0.f0;
import p011c0.k;
import p017d2.j;
import p020e0.g;
import p091v2.r;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Closeable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f7439A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f7440B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f7441C;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f7442k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g f7443l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f7444m;
    public final SocketFactory n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayDeque f7445o = new ArrayDeque();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final SparseArray f7446p = new SparseArray();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final k f7447q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Uri f7448r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public z f7449s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public a f7450t;
    public String u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f7451v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public l f7452w;
    public f0 x;
    public int y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f7453z;

    public m(g gVar, g gVar2, String str, Uri uri, SocketFactory socketFactory) {
        Uri uriBuild;
        this.f7442k = gVar;
        this.f7443l = gVar2;
        this.f7444m = str;
        this.n = socketFactory;
        k kVar = new k();
        kVar.f4443m = this;
        this.f7447q = kVar;
        Pattern pattern = A.f7336a;
        if (uri.getUserInfo() == null) {
            uriBuild = uri;
        } else {
            String encodedAuthority = uri.getEncodedAuthority();
            encodedAuthority.getClass();
            p000a.a.i(encodedAuthority.contains("@"));
            String str2 = G.f2730a;
            uriBuild = uri.buildUpon().encodedAuthority(encodedAuthority.split("@", -1)[1]).build();
        }
        this.f7448r = uriBuild;
        this.f7449s = new z(new j(this));
        this.f7451v = 60000L;
        this.f7450t = A.d(uri);
        this.f7441C = -9223372036854775807L;
        this.y = -1;
    }

    public static void a(m mVar, c cVar) {
        mVar.getClass();
        if (mVar.f7453z) {
            mVar.f7443l.c(cVar);
            return;
        }
        g gVar = mVar.f7442k;
        String message = cVar.getMessage();
        if (message == null) {
            message = "";
        }
        gVar.h(message, cVar);
    }

    public final void b() {
        long jZ;
        q qVar = (q) this.f7445o.pollFirst();
        if (qVar == null) {
            s sVar = (s) this.f7443l.f5064l;
            long j4 = sVar.x;
            if (j4 != -9223372036854775807L) {
                jZ = G.Z(j4);
            } else {
                long j5 = sVar.y;
                jZ = j5 != -9223372036854775807L ? G.Z(j5) : 0L;
            }
            sVar.n.e(jZ);
            return;
        }
        Uri uri = qVar.f7460b.f7400l.f7493b;
        qVar.f7461c.getClass();
        String str = qVar.f7461c;
        String str2 = this.u;
        k kVar = this.f7447q;
        ((m) kVar.f4443m).y = 0;
        r.c("Transport", str);
        kVar.j(kVar.e(10, str2, p091v2.f0.b(1, new Object[]{"Transport", str}, null), uri));
    }

    public final Socket c(Uri uri) {
        p000a.a.i(uri.getHost() != null);
        int port = uri.getPort() > 0 ? uri.getPort() : 554;
        String host = uri.getHost();
        host.getClass();
        return this.n.createSocket(host, port);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        l lVar = this.f7452w;
        if (lVar != null) {
            lVar.close();
            this.f7452w = null;
            Uri uri = this.f7448r;
            String str = this.u;
            str.getClass();
            k kVar = this.f7447q;
            m mVar = (m) kVar.f4443m;
            int i4 = mVar.y;
            if (i4 != -1 && i4 != 0) {
                mVar.y = 0;
                kVar.j(kVar.e(12, str, p091v2.f0.f8960q, uri));
            }
        }
        this.f7449s.close();
    }

    public final void d(long j4) {
        if (this.y == 2 && !this.f7440B) {
            Uri uri = this.f7448r;
            String str = this.u;
            str.getClass();
            k kVar = this.f7447q;
            m mVar = (m) kVar.f4443m;
            p000a.a.u(mVar.y == 2);
            kVar.j(kVar.e(5, str, p091v2.f0.f8960q, uri));
            mVar.f7440B = true;
        }
        this.f7441C = j4;
    }

    public final void e(long j4) {
        Uri uri = this.f7448r;
        String str = this.u;
        str.getClass();
        k kVar = this.f7447q;
        int i4 = ((m) kVar.f4443m).y;
        p000a.a.u(i4 == 1 || i4 == 2);
        C c5 = C.f7345c;
        Object[] objArr = {Double.valueOf(j4 / 1000.0d)};
        String str2 = G.f2730a;
        kVar.j(kVar.e(6, str, p091v2.f0.b(1, new Object[]{"Range", String.format(Locale.US, "npt=%.3f-", objArr)}, null), uri));
    }
}
