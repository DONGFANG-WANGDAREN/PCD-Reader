package p072r0;

import L1.g;
import T2.d;
import U.A;
import U.C0090o;
import U.C0091p;
import U.C0093s;
import U.C0095u;
import U.C0096v;
import U.C0097w;
import U.C0098x;
import U.C0099y;
import U.C0100z;
import U.D;
import U.b0;
import X.G;
import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import p000a.a;
import p017d2.o;
import p091v2.I;
import p091v2.a0;
import p104z0.m;

/* JADX INFO: renamed from: r0.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0329p implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f8274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f8275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f8276c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f8277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f8278f;
    public final float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f8279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8280i;

    public C0329p(Context context) {
        this(new d(context, 22), new m());
    }

    public static A e(Class cls, Z.g gVar) {
        try {
            return (A) cls.getConstructor(Z.g.class).newInstance(gVar);
        } catch (Exception e5) {
            throw new IllegalStateException(e5);
        }
    }

    @Override // p072r0.A
    public final void a() {
        o oVar = this.f8274a;
        oVar.getClass();
        synchronized (((m) oVar.f4981b)) {
        }
    }

    @Override // p072r0.A
    public final void b(boolean z4) {
        this.f8280i = z4;
        o oVar = this.f8274a;
        oVar.f4980a = z4;
        m mVar = (m) oVar.f4981b;
        synchronized (mVar) {
            mVar.f9361l = z4;
        }
        Iterator it = ((HashMap) oVar.d).values().iterator();
        while (it.hasNext()) {
            ((A) it.next()).b(z4);
        }
    }

    @Override // p072r0.A
    public final void c(g gVar) {
        this.f8276c = gVar;
        o oVar = this.f8274a;
        oVar.f4984f = gVar;
        m mVar = (m) oVar.f4981b;
        synchronized (mVar) {
            mVar.f9362m = gVar;
        }
        Iterator it = ((HashMap) oVar.d).values().iterator();
        while (it.hasNext()) {
            ((A) it.next()).c(gVar);
        }
    }

    @Override // p072r0.A
    public final AbstractC0314a d(A a4) {
        A a5;
        List list;
        Uri uri;
        String str;
        long j4;
        a4.f2026b.getClass();
        String scheme = a4.f2026b.f2288a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        if (Objects.equals(a4.f2026b.f2289b, "application/x-image-uri")) {
            long j5 = a4.f2026b.f2291e;
            String str2 = G.f2730a;
            throw null;
        }
        C0098x c0098x = a4.f2026b;
        int iF = G.F(c0098x.f2288a, c0098x.f2289b);
        if (a4.f2026b.f2291e != -9223372036854775807L) {
            m mVar = (m) this.f8274a.f4981b;
            synchronized (mVar) {
                mVar.n = 1;
            }
            m mVar2 = (m) this.f8274a.f4981b;
            synchronized (mVar2) {
                mVar2.f9363o = 1;
            }
        }
        try {
            o oVar = this.f8274a;
            HashMap map = (HashMap) oVar.d;
            A a6 = (A) map.get(Integer.valueOf(iF));
            if (a6 == null) {
                a6 = (A) oVar.b(iF).get();
                a6.c((g) oVar.f4984f);
                a6.b(oVar.f4980a);
                a6.a();
                map.put(Integer.valueOf(iF), a6);
            }
            C0096v c0096vA = a4.f2027c.a();
            C0097w c0097w = a4.f2027c;
            if (c0097w.f2284a == -9223372036854775807L) {
                c0096vA.f2280a = this.d;
            }
            if (c0097w.d == -3.4028235E38f) {
                c0096vA.d = this.g;
            }
            if (c0097w.f2287e == -3.4028235E38f) {
                c0096vA.f2283e = this.f8279h;
            }
            if (c0097w.f2285b == -9223372036854775807L) {
                c0096vA.f2281b = this.f8277e;
            }
            if (c0097w.f2286c == -9223372036854775807L) {
                c0096vA.f2282c = this.f8278f;
            }
            C0097w c0097w2 = new C0097w(c0096vA);
            if (c0097w2.equals(a4.f2027c)) {
                a5 = a4;
            } else {
                new b0();
                List list2 = Collections.EMPTY_LIST;
                I i4 = a0.f8942o;
                C0099y c0099y = C0099y.f2292a;
                C0095u c0095u = a4.f2028e;
                C0093s c0093s = new C0093s();
                c0093s.f2278a = c0095u.f2279a;
                String str3 = a4.f2025a;
                D d = a4.d;
                a4.f2027c.a();
                C0099y c0099y2 = a4.f2029f;
                C0098x c0098x2 = a4.f2026b;
                if (c0098x2 != null) {
                    String str4 = c0098x2.f2289b;
                    Uri uri2 = c0098x2.f2288a;
                    List list3 = c0098x2.f2290c;
                    i4 = c0098x2.d;
                    new b0();
                    str = str4;
                    uri = uri2;
                    list = list3;
                    j4 = c0098x2.f2291e;
                } else {
                    list = list2;
                    uri = null;
                    str = null;
                    j4 = -9223372036854775807L;
                }
                I i5 = i4;
                C0096v c0096vA2 = c0097w2.a();
                C0098x c0098x3 = uri != null ? new C0098x(uri, str, null, list, i5, j4) : null;
                if (str3 == null) {
                    str3 = "";
                }
                String str5 = str3;
                C0095u c0095u2 = new C0095u(c0093s);
                C0097w c0097w3 = new C0097w(c0096vA2);
                if (d == null) {
                    d = D.f2052B;
                }
                a5 = new A(str5, c0095u2, c0098x3, c0097w3, d, c0099y2);
            }
            AbstractC0314a abstractC0314aD = a6.d(a5);
            I i6 = a5.f2026b.d;
            if (!i6.isEmpty()) {
                AbstractC0314a[] abstractC0314aArr = new AbstractC0314a[i6.size() + 1];
                abstractC0314aArr[0] = abstractC0314aD;
                if (i6.size() > 0) {
                    if (!this.f8280i) {
                        this.f8275b.getClass();
                        C0100z c0100z = (C0100z) i6.get(0);
                        new ArrayList(1);
                        new HashSet(1);
                        new CopyOnWriteArrayList();
                        new CopyOnWriteArrayList();
                        p091v2.G g = I.f8912l;
                        a0 a0Var = a0.f8942o;
                        List list4 = Collections.EMPTY_LIST;
                        a0 a0Var2 = a0.f8942o;
                        C0099y c0099y3 = C0099y.f2292a;
                        Uri uri3 = Uri.EMPTY;
                        c0100z.getClass();
                        throw null;
                    }
                    C0090o c0090o = new C0090o();
                    ((C0100z) i6.get(0)).getClass();
                    ArrayList arrayList = U.G.f2076a;
                    c0090o.f2230m = null;
                    ((C0100z) i6.get(0)).getClass();
                    c0090o.d = null;
                    ((C0100z) i6.get(0)).getClass();
                    c0090o.f2223e = 0;
                    ((C0100z) i6.get(0)).getClass();
                    c0090o.f2224f = 0;
                    ((C0100z) i6.get(0)).getClass();
                    c0090o.f2221b = null;
                    ((C0100z) i6.get(0)).getClass();
                    c0090o.f2220a = null;
                    C0091p c0091p = new C0091p(c0090o);
                    if (this.f8276c.b(c0091p)) {
                        C0090o c0090oA = c0091p.a();
                        c0090oA.f2230m = U.G.n("application/x-media3-cues");
                        c0090oA.f2227j = c0091p.n;
                        c0090oA.f2217K = this.f8276c.c(c0091p);
                        new C0091p(c0090oA);
                    }
                    ((C0100z) i6.get(0)).getClass();
                    throw null;
                }
                abstractC0314aD = new L(abstractC0314aArr);
            }
            C0095u c0095u3 = a5.f2028e;
            if (c0095u3.f2279a != Long.MIN_VALUE) {
                C0318e c0318e = new C0318e(abstractC0314aD);
                a.u(!c0318e.d);
                long j6 = c0095u3.f2279a;
                a.u(!c0318e.d);
                c0318e.f8222b = j6;
                a.u(!c0318e.d);
                c0318e.f8223c = true;
                a.u(!c0318e.d);
                a.u(!c0318e.d);
                a.u(!c0318e.d);
                c0318e.d = true;
                abstractC0314aD = new C0321h(c0318e);
            }
            a5.f2026b.getClass();
            a5.f2026b.getClass();
            return abstractC0314aD;
        } catch (ClassNotFoundException e5) {
            throw new IllegalStateException(e5);
        }
    }

    public C0329p(d dVar, m mVar) {
        this.f8275b = dVar;
        g gVar = new g();
        this.f8276c = gVar;
        o oVar = new o(mVar, gVar);
        this.f8274a = oVar;
        if (dVar != ((d) oVar.f4983e)) {
            oVar.f4983e = dVar;
            ((HashMap) oVar.f4982c).clear();
            ((HashMap) oVar.d).clear();
        }
        this.d = -9223372036854775807L;
        this.f8277e = -9223372036854775807L;
        this.f8278f = -9223372036854775807L;
        this.g = -3.4028235E38f;
        this.f8279h = -3.4028235E38f;
        this.f8280i = true;
    }
}
