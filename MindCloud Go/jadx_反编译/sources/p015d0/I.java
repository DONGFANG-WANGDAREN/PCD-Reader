package p015d0;

import C1.i;
import L2.b0;
import T0.f;
import T2.d;
import U.C0079d;
import U.C0080e;
import U.C0090o;
import U.C0091p;
import U.J;
import V.s;
import V.t;
import X.AbstractC0126a;
import X.AbstractC0129d;
import X.B;
import X.G;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.LoudnessCodecController;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import p000a.a;
import p004a3.b;
import p006b0.AbstractC0166a;
import p006b0.C0167b;
import p006b0.C0168c;
import p006b0.C0169d;
import p006b0.C0175j;
import p006b0.Q;
import p006b0.SurfaceHolderCallbackC0190z;
import p006b0.l0;
import p011c0.e;
import p011c0.m;
import p043k0.j;
import p043k0.k;
import p043k0.n;
import p043k0.r;
import p043k0.w;
import p091v2.a0;
import p104z0.AbstractC0392b;

/* JADX INFO: loaded from: classes.dex */
public final class I extends r implements Q {

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public final Context f4772R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public final o f4773S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public final G f4774T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public final i f4775U0;
    public int V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public boolean f4776W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public C0091p f4777X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public C0091p f4778Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public long f4779Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public boolean f4780a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public boolean f4781b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public boolean f4782c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public boolean f4783d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public int f4784e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public boolean f4785f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public long f4786g1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(Context context, j jVar, Handler handler, SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z, G g) {
        super(context.getApplicationContext(), 1, jVar, 44100.0f);
        i iVar = Build.VERSION.SDK_INT >= 35 ? new i(20) : null;
        this.f4772R0 = context.getApplicationContext();
        this.f4774T0 = g;
        this.f4775U0 = iVar;
        this.f4784e1 = -1000;
        this.f4773S0 = new o(handler, surfaceHolderCallbackC0190z, 0);
        this.f4786g1 = -9223372036854775807L;
        g.n = new b(6, this);
    }

    public final int D0(C0091p c0091p) {
        C0195e c0195eA;
        G g = this.f4774T0;
        if (g.f4746X) {
            c0195eA = C0195e.d;
        } else {
            C0200j c0200jB = g.f4765r.b(g.g(c0091p));
            f fVar = new f();
            fVar.f1850a = c0200jB.f4842a;
            fVar.f1851b = c0200jB.f4843b;
            fVar.f1852c = c0200jB.f4844c;
            c0195eA = fVar.a();
        }
        if (!c0195eA.f4828a) {
            return 0;
        }
        int i4 = c0195eA.f4829b ? 1536 : 512;
        return c0195eA.f4830c ? i4 | 2048 : i4;
    }

