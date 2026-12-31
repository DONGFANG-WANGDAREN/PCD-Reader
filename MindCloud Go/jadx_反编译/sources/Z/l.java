package Z;

import X.AbstractC0126a;
import X.G;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class l implements h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f3235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f3236l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h f3237m;
    public q n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C0136b f3238o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public e f3239p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public h f3240q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public B f3241r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public f f3242s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public x f3243t;
    public h u;

    public l(Context context, h hVar) {
        this.f3235k = context.getApplicationContext();
        hVar.getClass();
        this.f3237m = hVar;
        this.f3236l = new ArrayList();
    }

    public static void b(h hVar, z zVar) {
        if (hVar != null) {
            hVar.r(zVar);
        }
    }

    public final void a(h hVar) {
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.f3236l;
            if (i4 >= arrayList.size()) {
                return;
            }
            hVar.r((z) arrayList.get(i4));
            i4++;
        }
    }

    @Override // Z.h
    public final void close() {
        h hVar = this.u;
        if (hVar != null) {
            try {
                hVar.close();
            } finally {
                this.u = null;
            }
        }
    }

    @Override // Z.h
    public final long g(k kVar) {
        p000a.a.u(this.u == null);
        Uri uri = kVar.f3229a;
        String scheme = uri.getScheme();
        String str = G.f2730a;
        String scheme2 = uri.getScheme();
        boolean zIsEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.f3235k;
        if (zIsEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.n == null) {
                    q qVar = new q(false);
                    this.n = qVar;
                    a(qVar);
                }
                this.u = this.n;
            } else {
                if (this.f3238o == null) {
                    C0136b c0136b = new C0136b(context);
                    this.f3238o = c0136b;
                    a(c0136b);
                }
                this.u = this.f3238o;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f3238o == null) {
                C0136b c0136b2 = new C0136b(context);
                this.f3238o = c0136b2;
                a(c0136b2);
            }
            this.u = this.f3238o;
        } else if ("content".equals(scheme)) {
            if (this.f3239p == null) {
                e eVar = new e(context);
                this.f3239p = eVar;
                a(eVar);
            }
            this.u = this.f3239p;
        } else {
            boolean zEquals = "rtmp".equals(scheme);
            h hVar = this.f3237m;
            if (zEquals) {
                if (this.f3240q == null) {
                    try {
                        h hVar2 = (h) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.f3240q = hVar2;
                        a(hVar2);
                    } catch (ClassNotFoundException unused) {
                        AbstractC0126a.s("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e5) {
                        throw new RuntimeException("Error instantiating RTMP extension", e5);
                    }
                    if (this.f3240q == null) {
                        this.f3240q = hVar;
                    }
                }
                this.u = this.f3240q;
            } else if ("udp".equals(scheme)) {
                if (this.f3241r == null) {
                    B b5 = new B(8000);
                    this.f3241r = b5;
                    a(b5);
                }
                this.u = this.f3241r;
            } else if ("data".equals(scheme)) {
                if (this.f3242s == null) {
                    f fVar = new f(false);
                    this.f3242s = fVar;
                    a(fVar);
                }
                this.u = this.f3242s;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.f3243t == null) {
                    x xVar = new x(context);
                    this.f3243t = xVar;
                    a(xVar);
                }
                this.u = this.f3243t;
            } else {
                this.u = hVar;
            }
        }
        return this.u.g(kVar);
    }

    @Override // Z.h
    public final Map l() {
        h hVar = this.u;
        return hVar == null ? Collections.EMPTY_MAP : hVar.l();
    }

    @Override // Z.h
    public final void r(z zVar) {
        zVar.getClass();
        this.f3237m.r(zVar);
        this.f3236l.add(zVar);
        b(this.n, zVar);
        b(this.f3238o, zVar);
        b(this.f3239p, zVar);
        b(this.f3240q, zVar);
        b(this.f3241r, zVar);
        b(this.f3242s, zVar);
        b(this.f3243t, zVar);
    }

    @Override // U.InterfaceC0083h
    public final int read(byte[] bArr, int i4, int i5) {
        h hVar = this.u;
        hVar.getClass();
        return hVar.read(bArr, i4, i5);
    }

    @Override // Z.h
    public final Uri x() {
        h hVar = this.u;
        if (hVar == null) {
            return null;
        }
        return hVar.x();
    }
}
