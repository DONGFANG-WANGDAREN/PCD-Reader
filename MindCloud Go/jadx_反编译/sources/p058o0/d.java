package p058o0;

import A2.j;
import U.C0090o;
import U.C0091p;
import X.AbstractC0126a;
import X.G;
import X.s;
import java.util.Locale;
import p000a.a;
import p053n0.C0288i;
import p053n0.C0290k;
import p104z0.F;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class d implements i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7703k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0290k f7704l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public F f7705m;
    public long n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f7706o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7707p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f7708q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f7709r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7710s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7711t;
    public boolean u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f7712v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f7713w;

    public d(C0290k c0290k, int i4) {
        this.f7703k = i4;
        switch (i4) {
            case 1:
                this.f7704l = c0290k;
                this.n = -9223372036854775807L;
                this.f7708q = -1;
                this.f7709r = -9223372036854775807L;
                this.f7706o = 0L;
                this.f7707p = -1;
                this.f7710s = -1;
                this.f7711t = -1;
                break;
            default:
                this.f7704l = c0290k;
                this.n = -9223372036854775807L;
                this.f7708q = -1;
                break;
        }
    }

    @Override // p058o0.i
    public final void a(long j4, long j5) {
        switch (this.f7703k) {
            case 0:
                this.n = j4;
                this.f7707p = 0;
                this.f7706o = j5;
                break;
            default:
                this.n = j4;
                this.f7708q = -1;
                this.f7706o = j5;
                break;
        }
    }

    @Override // p058o0.i
    public final void b(q qVar, int i4) {
        switch (this.f7703k) {
            case 0:
                F fU = qVar.u(i4, 2);
                this.f7705m = fU;
                fU.a(this.f7704l.f7434c);
                break;
            default:
                F fU2 = qVar.u(i4, 2);
                this.f7705m = fU2;
                fU2.a(this.f7704l.f7434c);
                break;
        }
    }

    @Override // p058o0.i
    public final void c(long j4) {
        switch (this.f7703k) {
            case 0:
                a.u(this.n == -9223372036854775807L);
                this.n = j4;
                break;
            default:
                a.u(this.n == -9223372036854775807L);
                this.n = j4;
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p058o0.i
    public final void d(s sVar, long j4, int i4, boolean z4) {
        int i5;
        int i6;
        int i7 = this.f7703k;
        C0290k c0290k = this.f7704l;
        switch (i7) {
            case 0:
                this.f7705m.getClass();
                int i8 = sVar.f2799b;
                int iG = sVar.G();
                Object[] objArr = (iG & 1024) > 0;
                if ((iG & 512) == 0 && (iG & 504) == 0 && (iG & 7) == 0) {
                    if (objArr == true) {
                        if (this.f7713w && this.f7707p > 0) {
                            F f3 = this.f7705m;
                            f3.getClass();
                            f3.g(this.f7709r, this.u ? 1 : 0, this.f7707p, 0, null);
                            this.f7707p = 0;
                            this.f7709r = -9223372036854775807L;
                            this.u = false;
                            this.f7713w = false;
                        }
                        this.f7713w = true;
                        if ((sVar.j() & 252) < 128) {
                            AbstractC0126a.s("RtpH263Reader", "Picture start Code (PSC) missing, dropping packet.");
                        } else {
                            byte[] bArr = sVar.f2798a;
                            bArr[i8] = 0;
                            bArr[i8 + 1] = 0;
                            sVar.M(i8);
                        }
                    } else if (this.f7713w) {
                        int iA = C0288i.a(this.f7708q);
                        if (i4 < iA) {
                            String str = G.f2730a;
                            Locale locale = Locale.US;
                            AbstractC0126a.s("RtpH263Reader", "Received RTP packet with unexpected sequence number. Expected: " + iA + "; received: " + i4 + ". Dropping packet.");
                        }
                    } else {
                        AbstractC0126a.s("RtpH263Reader", "First payload octet of the H263 packet is not the beginning of a new H263 partition, Dropping current packet.");
                    }
                    if (this.f7707p == 0) {
                        boolean z5 = this.f7712v;
                        int i9 = sVar.f2799b;
                        if (((sVar.B() >> 10) & 63) == 32) {
                            int iJ = sVar.j();
                            int i10 = (iJ >> 1) & 1;
                            if (!z5 && i10 == 0) {
                                int i11 = (iJ >> 2) & 7;
                                if (i11 == 1) {
                                    this.f7710s = 128;
                                    this.f7711t = 96;
                                } else {
                                    int i12 = i11 - 2;
                                    this.f7710s = 176 << i12;
                                    this.f7711t = 144 << i12;
                                }
                            }
                            sVar.M(i9);
                            this.u = i10 == 0;
                        } else {
                            sVar.M(i9);
                            this.u = false;
                        }
                        if (!this.f7712v && this.u) {
                            int i13 = this.f7710s;
                            C0091p c0091p = c0290k.f7434c;
                            if (i13 != c0091p.u || this.f7711t != c0091p.f2272v) {
                                F f5 = this.f7705m;
                                C0090o c0090oA = c0091p.a();
                                c0090oA.f2236t = this.f7710s;
                                c0090oA.u = this.f7711t;
                                j.p(c0090oA, f5);
                            }
                            this.f7712v = true;
                        }
                    }
                    int iA2 = sVar.a();
                    this.f7705m.e(iA2, sVar);
                    this.f7707p += iA2;
                    this.f7709r = a.g0(this.f7706o, 90000, j4, this.n);
                    if (z4) {
                        F f6 = this.f7705m;
                        f6.getClass();
                        f6.g(this.f7709r, this.u ? 1 : 0, this.f7707p, 0, null);
                        this.f7707p = 0;
                        this.f7709r = -9223372036854775807L;
                        this.u = false;
                        this.f7713w = false;
                    }
                    this.f7708q = i4;
                } else {
                    AbstractC0126a.s("RtpH263Reader", "Dropping packet: video reduncancy coding is not supported, packet header VRC, or PLEN or PEBIT is non-zero");
                }
                break;
            default:
                this.f7705m.getClass();
                int iZ = sVar.z();
                if ((iZ & 8) == 8) {
                    if (this.u && this.f7708q > 0) {
                        F f7 = this.f7705m;
                        f7.getClass();
                        f7.g(this.f7709r, this.f7713w ? 1 : 0, this.f7708q, 0, null);
                        this.f7708q = -1;
                        this.f7709r = -9223372036854775807L;
                        this.u = false;
                    }
                    this.u = true;
                } else if (this.u) {
                    int iA3 = C0288i.a(this.f7707p);
                    if (i4 < iA3) {
                        String str2 = G.f2730a;
                        Locale locale2 = Locale.US;
                        AbstractC0126a.s("RtpVp9Reader", "Received RTP packet with unexpected sequence number. Expected: " + iA3 + "; received: " + i4 + ". Dropping packet.");
                    }
                } else {
                    AbstractC0126a.s("RtpVp9Reader", "First payload octet of the RTP packet is not the beginning of a new VP9 partition, Dropping current packet.");
                }
                if ((iZ & 128) == 0 || (sVar.z() & 128) == 0 || sVar.a() >= 1) {
                    int i14 = iZ & 16;
                    a.h("VP9 flexible mode is not supported.", i14 == 0);
                    if ((iZ & 32) != 0) {
                        sVar.N(1);
                        if (sVar.a() >= 1) {
                            if (i14 == 0) {
                                sVar.N(1);
                            }
                        }
                    }
                    if ((iZ & 2) != 0) {
                        int iZ2 = sVar.z();
                        int i15 = (iZ2 >> 5) & 7;
                        if ((iZ2 & 16) != 0) {
                            int i16 = i15 + 1;
                            if (sVar.a() >= i16 * 4) {
                                for (int i17 = 0; i17 < i16; i17++) {
                                    this.f7710s = sVar.G();
                                    this.f7711t = sVar.G();
                                }
                            }
                        }
                        if ((iZ2 & 8) != 0) {
                            int iZ3 = sVar.z();
                            if (sVar.a() >= iZ3) {
                                for (int i18 = 0; i18 < iZ3; i18++) {
                                    int iG2 = (sVar.G() & 12) >> 2;
                                    if (sVar.a() >= iG2) {
                                        sVar.N(iG2);
                                    }
                                    break;
                                }
                            }
                        }
                    }
                    if (this.f7708q == -1 && this.u) {
                        this.f7713w = (sVar.j() & 4) == 0;
                    }
                    if (!this.f7712v && (i5 = this.f7710s) != -1 && (i6 = this.f7711t) != -1) {
                        C0091p c0091p2 = c0290k.f7434c;
                        if (i5 != c0091p2.u || i6 != c0091p2.f2272v) {
                            F f8 = this.f7705m;
                            C0090o c0090oA2 = c0091p2.a();
                            c0090oA2.f2236t = this.f7710s;
                            c0090oA2.u = this.f7711t;
                            j.p(c0090oA2, f8);
                        }
                        this.f7712v = true;
                    }
                    int iA4 = sVar.a();
                    this.f7705m.e(iA4, sVar);
                    int i19 = this.f7708q;
                    if (i19 == -1) {
                        this.f7708q = iA4;
                    } else {
                        this.f7708q = i19 + iA4;
                    }
                    this.f7709r = a.g0(this.f7706o, 90000, j4, this.n);
                    if (z4) {
                        F f9 = this.f7705m;
                        f9.getClass();
                        f9.g(this.f7709r, this.f7713w ? 1 : 0, this.f7708q, 0, null);
                        this.f7708q = -1;
                        this.f7709r = -9223372036854775807L;
                        this.u = false;
                    }
                    this.f7707p = i4;
                }
                break;
        }
    }
}