    public final void E0() {
        long j4;
        long jMax;
        long j5;
        m();
        G g = this.f4774T0;
        i iVar = g.f4751b;
        if (!g.n() || g.f4729F) {
            j4 = Long.MIN_VALUE;
            jMax = Long.MIN_VALUE;
        } else {
            long jMin = Math.min(g.f4767t.a(), G.S(g.j(), ((C0203m) g.f4763p.f4715o).f4855b));
            ArrayDeque arrayDeque = g.f4756h;
            while (!arrayDeque.isEmpty() && jMin >= ((E) arrayDeque.getFirst()).f4719c) {
                g.f4769w = (E) arrayDeque.remove();
            }
            E e5 = g.f4769w;
            long jU = jMin - e5.f4719c;
            long jZ = G.z(jU, e5.f4717a.f2082a);
            if (arrayDeque.isEmpty()) {
                t tVar = (t) iVar.n;
                if (!tVar.a()) {
                    j4 = Long.MIN_VALUE;
                } else if (tVar.n >= 1024) {
                    long j6 = tVar.f2491m;
                    s sVar = tVar.f2488j;
                    sVar.getClass();
                    long jL = j6 - ((long) (sVar.f2474i.l() * (sVar.f2475j * sVar.f2469b)));
                    int i4 = tVar.f2486h.f2445a;
                    int i5 = tVar.g.f2445a;
                    if (i4 == i5) {
                        jU = G.U(jU, jL, tVar.n, RoundingMode.DOWN);
                        j4 = Long.MIN_VALUE;
                    } else {
                        j4 = Long.MIN_VALUE;
                        jU = G.U(jU, jL * ((long) i4), tVar.n * ((long) i5), RoundingMode.DOWN);
                    }
                } else {
                    j4 = Long.MIN_VALUE;
                    jU = (long) (((double) tVar.f2483c) * jU);
                }
                E e6 = g.f4769w;
                j5 = e6.f4718b + jU;
                e6.d = jU - jZ;
            } else {
                j4 = Long.MIN_VALUE;
                E e7 = g.f4769w;
                j5 = e7.f4718b + jZ + e7.d;
            }
            long j7 = ((K) iVar.f206m).f4798q;
            jMax = G.S(j7, ((C0203m) g.f4763p.f4715o).f4855b) + j5;
            long j8 = g.f4748Z;
            if (j7 > j8) {
                long jS = G.S(j7 - j8, ((C0203m) g.f4763p.f4715o).f4855b);
                g.f4748Z = j7;
                g.f4750a0 += jS;
                if (g.f4752b0 == null) {
                    g.f4752b0 = new Handler(Looper.myLooper());
                }
                g.f4752b0.removeCallbacksAndMessages(null);
                g.f4752b0.postDelayed(new b0(15, g), 100L);
            }
        }
        if (jMax != j4) {
            if (!this.f4780a1) {
                jMax = Math.max(this.f4779Z0, jMax);
            }
            this.f4779Z0 = jMax;
            this.f4780a1 = false;
        }
    }

    @Override // p043k0.r
    public final C0169d I(n nVar, C0091p c0091p, C0091p c0091p2) {
        C0169d c0169dB = nVar.b(c0091p, c0091p2);
        int i4 = c0169dB.f4175e;
        if (this.f7212R == null && y0(c0091p2)) {
            i4 |= 32768;
        }
        "OMX.google.raw.decoder".equals(nVar.f7163a);
        if (c0091p2.f2266o > this.V0) {
            i4 |= 64;
        }
        int i5 = i4;
        return new C0169d(nVar.f7163a, c0091p, c0091p2, i5 != 0 ? 0 : c0169dB.d, i5);
    }

