package V;

import X.G;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public final class t implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2483c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f2484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f2485f;
    public k g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k f2486h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2487i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public s f2488j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ByteBuffer f2489k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ByteBuffer f2490l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f2491m;
    public long n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f2492o;

    @Override // V.n
    public final boolean a() {
        if (this.f2485f.f2445a != -1) {
            return Math.abs(this.f2483c - 1.0f) >= 1.0E-4f || Math.abs(this.d - 1.0f) >= 1.0E-4f || this.f2485f.f2445a != this.f2484e.f2445a;
        }
        return false;
    }

    @Override // V.n
    public final boolean b() {
        if (this.f2492o) {
            s sVar = this.f2488j;
            if (sVar != null) {
                p000a.a.u(sVar.f2476k >= 0);
                if (sVar.f2474i.l() * sVar.f2476k * sVar.f2469b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // V.n
    public final ByteBuffer c() {
        s sVar = this.f2488j;
        if (sVar != null) {
            q qVar = sVar.f2474i;
            int i4 = sVar.f2469b;
            p000a.a.u(sVar.f2476k >= 0);
            int iL = qVar.l() * sVar.f2476k * i4;
            if (iL > 0) {
                if (this.f2489k.capacity() < iL) {
                    this.f2489k = ByteBuffer.allocateDirect(iL).order(ByteOrder.nativeOrder());
                } else {
                    this.f2489k.clear();
                }
                ByteBuffer byteBuffer = this.f2489k;
                p000a.a.u(sVar.f2476k >= 0);
                int iMin = Math.min(byteBuffer.remaining() / (qVar.l() * i4), sVar.f2476k);
                qVar.d(iMin, byteBuffer);
                sVar.f2476k -= iMin;
                System.arraycopy(qVar.p(), iMin * i4, qVar.p(), 0, sVar.f2476k * i4);
                this.f2489k.flip();
                this.n += (long) iL;
                this.f2490l = this.f2489k;
            }
        }
        ByteBuffer byteBuffer2 = this.f2490l;
        this.f2490l = n.f2450a;
        return byteBuffer2;
    }

    @Override // V.n
    public final void d() {
        s sVar = this.f2488j;
        if (sVar != null) {
            int i4 = sVar.f2475j;
            float f3 = sVar.f2470c;
            float f5 = sVar.d;
            double d = f3 / f5;
            double d5 = sVar.f2471e * f5;
            int i5 = sVar.f2479o;
            int i6 = sVar.f2476k + ((int) ((((((((double) (i4 - i5)) / d) + ((double) i5)) + sVar.f2481q) + ((double) sVar.f2477l)) / d5) + 0.5d));
            sVar.f2481q = 0.0d;
            q qVar = sVar.f2474i;
            int i7 = sVar.f2473h * 2;
            qVar.m(i7 + i4);
            qVar.f(i4 * sVar.f2469b, i7);
            sVar.f2475j = i7 + sVar.f2475j;
            sVar.b();
            if (sVar.f2476k > i6) {
                sVar.f2476k = Math.max(i6, 0);
            }
            sVar.f2475j = 0;
            sVar.f2479o = 0;
            sVar.f2477l = 0;
        }
        this.f2492o = true;
    }

    @Override // V.n
    public final k e(k kVar) throws m {
        int i4 = kVar.f2447c;
        if (i4 != 2 && i4 != 4) {
            throw new m(kVar);
        }
        int i5 = this.f2482b;
        if (i5 == -1) {
            i5 = kVar.f2445a;
        }
        this.f2484e = kVar;
        k kVar2 = new k(i5, kVar.f2446b, i4);
        this.f2485f = kVar2;
        this.f2487i = true;
        return kVar2;
    }

    @Override // V.n
    public final void f(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            s sVar = this.f2488j;
            sVar.getClass();
            this.f2491m += (long) byteBuffer.remaining();
            int iRemaining = byteBuffer.remaining();
            int i4 = sVar.f2469b;
            q qVar = sVar.f2474i;
            int iL = iRemaining / (qVar.l() * i4);
            qVar.m(iL);
            qVar.a(iRemaining, byteBuffer);
            sVar.f2475j += iL;
            sVar.b();
        }
    }

    @Override // V.n
    public final void flush() {
        if (a()) {
            k kVar = this.f2484e;
            this.g = kVar;
            k kVar2 = this.f2485f;
            this.f2486h = kVar2;
            if (this.f2487i) {
                this.f2488j = new s(kVar.f2445a, kVar.f2446b, this.f2483c, this.d, kVar2.f2445a, kVar.f2447c == 4);
            } else {
                s sVar = this.f2488j;
                if (sVar != null) {
                    sVar.f2475j = 0;
                    sVar.f2476k = 0;
                    sVar.f2477l = 0;
                    sVar.f2478m = 0;
                    sVar.n = 0;
                    sVar.f2479o = 0;
                    sVar.f2480p = 0;
                    sVar.f2481q = 0.0d;
                    sVar.f2474i.flush();
                }
            }
        }
        this.f2490l = n.f2450a;
        this.f2491m = 0L;
        this.n = 0L;
        this.f2492o = false;
    }

    @Override // V.n
    public final long g(long j4) {
        if (this.n < 1024) {
            return (long) (j4 / ((double) this.f2483c));
        }
        long j5 = this.f2491m;
        s sVar = this.f2488j;
        sVar.getClass();
        long jL = j5 - ((long) (sVar.f2474i.l() * (sVar.f2475j * sVar.f2469b)));
        int i4 = this.f2486h.f2445a;
        int i5 = this.g.f2445a;
        return i4 == i5 ? G.U(j4, this.n, jL, RoundingMode.DOWN) : G.U(j4, this.n * ((long) i5), jL * ((long) i4), RoundingMode.DOWN);
    }

    @Override // V.n
    public final void reset() {
        this.f2483c = 1.0f;
        this.d = 1.0f;
        k kVar = k.f2444e;
        this.f2484e = kVar;
        this.f2485f = kVar;
        this.g = kVar;
        this.f2486h = kVar;
        ByteBuffer byteBuffer = n.f2450a;
        this.f2489k = byteBuffer;
        this.f2490l = byteBuffer;
        this.f2482b = -1;
        this.f2487i = false;
        this.f2488j = null;
        this.f2491m = 0L;
        this.n = 0L;
        this.f2492o = false;
    }
}
