package p043k0;

import T0.g;
import T2.d;
import U.AbstractC0081f;
import U.C0090o;
import U.C0091p;
import V.n;
import X.AbstractC0126a;
import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import p001a0.a;
import p001a0.e;
import p001a0.f;
import p004a3.b;
import p006b0.AbstractC0166a;
import p006b0.C0167b;
import p006b0.C0168c;
import p006b0.C0169d;
import p006b0.C0175j;
import p006b0.G;
import p011c0.m;
import p015d0.J;
import p027g0.c;
import p027g0.j;
import p072r0.B;
import p072r0.c0;
import p091v2.M;
import p091v2.h0;
import p091v2.p0;
import p104z0.AbstractC0392b;

/* JADX INFO: loaded from: classes.dex */
public abstract class r extends AbstractC0166a {

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public static final byte[] f7181Q0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public long f7182A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public boolean f7183B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final Context f7184C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public boolean f7185C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final j f7186D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public boolean f7187D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final i f7188E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public boolean f7189E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final float f7190F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public C0175j f7191F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final f f7192G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public C0168c f7193G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final f f7194H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public q f7195H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final f f7196I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public long f7197I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final g f7198J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public boolean f7199J0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final MediaCodec.BufferInfo f7200K;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public boolean f7201K0;
    public final ArrayDeque L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public boolean f7202L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final J f7203M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public long f7204M0;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final AtomicInteger f7205N;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public C0167b f7206N0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public C0091p f7207O;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public C0167b f7208O0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public C0091p f7209P;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public M f7210P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public b f7211Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public b f7212R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public G f7213S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public MediaCrypto f7214T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final long f7215U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f7216V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f7217W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public k f7218X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public C0091p f7219Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public MediaFormat f7220Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f7221a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f7222b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public ArrayDeque f7223c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public p f7224d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public n f7225e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f7226f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f7227g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f7228h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f7229i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f7230j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f7231k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f7232l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f7233m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f7234n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public ByteBuffer f7235o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f7236p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f7237q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f7238r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f7239s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f7240t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f7241u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f7242v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f7243w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f7244x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f7245y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f7246z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Context context, int i4, j jVar, float f3) {
        super(i4);
        i iVar = i.f7161l;
        this.f7184C = context.getApplicationContext();
        this.f7186D = jVar;
        this.f7188E = iVar;
        this.f7190F = f3;
        this.f7205N = new AtomicInteger();
        this.f7192G = new f(0);
        this.f7194H = new f(0);
        this.f7196I = new f(2);
        g gVar = new g(2);
        gVar.f7158v = 32;
        this.f7198J = gVar;
        this.f7200K = new MediaCodec.BufferInfo();
        this.f7216V = 1.0f;
        this.f7217W = 1.0f;
        this.f7215U = -9223372036854775807L;
        this.L = new ArrayDeque();
        this.f7195H0 = q.f7176f;
        gVar.h(0);
        gVar.f3326o.order(ByteOrder.nativeOrder());
        J j4 = new J();
        j4.f4788a = n.f2450a;
        j4.f4790c = 0;
        j4.f4789b = 2;
        this.f7203M = j4;
        this.f7222b0 = -1.0f;
        this.f7226f0 = 0;
        this.f7241u0 = 0;
        this.f7233m0 = -1;
        this.f7234n0 = -1;
        this.f7232l0 = -9223372036854775807L;
        this.f7182A0 = -9223372036854775807L;
        this.f7197I0 = -9223372036854775807L;
        this.f7231k0 = -9223372036854775807L;
        this.f7242v0 = 0;
        this.f7243w0 = 0;
        this.f7193G0 = new C0168c();
        this.f7202L0 = false;
        this.f7204M0 = 0L;
        int i5 = M.f8916m;
        this.f7210P0 = h0.f8967t;
        C0167b c0167b = C0167b.f4153b;
        this.f7206N0 = c0167b;
        this.f7208O0 = c0167b;
    }

    public final boolean A0(C0091p c0091p) throws C0175j {
        if (this.f7218X != null && this.f7243w0 != 3 && this.f4145r != 0) {
            float f3 = this.f7217W;
            c0091p.getClass();
            C0091p[] c0091pArr = this.f4147t;
            c0091pArr.getClass();
            float fP = P(f3, c0091p, c0091pArr);
            float f5 = this.f7222b0;
            if (f5 != fP) {
                if (fP == -1.0f) {
                    if (this.f7244x0) {
                        this.f7242v0 = 1;
                        this.f7243w0 = 3;
                        return false;
                    }
                    n0();
                    X();
                    return false;
                }
                if (f5 != -1.0f || fP > this.f7190F) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", fP);
                    k kVar = this.f7218X;
                    kVar.getClass();
                    kVar.d(bundle);
                    this.f7222b0 = fP;
                }
            }
        }
        return true;
    }

    public final void B0() throws C0175j {
        b bVar = this.f7212R;
        bVar.getClass();
        a aVarI = bVar.i();
        if (aVarI instanceof j) {
            try {
                MediaCrypto mediaCrypto = this.f7214T;
                mediaCrypto.getClass();
                ((j) aVarI).getClass();
                mediaCrypto.setMediaDrmSession(null);
            } catch (MediaCryptoException e5) {
                throw g(e5, this.f7207O, false, 6006);
            }
        }
        s0(this.f7212R);
        this.f7242v0 = 0;
        this.f7243w0 = 0;
    }

    @Override // p006b0.AbstractC0166a
    public void C(float f3, float f5) throws C0175j {
        this.f7216V = f3;
        this.f7217W = f5;
        A0(this.f7219Y);
    }

    public final void C0(long j4) {
        C0091p c0091p = (C0091p) this.f7195H0.d.f(j4);
        if (c0091p == null && this.f7199J0 && this.f7220Z != null) {
            c0091p = (C0091p) this.f7195H0.d.e();
        }
        if (c0091p != null) {
            this.f7209P = c0091p;
        } else if (!this.f7221a0 || this.f7209P == null) {
            return;
        }
        C0091p c0091p2 = this.f7209P;
        c0091p2.getClass();
        f0(c0091p2, this.f7220Z);
        this.f7221a0 = false;
        this.f7199J0 = false;
    }

    @Override // p006b0.AbstractC0166a
    public final int D(C0091p c0091p) throws C0175j {
        try {
            return z0(this.f7188E, c0091p);
        } catch (u e5) {
            throw g(e5, c0091p, false, 4002);
        }
    }

    @Override // p006b0.AbstractC0166a
    public final int E() {
        return 8;
    }

    public final void G(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            for (Map.Entry entry : this.f7206N0.f4154a.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    mediaFormat.setString(str, null);
                } else if (value instanceof Integer) {
                    mediaFormat.setInteger(str, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    mediaFormat.setLong(str, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    mediaFormat.setFloat(str, ((Float) value).floatValue());
                } else if (value instanceof String) {
                    mediaFormat.setString(str, (String) value);
                } else if (value instanceof ByteBuffer) {
                    mediaFormat.setByteBuffer(str, (ByteBuffer) value);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x030b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0313 A[LOOP:0: B:25:0x0090->B:117:0x0313, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:136:0x0311 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0, types: [b0.a, k0.r] */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r4v22, types: [int] */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v32, types: [java.util.List] */
    public final boolean H(long j4, long j5) throws C0175j {
        g gVar;
        ?? r4;
        ?? r28;
        p000a.a.u(!this.f7185C0);
        g gVar2 = this.f7198J;
        if (gVar2.k()) {
            ByteBuffer byteBuffer = gVar2.f3326o;
            int i4 = this.f7234n0;
            int i5 = gVar2.u;
            long j6 = gVar2.f3328q;
            boolean zW = W(this.f4148v, gVar2.f7157t);
            boolean zD = gVar2.d(4);
            C0091p c0091p = this.f7209P;
            c0091p.getClass();
            gVar = gVar2;
            if (l0(j4, j5, null, byteBuffer, i4, 0, i5, j6, zW, zD, c0091p)) {
                h0(gVar.f7157t);
                gVar.e();
            }
        }
        gVar = gVar2;
        if (this.f7183B0) {
            this.f7185C0 = true;
            return false;
        }
        ?? r5 = 0;
        boolean z4 = this.f7238r0;
        f fVar = this.f7196I;
        if (z4) {
            p000a.a.u(gVar.j(fVar));
            this.f7238r0 = false;
        }
        if (this.f7239s0) {
            if (gVar.k()) {
                return true;
            }
            this.f7237q0 = false;
            p0();
            this.f7239s0 = false;
            X();
            if (!this.f7237q0) {
                return false;
            }
        }
        p000a.a.u(!this.f7183B0);
        d dVar = this.f4141m;
        dVar.e();
        fVar.e();
        while (true) {
            fVar.e();
            int iY = y(dVar, fVar, r5);
            if (iY == -5) {
                e0(dVar);
            } else if (iY != -4) {
                if (iY != -3) {
                    throw new IllegalStateException();
                }
                if (l()) {
                    S().f7180e = this.f7182A0;
                }
            } else if (fVar.d(4)) {
                this.f7183B0 = true;
                S().f7180e = this.f7182A0;
            } else {
                this.f7182A0 = Math.max(this.f7182A0, fVar.f3328q);
                if (l() || this.f7194H.d(536870912)) {
                    S().f7180e = this.f7182A0;
                }
                byte[] bArr = null;
                if (this.f7187D0) {
                    C0091p c0091p2 = this.f7207O;
                    c0091p2.getClass();
                    this.f7209P = c0091p2;
                    if (Objects.equals(c0091p2.n, "audio/opus") && !this.f7209P.f2268q.isEmpty()) {
                        byte[] bArr2 = (byte[]) this.f7209P.f2268q.get(r5);
                        int i6 = (bArr2[10] & 255) | ((bArr2[11] & 255) << 8);
                        C0090o c0090oA = this.f7209P.a();
                        c0090oA.f2214H = i6;
                        this.f7209P = new C0091p(c0090oA);
                    }
                    f0(this.f7209P, null);
                    this.f7187D0 = r5;
                }
                fVar.i();
                C0091p c0091p3 = this.f7209P;
                if (c0091p3 != null && Objects.equals(c0091p3.n, "audio/opus")) {
                    if (fVar.d(268435456)) {
                        fVar.f3325m = this.f7209P;
                        U(fVar);
                    }
                    if (this.f4148v - fVar.f3328q <= 80000) {
                        ?? r6 = this.f7209P.f2268q;
                        J j7 = this.f7203M;
                        j7.getClass();
                        fVar.f3326o.getClass();
                        if (fVar.f3326o.limit() - fVar.f3326o.position() != 0) {
                            if (j7.f4789b == 2 && (r6.size() == 1 || r6.size() == 3)) {
                                bArr = (byte[]) r6.get(r5);
                            }
                            ByteBuffer byteBuffer2 = fVar.f3326o;
                            int iPosition = byteBuffer2.position();
                            int iLimit = byteBuffer2.limit();
                            int i7 = iLimit - iPosition;
                            int i8 = (i7 + 255) / 255;
                            int i9 = i8 + 27 + i7;
                            if (j7.f4789b == 2) {
                                int length = bArr != null ? bArr.length + 28 : 47;
                                i9 = (length == true ? 1 : 0) + 44 + i9;
                                r4 = length;
                            } else {
                                r4 = r5;
                            }
                            if (j7.f4788a.capacity() < i9) {
                                j7.f4788a = ByteBuffer.allocate(i9).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                j7.f4788a.clear();
                            }
                            ByteBuffer byteBuffer3 = j7.f4788a;
                            if (j7.f4789b == 2) {
                                if (bArr != null) {
                                    J.a(byteBuffer3, 0L, 0, 1, true);
                                    byteBuffer3.put(p093w.j.d(bArr.length));
                                    byteBuffer3.put(bArr);
                                    byteBuffer3.putInt(22, X.G.n(byteBuffer3.array(), byteBuffer3.arrayOffset(), bArr.length + 28, 0));
                                    byteBuffer3.position(bArr.length + 28);
                                } else {
                                    byteBuffer3.put(J.d);
                                }
                                byteBuffer3.put(J.f4787e);
                                r28 = r4;
                            } else {
                                r28 = r4 == true ? 1 : 0;
                                iLimit = iLimit;
                            }
                            int iO = j7.f4790c + ((int) ((AbstractC0392b.o(byteBuffer2.get(0), byteBuffer2.limit() > 1 ? byteBuffer2.get(1) : (byte) 0) * 48000) / 1000000));
                            j7.f4790c = iO;
                            J.a(byteBuffer3, iO, j7.f4789b, i8, false);
                            for (int i10 = 0; i10 < i8; i10++) {
                                if (i7 >= 255) {
                                    byteBuffer3.put((byte) -1);
                                    i7 -= 255;
                                } else {
                                    byteBuffer3.put((byte) i7);
                                    i7 = 0;
                                }
                            }
                            int i11 = iLimit;
                            while (iPosition < i11) {
                                byteBuffer3.put(byteBuffer2.get(iPosition));
                                iPosition++;
                            }
                            byteBuffer2.position(byteBuffer2.limit());
                            byteBuffer3.flip();
                            if (j7.f4789b == 2) {
                                byteBuffer3.putInt(r28 + 66, X.G.n(byteBuffer3.array(), byteBuffer3.arrayOffset() + r28 + 44, byteBuffer3.limit() - byteBuffer3.position(), 0));
                            } else {
                                byteBuffer3.putInt(22, X.G.n(byteBuffer3.array(), byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0));
                            }
                            j7.f4789b++;
                            j7.f4788a = byteBuffer3;
                            fVar.e();
                            fVar.h(j7.f4788a.remaining());
                            fVar.f3326o.put(j7.f4788a);
                            fVar.i();
                        }
                    }
                }
                if (gVar.k()) {
                    long j8 = this.f4148v;
                    if (W(j8, gVar.f7157t) == W(j8, fVar.f3328q)) {
                        if (!gVar.j(fVar)) {
                            r5 = 0;
                        }
                    }
                } else if (!gVar.j(fVar)) {
                    r5 = 0;
                }
                this.f7238r0 = true;
            }
            if (gVar.k()) {
                gVar.i();
            }
            return gVar.k() || this.f7183B0 || this.f7239s0;
        }
    }

    public abstract C0169d I(n nVar, C0091p c0091p, C0091p c0091p2);

    public m J(IllegalStateException illegalStateException, n nVar) {
        return new m(illegalStateException, nVar);
    }

    public final boolean K(long j4, long j5) throws C0175j {
        k kVar = this.f7218X;
        kVar.getClass();
        int i4 = this.f7234n0;
        MediaCodec.BufferInfo bufferInfo = this.f7200K;
        if (i4 < 0) {
            int iG = kVar.g(bufferInfo);
            if (iG < 0) {
                if (iG != -2) {
                    if (this.f7230j0 && (this.f7183B0 || this.f7242v0 == 2)) {
                        k0();
                    }
                    long j6 = this.f7231k0;
                    if (j6 != -9223372036854775807L) {
                        long j7 = j6 + 100;
                        this.f4144q.getClass();
                        if (j7 < System.currentTimeMillis()) {
                            k0();
                            return false;
                        }
                    }
                    return false;
                }
                this.f7246z0 = true;
                k kVar2 = this.f7218X;
                kVar2.getClass();
                MediaFormat mediaFormatB = kVar2.B();
                if (this.f7226f0 != 0 && mediaFormatB.getInteger("width") == 32 && mediaFormatB.getInteger("height") == 32) {
                    this.f7229i0 = true;
                    return true;
                }
                if (Build.VERSION.SDK_INT >= 29 && !this.f7210P0.isEmpty()) {
                    M<String> m4 = this.f7210P0;
                    C0167b c0167b = C0167b.f4153b;
                    HashMap map = new HashMap();
                    for (String str : m4) {
                        if (mediaFormatB.containsKey(str)) {
                            int valueTypeForKey = mediaFormatB.getValueTypeForKey(str);
                            if (valueTypeForKey == 1) {
                                map.put(str, Integer.valueOf(mediaFormatB.getInteger(str)));
                            } else if (valueTypeForKey == 2) {
                                map.put(str, Long.valueOf(mediaFormatB.getLong(str)));
                            } else if (valueTypeForKey == 3) {
                                map.put(str, Float.valueOf(mediaFormatB.getFloat(str)));
                            } else if (valueTypeForKey == 4) {
                                map.put(str, mediaFormatB.getString(str));
                            } else if (valueTypeForKey == 5) {
                                ByteBuffer byteBuffer = mediaFormatB.getByteBuffer(str);
                                if (byteBuffer == null) {
                                    map.put(str, null);
                                } else {
                                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
                                    byteBufferAllocate.put(byteBuffer.duplicate());
                                    byteBufferAllocate.flip();
                                    map.put(str, byteBufferAllocate);
                                }
                            }
                        }
                    }
                    C0167b c0167b2 = new C0167b(map);
                    if (!c0167b2.equals(this.f7208O0)) {
                        this.f7208O0 = c0167b2;
                        c0(c0167b2);
                    }
                }
                this.f7220Z = mediaFormatB;
                this.f7221a0 = true;
                return true;
            }
            bufferInfo.presentationTimeUs -= this.f7204M0;
            if (this.f7229i0) {
                this.f7229i0 = false;
                kVar.l(iG);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                k0();
                return false;
            }
            this.f7234n0 = iG;
            ByteBuffer byteBufferJ = kVar.J(iG);
            this.f7235o0 = byteBufferJ;
            if (byteBufferJ != null) {
                byteBufferJ.position(bufferInfo.offset);
                this.f7235o0.limit(bufferInfo.offset + bufferInfo.size);
            }
            C0(bufferInfo.presentationTimeUs);
        }
        boolean z4 = this.f7202L0 || bufferInfo.presentationTimeUs < this.f4148v;
        long j8 = this.f7195H0.f7180e;
        boolean z5 = j8 != -9223372036854775807L && j8 <= bufferInfo.presentationTimeUs;
        this.f7236p0 = z5;
        ByteBuffer byteBuffer2 = this.f7235o0;
        int i5 = this.f7234n0;
        int i6 = bufferInfo.flags;
        long j9 = bufferInfo.presentationTimeUs;
        C0091p c0091p = this.f7209P;
        c0091p.getClass();
        if (!l0(j4, j5, kVar, byteBuffer2, i5, i6, 1, j9, z4, z5, c0091p)) {
            return false;
        }
        h0(bufferInfo.presentationTimeUs);
        boolean z6 = (bufferInfo.flags & 4) != 0;
        if (!z6 && this.f7245y0 && this.f7236p0) {
            this.f4144q.getClass();
            this.f7231k0 = System.currentTimeMillis();
        }
        this.f7234n0 = -1;
        this.f7235o0 = null;
        if (!z6) {
            return true;
        }
        k0();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01af  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:112:0x0091 A[EDGE_INSN: B:112:0x0091->B:33:0x0091 BREAK  A[LOOP:0: B:30:0x006f->B:32:0x007c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x006e  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c A[LOOP:0: B:30:0x006f->B:32:0x007c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:63:0x010b  */
    /* JADX WARN: Code duplicated, block: B:71:0x011f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0128  */
    /* JADX WARN: Code duplicated, block: B:76:0x0130  */
    /* JADX WARN: Code duplicated, block: B:78:0x0134  */
    /* JADX WARN: Code duplicated, block: B:79:0x0138  */
    /* JADX WARN: Code duplicated, block: B:81:0x013c  */
    /* JADX WARN: Code duplicated, block: B:85:0x014f  */
    /* JADX WARN: Code duplicated, block: B:88:0x016d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0175  */
    /* JADX WARN: Code duplicated, block: B:93:0x0188  */
    /* JADX WARN: Code duplicated, block: B:96:0x018f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0195  */
    public final boolean L() throws C0175j {
        int iPosition;
        d dVar;
        int i4;
        long j4;
        boolean zD;
        int iO;
        long j5;
        long j6;
        p001a0.b bVar;
        int i5;
        C0091p c0091p;
        k kVar = this.f7218X;
        if (kVar != null && this.f7242v0 != 2 && !this.f7183B0) {
            int i6 = this.f7233m0;
            f fVar = this.f7194H;
            if (i6 < 0) {
                int iP = kVar.P();
                this.f7233m0 = iP;
                if (iP >= 0) {
                    fVar.f3326o = kVar.F(iP);
                    fVar.e();
                    if (this.f7242v0 == 1) {
                        if (!this.f7230j0) {
                            this.f7245y0 = true;
                            kVar.f(this.f7233m0, 0, 0L, 4);
                            this.f7233m0 = -1;
                            fVar.f3326o = null;
                        }
                        this.f7242v0 = 2;
                        return false;
                    }
                    if (this.f7228h0) {
                        this.f7228h0 = false;
                        ByteBuffer byteBuffer = fVar.f3326o;
                        byteBuffer.getClass();
                        byteBuffer.put(f7181Q0);
                        kVar.f(this.f7233m0, 38, 0L, 0);
                        this.f7233m0 = -1;
                        fVar.f3326o = null;
                        this.f7244x0 = true;
                        return true;
                    }
                    if (this.f7241u0 == 1) {
                        i5 = 0;
                        while (true) {
                            c0091p = this.f7219Y;
                            c0091p.getClass();
                            if (i5 < c0091p.f2268q.size()) {
                                break;
                            }
                            byte[] bArr = (byte[]) this.f7219Y.f2268q.get(i5);
                            ByteBuffer byteBuffer2 = fVar.f3326o;
                            byteBuffer2.getClass();
                            byteBuffer2.put(bArr);
                            i5++;
                        }
                        this.f7241u0 = 2;
                    }
                    ByteBuffer byteBuffer3 = fVar.f3326o;
                    byteBuffer3.getClass();
                    iPosition = byteBuffer3.position();
                    dVar = this.f4141m;
                    dVar.e();
                    try {
                        kVar.y(new io.sentry.android.ndk.a(16, this, dVar));
                        i4 = this.f7205N.get();
                        if (i4 == -3) {
                            if (l()) {
                                S().f7180e = this.f7182A0;
                                return false;
                            }
                        } else {
                            if (i4 == -5) {
                                if (this.f7241u0 == 2) {
                                    fVar.e();
                                    this.f7241u0 = 1;
                                }
                                e0(dVar);
                                return true;
                            }
                            if (fVar.d(4)) {
                                if (!this.f7244x0 || fVar.d(1)) {
                                    j4 = fVar.f3328q;
                                    if (!u0(fVar)) {
                                        zD = fVar.d(1073741824);
                                        if (zD) {
                                            bVar = fVar.n;
                                            if (iPosition == 0) {
                                                bVar.getClass();
                                            } else {
                                                if (bVar.d == null) {
                                                    int[] iArr = new int[1];
                                                    bVar.d = iArr;
                                                    bVar.f3323i.numBytesOfClearData = iArr;
                                                }
                                                int[] iArr2 = bVar.d;
                                                iArr2[0] = iArr2[0] + iPosition;
                                            }
                                        }
                                        if (this.f7187D0) {
                                            g gVar = S().d;
                                            C0091p c0091p2 = this.f7207O;
                                            c0091p2.getClass();
                                            gVar.a(j4, c0091p2);
                                            this.f7187D0 = false;
                                        }
                                        this.f7182A0 = Math.max(this.f7182A0, j4);
                                        if (l() || fVar.d(536870912)) {
                                            S().f7180e = this.f7182A0;
                                        }
                                        fVar.i();
                                        if (fVar.d(268435456)) {
                                            U(fVar);
                                        }
                                        if (this.f7202L0) {
                                            j6 = this.f7182A0;
                                            if (j4 <= j6) {
                                                this.f7204M0 = (j6 - j4) + 1 + this.f7204M0;
                                            }
                                            this.f7182A0 = j4;
                                            this.f7202L0 = false;
                                        }
                                        j0(fVar);
                                        iO = O(fVar);
                                        j5 = j4 + this.f7204M0;
                                        if (zD) {
                                            kVar.c(this.f7233m0, fVar.n, j5, iO);
                                        } else {
                                            int i7 = this.f7233m0;
                                            ByteBuffer byteBuffer4 = fVar.f3326o;
                                            byteBuffer4.getClass();
                                            kVar.f(i7, byteBuffer4.limit(), j5, iO);
                                        }
                                        this.f7233m0 = -1;
                                        fVar.f3326o = null;
                                        this.f7244x0 = true;
                                        this.f7241u0 = 0;
                                        this.f7193G0.f4160c++;
                                        return true;
                                    }
                                } else {
                                    fVar.e();
                                    if (this.f7241u0 == 2) {
                                        this.f7241u0 = 1;
                                        return true;
                                    }
                                }
                                return true;
                            }
                            S().f7180e = this.f7182A0;
                            if (this.f7241u0 == 2) {
                                fVar.e();
                                this.f7241u0 = 1;
                            }
                            this.f7183B0 = true;
                            if (!this.f7244x0) {
                                k0();
                                return false;
                            }
                            if (!this.f7230j0) {
                                this.f7245y0 = true;
                                kVar.f(this.f7233m0, 0, 0L, 4);
                                this.f7233m0 = -1;
                                fVar.f3326o = null;
                                return false;
                            }
                        }
                    } catch (e e5) {
                        a0(e5);
                        m0(0);
                        M();
                        return true;
                    }
                }
            } else {
                if (this.f7242v0 == 1) {
                    if (!this.f7230j0) {
                        this.f7245y0 = true;
                        kVar.f(this.f7233m0, 0, 0L, 4);
                        this.f7233m0 = -1;
                        fVar.f3326o = null;
                    }
                    this.f7242v0 = 2;
                    return false;
                }
                if (this.f7228h0) {
                    this.f7228h0 = false;
                    ByteBuffer byteBuffer5 = fVar.f3326o;
                    byteBuffer5.getClass();
                    byteBuffer5.put(f7181Q0);
                    kVar.f(this.f7233m0, 38, 0L, 0);
                    this.f7233m0 = -1;
                    fVar.f3326o = null;
                    this.f7244x0 = true;
                    return true;
                }
                if (this.f7241u0 == 1) {
                    i5 = 0;
                    while (true) {
                        c0091p = this.f7219Y;
                        c0091p.getClass();
                        if (i5 < c0091p.f2268q.size()) {
                            break;
                            break;
                        }
                        byte[] bArr2 = (byte[]) this.f7219Y.f2268q.get(i5);
                        ByteBuffer byteBuffer6 = fVar.f3326o;
                        byteBuffer6.getClass();
                        byteBuffer6.put(bArr2);
                        i5++;
                    }
                    this.f7241u0 = 2;
                }
                ByteBuffer byteBuffer7 = fVar.f3326o;
                byteBuffer7.getClass();
                iPosition = byteBuffer7.position();
                dVar = this.f4141m;
                dVar.e();
                kVar.y(new io.sentry.android.ndk.a(16, this, dVar));
                i4 = this.f7205N.get();
                if (i4 == -3) {
                    if (l()) {
                        S().f7180e = this.f7182A0;
                        return false;
                    }
                } else {
                    if (i4 == -5) {
                        if (this.f7241u0 == 2) {
                            fVar.e();
                            this.f7241u0 = 1;
                        }
                        e0(dVar);
                        return true;
                    }
                    if (fVar.d(4)) {
                        if (this.f7244x0) {
                            j4 = fVar.f3328q;
                            if (!u0(fVar)) {
                                zD = fVar.d(1073741824);
                                if (zD) {
                                    bVar = fVar.n;
                                    if (iPosition == 0) {
                                        bVar.getClass();
                                    } else {
                                        if (bVar.d == null) {
                                            int[] iArr3 = new int[1];
                                            bVar.d = iArr3;
                                            bVar.f3323i.numBytesOfClearData = iArr3;
                                        }
                                        int[] iArr4 = bVar.d;
                                        iArr4[0] = iArr4[0] + iPosition;
                                    }
                                }
                                if (this.f7187D0) {
                                    g gVar2 = S().d;
                                    C0091p c0091p3 = this.f7207O;
                                    c0091p3.getClass();
                                    gVar2.a(j4, c0091p3);
                                    this.f7187D0 = false;
                                }
                                this.f7182A0 = Math.max(this.f7182A0, j4);
                                if (l()) {
                                    S().f7180e = this.f7182A0;
                                } else {
                                    S().f7180e = this.f7182A0;
                                }
                                fVar.i();
                                if (fVar.d(268435456)) {
                                    U(fVar);
                                }
                                if (this.f7202L0) {
                                    j6 = this.f7182A0;
                                    if (j4 <= j6) {
                                        this.f7204M0 = (j6 - j4) + 1 + this.f7204M0;
                                    }
                                    this.f7182A0 = j4;
                                    this.f7202L0 = false;
                                }
                                j0(fVar);
                                iO = O(fVar);
                                j5 = j4 + this.f7204M0;
                                if (zD) {
                                    kVar.c(this.f7233m0, fVar.n, j5, iO);
                                } else {
                                    int i8 = this.f7233m0;
                                    ByteBuffer byteBuffer8 = fVar.f3326o;
                                    byteBuffer8.getClass();
                                    kVar.f(i8, byteBuffer8.limit(), j5, iO);
                                }
                                this.f7233m0 = -1;
                                fVar.f3326o = null;
                                this.f7244x0 = true;
                                this.f7241u0 = 0;
                                this.f7193G0.f4160c++;
                                return true;
                            }
                        } else {
                            j4 = fVar.f3328q;
                            if (!u0(fVar)) {
                                zD = fVar.d(1073741824);
                                if (zD) {
                                    bVar = fVar.n;
                                    if (iPosition == 0) {
                                        bVar.getClass();
                                    } else {
                                        if (bVar.d == null) {
                                            int[] iArr5 = new int[1];
                                            bVar.d = iArr5;
                                            bVar.f3323i.numBytesOfClearData = iArr5;
                                        }
                                        int[] iArr6 = bVar.d;
                                        iArr6[0] = iArr6[0] + iPosition;
                                    }
                                }
                                if (this.f7187D0) {
                                    g gVar3 = S().d;
                                    C0091p c0091p4 = this.f7207O;
                                    c0091p4.getClass();
                                    gVar3.a(j4, c0091p4);
                                    this.f7187D0 = false;
                                }
                                this.f7182A0 = Math.max(this.f7182A0, j4);
                                if (l()) {
                                    S().f7180e = this.f7182A0;
                                } else {
                                    S().f7180e = this.f7182A0;
                                }
                                fVar.i();
                                if (fVar.d(268435456)) {
                                    U(fVar);
                                }
                                if (this.f7202L0) {
                                    j6 = this.f7182A0;
                                    if (j4 <= j6) {
                                        this.f7204M0 = (j6 - j4) + 1 + this.f7204M0;
                                    }
                                    this.f7182A0 = j4;
                                    this.f7202L0 = false;
                                }
                                j0(fVar);
                                iO = O(fVar);
                                j5 = j4 + this.f7204M0;
                                if (zD) {
                                    kVar.c(this.f7233m0, fVar.n, j5, iO);
                                } else {
                                    int i9 = this.f7233m0;
                                    ByteBuffer byteBuffer9 = fVar.f3326o;
                                    byteBuffer9.getClass();
                                    kVar.f(i9, byteBuffer9.limit(), j5, iO);
                                }
                                this.f7233m0 = -1;
                                fVar.f3326o = null;
                                this.f7244x0 = true;
                                this.f7241u0 = 0;
                                this.f7193G0.f4160c++;
                                return true;
                            }
                        }
                        return true;
                    }
                    S().f7180e = this.f7182A0;
                    if (this.f7241u0 == 2) {
                        fVar.e();
                        this.f7241u0 = 1;
                    }
                    this.f7183B0 = true;
                    if (!this.f7244x0) {
                        k0();
                        return false;
                    }
                    if (!this.f7230j0) {
                        this.f7245y0 = true;
                        kVar.f(this.f7233m0, 0, 0L, 4);
                        this.f7233m0 = -1;
                        fVar.f3326o = null;
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public final void M() {
        try {
            k kVar = this.f7218X;
            kVar.getClass();
            kVar.flush();
        } finally {
            q0();
        }
    }

    public final List N(boolean z4) {
        C0091p c0091p = this.f7207O;
        c0091p.getClass();
        i iVar = this.f7188E;
        ArrayList arrayListQ = Q(iVar, c0091p, z4);
        if (!arrayListQ.isEmpty() || !z4) {
            return arrayListQ;
        }
        ArrayList arrayListQ2 = Q(iVar, c0091p, false);
        if (!arrayListQ2.isEmpty()) {
            AbstractC0126a.s("MediaCodecRenderer", "Drm session requires secure decoder for " + c0091p.n + ", but no secure decoder available. Trying to proceed with " + arrayListQ2 + ".");
        }
        return arrayListQ2;
    }

    public int O(f fVar) {
        return 0;
    }

    public abstract float P(float f3, C0091p c0091p, C0091p[] c0091pArr);

    public abstract ArrayList Q(i iVar, C0091p c0091p, boolean z4);

    public long R(long j4, long j5) {
        return super.i(j4, j5);
    }

    public final q S() {
        ArrayDeque arrayDeque = this.L;
        return !arrayDeque.isEmpty() ? (q) arrayDeque.getLast() : this.f7195H0;
    }

    public abstract p011c0.e T(n nVar, C0091p c0091p, MediaCrypto mediaCrypto, float f3);

    public abstract void U(f fVar);

    /* JADX WARN: Code duplicated, block: B:27:0x00e2  */
    public final void V(n nVar, MediaCrypto mediaCrypto) {
        int i4;
        this.f7225e0 = nVar;
        C0091p c0091p = this.f7207O;
        c0091p.getClass();
        String str = nVar.f7163a;
        float f3 = this.f7217W;
        C0091p[] c0091pArr = this.f4147t;
        c0091pArr.getClass();
        float fP = P(f3, c0091p, c0091pArr);
        if (fP <= this.f7190F) {
            fP = -1.0f;
        }
        this.f4144q.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        p011c0.e eVarT = T(nVar, c0091p, mediaCrypto, fP);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 31) {
            m mVar = this.f4143p;
            mVar.getClass();
            LogSessionId logSessionIdA = mVar.a();
            LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
            if (!logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                ((MediaFormat) eVarT.f4418b).setString("log-session-id", logSessionIdA.getStringId());
            }
        }
        try {
            Trace.beginSection("createCodec:" + str);
            k kVarA = this.f7186D.a(eVarT);
            this.f7218X = kVarA;
            kVarA.R(new p030g3.n(13, this));
            Trace.endSection();
            this.f4144q.getClass();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!nVar.e(this.f7184C, c0091p)) {
                String strC = C0091p.c(c0091p);
                Locale locale = Locale.US;
                AbstractC0126a.s("MediaCodecRenderer", "Format exceeds selected codec's capabilities [" + strC + ", " + str + "]");
            }
            this.f7222b0 = fP;
            this.f7219Y = c0091p;
            boolean z4 = false;
            if (i5 > 25 || !"OMX.Exynos.avc.dec.secure".equals(str)) {
                i4 = 0;
            } else {
                String str2 = Build.MODEL;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    i4 = 2;
                } else {
                    i4 = 0;
                }
            }
            this.f7226f0 = i4;
            this.f7227g0 = i5 == 29 && "c2.android.aac.decoder".equals(str);
            String str3 = nVar.f7163a;
            if ((i5 <= 25 && "OMX.rk.video_decoder.avc".equals(str3)) || ((i5 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str3) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str3) || "OMX.bcm.vdec.avc.tunnel".equals(str3) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str3) || "OMX.bcm.vdec.hevc.tunnel".equals(str3) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str3))) || ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && nVar.f7167f))) {
                z4 = true;
            }
            this.f7230j0 = z4;
            this.f7218X.getClass();
            if (this.f4145r == 2) {
                this.f4144q.getClass();
                this.f7232l0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.f7193G0.f4158a++;
            long j4 = jElapsedRealtime2 - jElapsedRealtime;
            if (i5 >= 31 && !this.f7210P0.isEmpty()) {
                k kVar = this.f7218X;
                kVar.getClass();
                kVar.S(new ArrayList(this.f7210P0));
            }
            b0(jElapsedRealtime2, j4, str);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final boolean W(long j4, long j5) {
        if (j5 >= j4) {
            return false;
        }
        C0091p c0091p = this.f7209P;
        return c0091p == null || !Objects.equals(c0091p.n, "audio/opus") || j4 - j5 > 80000;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0088  */
    /* JADX WARN: Code duplicated, block: B:43:0x008f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ad A[Catch: p -> 0x00bd, TryCatch #1 {p -> 0x00bd, blocks: (B:51:0x00a9, B:53:0x00ad, B:55:0x00b4, B:60:0x00bf, B:64:0x00cc), top: B:76:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00cb  */
    public final void X() throws C0175j {
        C0091p c0091p;
        b bVar;
        if (this.f7218X != null || this.f7237q0 || (c0091p = this.f7207O) == null) {
            return;
        }
        String str = c0091p.n;
        boolean z4 = true;
        if (this.f7212R == null && y0(c0091p)) {
            this.f7237q0 = false;
            p0();
            boolean zEquals = "audio/mp4a-latm".equals(str);
            g gVar = this.f7198J;
            if (zEquals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                gVar.getClass();
                gVar.f7158v = 32;
            } else {
                gVar.getClass();
                gVar.f7158v = 1;
            }
            this.f7237q0 = true;
            return;
        }
        s0(this.f7212R);
        if (this.f7211Q == null) {
            try {
                bVar = this.f7211Q;
                if (bVar == null && (bVar.o() == 3 || this.f7211Q.o() == 4)) {
                    b bVar2 = this.f7211Q;
                    str.getClass();
                    if (!bVar2.x(str)) {
                        z4 = false;
                    }
                } else {
                    z4 = false;
                }
                Y(this.f7214T, z4);
            } catch (p e5) {
                throw g(e5, c0091p, false, 4001);
            }
        } else {
            p000a.a.u(this.f7214T == null);
            b bVar3 = this.f7211Q;
            a aVarI = bVar3.i();
            if (j.f5380a && (aVarI instanceof j)) {
                int iO = bVar3.o();
                if (iO == 1) {
                    c cVarK = bVar3.k();
                    cVarK.getClass();
                    throw g(cVarK, this.f7207O, false, cVarK.f5373k);
                }
                if (iO == 4) {
                    if (aVarI == null) {
                        if (bVar3.k() != null) {
                        }
                    } else if (aVarI instanceof j) {
                        this.f7214T = new MediaCrypto(null, null);
                    }
                    bVar = this.f7211Q;
                    if (bVar == null) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    Y(this.f7214T, z4);
                }
            } else {
                if (aVarI == null) {
                    if (bVar3.k() != null) {
                    }
                } else if (aVarI instanceof j) {
                    try {
                        this.f7214T = new MediaCrypto(null, null);
                    } catch (MediaCryptoException e6) {
                        throw g(e6, this.f7207O, false, 6006);
                    }
                }
                bVar = this.f7211Q;
                if (bVar == null) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                Y(this.f7214T, z4);
            }
        }
        MediaCrypto mediaCrypto = this.f7214T;
        if (mediaCrypto == null || this.f7218X != null) {
            return;
        }
        mediaCrypto.release();
        this.f7214T = null;
    }

    public final void Y(MediaCrypto mediaCrypto, boolean z4) throws p {
        C0091p c0091p = this.f7207O;
        c0091p.getClass();
        if (this.f7223c0 == null) {
            try {
                List listN = N(z4);
                this.f7223c0 = new ArrayDeque();
                ArrayList arrayList = (ArrayList) listN;
                if (!arrayList.isEmpty()) {
                    this.f7223c0.add((n) arrayList.get(0));
                }
                this.f7224d0 = null;
            } catch (u e5) {
                throw new p(c0091p, e5, z4, -49998);
            }
        }
        if (this.f7223c0.isEmpty()) {
            throw new p(c0091p, null, z4, -49999);
        }
        ArrayDeque arrayDeque = this.f7223c0;
        arrayDeque.getClass();
        while (this.f7218X == null) {
            n nVar = (n) arrayDeque.peekFirst();
            nVar.getClass();
            if (!Z(c0091p) || !w0(nVar)) {
                return;
            }
            try {
                V(nVar, mediaCrypto);
            } catch (Exception e6) {
                AbstractC0126a.t("MediaCodecRenderer", "Failed to initialize decoder: " + nVar, e6);
                arrayDeque.removeFirst();
                p pVar = new p("Decoder init failed: " + nVar.f7163a + ", " + c0091p, e6, c0091p.n, z4, nVar, e6 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e6).getDiagnosticInfo() : null);
                a0(pVar);
                p pVar2 = this.f7224d0;
                if (pVar2 == null) {
                    this.f7224d0 = pVar;
                } else {
                    this.f7224d0 = new p(pVar2.getMessage(), pVar2.getCause(), pVar2.f7173k, pVar2.f7174l, pVar2.f7175m, pVar2.n);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.f7224d0;
                }
            }
        }
        this.f7223c0 = null;
    }

    public boolean Z(C0091p c0091p) {
        return true;
    }

    public abstract void a0(Exception exc);

    @Override // p006b0.AbstractC0166a, p006b0.h0
    public void b(int i4, Object obj) {
        int i5;
        if (i4 == 11) {
            G g = (G) obj;
            g.getClass();
            this.f7213S = g;
            return;
        }
        if (i4 != 21) {
            if (i4 == 22 && (i5 = Build.VERSION.SDK_INT) >= 29) {
                obj.getClass();
                M m4 = (M) obj;
                if (this.f7210P0.equals(m4)) {
                    return;
                }
                if (i5 >= 31) {
                    HashSet hashSet = new HashSet(m4);
                    HashSet hashSet2 = new HashSet();
                    p0 it = this.f7210P0.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (!hashSet.remove(str)) {
                            hashSet2.add(str);
                        }
                    }
                    k kVar = this.f7218X;
                    if (kVar != null) {
                        if (!hashSet2.isEmpty()) {
                            kVar.a0(new ArrayList(hashSet2));
                        }
                        if (!hashSet.isEmpty()) {
                            kVar.S(new ArrayList(hashSet));
                        }
                    }
                }
                this.f7210P0 = m4;
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            obj.getClass();
            C0167b c0167b = (C0167b) obj;
            this.f7206N0 = c0167b;
            k kVar2 = this.f7218X;
            if (kVar2 != null) {
                Bundle bundle = new Bundle();
                for (Map.Entry entry : c0167b.f4154a.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        if (value instanceof Integer) {
                            bundle.putInt(str2, ((Integer) value).intValue());
                        } else if (value instanceof Long) {
                            bundle.putLong(str2, ((Long) value).longValue());
                        } else if (value instanceof Float) {
                            bundle.putFloat(str2, ((Float) value).floatValue());
                        } else if (value instanceof String) {
                            bundle.putString(str2, (String) value);
                        } else if (value instanceof ByteBuffer) {
                            ByteBuffer byteBuffer = (ByteBuffer) value;
                            byte[] bArr = new byte[byteBuffer.remaining()];
                            byteBuffer.duplicate().get(bArr);
                            bundle.putByteArray(str2, bArr);
                        }
                    }
                }
                kVar2.d(bundle);
            }
        }
    }

    public abstract void b0(long j4, long j5, String str);

    public abstract void c0(C0167b c0167b);

    public abstract void d0(String str);

    /* JADX WARN: Code duplicated, block: B:75:0x0106  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00e3, code lost:
    
        if (r4.x(r2) != false) goto L128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0169d e0(d dVar) throws C0175j {
        C0091p c0091p;
        int i4;
        a aVarI;
        a aVarI2;
        this.f7187D0 = true;
        C0091p c0091p2 = (C0091p) dVar.f2006m;
        c0091p2.getClass();
        String str = c0091p2.n;
        if (str == null) {
            throw g(new IllegalArgumentException("Sample MIME type is null."), c0091p2, false, 4005);
        }
        if ((str.equals("video/av01") || str.equals("video/x-vnd.on2.vp9")) && !c0091p2.f2268q.isEmpty()) {
            C0090o c0090oA = c0091p2.a();
            c0090oA.f2232p = null;
            c0091p = new C0091p(c0090oA);
        } else {
            c0091p = c0091p2;
        }
        b bVar = (b) dVar.f2005l;
        b bVar2 = this.f7212R;
        if (bVar2 != bVar) {
            if (bVar != null) {
                bVar.d(null);
            }
            if (bVar2 != null) {
                bVar2.w(null);
            }
        }
        this.f7212R = bVar;
        this.f7207O = c0091p;
        if (this.f7237q0) {
            this.f7239s0 = true;
            return null;
        }
        k kVar = this.f7218X;
        if (kVar == null) {
            this.f7223c0 = null;
            X();
            return null;
        }
        n nVar = this.f7225e0;
        nVar.getClass();
        C0091p c0091p3 = this.f7219Y;
        c0091p3.getClass();
        b bVar3 = this.f7211Q;
        b bVar4 = this.f7212R;
        if (bVar3 != bVar4) {
            if (bVar4 != null && bVar3 != null && (aVarI = bVar4.i()) != null && (aVarI2 = bVar3.i()) != null && aVarI.getClass().equals(aVarI2.getClass())) {
                if (aVarI instanceof j) {
                    if (bVar4.l().equals(bVar3.l())) {
                        UUID uuid = AbstractC0081f.f2186e;
                        if (!uuid.equals(bVar3.l()) && !uuid.equals(bVar4.l())) {
                            if (!nVar.f7167f) {
                                if (bVar4.o() != 2) {
                                    if (bVar4.o() == 3 || bVar4.o() == 4) {
                                        String str2 = c0091p.n;
                                        str2.getClass();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (this.f7244x0) {
                this.f7242v0 = 1;
                this.f7243w0 = 3;
            } else {
                n0();
                X();
            }
            return new C0169d(nVar.f7163a, c0091p3, c0091p, 0, 128);
        }
        boolean z4 = this.f7212R != this.f7211Q;
        C0169d c0169dI = I(nVar, c0091p3, c0091p);
        int i5 = c0169dI.d;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        throw new IllegalStateException();
                    }
                    if (A0(c0091p)) {
                        this.f7219Y = c0091p;
                        if (z4) {
                            if (this.f7244x0) {
                                this.f7242v0 = 1;
                                this.f7243w0 = 2;
                            } else {
                                B0();
                            }
                        }
                    } else {
                        i4 = 16;
                    }
                } else if (A0(c0091p)) {
                    this.f7240t0 = true;
                    this.f7241u0 = 1;
                    int i6 = this.f7226f0;
                    this.f7228h0 = i6 == 2 || (i6 == 1 && c0091p.u == c0091p3.u && c0091p.f2272v == c0091p3.f2272v);
                    this.f7219Y = c0091p;
                    if (z4) {
                        if (this.f7244x0) {
                            this.f7242v0 = 1;
                            this.f7243w0 = 2;
                        } else {
                            B0();
                        }
                    }
                } else {
                    i4 = 16;
                }
            } else if (A0(c0091p)) {
                this.f7219Y = c0091p;
                if (z4) {
                    if (this.f7244x0) {
                        this.f7242v0 = 1;
                        this.f7243w0 = 2;
                    } else {
                        B0();
                    }
                } else if (this.f7244x0) {
                    this.f7242v0 = 1;
                    this.f7243w0 = 1;
                }
            } else {
                i4 = 16;
            }
            return (i5 != 0 || (this.f7218X == kVar && this.f7243w0 != 3)) ? c0169dI : new C0169d(nVar.f7163a, c0091p3, c0091p, 0, i4);
        }
        if (this.f7244x0) {
            this.f7242v0 = 1;
            this.f7243w0 = 3;
        } else {
            n0();
            X();
        }
        i4 = 0;
        if (i5 != 0) {
        }
    }

    public abstract void f0(C0091p c0091p, MediaFormat mediaFormat);

    public void h0(long j4) {
        this.f7197I0 = j4;
        while (true) {
            ArrayDeque arrayDeque = this.L;
            if (arrayDeque.isEmpty() || j4 < ((q) arrayDeque.peek()).f7177a) {
                return;
            }
            q qVar = (q) arrayDeque.poll();
            qVar.getClass();
            t0(qVar);
            i0();
        }
    }

    @Override // p006b0.AbstractC0166a
    public final long i(long j4, long j5) {
        return R(j4, j5);
    }

    public abstract void i0();

    public final void k0() throws C0175j {
        int i4 = this.f7243w0;
        if (i4 == 1) {
            M();
            return;
        }
        if (i4 == 2) {
            M();
            B0();
        } else if (i4 != 3) {
            this.f7185C0 = true;
            o0();
        } else {
            n0();
            X();
        }
    }

    public abstract boolean l0(long j4, long j5, k kVar, ByteBuffer byteBuffer, int i4, int i5, int i6, long j6, boolean z4, boolean z5, C0091p c0091p);

    public final boolean m0(int i4) throws C0175j {
        d dVar = this.f4141m;
        dVar.e();
        f fVar = this.f7192G;
        fVar.e();
        int iY = y(dVar, fVar, i4 | 4);
        if (iY == -5) {
            e0(dVar);
            return true;
        }
        if (iY != -4 || !fVar.d(4)) {
            return false;
        }
        this.f7183B0 = true;
        k0();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n0() {
        try {
            k kVar = this.f7218X;
            if (kVar != null) {
                kVar.release();
                this.f7193G0.f4159b++;
                n nVar = this.f7225e0;
                nVar.getClass();
                d0(nVar.f7163a);
            }
            this.f7218X = null;
            try {
                MediaCrypto mediaCrypto = this.f7214T;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.f7214T = null;
                s0(null);
                r0();
            }
        } catch (Throwable th) {
            this.f7218X = null;
            try {
                MediaCrypto mediaCrypto2 = this.f7214T;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.f7214T = null;
                s0(null);
                r0();
            }
        }
    }

    public abstract void o0();

    @Override // p006b0.AbstractC0166a
    public void p() {
        this.f7207O = null;
        t0(q.f7176f);
        this.L.clear();
        if (this.f7237q0) {
            this.f7237q0 = false;
            p0();
        } else {
            if (this.f7218X == null) {
                return;
            }
            if (x0()) {
                n0();
            } else if (v0()) {
                M();
            } else {
                this.f7202L0 = true;
            }
        }
    }

    public final void p0() {
        this.f7182A0 = -9223372036854775807L;
        S().f7180e = -9223372036854775807L;
        this.f7197I0 = -9223372036854775807L;
        this.f7239s0 = false;
        this.f7198J.e();
        this.f7196I.e();
        this.f7238r0 = false;
        J j4 = this.f7203M;
        j4.getClass();
        j4.f4788a = n.f2450a;
        j4.f4790c = 0;
        j4.f4789b = 2;
    }

    public void q0() {
        this.f7233m0 = -1;
        this.f7194H.f3326o = null;
        this.f7234n0 = -1;
        this.f7235o0 = null;
        this.f7182A0 = -9223372036854775807L;
        S().f7180e = -9223372036854775807L;
        this.f7197I0 = -9223372036854775807L;
        this.f7232l0 = -9223372036854775807L;
        this.f7245y0 = false;
        this.f7231k0 = -9223372036854775807L;
        this.f7244x0 = false;
        this.f7228h0 = false;
        this.f7229i0 = false;
        this.f7236p0 = false;
        this.f7242v0 = 0;
        this.f7243w0 = 0;
        this.f7241u0 = this.f7240t0 ? 1 : 0;
        this.f7202L0 = false;
        this.f7204M0 = 0L;
    }

    @Override // p006b0.AbstractC0166a
    public void r(long j4, boolean z4, boolean z5) throws C0175j {
        ArrayDeque arrayDeque = this.L;
        if (!arrayDeque.isEmpty()) {
            this.f7195H0 = (q) arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (z5) {
            this.f7183B0 = false;
            this.f7185C0 = false;
            this.f7189E0 = false;
            if (this.f7237q0) {
                p0();
            } else if (this.f7218X != null) {
                if (x0()) {
                    n0();
                    X();
                } else if (v0()) {
                    M();
                } else {
                    this.f7202L0 = true;
                }
            }
            if (this.f7195H0.d.h() > 0) {
                this.f7187D0 = true;
            }
            g gVar = this.f7195H0.d;
            synchronized (gVar) {
                gVar.f1853a = 0;
                gVar.f1854b = 0;
                Arrays.fill((Object[]) gVar.d, (Object) null);
            }
        }
    }

    public final void r0() {
        q0();
        this.f7191F0 = null;
        this.f7223c0 = null;
        this.f7225e0 = null;
        this.f7219Y = null;
        this.f7220Z = null;
        this.f7221a0 = false;
        this.f7246z0 = false;
        this.f7222b0 = -1.0f;
        this.f7226f0 = 0;
        this.f7227g0 = false;
        this.f7230j0 = false;
        this.f7240t0 = false;
        this.f7241u0 = 0;
    }

    public final void s0(b bVar) {
        b bVar2 = this.f7211Q;
        if (bVar2 != bVar) {
            if (bVar != null) {
                bVar.d(null);
            }
            if (bVar2 != null) {
                bVar2.w(null);
            }
        }
        this.f7211Q = bVar;
    }

    public final void t0(q qVar) {
        this.f7195H0 = qVar;
        if (qVar.f7179c != -9223372036854775807L) {
            this.f7199J0 = true;
            g0();
        }
    }

    public boolean u0(f fVar) {
        return false;
    }

    public boolean v0() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r4 >= r0) goto L16;
     */
    @Override // p006b0.AbstractC0166a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void w(C0091p[] c0091pArr, long j4, long j5, B b5) {
        if (this.f7195H0.f7179c == -9223372036854775807L) {
            t0(new q(-9223372036854775807L, j4, j5));
            if (this.f7201K0) {
                i0();
                return;
            }
            return;
        }
        ArrayDeque arrayDeque = this.L;
        if (arrayDeque.isEmpty()) {
            long j6 = this.f7182A0;
            if (j6 != -9223372036854775807L) {
                long j7 = this.f7197I0;
                if (j7 != -9223372036854775807L) {
                }
            }
            t0(new q(-9223372036854775807L, j4, j5));
            if (this.f7195H0.f7179c != -9223372036854775807L) {
                i0();
                return;
            }
            return;
        }
        arrayDeque.add(new q(this.f7182A0, j4, j5));
    }

    public boolean w0(n nVar) {
        return true;
    }

    public boolean x0() {
        int i4 = this.f7243w0;
        if (i4 == 3 || (this.f7227g0 && !this.f7246z0)) {
            return true;
        }
        if (i4 != 2) {
            return false;
        }
        try {
            B0();
            return false;
        } catch (C0175j e5) {
            AbstractC0126a.t("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e5);
            return true;
        }
    }

    public boolean y0(C0091p c0091p) {
        return false;
    }

    @Override // p006b0.AbstractC0166a
    public void z(long j4, long j5) throws C0175j {
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if (this.f7189E0) {
            this.f7189E0 = false;
            k0();
        }
        C0175j c0175j = this.f7191F0;
        if (c0175j != null) {
            this.f7191F0 = null;
            throw c0175j;
        }
        try {
            if (this.f7185C0) {
                o0();
                return;
            }
            if (this.f7207O != null || m0(2)) {
                X();
                if (this.f7237q0) {
                    Trace.beginSection("bypassRender");
                    while (H(j4, j5)) {
                    }
                    Trace.endSection();
                } else if (this.f7218X != null) {
                    this.f4144q.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    Trace.beginSection("drainAndFeed");
                    while (K(j4, j5)) {
                        long j6 = this.f7215U;
                        if (j6 != -9223372036854775807L) {
                            this.f4144q.getClass();
                            z5 = SystemClock.elapsedRealtime() - jElapsedRealtime < j6;
                        }
                        if (!z5) {
                            break;
                        }
                    }
                    while (L()) {
                        long j7 = this.f7215U;
                        if (j7 != -9223372036854775807L) {
                            this.f4144q.getClass();
                            z4 = SystemClock.elapsedRealtime() - jElapsedRealtime < j7;
                        }
                        if (!z4) {
                            break;
                        }
                    }
                    Trace.endSection();
                } else {
                    C0168c c0168c = this.f7193G0;
                    int i4 = c0168c.d;
                    c0 c0Var = this.f4146s;
                    c0Var.getClass();
                    c0168c.d = i4 + c0Var.o(j4 - this.u);
                    m0(1);
                }
                synchronized (this.f7193G0) {
                }
            }
        } catch (MediaCodec.CryptoException e5) {
            throw g(e5, this.f7207O, false, X.G.x(e5.getErrorCode()));
        } catch (IllegalStateException e6) {
            boolean z7 = e6 instanceof MediaCodec.CodecException;
            if (!z7) {
                StackTraceElement[] stackTrace = e6.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e6;
                }
            }
            a0(e6);
            if (z7 && ((MediaCodec.CodecException) e6).isRecoverable()) {
                z6 = true;
            }
            if (z6) {
                n0();
            }
            m mVarJ = J(e6, this.f7225e0);
            throw g(mVarJ, this.f7207O, z6, mVarJ.f7162k == 1101 ? 4006 : 4003);
        }
    }

    public abstract int z0(i iVar, C0091p c0091p);

    public void g0() {
    }

    public void j0(f fVar) {
    }
}
