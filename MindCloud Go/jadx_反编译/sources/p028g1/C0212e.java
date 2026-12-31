package p028g1;

import A2.j;
import U.C0090o;
import U.C0091p;
import U.H;
import X.AbstractC0126a;
import X.G;
import X.r;
import X.s;
import java.util.Arrays;
import java.util.Collections;
import p000a.a;
import p104z0.AbstractC0392b;
import p104z0.C0391a;
import p104z0.F;
import p104z0.n;
import p104z0.q;

/* JADX INFO: renamed from: g1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0212e implements h {
    public static final byte[] x = {73, 68, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5437a;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5441f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public F f5442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public F f5443i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5447m;
    public boolean n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5450q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5451r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5453t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public F f5454v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f5455w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f5438b = new r(new byte[7], 7);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f5439c = new s(Arrays.copyOf(x, 10));

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5448o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5449p = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f5452s = -9223372036854775807L;
    public long u = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5444j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5445k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5446l = 256;

    public C0212e(int i4, String str, String str2, boolean z4) {
        this.f5437a = z4;
        this.d = str;
        this.f5440e = i4;
        this.f5441f = str2;
    }

    @Override // p028g1.h
    public final void a() {
        this.u = -9223372036854775807L;
        this.n = false;
        this.f5444j = 0;
        this.f5445k = 0;
        this.f5446l = 256;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x01f4  */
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
    @Override // p028g1.h
    public final void e(s sVar) throws H {
        byte b5;
        int i4;
        int i5;
        char c5;
        int i6;
        char c6;
        int i7;
        int i8;
        int i9;
        this.f5442h.getClass();
        String str = G.f2730a;
        while (sVar.a() > 0) {
            int i10 = this.f5444j;
            byte b6 = -1;
            s sVar2 = this.f5439c;
            int i11 = 3;
            r rVar = this.f5438b;
            int i12 = 0;
            int i13 = 4;
            int i14 = 1;
            if (i10 == 0) {
                byte[] bArr = sVar.f2798a;
                int i15 = sVar.f2799b;
                int i16 = sVar.f2800c;
                while (true) {
                    if (i15 < i16) {
                        int i17 = i15 + 1;
                        int i18 = i11;
                        byte b7 = bArr[i15];
                        int i19 = b7 & 255;
                        if (this.f5446l == 512 && ((65280 | (((byte) i19) & 255 ? 1 : 0) ? 1 : 0) & 65526) == 65520) {
                            if (!this.n) {
                                int i20 = i15 - 1;
                                sVar.M(i15);
                                byte[] bArr2 = rVar.d;
                                if (sVar.a() < i14) {
                                    b5 = -1;
                                } else {
                                    sVar.k(bArr2, i12, i14);
                                    rVar.q(i13);
                                    int i21 = rVar.i(i14);
                                    int i22 = this.f5448o;
                                    if (i22 == -1 || i21 == i22) {
                                        if (this.f5449p != -1) {
                                            byte[] bArr3 = rVar.d;
                                            if (sVar.a() >= i14) {
                                                sVar.k(bArr3, i12, i14);
                                                rVar.q(2);
                                                i7 = 4;
                                                if (rVar.i(4) != this.f5449p) {
                                                    b5 = -1;
                                                } else {
                                                    sVar.M(i17);
                                                }
                                            }
                                        } else {
                                            i7 = 4;
                                        }
                                        byte[] bArr4 = rVar.d;
                                        if (sVar.a() >= i7) {
                                            sVar.k(bArr4, i12, i7);
                                            rVar.q(14);
                                            int i23 = rVar.i(13);
                                            if (i23 < 7) {
                                                b5 = -1;
                                            } else {
                                                byte[] bArr5 = sVar.f2798a;
                                                int i24 = sVar.f2800c;
                                                int i25 = i20 + i23;
                                                if (i25 < i24) {
                                                    byte b8 = bArr5[i25];
                                                    b5 = -1;
                                                    if (b8 == -1) {
                                                        int i26 = i25 + 1;
                                                        if (i26 != i24) {
                                                            byte b9 = bArr5[i26];
                                                            if (((65280 | (b9 & 255 ? 1 : 0) ? 1 : 0) & 65526) == 65520 && ((b9 & 8) >> 3) == i21) {
                                                            }
                                                        }
                                                    } else if (b8 == 73 && ((i8 = i25 + 1) == i24 || (bArr5[i8] == 68 && ((i9 = i25 + 2) == i24 || bArr5[i9] == 51)))) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        b5 = -1;
                                    }
                                }
                                i4 = 1;
                            }
                            this.f5450q = (b7 & 8) >> 3;
                            this.f5447m = (b7 & 1) == 0;
                            if (this.n) {
                                this.f5444j = i18;
                                this.f5445k = 0;
                            } else {
                                this.f5444j = 1;
                                this.f5445k = 0;
                            }
                            sVar.M(i17);
                        } else {
                            b5 = b6;
                            i4 = i14;
                        }
                        int i27 = this.f5446l;
                        int i28 = i19 | i27;
                        if (i28 == 329) {
                            i5 = 3;
                            c5 = 256;
                            i6 = 0;
                            c6 = 2;
                            this.f5446l = 768;
                        } else if (i28 == 511) {
                            i5 = 3;
                            c5 = 256;
                            i6 = 0;
                            c6 = 2;
                            this.f5446l = 512;
                        } else if (i28 == 836) {
                            i5 = 3;
                            c5 = 256;
                            i6 = 0;
                            c6 = 2;
                            this.f5446l = 1024;
                        } else if (i28 != 1075) {
                            c5 = 256;
                            if (i27 != 256) {
                                this.f5446l = 256;
                                i5 = 3;
                                i6 = 0;
                                c6 = 2;
                            } else {
                                i5 = 3;
                                i6 = 0;
                                c6 = 2;
                            }
                            i14 = i4;
                            b6 = b5;
                            i13 = 4;
                            i12 = i6;
                            i11 = i5;
                        } else {
                            this.f5444j = 2;
                            this.f5445k = 3;
                            this.f5453t = 0;
                            sVar2.M(0);
                            sVar.M(i17);
                        }
                        i15 = i17;
                        i14 = i4;
                        b6 = b5;
                        i13 = 4;
                        i12 = i6;
                        i11 = i5;
                    } else {
                        sVar.M(i15);
                    }
                }
            } else if (i10 != 1) {
                if (i10 == 2) {
                    byte[] bArr6 = sVar2.f2798a;
                    int iMin = Math.min(sVar.a(), 10 - this.f5445k);
                    sVar.k(bArr6, this.f5445k, iMin);
                    int i29 = this.f5445k + iMin;
                    this.f5445k = i29;
                    if (i29 == 10) {
                        this.f5443i.e(10, sVar2);
                        sVar2.M(6);
                        F f3 = this.f5443i;
                        int iY = sVar2.y() + 10;
                        this.f5444j = 4;
                        this.f5445k = 10;
                        this.f5454v = f3;
                        this.f5455w = 0L;
                        this.f5453t = iY;
                    }
                } else if (i10 == 3) {
                    int i30 = this.f5447m ? 7 : 5;
                    byte[] bArr7 = rVar.d;
                    int iMin2 = Math.min(sVar.a(), i30 - this.f5445k);
                    sVar.k(bArr7, this.f5445k, iMin2);
                    int i31 = this.f5445k + iMin2;
                    this.f5445k = i31;
                    if (i31 == i30) {
                        rVar.q(0);
                        if (this.f5451r) {
                            rVar.t(10);
                        } else {
                            int i32 = rVar.i(2) + 1;
                            if (i32 != 2) {
                                AbstractC0126a.s("AdtsReader", "Detected audio object type: " + i32 + ", but assuming AAC LC.");
                                i32 = 2;
                            }
                            rVar.t(5);
                            byte[] bArrB = AbstractC0392b.b(i32, this.f5449p, rVar.i(3));
                            C0391a c0391aS = AbstractC0392b.s(new r(bArrB, 2), false);
                            C0090o c0090o = new C0090o();
                            c0090o.f2220a = this.g;
                            c0090o.f2229l = U.G.n(this.f5441f);
                            c0090o.f2230m = U.G.n("audio/mp4a-latm");
                            c0090o.f2227j = c0391aS.f9290a;
                            c0090o.f2211E = c0391aS.f9292c;
                            c0090o.f2212F = c0391aS.f9291b;
                            c0090o.f2232p = Collections.singletonList(bArrB);
                            c0090o.d = this.d;
                            c0090o.f2224f = this.f5440e;
                            C0091p c0091p = new C0091p(c0090o);
                            this.f5452s = 1024000000 / ((long) c0091p.f2246G);
                            this.f5442h.a(c0091p);
                            this.f5451r = true;
                        }
                        rVar.t(4);
                        int i33 = rVar.i(13);
                        int i34 = i33 - 7;
                        if (this.f5447m) {
                            i34 = i33 - 9;
                        }
                        F f5 = this.f5442h;
                        long j4 = this.f5452s;
                        this.f5444j = 4;
                        this.f5445k = 0;
                        this.f5454v = f5;
                        this.f5455w = j4;
                        this.f5453t = i34;
                    }
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException();
                    }
                    int iMin3 = Math.min(sVar.a(), this.f5453t - this.f5445k);
                    this.f5454v.e(iMin3, sVar);
                    int i35 = this.f5445k + iMin3;
                    this.f5445k = i35;
                    if (i35 == this.f5453t) {
                        a.u(this.u != -9223372036854775807L);
                        this.f5454v.g(this.u, 1, this.f5453t, 0, null);
                        this.u += this.f5455w;
                        this.f5444j = 0;
                        this.f5445k = 0;
                        this.f5446l = 256;
                    }
                }
            } else if (sVar.a() != 0) {
                rVar.d[0] = sVar.f2798a[sVar.f2799b];
                rVar.q(2);
                int i36 = rVar.i(4);
                int i37 = this.f5449p;
                if (i37 == -1 || i36 == i37) {
                    if (!this.n) {
                        this.n = true;
                        this.f5448o = this.f5450q;
                        this.f5449p = i36;
                    }
                    this.f5444j = 3;
                    this.f5445k = 0;
                } else {
                    this.n = false;
                    this.f5444j = 0;
                    this.f5445k = 0;
                    this.f5446l = 256;
                }
            }
        }
    }

    @Override // p028g1.h
    public final void g(q qVar, E e5) {
        e5.a();
        e5.c();
        this.g = (String) e5.f5411e;
        e5.c();
        F fU = qVar.u(e5.f5410c, 1);
        this.f5442h = fU;
        this.f5454v = fU;
        if (!this.f5437a) {
            this.f5443i = new n();
            return;
        }
        e5.a();
        e5.c();
        F fU2 = qVar.u(e5.f5410c, 5);
        this.f5443i = fU2;
        C0090o c0090o = new C0090o();
        e5.c();
        c0090o.f2220a = (String) e5.f5411e;
        c0090o.f2229l = U.G.n(this.f5441f);
        c0090o.f2230m = U.G.n("application/id3");
        j.p(c0090o, fU2);
    }

    @Override // p028g1.h
    public final void h(long j4, int i4) {
        this.u = j4;
    }

    @Override // p028g1.h
    public final void f(boolean z4) {
    }
}
