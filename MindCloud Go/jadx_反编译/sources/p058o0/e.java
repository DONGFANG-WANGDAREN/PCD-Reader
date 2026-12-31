package p058o0;

import U.H;
import X.AbstractC0126a;
import X.G;
import X.s;
import Y.q;
import java.util.Locale;
import p000a.a;
import p053n0.C0288i;
import p053n0.C0290k;
import p104z0.F;

/* JADX INFO: loaded from: classes.dex */
public final class e implements i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7714k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final s f7715l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final s f7716m;
    public final C0290k n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public F f7717o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7718p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f7719q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7720r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7721s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f7722t;
    public boolean u;

    public e(C0290k c0290k, int i4) {
        this.f7714k = i4;
        switch (i4) {
            case 1:
                this.f7715l = new s();
                this.f7716m = new s(q.f3075a);
                this.n = c0290k;
                this.f7719q = -9223372036854775807L;
                this.f7720r = -1;
                break;
            default:
                this.f7716m = new s(q.f3075a);
                this.n = c0290k;
                this.f7715l = new s();
                this.f7719q = -9223372036854775807L;
                this.f7720r = -1;
                break;
        }
    }

    @Override // p058o0.i
    public final void a(long j4, long j5) {
        switch (this.f7714k) {
            case 0:
                this.f7719q = j4;
                this.f7721s = 0;
                this.f7722t = j5;
                break;
            default:
                this.f7719q = j4;
                this.f7721s = 0;
                this.f7722t = j5;
                break;
        }
    }

    @Override // p058o0.i
    public final void b(p104z0.q qVar, int i4) {
        int i5 = this.f7714k;
        C0290k c0290k = this.n;
        switch (i5) {
            case 0:
                F fU = qVar.u(i4, 2);
                this.f7717o = fU;
                String str = G.f2730a;
                fU.a(c0290k.f7434c);
                break;
            default:
                F fU2 = qVar.u(i4, 2);
                this.f7717o = fU2;
                fU2.a(c0290k.f7434c);
                break;
        }
    }

    @Override // p058o0.i
    public final void c(long j4) {
        int i4 = this.f7714k;
    }

    @Override // p058o0.i
    public final void d(s sVar, long j4, int i4, boolean z4) throws H {
        int i5;
        int i6;
        int i7 = this.f7714k;
        s sVar2 = this.f7715l;
        switch (i7) {
            case 0:
                try {
                    int i8 = sVar.f2798a[0] & 31;
                    this.f7717o.getClass();
                    if (i8 != 28) {
                        this.u = false;
                        this.f7721s = 0;
                    }
                    if (i8 > 0 && i8 < 24) {
                        int iA = sVar.a();
                        this.f7721s = g() + this.f7721s;
                        this.f7717o.e(iA, sVar);
                        this.f7721s += iA;
                        this.f7718p = (sVar.f2798a[0] & 31) == 5 ? 1 : 0;
                    } else if (i8 == 24) {
                        sVar.z();
                        while (sVar.a() > 4) {
                            int iG = sVar.G();
                            this.f7721s = g() + this.f7721s;
                            this.f7717o.e(iG, sVar);
                            this.f7721s += iG;
                        }
                        this.f7718p = 0;
                    } else {
                        if (i8 != 28) {
                            throw H.b(String.format("RTP H264 packetization mode [%d] not supported.", Integer.valueOf(i8)), null);
                        }
                        byte[] bArr = sVar.f2798a;
                        byte b5 = bArr[0];
                        byte b6 = bArr[1];
                        int i9 = (b5 & 224) | (b6 & 31);
                        boolean z5 = (b6 & 128) > 0;
                        boolean z6 = (b6 & 64) > 0;
                        if (z5) {
                            i6 = 0;
                            this.u = false;
                            this.f7721s = 0;
                            this.f7721s = g();
                            byte[] bArr2 = sVar.f2798a;
                            i5 = 1;
                            bArr2[1] = (byte) i9;
                            sVar2.getClass();
                            sVar2.K(bArr2, bArr2.length);
                            sVar2.M(1);
                        } else {
                            i5 = 1;
                            i6 = 0;
                            if (!this.u) {
                                int iA2 = C0288i.a(this.f7720r);
                                if (i4 != iA2) {
                                    this.u = true;
                                    String str = G.f2730a;
                                    Locale locale = Locale.US;
                                    AbstractC0126a.s("RtpH264Reader", "Received RTP packet with unexpected sequence number. Expected: " + iA2 + "; received: " + i4 + ". Dropping packet.");
                                } else {
                                    byte[] bArr3 = sVar.f2798a;
                                    sVar2.getClass();
                                    sVar2.K(bArr3, bArr3.length);
                                    sVar2.M(2);
                                }
                            }
                        }
                        int iA3 = sVar2.a();
                        this.f7717o.e(iA3, sVar2);
                        this.f7721s += iA3;
                        if (z6) {
                            if ((i9 & 31) == 5) {
                                i6 = i5;
                            }
                            this.f7718p = i6;
                        }
                    }
                    if (this.f7719q == -9223372036854775807L) {
                        this.f7719q = j4;
                    }
                    if (z4 && !this.u) {
                        this.f7717o.g(a.g0(this.f7722t, 90000, j4, this.f7719q), this.f7718p, this.f7721s, 0, null);
                    }
                    this.f7720r = i4;
                    return;
                } catch (IndexOutOfBoundsException e5) {
                    throw H.b(null, e5);
                }
            default:
                byte[] bArr4 = sVar.f2798a;
                if (bArr4.length == 0) {
                    throw H.b("Empty RTP data packet.", null);
                }
                int i10 = (bArr4[0] >> 1) & 63;
                this.f7717o.getClass();
                if (i10 != 49) {
                    this.u = false;
                    this.f7721s = 0;
                }
                if (i10 >= 0 && i10 < 48) {
                    int iA4 = sVar.a();
                    this.f7721s = h() + this.f7721s;
                    this.f7717o.e(iA4, sVar);
                    this.f7721s += iA4;
                    int i11 = (sVar.f2798a[0] >> 1) & 63;
                    this.f7718p = (i11 == 19 || i11 == 20) ? 1 : 0;
                } else if (i10 == 48) {
                    sVar.M(2);
                    int i12 = 0;
                    while (sVar.a() > 2) {
                        int iG2 = sVar.G();
                        int i13 = (sVar.f2798a[sVar.f2799b] & 126) >> 1;
                        if (sVar.a() < iG2) {
                            throw H.b("Malformed Aggregation Packet. NAL unit size exceeds packet size.", null);
                        }
                        this.f7721s = h() + this.f7721s;
                        this.f7717o.e(iG2, sVar);
                        this.f7721s += iG2;
                        this.f7718p |= (i13 == 19 || i13 == 20) ? 1 : 0;
                        i12++;
                    }
                    if (sVar.a() > 0) {
                        throw H.b("Malformed Aggregation Packet. Packet size exceeds NAL unit size.", null);
                    }
                    if (i12 < 2) {
                        throw H.b("Aggregation Packet must contain at least 2 NAL units.", null);
                    }
                } else {
                    if (i10 != 49) {
                        throw H.b(String.format("RTP H265 payload type [%d] not supported.", Integer.valueOf(i10)), null);
                    }
                    byte[] bArr5 = sVar.f2798a;
                    if (bArr5.length < 3) {
                        throw H.b("Malformed FU header.", null);
                    }
                    int i14 = bArr5[1] & 7;
                    byte b7 = bArr5[2];
                    int i15 = b7 & 63;
                    boolean z7 = (b7 & 128) > 0;
                    boolean z8 = (b7 & 64) > 0;
                    if (z7) {
                        this.u = false;
                        this.f7721s = 0;
                        this.f7721s = h();
                        byte[] bArr6 = (byte[]) sVar.f2798a.clone();
                        sVar2.getClass();
                        sVar2.K(bArr6, bArr6.length);
                        byte[] bArr7 = sVar2.f2798a;
                        bArr7[1] = (byte) ((i15 << 1) & 127);
                        bArr7[2] = (byte) i14;
                        sVar2.M(1);
                    } else if (!this.u) {
                        int i16 = (this.f7720r + 1) % 65535;
                        if (i4 != i16) {
                            this.u = true;
                            String str2 = G.f2730a;
                            Locale locale2 = Locale.US;
                            AbstractC0126a.s("RtpH265Reader", "Received RTP packet with unexpected sequence number. Expected: " + i16 + "; received: " + i4 + ". Dropping packet.");
                        } else {
                            sVar2.getClass();
                            sVar2.K(bArr5, bArr5.length);
                            sVar2.M(3);
                        }
                    }
                    int iA5 = sVar2.a();
                    this.f7717o.e(iA5, sVar2);
                    this.f7721s += iA5;
                    if (z8) {
                        this.f7718p = (i15 == 19 || i15 == 20) ? 1 : 0;
                    }
                }
                if (this.f7719q == -9223372036854775807L) {
                    this.f7719q = j4;
                }
                if (z4 && !this.u) {
                    this.f7717o.g(a.g0(this.f7722t, 90000, j4, this.f7719q), this.f7718p, this.f7721s, 0, null);
                }
                this.f7720r = i4;
                return;
        }
    }

    public int g() {
        s sVar = this.f7716m;
        sVar.M(0);
        int iA = sVar.a();
        F f3 = this.f7717o;
        f3.getClass();
        f3.e(iA, sVar);
        return iA;
    }

    public int h() {
        s sVar = this.f7716m;
        sVar.M(0);
        int iA = sVar.a();
        F f3 = this.f7717o;
        f3.getClass();
        f3.e(iA, sVar);
        return iA;
    }

    private final void e(long j4) {
    }

    private final void f(long j4) {
    }
}
