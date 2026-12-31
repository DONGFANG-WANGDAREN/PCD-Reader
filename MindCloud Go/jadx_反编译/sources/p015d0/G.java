package p015d0;

import A2.c;
import C1.i;
import L2.RunnableC0052c;
import U.C0079d;
import U.C0080e;
import U.C0090o;
import U.C0091p;
import U.J;
import V.j;
import V.k;
import V.l;
import V.t;
import V.u;
import X.AbstractC0126a;
import X.n;
import X.r;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import io.sentry.SentryLockReason;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p000a.a;
import p004a3.b;
import p011c0.m;
import p091v2.F;
import p091v2.I;
import p091v2.a0;
import p104z0.AbstractC0392b;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final AtomicInteger f4723c0 = new AtomicInteger();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f4724A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f4725B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f4726C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f4727D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f4728E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f4729F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public long f4730G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public float f4731H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public ByteBuffer f4732I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f4733J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public ByteBuffer f4734K;
    public boolean L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f4735M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f4736N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f4737O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f4738P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f4739Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f4740R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public C0080e f4741S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public AudioDeviceInfo f4742T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f4743U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f4744V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public long f4745W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f4746X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f4747Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f4748Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4749a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f4750a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f4751b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Handler f4752b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f4753c;
    public final M d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f4754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final L f4755f;
    public final a0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayDeque f4756h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4757i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public B f4758j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final F f4759k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final F f4760l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public m f4761m;
    public b n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public D f4762o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public D f4763p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public j f4764q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public x f4765r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public A f4766s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public w f4767t;
    public C0079d u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public E f4768v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public E f4769w;
    public J x;
    public boolean y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f4770z;

    public G(C c5) {
        int deviceId;
        Context context = c5.f4707a;
        this.f4749a = context == null ? null : context.getApplicationContext();
        this.u = C0079d.f2176c;
        this.f4751b = c5.f4709c;
        this.f4757i = 0;
        this.f4765r = c5.f4711f;
        z zVar = new z();
        this.f4753c = zVar;
        M m4 = new M();
        m4.f4808m = X.G.f2731b;
        this.d = m4;
        this.f4754e = new u();
        this.f4755f = new L();
        this.g = I.o(m4, zVar);
        this.f4731H = 1.0f;
        this.f4739Q = 0;
        this.f4741S = new C0080e();
        J j4 = J.d;
        this.f4769w = new E(j4, 0L, 0L);
        this.x = j4;
        this.y = false;
        this.f4756h = new ArrayDeque();
        this.f4759k = new F();
        this.f4760l = new F();
        int i4 = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i4 = deviceId;
        }
        this.f4743U = i4;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00c2  */
    public static int i(int i4, ByteBuffer byteBuffer) {
        int i5;
        int i6;
        byte b5;
        int i7;
        byte b6;
        int i8;
        int i9;
        int i10;
        int i11;
        if (i4 == 20) {
            if ((byteBuffer.get(5) & 2) == 0) {
                i5 = 0;
            } else {
                byte b7 = byteBuffer.get(26);
                int i12 = 28;
                int i13 = 28;
                for (int i14 = 0; i14 < b7; i14++) {
                    i13 += byteBuffer.get(i14 + 27);
                }
                byte b8 = byteBuffer.get(i13 + 26);
                for (int i15 = 0; i15 < b8; i15++) {
                    i12 += byteBuffer.get(i13 + 27 + i15);
                }
                i5 = i13 + i12;
            }
            int i16 = byteBuffer.get(i5 + 26) + 27 + i5;
            return (int) ((AbstractC0392b.o(byteBuffer.get(i16), byteBuffer.limit() - i16 > 1 ? byteBuffer.get(i16 + 1) : (byte) 0) * 48000) / 1000000);
        }
        if (i4 != 30) {
            switch (i4) {
                case M.j.STRING_FIELD_NUMBER /* 5 */:
                case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    break;
                case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                case 8:
                    break;
                case 9:
                    int iPosition = byteBuffer.position();
                    String str = X.G.f2730a;
                    int iReverseBytes = byteBuffer.getInt(iPosition);
                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                        iReverseBytes = Integer.reverseBytes(iReverseBytes);
                    }
                    if ((iReverseBytes & (-2097152)) != -2097152 || (i9 = (iReverseBytes >>> 19) & 3) == 1 || (i10 = (iReverseBytes >>> 17) & 3) == 0) {
                        i8 = -1;
                    } else {
                        int i17 = (iReverseBytes >>> 12) & 15;
                        int i18 = (iReverseBytes >>> 10) & 3;
                        if (i17 == 0 || i17 == 15 || i18 == 3) {
                            i8 = -1;
                        } else {
                            i8 = 1152;
                            if (i10 != 1) {
                                if (i10 != 2) {
                                    if (i10 != 3) {
                                        throw new IllegalArgumentException();
                                    }
                                    i8 = 384;
                                }
                            } else if (i9 != 3) {
                                i8 = 576;
                            }
                        }
                    }
                    if (i8 != -1) {
                        return i8;
                    }
                    throw new IllegalArgumentException();
                case 10:
                    return 1024;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i4) {
                        case 14:
                            int iPosition2 = byteBuffer.position();
                            int iLimit = byteBuffer.limit() - 10;
                            int i19 = iPosition2;
                            while (true) {
                                if (i19 <= iLimit) {
                                    String str2 = X.G.f2730a;
                                    int iReverseBytes2 = byteBuffer.getInt(i19 + 4);
                                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                        iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
                                    }
                                    if ((iReverseBytes2 & (-2)) == -126718022) {
                                        i11 = i19 - iPosition2;
                                    } else {
                                        i19++;
                                    }
                                } else {
                                    i11 = -1;
                                }
                            }
                            if (i11 == -1) {
                                return 0;
                            }
                            return (40 << ((byteBuffer.get((byteBuffer.position() + i11) + (((byteBuffer.get((byteBuffer.position() + i11) + 7) & 255) == 187 ? (byte) 1 : (byte) 0) != 0 ? 9 : 8)) >> 4) & 7)) * 16;
                        case SentryLockReason.ANY /* 15 */:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            byte[] bArr = new byte[16];
                            int iPosition3 = byteBuffer.position();
                            byteBuffer.get(bArr);
                            byteBuffer.position(iPosition3);
                            return AbstractC0392b.r(new r(bArr, 16)).f112c;
                        case 18:
                            break;
                        default:
                            throw new IllegalStateException(A2.j.i(i4, "Unexpected audio encoding: "));
                    }
                    break;
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return AbstractC0392b.f9295c[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
            }
            return 1536;
        }
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int iPosition4 = byteBuffer.position();
        byte b9 = byteBuffer.get(iPosition4);
        if (b9 != -2) {
            if (b9 == -1) {
                i6 = (byteBuffer.get(iPosition4 + 4) & 7) << 4;
                b6 = byteBuffer.get(iPosition4 + 7);
            } else if (b9 != 31) {
                i6 = (byteBuffer.get(iPosition4 + 4) & 1) << 6;
                b5 = byteBuffer.get(iPosition4 + 5);
            } else {
                i6 = (byteBuffer.get(iPosition4 + 5) & 7) << 4;
                b6 = byteBuffer.get(iPosition4 + 6);
            }
            i7 = b6 & 60;
            return (((i7 >> 2) | i6) + 1) * 32;
        }
        i6 = (byteBuffer.get(iPosition4 + 5) & 1) << 6;
        b5 = byteBuffer.get(iPosition4 + 4);
        i7 = b5 & 252;
        return (((i7 >> 2) | i6) + 1) * 32;
    }

    public final void a(long j4) {
        J j5;
        boolean zV = v();
        boolean z4 = false;
        i iVar = this.f4751b;
        if (zV) {
            j5 = J.d;
        } else {
            if (this.f4744V || !D.b(this.f4763p)) {
                j5 = J.d;
            } else {
                int i4 = ((C0091p) this.f4763p.f4714m).f2247H;
                j5 = this.x;
                t tVar = (t) iVar.n;
                float f3 = j5.f2082a;
                tVar.getClass();
                a.i(f3 > 0.0f);
                if (tVar.f2483c != f3) {
                    tVar.f2483c = f3;
                    tVar.f2487i = true;
                }
                float f5 = j5.f2083b;
                a.i(f5 > 0.0f);
                if (tVar.d != f5) {
                    tVar.d = f5;
                    tVar.f2487i = true;
                }
            }
            this.x = j5;
        }
        J j6 = j5;
        if (!this.f4744V && D.b(this.f4763p)) {
            int i5 = ((C0091p) this.f4763p.f4714m).f2247H;
            z4 = this.y;
            ((K) iVar.f206m).f4796o = z4;
        }
        this.y = z4;
        this.f4756h.add(new E(j6, Math.max(0L, j4), X.G.S(j(), ((C0203m) this.f4763p.f4715o).f4855b)));
        j jVar = (j) this.f4763p.f4716p;
        this.f4764q = jVar;
        jVar.a();
        b bVar = this.n;
        if (bVar != null) {
            boolean z5 = this.y;
            o oVar = ((I) bVar.f3376l).f4773S0;
            Handler handler = oVar.f4865a;
            if (handler != null) {
                handler.post(new L2.I(oVar, z5, 6));
            }
        }
    }

    public final w b(C0203m c0203m) throws q {
        try {
            return this.f4765r.a(c0203m);
        } catch (C0201k e5) {
            q qVar = new q(c0203m.f4855b, c0203m.f4856c, c0203m.f4854a, c0203m.f4858f, (C0091p) this.f4763p.f4714m, c0203m.f4857e, e5);
            b bVar = this.n;
            if (bVar == null) {
                throw qVar;
            }
            bVar.p(qVar);
            throw qVar;
        }
    }

    public final void c(C0091p c0091p, int[] iArr) {
        j jVar;
        C0091p c0091p2;
        int i4;
        int iS;
        if (this.f4766s == null && this.f4749a != null) {
            A a4 = new A(this);
            this.f4766s = a4;
            x xVar = this.f4765r;
            xVar.f();
            if (xVar.f4906e == null) {
                n nVar = new n(Thread.currentThread());
                xVar.f4906e = nVar;
                nVar.f2782i = false;
            }
            xVar.f4906e.a(a4);
        }
        String str = c0091p.n;
        int i5 = c0091p.f2245F;
        int i6 = c0091p.f2247H;
        if ("audio/raw".equals(str)) {
            a.i(X.G.H(i6));
            int iS2 = X.G.s(i6) * i5;
            F f3 = new F(4);
            f3.c(this.g);
            f3.b(this.f4754e);
            V.n[] nVarArr = (V.n[]) this.f4751b.f205l;
            int length = nVarArr.length;
            p091v2.r.b(length, nVarArr);
            f3.d(length);
            System.arraycopy(nVarArr, 0, f3.f8901a, f3.f8902b, length);
            f3.f8902b += length;
            jVar = new j(f3.f());
            if (jVar.equals(this.f4764q)) {
                jVar = this.f4764q;
            }
            int i7 = c0091p.f2248I;
            int i8 = c0091p.f2249J;
            M m4 = this.d;
            m4.f4804i = i7;
            m4.f4805j = i8;
            this.f4753c.f4933i = iArr;
            k kVar = new k(c0091p.f2246G, i5, i6);
            try {
                I i9 = jVar.f2441a;
                if (kVar.equals(k.f2444e)) {
                    throw new V.m(kVar);
                }
                for (int i10 = 0; i10 < i9.size(); i10++) {
                    V.n nVar2 = (V.n) i9.get(i10);
                    k kVarE = nVar2.e(kVar);
                    if (nVar2.a()) {
                        a.u(!kVarE.equals(k.f2444e));
                        kVar = kVarE;
                    }
                }
                int i11 = kVar.f2446b;
                int i12 = kVar.f2447c;
                C0090o c0090oA = c0091p.a();
                c0090oA.f2213G = i12;
                c0090oA.f2212F = kVar.f2445a;
                c0090oA.f2211E = i11;
                c0091p2 = new C0091p(c0090oA);
                i4 = iS2;
                iS = X.G.s(i12) * i11;
            } catch (V.m e5) {
                throw new p(e5, c0091p);
            }
        } else {
            jVar = new j(a0.f8942o);
            c0091p2 = c0091p;
            i4 = -1;
            iS = -1;
        }
        j jVar2 = jVar;
        C0198h c0198hG = g(c0091p2);
        C0091p c0091p3 = c0198hG.f4833a;
        try {
            C0203m c0203mC = this.f4765r.c(c0198hG);
            boolean z4 = c0203mC.f4857e;
            if (c0203mC.f4854a == 0) {
                throw new p("Invalid output encoding (isOffload=" + z4 + ")", c0091p3);
            }
            if (c0203mC.f4856c == 0) {
                throw new p("Invalid output channel config (isOffload=" + z4 + ")", c0091p3);
            }
            this.f4746X = false;
            D d = new D(c0091p, c0091p2, i4, iS, c0203mC, jVar2);
            if (n()) {
                this.f4762o = d;
            } else {
                this.f4763p = d;
            }
        } catch (C0197g e6) {
            throw new p(e6, c0091p);
        }
    }

    public final void d(long j4) throws Exception {
        b bVar;
        p006b0.G g;
        if (this.f4734K == null) {
            return;
        }
        F f3 = this.f4760l;
        if (f3.f4720a != null && (f4723c0.get() > 0 || SystemClock.elapsedRealtime() < f3.f4722c)) {
            return;
        }
        int iRemaining = this.f4734K.remaining();
        boolean z4 = false;
        try {
            boolean zD = this.f4767t.d(j4, this.f4734K, this.f4733J);
            this.f4745W = SystemClock.elapsedRealtime();
            f3.f4720a = null;
            f3.f4721b = -9223372036854775807L;
            f3.f4722c = -9223372036854775807L;
            if (this.f4767t.c()) {
                if (this.f4726C > 0) {
                    this.f4747Y = false;
                }
                if (this.f4737O && (bVar = this.n) != null && !zD && !this.f4747Y && (g = ((I) bVar.f3376l).f7213S) != null) {
                    g.f4009a.f4053c0 = true;
                }
            }
            if (D.b(this.f4763p)) {
                this.f4725B += (long) (iRemaining - this.f4734K.remaining());
            }
            if (zD) {
                if (!D.b(this.f4763p)) {
                    a.u(this.f4734K == this.f4732I);
                    this.f4726C = (((long) this.f4727D) * ((long) this.f4733J)) + this.f4726C;
                }
                this.f4734K = null;
            }
        } catch (C0196f e5) {
            boolean z5 = e5.f4832l;
            if (z5) {
                if (j() > 0) {
                    z4 = true;
                } else if (this.f4767t.c()) {
                    if (((C0203m) this.f4763p.f4715o).f4857e) {
                        this.f4746X = true;
                    }
                    z4 = true;
                }
            }
            r rVar = new r(e5.f4831k, (C0091p) this.f4763p.f4714m, z4);
            b bVar2 = this.n;
            if (bVar2 != null) {
                bVar2.p(rVar);
            }
            if (z5) {
                throw rVar;
            }
            f3.a(rVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0044 A[RETURN] */
    public final boolean e() throws Exception {
        ByteBuffer byteBuffer;
        if (!this.f4764q.d()) {
            d(Long.MIN_VALUE);
            if (this.f4734K == null) {
                return true;
            }
            return false;
        }
        j jVar = this.f4764q;
        if (jVar.d() && !jVar.d) {
            jVar.d = true;
            ((V.n) jVar.f2442b.get(0)).d();
        }
        q(Long.MIN_VALUE);
        if (!this.f4764q.c() || ((byteBuffer = this.f4734K) != null && byteBuffer.hasRemaining())) {
            return false;
        }
        return true;
    }

    public final void f() {
        if (n()) {
            this.f4770z = 0L;
            this.f4724A = 0L;
            this.f4725B = 0L;
            this.f4726C = 0L;
            this.f4747Y = false;
            this.f4727D = 0;
            this.f4769w = new E(this.x, 0L, 0L);
            this.f4730G = 0L;
            this.f4768v = null;
            this.f4756h.clear();
            this.f4732I = null;
            this.f4733J = 0;
            this.f4734K = null;
            this.f4735M = false;
            this.L = false;
            this.f4736N = false;
            this.d.f4809o = 0L;
            j jVar = (j) this.f4763p.f4716p;
            this.f4764q = jVar;
            jVar.a();
            this.f4758j = null;
            D d = this.f4762o;
            if (d != null) {
                this.f4763p = d;
                this.f4762o = null;
            }
            f4723c0.incrementAndGet();
            w wVar = this.f4767t;
            if (wVar.f4892e.d.getPlayState() == 3) {
                wVar.f4889a.pause();
            }
            if (Build.VERSION.SDK_INT >= 29 && wVar.c()) {
                i iVar = wVar.f4894h;
                iVar.getClass();
                ((w) iVar.n).f4889a.unregisterStreamEventCallback((v) iVar.f206m);
                ((Handler) iVar.f205l).removeCallbacksAndMessages(null);
            }
            B2.b bVar = wVar.d;
            if (bVar != null) {
                AudioTrack audioTrack = (AudioTrack) bVar.f162l;
                u uVar = (u) bVar.f164o;
                uVar.getClass();
                audioTrack.removeOnRoutingChangedListener(uVar);
                bVar.f164o = null;
                wVar.d = null;
            }
            AudioTrack audioTrack2 = wVar.f4889a;
            n nVar = wVar.f4895i;
            Handler handlerO = X.G.o(null);
            synchronized (w.f4886r) {
                try {
                    if (w.f4887s == null) {
                        w.f4887s = Executors.newSingleThreadScheduledExecutor(new X.F());
                    }
                    w.f4888t++;
                    w.f4887s.schedule(new c(audioTrack2, handlerO, nVar, 4), 20L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f4767t = null;
        }
        F f3 = this.f4760l;
        f3.f4720a = null;
        f3.f4721b = -9223372036854775807L;
        f3.f4722c = -9223372036854775807L;
        F f5 = this.f4759k;
        f5.f4720a = null;
        f5.f4721b = -9223372036854775807L;
        f5.f4722c = -9223372036854775807L;
        this.f4748Z = 0L;
        this.f4750a0 = 0L;
        Handler handler = this.f4752b0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final C0198h g(C0091p c0091p) {
        C0198h c0198h = new C0198h(c0091p);
        c0198h.f4834b = this.u;
        c0198h.d = this.f4757i != 0;
        c0198h.f4835c = this.f4742T;
        c0198h.f4836e = this.f4739Q;
        c0198h.g = this.f4744V;
        c0198h.f4838h = -1;
        c0198h.f4837f = this.f4743U;
        return new C0198h(c0198h);
    }

    public final int h(C0091p c0091p) {
        boolean z4;
        if (!X.G.H(c0091p.f2247H) || c0091p.f2247H == 2) {
            z4 = false;
        } else {
            C0090o c0090oA = c0091p.a();
            c0090oA.f2213G = 2;
            c0091p = new C0091p(c0090oA);
            z4 = true;
        }
        int i4 = this.f4765r.b(g(c0091p)).d;
        if (i4 != 1) {
            if (i4 != 2) {
                return 0;
            }
            if (!z4) {
                return 2;
            }
        }
        return 1;
    }

    public final long j() {
        if (!D.b(this.f4763p)) {
            return this.f4726C;
        }
        long j4 = this.f4725B;
        long j5 = this.f4763p.f4713l;
        return ((j4 + j5) - 1) / j5;
    }

    /* JADX WARN: Failed to calculate best type for var: r18v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r18v0 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r18v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r18v0 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r18v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r18v1 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r18v0 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public final boolean k(long r21, java.nio.ByteBuffer r23, int r24) {
        /*
            Method dump skipped, instruction units count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p015d0.G.k(long, java.nio.ByteBuffer, int):boolean");
    }

    public final boolean l() {
        if (!n()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29 && this.f4767t.c() && this.f4736N) {
            return false;
        }
        long j4 = j();
        long jA = this.f4767t.a();
        w wVar = this.f4767t;
        wVar.getClass();
        return j4 > X.G.U(jA, (long) wVar.f4889a.getSampleRate(), 1000000L, RoundingMode.UP);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:73:? A[SYNTHETIC] */
    public final boolean m() throws q {
        w wVarB;
        i iVar;
        F f3 = this.f4759k;
        if (f3.f4720a != null && (f4723c0.get() > 0 || SystemClock.elapsedRealtime() < f3.f4722c)) {
            return false;
        }
        try {
            wVarB = b((C0203m) this.f4763p.f4715o);
        } catch (q e5) {
            C0203m c0203m = (C0203m) this.f4763p.f4715o;
            if (c0203m.f4858f > 1000000) {
                C0202l c0202lA = c0203m.a();
                c0202lA.f4849f = 1000000;
                C0203m c0203m2 = new C0203m(c0202lA);
                try {
                    wVarB = b(c0203m2);
                    D d = this.f4763p;
                    this.f4763p = new D((C0091p) d.f4714m, (C0091p) d.n, d.f4712k, d.f4713l, c0203m2, (j) d.f4716p);
                } catch (q e6) {
                    e5.addSuppressed(e6);
                    if (!((C0203m) this.f4763p.f4715o).f4857e) {
                        throw e5;
                    }
                    this.f4746X = true;
                    throw e5;
                }
            }
            if (!((C0203m) this.f4763p.f4715o).f4857e) {
                throw e5;
            }
            this.f4746X = true;
            throw e5;
        }
        this.f4767t = wVarB;
        B b5 = new B(this, (C0203m) this.f4763p.f4715o);
        this.f4758j = b5;
        wVarB.f4895i.a(b5);
        if (this.f4767t.c()) {
            D d5 = this.f4763p;
            if (((C0203m) d5.f4715o).f4862k) {
                w wVar = this.f4767t;
                C0091p c0091p = (C0091p) d5.f4714m;
                int i4 = c0091p.f2248I;
                int i5 = c0091p.f2249J;
                if (Build.VERSION.SDK_INT < 29) {
                    wVar.getClass();
                } else {
                    wVar.f4889a.setOffloadDelayPadding(i4, i5);
                }
            }
        }
        m mVar = this.f4761m;
        if (mVar != null) {
            w wVar2 = this.f4767t;
            wVar2.getClass();
            if (Build.VERSION.SDK_INT >= 31) {
                LogSessionId logSessionIdA = mVar.a();
                LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
                if (!logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                    wVar2.f4889a.setLogSessionId(logSessionIdA);
                }
            }
        }
        if (n()) {
            this.f4767t.f4889a.setVolume(this.f4731H);
        }
        this.f4741S.getClass();
        AudioDeviceInfo audioDeviceInfo = this.f4742T;
        if (audioDeviceInfo != null) {
            this.f4767t.f4889a.setPreferredDevice(audioDeviceInfo);
        }
        this.f4729F = true;
        int audioSessionId = this.f4767t.f4889a.getAudioSessionId();
        boolean z4 = audioSessionId != this.f4739Q;
        this.f4739Q = audioSessionId;
        b bVar = this.n;
        if (bVar != null) {
            int i6 = ((C0203m) this.f4763p.f4715o).f4854a;
            H h5 = new H();
            o oVar = ((I) bVar.f3376l).f4773S0;
            Handler handler = oVar.f4865a;
            if (handler != null) {
                handler.post(new n(oVar, h5, 7));
            }
            if (z4) {
                this.f4740R = true;
                D d6 = this.f4763p;
                C0202l c0202lA2 = ((C0203m) d6.f4715o).a();
                c0202lA2.f4850h = this.f4739Q;
                this.f4763p = new D((C0091p) d6.f4714m, (C0091p) d6.n, d6.f4712k, d6.f4713l, new C0203m(c0202lA2), (j) d6.f4716p);
                D d7 = this.f4762o;
                if (d7 != null) {
                    C0202l c0202lA3 = ((C0203m) d7.f4715o).a();
                    c0202lA3.f4850h = this.f4739Q;
                    this.f4762o = new D((C0091p) d7.f4714m, (C0091p) d7.n, d7.f4712k, d7.f4713l, new C0203m(c0202lA3), (j) d7.f4716p);
                }
                b bVar2 = this.n;
                int i7 = this.f4739Q;
                I i8 = (I) bVar2.f3376l;
                if (Build.VERSION.SDK_INT >= 35 && (iVar = i8.f4775U0) != null) {
                    iVar.a0(i7);
                }
                o oVar2 = i8.f4773S0;
                Handler handler2 = oVar2.f4865a;
                if (handler2 != null) {
                    handler2.post(new RunnableC0052c(i7, 3, oVar2));
                }
            }
        }
        return true;
    }

    public final boolean n() {
        return this.f4767t != null;
    }

    public final void o() {
        this.f4737O = true;
        if (n()) {
            w wVar = this.f4767t;
            y yVar = wVar.f4892e;
            if (yVar.u != -9223372036854775807L) {
                yVar.f4914b.getClass();
                yVar.u = X.G.M(SystemClock.elapsedRealtime());
            }
            yVar.f4920j = X.G.S(yVar.a(), yVar.f4916e);
            yVar.f4918h.a(0);
            if (!wVar.f4896j || wVar.c()) {
                wVar.f4889a.play();
            }
        }
    }

    public final void p() {
        if (this.f4735M) {
            return;
        }
        this.f4735M = true;
        if (this.f4767t.c()) {
            this.f4736N = false;
        }
        w wVar = this.f4767t;
        if (wVar.f4896j) {
            return;
        }
        wVar.f4896j = true;
        y yVar = wVar.f4892e;
        long jB = wVar.b();
        yVar.f4931w = yVar.a();
        yVar.f4914b.getClass();
        yVar.u = X.G.M(SystemClock.elapsedRealtime());
        yVar.x = jB;
        wVar.f4889a.stop();
        wVar.f4900o = 0;
    }

    public final void q(long j4) throws Exception {
        ByteBuffer byteBuffer;
        d(j4);
        if (this.f4734K != null) {
            return;
        }
        if (!this.f4764q.d()) {
            ByteBuffer byteBuffer2 = this.f4732I;
            if (byteBuffer2 != null) {
                u(byteBuffer2);
                d(j4);
                return;
            }
            return;
        }
        while (!this.f4764q.c()) {
            do {
                j jVar = this.f4764q;
                if (jVar.d()) {
                    ByteBuffer byteBuffer3 = jVar.f2443c[jVar.b()];
                    if (byteBuffer3.hasRemaining()) {
                        byteBuffer = byteBuffer3;
                    } else {
                        jVar.e(V.n.f2450a);
                        byteBuffer = jVar.f2443c[jVar.b()];
                    }
                } else {
                    byteBuffer = V.n.f2450a;
                }
                if (byteBuffer.hasRemaining()) {
                    u(byteBuffer);
                    d(j4);
                } else {
                    ByteBuffer byteBuffer4 = this.f4732I;
                    if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                        return;
                    }
                    j jVar2 = this.f4764q;
                    ByteBuffer byteBuffer5 = this.f4732I;
                    if (jVar2.d() && !jVar2.d) {
                        jVar2.e(byteBuffer5);
                    }
                }
            } while (this.f4734K == null);
            return;
        }
    }

    public final void r() {
        if (this.f4763p != null) {
            D d = this.f4762o;
            if (d != null) {
                this.f4763p = d;
                this.f4762o = null;
            }
            try {
                C0203m c0203mC = this.f4765r.c(g((C0091p) this.f4763p.n));
                D d5 = this.f4763p;
                this.f4763p = new D((C0091p) d5.f4714m, (C0091p) d5.n, d5.f4712k, d5.f4713l, c0203mC, (j) d5.f4716p);
            } catch (C0197g e5) {
                throw new IllegalStateException(new p(e5, (C0091p) this.f4763p.f4714m));
            }
        }
        f();
    }

    public final void s() {
        f();
        p091v2.G gListIterator = this.g.listIterator(0);
        while (gListIterator.hasNext()) {
            ((V.n) gListIterator.next()).reset();
        }
        this.f4754e.reset();
        this.f4755f.reset();
        j jVar = this.f4764q;
        if (jVar != null) {
            I i4 = jVar.f2441a;
            for (int i5 = 0; i5 < i4.size(); i5++) {
                V.n nVar = (V.n) i4.get(i5);
                l lVar = l.f2448b;
                nVar.flush();
                nVar.reset();
            }
            jVar.f2442b.clear();
            jVar.f2443c = new ByteBuffer[0];
            k kVar = k.f2444e;
            jVar.d = false;
        }
        this.f4737O = false;
        this.f4746X = false;
    }

    public final void t() {
        if (n()) {
            w wVar = this.f4767t;
            J j4 = this.x;
            AudioTrack audioTrack = wVar.f4889a;
            try {
                audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(j4.f2082a).setPitch(j4.f2083b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e5) {
                AbstractC0126a.t("AudioTrackAudioOutput", "Failed to set playback params", e5);
            }
            y yVar = wVar.f4892e;
            yVar.f4919i = audioTrack.getPlaybackParams().getSpeed();
            yVar.f4918h.a(0);
            yVar.f4921k = 0L;
            yVar.f4929t = 0;
            yVar.f4928s = 0;
            yVar.f4922l = 0L;
            yVar.y = -9223372036854775807L;
            yVar.f4932z = -9223372036854775807L;
            PlaybackParams playbackParams = this.f4767t.f4889a.getPlaybackParams();
            this.x = new J(playbackParams.getSpeed(), playbackParams.getPitch());
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:47:0x014b  */
    /* JADX WARN: Code duplicated, block: B:49:0x014e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0153  */
    /* JADX WARN: Code duplicated, block: B:54:0x0157  */
    /* JADX WARN: Code duplicated, block: B:56:0x015b  */
    /* JADX WARN: Code duplicated, block: B:58:0x015f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0163  */
    /* JADX WARN: Code duplicated, block: B:63:0x0181  */
    /* JADX WARN: Code duplicated, block: B:64:0x0194  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x01cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:70:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:81:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0061 A[SYNTHETIC] */
    public final void u(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferOrder;
        int i4;
        byte b5;
        int i5;
        int i6;
        int i7;
        a.u(this.f4734K == null);
        if (byteBuffer.hasRemaining()) {
            if (D.b(this.f4763p)) {
                int iU = (int) X.G.U(X.G.M(20L), ((C0203m) this.f4763p.f4715o).f4855b, 1000000L, RoundingMode.UP);
                long j4 = j();
                long j5 = iU;
                if (j4 >= j5) {
                    byteBufferOrder = byteBuffer;
                } else {
                    D d = this.f4763p;
                    int i8 = ((C0203m) d.f4715o).f4854a;
                    int i9 = d.f4713l;
                    int i10 = (int) j4;
                    byteBufferOrder = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int iPosition = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i10 < iU) {
                        if (i8 != 2) {
                            if (i8 == 3) {
                                i6 = (byteBuffer.get() & 255) << 24;
                            } else if (i8 == 4) {
                                float fI = X.G.i(byteBuffer.getFloat(), -1.0f, 1.0f);
                                i6 = (int) (fI < 0.0f ? (-fI) * (-2.1474836E9f) : fI * 2.1474836E9f);
                            } else if (i8 != 21) {
                                if (i8 == 22) {
                                    i4 = (byteBuffer.get() & 255) | ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                    b5 = byteBuffer.get();
                                } else if (i8 == 268435456) {
                                    i4 = (byteBuffer.get() & 255) << 24;
                                    i5 = (byteBuffer.get() & 255) << 16;
                                } else if (i8 == 1342177280) {
                                    i4 = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16);
                                    i5 = (byteBuffer.get() & 255) << 8;
                                } else {
                                    if (i8 != 1610612736) {
                                        throw new IllegalStateException();
                                    }
                                    i4 = ((byteBuffer.get() & 255) << 24) | ((byteBuffer.get() & 255) << 16) | ((byteBuffer.get() & 255) << 8);
                                    i5 = byteBuffer.get() & 255;
                                }
                                i6 = i4 | i5;
                            } else {
                                i4 = ((byteBuffer.get() & 255) << 8) | ((byteBuffer.get() & 255) << 16);
                                b5 = byteBuffer.get();
                            }
                            i7 = (int) ((((long) i6) * ((long) i10)) / j5);
                            if (i8 != 2) {
                                byteBufferOrder.put((byte) (i7 >> 16));
                                byteBufferOrder.put((byte) (i7 >> 24));
                            } else if (i8 != 3) {
                                byteBufferOrder.put((byte) (i7 >> 24));
                            } else if (i8 != 4) {
                                if (i8 != 21) {
                                    byteBufferOrder.put((byte) (i7 >> 8));
                                    byteBufferOrder.put((byte) (i7 >> 16));
                                    byteBufferOrder.put((byte) (i7 >> 24));
                                } else if (i8 != 22) {
                                    byteBufferOrder.put((byte) i7);
                                    byteBufferOrder.put((byte) (i7 >> 8));
                                    byteBufferOrder.put((byte) (i7 >> 16));
                                    byteBufferOrder.put((byte) (i7 >> 24));
                                } else if (i8 != 268435456) {
                                    byteBufferOrder.put((byte) (i7 >> 24));
                                    byteBufferOrder.put((byte) (i7 >> 16));
                                } else if (i8 != 1342177280) {
                                    byteBufferOrder.put((byte) (i7 >> 24));
                                    byteBufferOrder.put((byte) (i7 >> 16));
                                    byteBufferOrder.put((byte) (i7 >> 8));
                                } else {
                                    if (i8 == 1610612736) {
                                        throw new IllegalStateException();
                                    }
                                    byteBufferOrder.put((byte) (i7 >> 24));
                                    byteBufferOrder.put((byte) (i7 >> 16));
                                    byteBufferOrder.put((byte) (i7 >> 8));
                                    byteBufferOrder.put((byte) i7);
                                }
                            } else if (i7 < 0) {
                                byteBufferOrder.putFloat((-i7) / (-2.1474836E9f));
                            } else {
                                byteBufferOrder.putFloat(i7 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() == iPosition + i9) {
                                i10++;
                                iPosition = byteBuffer.position();
                            }
                        } else {
                            i4 = (byteBuffer.get() & 255) << 16;
                            b5 = byteBuffer.get();
                        }
                        i5 = (b5 & 255) << 24;
                        i6 = i4 | i5;
                        i7 = (int) ((((long) i6) * ((long) i10)) / j5);
                        if (i8 != 2) {
                            byteBufferOrder.put((byte) (i7 >> 16));
                            byteBufferOrder.put((byte) (i7 >> 24));
                        } else if (i8 != 3) {
                            byteBufferOrder.put((byte) (i7 >> 24));
                        } else if (i8 != 4) {
                            if (i8 != 21) {
                                byteBufferOrder.put((byte) (i7 >> 8));
                                byteBufferOrder.put((byte) (i7 >> 16));
                                byteBufferOrder.put((byte) (i7 >> 24));
                            } else if (i8 != 22) {
                                byteBufferOrder.put((byte) i7);
                                byteBufferOrder.put((byte) (i7 >> 8));
                                byteBufferOrder.put((byte) (i7 >> 16));
                                byteBufferOrder.put((byte) (i7 >> 24));
                            } else if (i8 != 268435456) {
                                byteBufferOrder.put((byte) (i7 >> 24));
                                byteBufferOrder.put((byte) (i7 >> 16));
                            } else if (i8 != 1342177280) {
                                byteBufferOrder.put((byte) (i7 >> 24));
                                byteBufferOrder.put((byte) (i7 >> 16));
                                byteBufferOrder.put((byte) (i7 >> 8));
                            } else {
                                if (i8 == 1610612736) {
                                    throw new IllegalStateException();
                                }
                                byteBufferOrder.put((byte) (i7 >> 24));
                                byteBufferOrder.put((byte) (i7 >> 16));
                                byteBufferOrder.put((byte) (i7 >> 8));
                                byteBufferOrder.put((byte) i7);
                            }
                        } else if (i7 < 0) {
                            byteBufferOrder.putFloat((-i7) / (-2.1474836E9f));
                        } else {
                            byteBufferOrder.putFloat(i7 / 2.1474836E9f);
                        }
                        if (byteBuffer.position() == iPosition + i9) {
                            i10++;
                            iPosition = byteBuffer.position();
                        }
                    }
                    byteBufferOrder.put(byteBuffer);
                    byteBufferOrder.flip();
                }
            } else {
                byteBufferOrder = byteBuffer;
            }
            this.f4734K = byteBufferOrder;
        }
    }

    public final boolean v() {
        D d = this.f4763p;
        return d != null && ((C0203m) d.f4715o).f4861j;
    }
}