    @Override // p043k0.r
    public final float P(float f3, C0091p c0091p, C0091p[] c0091pArr) {
        int iMax = -1;
        for (C0091p c0091p2 : c0091pArr) {
            int i4 = c0091p2.f2246G;
            if (i4 != -1) {
                iMax = Math.max(iMax, i4);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    @Override // p043k0.r
    public final ArrayList Q(p043k0.i iVar, C0091p c0091p, boolean z4) {
        a0 a0VarG;
        if (c0091p.n == null) {
            a0VarG = a0.f8942o;
        } else if (this.f4774T0.h(c0091p) != 0) {
            List listE = w.e("audio/raw", false, false);
            n nVar = listE.isEmpty() ? null : (n) listE.get(0);
            if (nVar != null) {
                a0VarG = p091v2.I.n(nVar);
            } else {
                a0VarG = w.g(iVar, c0091p, z4, false);
            }
        } else {
            a0VarG = w.g(iVar, c0091p, z4, false);
        }
        HashMap map = w.f7251a;
        ArrayList arrayList = new ArrayList(a0VarG);
        Collections.sort(arrayList, new p043k0.s(new p011c0.b(this.f4772R0, c0091p)));
        return arrayList;
    }

    @Override // p043k0.r
    public final long R(long j4, long j5) {
        long jU;
        G g = this.f4774T0;
        boolean z4 = g.l() && this.f4786g1 != -9223372036854775807L;
        if (this.f4785f1) {
            if (!g.n()) {
                jU = -9223372036854775807L;
            } else if (D.b(g.f4763p)) {
                jU = G.S(g.f4767t.f4889a.getBufferSizeInFrames(), ((C0203m) g.f4763p.f4715o).f4855b);
            } else {
                long bufferSizeInFrames = g.f4767t.f4889a.getBufferSizeInFrames();
                int iM = AbstractC0392b.m(((C0203m) g.f4763p.f4715o).f4854a);
                a.u(iM != -2147483647);
                jU = G.U(bufferSizeInFrames, 1000000L, iM, RoundingMode.DOWN);
            }
            if (this.f4783d1 && z4 && jU != -9223372036854775807L) {
                float fMin = Math.min(jU, this.f4786g1 - j4);
                J j6 = g.x;
                return Math.max(10000L, (long) ((fMin / (j6 != null ? j6.f2082a : 1.0f)) / 2.0f));
            }
        } else if (z4 || this.f7185C0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // p043k0.r
    public final e T(n nVar, C0091p c0091p, MediaCrypto mediaCrypto, float f3) {
        C0091p[] c0091pArr = this.f4147t;
        c0091pArr.getClass();
        String str = nVar.f7163a;
        "OMX.google.raw.decoder".equals(str);
        int iMax = c0091p.f2266o;
        String str2 = c0091p.n;
        int i4 = c0091p.f2245F;
        if (c0091pArr.length != 1) {
            for (C0091p c0091p2 : c0091pArr) {
                if (nVar.b(c0091p, c0091p2).d != 0) {
                    "OMX.google.raw.decoder".equals(str);
                    iMax = Math.max(iMax, c0091p2.f2266o);
                }
            }
        }
        this.V0 = iMax;
        this.f4776W0 = str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
        String str3 = nVar.f7165c;
        int i5 = this.V0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str3);
        mediaFormat.setInteger("channel-count", i4);
        int i6 = c0091p.f2246G;
        mediaFormat.setInteger("sample-rate", i6);
        AbstractC0126a.r(mediaFormat, c0091p.f2268q);
        AbstractC0126a.n(mediaFormat, "max-input-size", i5);
        mediaFormat.setInteger("priority", 0);
        if (f3 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f3);
        }
        if ("audio/ac4".equals(str2)) {
            Pair pairC = AbstractC0129d.c(c0091p);
            if (pairC != null) {
                AbstractC0126a.n(mediaFormat, "profile", ((Integer) pairC.first).intValue());
                AbstractC0126a.n(mediaFormat, "level", ((Integer) pairC.second).intValue());
            }
            if (Build.VERSION.SDK_INT <= 28) {
                mediaFormat.setInteger("ac4-is-sync", 1);
            }
        }
        int i7 = Build.VERSION.SDK_INT;
        C0090o c0090o = new C0090o();
        c0090o.f2230m = U.G.n("audio/raw");
        c0090o.f2211E = i4;
        c0090o.f2212F = i6;
        c0090o.f2213G = 4;
        if (this.f4774T0.h(new C0091p(c0090o)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i7 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i7 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f4784e1));
        }
        G(mediaFormat);
        this.f4778Y0 = (!"audio/raw".equals(nVar.f7164b) || "audio/raw".equals(str2)) ? null : c0091p;
        return new e(nVar, mediaFormat, c0091p, null, mediaCrypto, this.f4775U0);
    }

    @Override // p043k0.r
    public final void U(p001a0.f fVar) {
        C0091p c0091p;
        D d;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 29 || (c0091p = fVar.f3325m) == null || !Objects.equals(c0091p.n, "audio/opus") || !this.f7237q0) {
            return;
        }
        ByteBuffer byteBuffer = fVar.f3329r;
        byteBuffer.getClass();
        C0091p c0091p2 = fVar.f3325m;
        c0091p2.getClass();
        int i5 = c0091p2.f2248I;
        if (byteBuffer.remaining() == 8) {
            int i6 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            G g = this.f4774T0;
            w wVar = g.f4767t;
            if (wVar == null || !wVar.c() || (d = g.f4763p) == null || !((C0203m) d.f4715o).f4862k) {
                return;
            }
            w wVar2 = g.f4767t;
            if (i4 < 29) {
                wVar2.getClass();
            } else {
                wVar2.f4889a.setOffloadDelayPadding(i5, i6);
            }
        }
    }

    @Override // p006b0.Q
    public final boolean a() {
        boolean z4 = this.f4782c1;
        this.f4782c1 = false;
        return z4;
    }

    @Override // p043k0.r
    public final void a0(Exception exc) {
        AbstractC0126a.f("MediaCodecAudioRenderer", "Audio codec error", exc);
        o oVar = this.f4773S0;
        Handler handler = oVar.f4865a;
        if (handler != null) {
            handler.post(new n(oVar, exc, 3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    @Override // p043k0.r, p006b0.AbstractC0166a, p006b0.h0
    public final void b(int i4, Object obj) {
        i iVar;
        G g = this.f4774T0;
        if (i4 == 2) {
            obj.getClass();
            float fFloatValue = ((Float) obj).floatValue();
            if (g.f4731H != fFloatValue) {
                g.f4731H = fFloatValue;
                if (g.n()) {
                    g.f4767t.f4889a.setVolume(g.f4731H);
                    return;
                }
                return;
            }
            return;
        }
        if (i4 == 3) {
            C0079d c0079d = (C0079d) obj;
            c0079d.getClass();
            if (g.u.equals(c0079d)) {
                return;
            }
            g.u = c0079d;
            if (g.f4744V) {
                return;
            }
            g.r();
            return;
        }
        if (i4 == 6) {
            C0080e c0080e = (C0080e) obj;
            c0080e.getClass();
            if (g.f4741S.equals(c0080e)) {
                return;
            }
            if (g.f4767t != null) {
                g.f4741S.getClass();
            }
            g.f4741S = c0080e;
            return;
        }
        if (i4 == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            g.f4742T = audioDeviceInfo;
            w wVar = g.f4767t;
            if (wVar != null) {
                wVar.f4889a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i4 == 16) {
            obj.getClass();
            this.f4784e1 = ((Integer) obj).intValue();
            k kVar = this.f7218X;
            if (kVar != null && Build.VERSION.SDK_INT >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.f4784e1));
                kVar.d(bundle);
                return;
            }
            return;
        }
        if (i4 == 9) {
            obj.getClass();
            g.y = ((Boolean) obj).booleanValue();
            E e5 = new E(g.v() ? J.d : g.x, -9223372036854775807L, -9223372036854775807L);
            if (g.n()) {
                g.f4768v = e5;
                return;
            } else {
                g.f4769w = e5;
                return;
            }
        }
        if (i4 == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (g.f4740R) {
                if (g.f4739Q == iIntValue) {
                    g.f4740R = false;
                    if (g.f4739Q != iIntValue) {
                        g.f4739Q = iIntValue;
                        g.f4738P = iIntValue != 0;
                        g.r();
                    }
                }
            } else if (g.f4739Q != iIntValue) {
                g.f4739Q = iIntValue;
                g.f4738P = iIntValue != 0;
                g.r();
            }
            if (Build.VERSION.SDK_INT < 35 || (iVar = this.f4775U0) == null) {
                return;
            }
            iVar.a0(iIntValue);
            return;
        }
        if (i4 == 19) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            AtomicInteger atomicInteger = G.f4723c0;
            if (iIntValue2 == 0 || iIntValue2 == -1) {
                iIntValue2 = -1;
            }
            if (g.f4743U == iIntValue2) {
                return;
            }
            g.f4743U = iIntValue2;
            g.r();
            return;
        }
        if (i4 != 20) {
            super.b(i4, obj);
            return;
        }
        obj.getClass();
        x xVar = (x) obj;
        if (xVar.equals(g.f4765r)) {
            return;
        }
        g.f4765r.d();
        g.f4765r = xVar;
        A a4 = g.f4766s;
        if (a4 != null) {
            xVar.f();
            if (xVar.f4906e == null) {
                X.n nVar = new X.n(Thread.currentThread());
                xVar.f4906e = nVar;
                nVar.f2782i = false;
            }
            xVar.f4906e.a(a4);
        }
        g.r();
    }

    @Override // p043k0.r
    public final void b0(long j4, long j5, String str) {
        o oVar = this.f4773S0;
        Handler handler = oVar.f4865a;
        if (handler != null) {
            handler.post(new n(oVar, str, j4, j5));
        }
    }

    @Override // p006b0.Q
    public final void c(J j4) {
        G g = this.f4774T0;
        g.getClass();
        g.x = new J(G.i(j4.f2082a, 0.1f, 8.0f), G.i(j4.f2083b, 0.1f, 8.0f));
        if (g.v()) {
            g.t();
            return;
        }
        E e5 = new E(j4, -9223372036854775807L, -9223372036854775807L);
        if (g.n()) {
            g.f4768v = e5;
        } else {
            g.f4769w = e5;
        }
    }

    @Override // p043k0.r
    public final void c0(C0167b c0167b) {
        o oVar = this.f4773S0;
        Handler handler = oVar.f4865a;
        if (handler != null) {
            handler.post(new G2.b(22, oVar, c0167b));
        }
    }

    @Override // p006b0.Q
    public final J d() {
        return this.f4774T0.x;
    }

    @Override // p043k0.r
    public final void d0(String str) {
        o oVar = this.f4773S0;
        Handler handler = oVar.f4865a;
        if (handler != null) {
            handler.post(new n(oVar, str, 5));
        }
    }

    @Override // p006b0.Q
    public final long e() {
        if (this.f4145r == 2) {
            E0();
        }
        return this.f4779Z0;
    }

    @Override // p043k0.r
    public final C0169d e0(d dVar) throws C0175j {
        C0091p c0091p = (C0091p) dVar.f2006m;
        c0091p.getClass();
        this.f4777X0 = c0091p;
        C0169d c0169dE0 = super.e0(dVar);
        o oVar = this.f4773S0;
        Handler handler = oVar.f4865a;
        if (handler != null) {
            handler.post(new n(oVar, c0091p, c0169dE0));
        }
        return c0169dE0;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ea A[Catch: p -> 0x00e8, TryCatch #0 {p -> 0x00e8, blocks: (B:36:0x00bf, B:39:0x00c7, B:41:0x00cb, B:43:0x00d4, B:47:0x00e2, B:50:0x00ea, B:54:0x00f1, B:55:0x00f6), top: B:59:0x00bf }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f0  */
    @Override // p043k0.r
    public final void f0(C0091p c0091p, MediaFormat mediaFormat) throws C0175j {
        int iB;
        C0091p c0091p2 = this.f4778Y0;
        boolean z4 = true;
        int[] iArr = null;
        if (c0091p2 != null) {
            c0091p = c0091p2;
        } else if (this.f7218X != null) {
            mediaFormat.getClass();
            if ("audio/raw".equals(c0091p.n)) {
                iB = c0091p.f2247H;
            } else if (mediaFormat.containsKey("pcm-encoding")) {
                iB = mediaFormat.getInteger("pcm-encoding");
            } else {
                iB = mediaFormat.containsKey("v-bits-per-sample") ? G.B(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2;
            }
            C0090o c0090o = new C0090o();
            c0090o.f2230m = U.G.n("audio/raw");
            c0090o.f2213G = iB;
            c0090o.f2214H = c0091p.f2248I;
            c0090o.f2215I = c0091p.f2249J;
            c0090o.f2228k = c0091p.f2264l;
            c0090o.f2220a = c0091p.f2255a;
            c0090o.f2221b = c0091p.f2256b;
            c0090o.f2222c = p091v2.I.j(c0091p.f2257c);
            c0090o.d = c0091p.d;
            c0090o.f2223e = c0091p.f2258e;
            c0090o.f2224f = c0091p.f2259f;
            c0090o.f2211E = mediaFormat.getInteger("channel-count");
            c0090o.f2212F = mediaFormat.getInteger("sample-rate");
            c0091p = new C0091p(c0090o);
            if (this.f4776W0) {
                int i4 = c0091p.f2245F;
                if (i4 == 3) {
                    iArr = new int[]{0, 2, 1};
                } else if (i4 == 5) {
                    iArr = new int[]{0, 2, 1, 3, 4};
                } else if (i4 == 6) {
                    iArr = new int[]{0, 2, 1, 5, 3, 4};
                } else if (i4 == 7) {
                    iArr = new int[]{0, 2, 1, 6, 5, 3, 4};
                } else if (i4 == 8) {
                    iArr = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
                }
            }
        }
        try {
            int i5 = Build.VERSION.SDK_INT;
            G g = this.f4774T0;
            if (i5 >= 29) {
                if (this.f7237q0) {
                    l0 l0Var = this.n;
                    l0Var.getClass();
                    if (l0Var.f4263a != 0) {
                        l0 l0Var2 = this.n;
                        l0Var2.getClass();
                        int i6 = l0Var2.f4263a;
                        g.getClass();
                        if (i5 < 29) {
                            z4 = false;
                        }
                        a.u(z4);
                        g.f4757i = i6;
                    } else {
                        g.getClass();
                        if (i5 >= 29) {
                            z4 = false;
                        }
                        a.u(z4);
                        g.f4757i = 0;
                    }
                } else {
                    g.getClass();
                    if (i5 >= 29) {
                        z4 = false;
                    }
                    a.u(z4);
                    g.f4757i = 0;
                }
            }
            g.c(c0091p, iArr);
        } catch (p e5) {
            throw g(e5, e5.f4867k, false, 5001);
        }
    }

    @Override // p043k0.r
    public final void g0() {
        this.f4774T0.getClass();
    }

    @Override // p043k0.r
    public final void i0() {
        this.f4774T0.f4728E = true;
    }

    @Override // p006b0.AbstractC0166a
    public final String k() {
        return "MediaCodecAudioRenderer";
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    @Override // p043k0.r
    public final boolean l0(long j4, long j5, k kVar, ByteBuffer byteBuffer, int i4, int i5, int i6, long j6, boolean z4, boolean z5, C0091p c0091p) throws C0175j {
        int i7;
        int i8;
        byteBuffer.getClass();
        this.f4786g1 = -9223372036854775807L;
        if (this.f4778Y0 != null && (i5 & 2) != 0) {
            kVar.getClass();
            kVar.l(i4);
            return true;
        }
        G g = this.f4774T0;
        if (z4) {
            if (kVar != null) {
                kVar.l(i4);
            }
            this.f7193G0.f4162f += i6;
            g.f4728E = true;
            return true;
        }
        try {
            if (!g.k(j6, byteBuffer, i6)) {
                this.f4786g1 = j6;
                return false;
            }
            if (kVar != null) {
                kVar.l(i4);
            }
            this.f7193G0.f4161e += i6;
            return true;
        } catch (q e5) {
            C0091p c0091p2 = this.f4777X0;
            if (this.f7237q0) {
                l0 l0Var = this.n;
                l0Var.getClass();
                if (l0Var.f4263a != 0) {
                    i8 = 5004;
                } else {
                    i8 = 5001;
                }
            } else {
                i8 = 5001;
            }
            throw g(e5, c0091p2, e5.f4868k, i8);
        } catch (r e6) {
            if (this.f7237q0) {
                l0 l0Var2 = this.n;
                l0Var2.getClass();
                if (l0Var2.f4263a != 0) {
                    i7 = 5003;
                } else {
                    i7 = 5002;
                }
            } else {
                i7 = 5002;
            }
            throw g(e6, c0091p, e6.f4870l, i7);
        }
    }

    @Override // p006b0.AbstractC0166a
    public final boolean m() {
        if (!this.f7185C0) {
            return false;
        }
        G g = this.f4774T0;
        if (g.n()) {
            return g.L && !g.l();
        }
        return true;
    }

    @Override // p006b0.AbstractC0166a
    public final boolean o() {
        return this.f4774T0.l();
    }

    @Override // p043k0.r
    public final void o0() throws C0175j {
        try {
            G g = this.f4774T0;
            if (!g.L && g.n() && g.e()) {
                g.p();
                g.L = true;
            }
            long j4 = this.f7195H0.f7180e;
            if (j4 != -9223372036854775807L) {
                this.f4786g1 = j4;
            }
        } catch (r e5) {
            throw g(e5, e5.f4871m, e5.f4870l, this.f7237q0 ? 5003 : 5002);
        }
    }

    @Override // p043k0.r, p006b0.AbstractC0166a
    public final void p() {
        o oVar = this.f4773S0;
        this.f4781b1 = true;
        this.f4777X0 = null;
        this.f4786g1 = -9223372036854775807L;
        this.f4783d1 = false;
        try {
            this.f4774T0.f();
            try {
                super.p();
            } finally {
                oVar.a(this.f7193G0);
            }
        } catch (Throwable th) {
            try {
                super.p();
                throw th;
            } finally {
                oVar.a(this.f7193G0);
            }
        }
    }

    @Override // p006b0.AbstractC0166a
    public final void q(boolean z4, boolean z5) {
        C0168c c0168c = new C0168c();
        this.f7193G0 = c0168c;
        o oVar = this.f4773S0;
        Handler handler = oVar.f4865a;
        if (handler != null) {
            handler.post(new n(oVar, c0168c, 6));
        }
        l0 l0Var = this.n;
        l0Var.getClass();
        boolean z6 = l0Var.f4264b;
        G g = this.f4774T0;
        if (z6) {
            a.u(g.f4738P);
            if (!g.f4744V) {
                g.f4744V = true;
                g.r();
            }
        } else if (g.f4744V) {
            g.f4744V = false;
            g.r();
        }
        m mVar = this.f4143p;
        mVar.getClass();
        g.f4761m = mVar;
        B b5 = this.f4144q;
        b5.getClass();
        g.f4765r.f4907f = b5;
    }

    @Override // p043k0.r, p006b0.AbstractC0166a
    public final void r(long j4, boolean z4, boolean z5) throws C0175j {
        super.r(j4, z4, z5);
        this.f4774T0.f();
        this.f4779Z0 = j4;
        this.f4786g1 = -9223372036854775807L;
        this.f4782c1 = false;
        this.f4783d1 = false;
        this.f4780a1 = true;
    }

    @Override // p006b0.AbstractC0166a
    public final void s() {
        i iVar;
        this.f4774T0.f4765r.d();
        if (Build.VERSION.SDK_INT < 35 || (iVar = this.f4775U0) == null) {
            return;
        }
        ((HashSet) iVar.f205l).clear();
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) iVar.n;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    @Override // p006b0.AbstractC0166a
    public final void t() {
        G g = this.f4774T0;
        this.f4782c1 = false;
        this.f4783d1 = false;
        this.f4786g1 = -9223372036854775807L;
        try {
            try {
                this.f7237q0 = false;
                p0();
                n0();
                b bVar = this.f7212R;
                if (bVar != null) {
                    bVar.w(null);
                }
                this.f7212R = null;
                if (this.f4781b1) {
                    this.f4781b1 = false;
                    g.s();
                }
            } catch (Throwable th) {
                b bVar2 = this.f7212R;
                if (bVar2 != null) {
                    bVar2.w(null);
                }
                this.f7212R = null;
                throw th;
            }
        } catch (Throwable th2) {
            if (this.f4781b1) {
                this.f4781b1 = false;
                g.s();
            }
            throw th2;
        }
    }

    @Override // p006b0.AbstractC0166a
    public final void u() {
        this.f4774T0.o();
        this.f4785f1 = true;
    }

    @Override // p006b0.AbstractC0166a
    public final void v() {
        E0();
        this.f4785f1 = false;
        G g = this.f4774T0;
        g.f4737O = false;
        if (g.n()) {
            w wVar = g.f4767t;
            y yVar = wVar.f4892e;
            yVar.f4921k = 0L;
            yVar.f4929t = 0;
            yVar.f4928s = 0;
            yVar.f4922l = 0L;
            yVar.y = -9223372036854775807L;
            yVar.f4932z = -9223372036854775807L;
            if (yVar.u == -9223372036854775807L) {
                yVar.f4918h.a(0);
            }
            yVar.f4931w = yVar.a();
            if (!wVar.f4896j || wVar.c()) {
                wVar.f4889a.pause();
            }
        }
        this.f4783d1 = false;
    }

    @Override // p043k0.r
    public final boolean y0(C0091p c0091p) {
        l0 l0Var = this.n;
        l0Var.getClass();
        if (l0Var.f4263a != 0) {
            int iD0 = D0(c0091p);
            if ((iD0 & 512) != 0) {
                l0 l0Var2 = this.n;
                l0Var2.getClass();
                if (l0Var2.f4263a == 2 || (iD0 & 1024) != 0 || (c0091p.f2248I == 0 && c0091p.f2249J == 0)) {
                    return true;
                }
            }
        }
        return this.f4774T0.h(c0091p) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ad  */
    @Override // p043k0.r
    public final int z0(p043k0.i iVar, C0091p c0091p) {
        int iD0;
        a0 a0VarG;
        boolean z4;
        boolean z5;
        int iF = AbstractC0166a.f(1, 0, 0, 0);
        String str = c0091p.n;
        String str2 = c0091p.n;
        if (!U.G.i(str)) {
            return AbstractC0166a.f(0, 0, 0, 0);
        }
        int i4 = c0091p.f2253O;
        boolean z6 = i4 != 0;
        boolean z7 = i4 == 0 || i4 == 2;
        int i5 = 8;
        G g = this.f4774T0;
        if (z7) {
            if (z6) {
                List listE = w.e("audio/raw", false, false);
                if ((listE.isEmpty() ? null : (n) listE.get(0)) == null) {
                    iD0 = 0;
                }
            }
            iD0 = D0(c0091p);
            if (g.h(c0091p) != 0) {
                return AbstractC0166a.f(4, 8, 32, iD0);
            }
        } else {
            iD0 = 0;
        }
        if (!"audio/raw".equals(str2) || g.h(c0091p) != 0) {
            int i6 = c0091p.f2245F;
            int i7 = c0091p.f2246G;
            C0090o c0090o = new C0090o();
            c0090o.f2230m = U.G.n("audio/raw");
            c0090o.f2211E = i6;
            c0090o.f2212F = i7;
            c0090o.f2213G = 2;
            if (g.h(new C0091p(c0090o)) != 0) {
                if (str2 == null) {
                    a0VarG = a0.f8942o;
                } else if (g.h(c0091p) != 0) {
                    List listE2 = w.e("audio/raw", false, false);
                    n nVar = listE2.isEmpty() ? null : (n) listE2.get(0);
                    if (nVar != null) {
                        a0VarG = p091v2.I.n(nVar);
                    } else {
                        a0VarG = w.g(iVar, c0091p, false, false);
                    }
                } else {
                    a0VarG = w.g(iVar, c0091p, false, false);
                }
                if (!a0VarG.isEmpty()) {
                    if (!z7) {
                        return AbstractC0166a.f(2, 0, 0, 0);
                    }
                    n nVar2 = (n) a0VarG.get(0);
                    Context context = this.f4772R0;
                    boolean zE = nVar2.e(context, c0091p);
                    if (!zE) {
                        int i8 = 1;
                        while (true) {
                            if (i8 >= a0VarG.n) {
                                z4 = zE;
                                z5 = true;
                                break;
                            }
                            n nVar3 = (n) a0VarG.get(i8);
                            if (nVar3.e(context, c0091p)) {
                                z5 = false;
                                nVar2 = nVar3;
                                z4 = true;
                                break;
                            }
                            i8++;
                        }
                    } else {
                        z4 = zE;
                        z5 = true;
                        break;
                    }
                    int i9 = z4 ? 4 : 3;
                    if (z4 && nVar2.f(c0091p)) {
                        i5 = 16;
                    }
                    return (nVar2.g ? 64 : 0) | i9 | i5 | 32 | (z5 ? 128 : 0) | iD0;
                }
            }
        }
        return iF;
    }

    @Override // p006b0.AbstractC0166a
    public final Q j() {
        return this;
    }
}
