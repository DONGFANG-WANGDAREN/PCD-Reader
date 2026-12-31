package p006b0;

import U.C0098x;
import U.Q;
import U.S;
import U.T;
import X.AbstractC0126a;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import p000a.a;
import p011c0.m;
import p091v2.G;
import p091v2.I;
import p091v2.a0;
import p091v2.f0;
import p091v2.r;
import v0.e;

/* JADX INFO: renamed from: b0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0172g implements N {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a0 f4222r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S f4223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q f4224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f4225c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f4227f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f4228h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f4229i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f4230j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f4231k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4232l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f4233m;
    public final long n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final f0 f4234o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ConcurrentHashMap f4235p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f4236q;

    static {
        G g = I.f8912l;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        r.b(6, objArr);
        f4222r = I.h(6, objArr);
    }

    public C0172g() {
        e eVar = new e();
        a(1000, 0, "bufferForPlaybackMs", "0");
        a(1000, 0, "bufferForPlaybackForLocalPlaybackMs", "0");
        a(2000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(1000, 0, "bufferForPlaybackAfterRebufferForLocalPlaybackMs", "0");
        a(50000, 1000, "minBufferMs", "bufferForPlaybackMs");
        a(1000, 1000, "minBufferForLocalPlaybackMs", "bufferForPlaybackForLocalPlaybackMs");
        a(50000, 2000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(1000, 1000, "minBufferForLocalPlaybackMs", "bufferForPlaybackAfterRebufferForLocalPlaybackMs");
        a(50000, 50000, "maxBufferMs", "minBufferMs");
        a(50000, 1000, "maxBufferForLocalPlaybackMs", "minBufferForLocalPlaybackMs");
        a(0, 0, "backBufferDurationMs", "0");
        this.f4223a = new S();
        this.f4224b = new Q();
        this.f4225c = eVar;
        long j4 = 50000;
        this.d = X.G.M(j4);
        long j5 = 1000;
        this.f4226e = X.G.M(j5);
        this.f4227f = X.G.M(j4);
        this.g = X.G.M(j4);
        this.f4228h = X.G.M(j5);
        this.f4229i = X.G.M(j5);
        this.f4230j = X.G.M(2000);
        this.f4231k = X.G.M(j5);
        this.f4232l = -1;
        this.f4233m = true;
        this.n = X.G.M(0);
        this.f4235p = new ConcurrentHashMap();
        this.f4234o = f0.a(f0.f8960q);
        this.f4236q = -1L;
    }

    public static void a(int i4, int i5, String str, String str2) {
        a.n(i4 >= i5, "%s cannot be less than %s", str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    public final boolean b(M m4) {
        int i4;
        boolean z4;
        m mVar = m4.f4079a;
        long j4 = m4.d;
        C0171f c0171f = (C0171f) this.f4235p.get(mVar);
        c0171f.getClass();
        C0171f c0171f2 = (C0171f) this.f4235p.get(mVar);
        c0171f2.getClass();
        synchronized (c0171f2) {
            i4 = c0171f2.d;
        }
        int i5 = i4 * this.f4225c.f8842b;
        C0171f c0171f3 = (C0171f) this.f4235p.get(mVar);
        c0171f3.getClass();
        boolean z5 = i5 >= c0171f3.f4216c;
        if (mVar.equals(m.f4466c)) {
            return !z5;
        }
        T t4 = m4.f4080b;
        C0098x c0098x = t4.m(t4.g(m4.f4081c.f8058a, this.f4224b).f2098c, this.f4223a, 0L).f2105c.f2026b;
        if (c0098x == null) {
            z4 = false;
        } else {
            String scheme = c0098x.f2288a.getScheme();
            if (TextUtils.isEmpty(scheme) || f4222r.contains(scheme)) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        long jMin = z4 ? this.f4226e : this.d;
        long j5 = z4 ? this.g : this.f4227f;
        float f3 = m4.f4082e;
        if (f3 > 1.0f) {
            jMin = Math.min(X.G.z(jMin, f3), j5);
        }
        if (j4 < Math.max(jMin, 500000L)) {
            boolean z6 = (z4 ? this.f4233m : false) || !z5;
            c0171f.f4215b = z6;
            if (!z6 && j4 < 500000) {
                AbstractC0126a.s("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j4 >= j5 || z5) {
            c0171f.f4215b = false;
        }
        return c0171f.f4215b;
    }

    public final void c() {
        int i4 = 0;
        if (this.f4235p.isEmpty()) {
            e eVar = this.f4225c;
            synchronized (eVar) {
                if (eVar.f8841a) {
                    eVar.c(0);
                }
            }
            return;
        }
        e eVar2 = this.f4225c;
        Iterator it = this.f4235p.values().iterator();
        while (it.hasNext()) {
            i4 += ((C0171f) it.next()).f4216c;
        }
        eVar2.c(i4);
    }
}
