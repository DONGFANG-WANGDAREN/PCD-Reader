package p028g1;

import B0.c;
import U.C0090o;
import U.C0091p;
import U.G;
import X.r;
import X.s;
import java.util.Objects;
import p000a.a;
import p104z0.AbstractC0392b;
import p104z0.C0393c;
import p104z0.F;
import p104z0.q;

/* JADX INFO: renamed from: g1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0209b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f5416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f5417c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5419f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public F f5420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5421i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5422j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5423k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f5424l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0091p f5425m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f5426o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0209b(String str) {
        this(0, 0, null, str);
        this.f5415a = 0;
    }

    @Override // p028g1.h
    public final void a() {
        switch (this.f5415a) {
            case 0:
                this.f5421i = 0;
                this.f5422j = 0;
                this.f5423k = false;
                this.f5426o = -9223372036854775807L;
                break;
            default:
                this.f5421i = 0;
                this.f5422j = 0;
                this.f5423k = false;
                this.f5426o = -9223372036854775807L;
                break;
        }
    }

    @Override // p028g1.h
    public final void e(s sVar) {
        switch (this.f5415a) {
            case 0:
                this.f5420h.getClass();
                while (sVar.a() > 0) {
                    int i4 = this.f5421i;
                    s sVar2 = this.f5417c;
                    if (i4 == 0) {
                        while (sVar.a() > 0) {
                            if (this.f5423k) {
                                int iZ = sVar.z();
                                if (iZ == 119) {
                                    this.f5423k = false;
                                    this.f5421i = 1;
                                    byte[] bArr = sVar2.f2798a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.f5422j = 2;
                                }
                                this.f5423k = iZ == 11;
                            } else {
                                this.f5423k = sVar.z() == 11;
                            }
                            break;
                        }
                    } else if (i4 == 1) {
                        byte[] bArr2 = sVar2.f2798a;
                        int iMin = Math.min(sVar.a(), 128 - this.f5422j);
                        sVar.k(bArr2, this.f5422j, iMin);
                        int i5 = this.f5422j + iMin;
                        this.f5422j = i5;
                        if (i5 == 128) {
                            r rVar = this.f5416b;
                            rVar.q(0);
                            C0393c c0393cQ = AbstractC0392b.q(rVar);
                            int i6 = c0393cQ.f9316f;
                            int i7 = c0393cQ.f9313b;
                            int i8 = c0393cQ.f9314c;
                            String str = c0393cQ.f9312a;
                            C0091p c0091p = this.f5425m;
                            if (c0091p == null || i8 != c0091p.f2245F || i7 != c0091p.f2246G || !Objects.equals(str, c0091p.n)) {
                                C0090o c0090o = new C0090o();
                                c0090o.f2220a = this.g;
                                c0090o.f2229l = G.n(this.f5419f);
                                c0090o.f2230m = G.n(str);
                                c0090o.f2211E = i8;
                                c0090o.f2212F = i7;
                                c0090o.d = this.d;
                                c0090o.f2224f = this.f5418e;
                                c0090o.f2226i = i6;
                                if ("audio/ac3".equals(str)) {
                                    c0090o.f2225h = i6;
                                }
                                C0091p c0091p2 = new C0091p(c0090o);
                                this.f5425m = c0091p2;
                                this.f5420h.a(c0091p2);
                            }
                            this.n = c0393cQ.d;
                            this.f5424l = (((long) c0393cQ.f9315e) * 1000000) / ((long) this.f5425m.f2246G);
                            sVar2.M(0);
                            this.f5420h.e(128, sVar2);
                            this.f5421i = 2;
                        }
                    } else if (i4 == 2) {
                        int iMin2 = Math.min(sVar.a(), this.n - this.f5422j);
                        this.f5420h.e(iMin2, sVar);
                        int i9 = this.f5422j + iMin2;
                        this.f5422j = i9;
                        if (i9 == this.n) {
                            a.u(this.f5426o != -9223372036854775807L);
                            this.f5420h.g(this.f5426o, 1, this.n, 0, null);
                            this.f5426o += this.f5424l;
                            this.f5421i = 0;
                        }
                    }
                }
                break;
            default:
                this.f5420h.getClass();
                while (sVar.a() > 0) {
                    int i10 = this.f5421i;
                    s sVar3 = this.f5417c;
                    if (i10 == 0) {
                        while (sVar.a() > 0) {
                            if (this.f5423k) {
                                int iZ2 = sVar.z();
                                this.f5423k = iZ2 == 172;
                                if (iZ2 == 64 || iZ2 == 65) {
                                    boolean z4 = iZ2 == 65;
                                    this.f5421i = 1;
                                    byte[] bArr3 = sVar3.f2798a;
                                    bArr3[0] = -84;
                                    bArr3[1] = (byte) (z4 ? 65 : 64);
                                    this.f5422j = 2;
                                }
                            } else {
                                this.f5423k = sVar.z() == 172;
                            }
                            break;
                        }
                    } else if (i10 == 1) {
                        byte[] bArr4 = sVar3.f2798a;
                        int iMin3 = Math.min(sVar.a(), 16 - this.f5422j);
                        sVar.k(bArr4, this.f5422j, iMin3);
                        int i11 = this.f5422j + iMin3;
                        this.f5422j = i11;
                        if (i11 == 16) {
                            r rVar2 = this.f5416b;
                            rVar2.q(0);
                            c cVarR = AbstractC0392b.r(rVar2);
                            int i12 = cVarR.f110a;
                            C0091p c0091p3 = this.f5425m;
                            if (c0091p3 == null || 2 != c0091p3.f2245F || i12 != c0091p3.f2246G || !"audio/ac4".equals(c0091p3.n)) {
                                C0090o c0090o2 = new C0090o();
                                c0090o2.f2220a = this.g;
                                c0090o2.f2229l = G.n(this.f5419f);
                                c0090o2.f2230m = G.n("audio/ac4");
                                c0090o2.f2211E = 2;
                                c0090o2.f2212F = i12;
                                c0090o2.d = this.d;
                                c0090o2.f2224f = this.f5418e;
                                C0091p c0091p4 = new C0091p(c0090o2);
                                this.f5425m = c0091p4;
                                this.f5420h.a(c0091p4);
                            }
                            this.n = cVarR.f111b;
                            this.f5424l = (((long) cVarR.f112c) * 1000000) / ((long) this.f5425m.f2246G);
                            sVar3.M(0);
                            this.f5420h.e(16, sVar3);
                            this.f5421i = 2;
                        }
                    } else if (i10 == 2) {
                        int iMin4 = Math.min(sVar.a(), this.n - this.f5422j);
                        this.f5420h.e(iMin4, sVar);
                        int i13 = this.f5422j + iMin4;
                        this.f5422j = i13;
                        if (i13 == this.n) {
                            a.u(this.f5426o != -9223372036854775807L);
                            this.f5420h.g(this.f5426o, 1, this.n, 0, null);
                            this.f5426o += this.f5424l;
                            this.f5421i = 0;
                        }
                    }
                }
                break;
        }
    }

    @Override // p028g1.h
    public final void f(boolean z4) {
        int i4 = this.f5415a;
    }

    @Override // p028g1.h
    public final void g(q qVar, E e5) {
        switch (this.f5415a) {
            case 0:
                e5.a();
                e5.c();
                this.g = (String) e5.f5411e;
                e5.c();
                this.f5420h = qVar.u(e5.f5410c, 1);
                break;
            default:
                e5.a();
                e5.c();
                this.g = (String) e5.f5411e;
                e5.c();
                this.f5420h = qVar.u(e5.f5410c, 1);
                break;
        }
    }

    @Override // p028g1.h
    public final void h(long j4, int i4) {
        switch (this.f5415a) {
            case 0:
                this.f5426o = j4;
                break;
            default:
                this.f5426o = j4;
                break;
        }
    }

    public C0209b(int i4, int i5, String str, String str2) {
        this.f5415a = i5;
        switch (i5) {
            case 1:
                r rVar = new r(new byte[16], 16);
                this.f5416b = rVar;
                this.f5417c = new s(rVar.d);
                this.f5421i = 0;
                this.f5422j = 0;
                this.f5423k = false;
                this.f5426o = -9223372036854775807L;
                this.d = str;
                this.f5418e = i4;
                this.f5419f = str2;
                break;
            default:
                r rVar2 = new r(new byte[128], 128);
                this.f5416b = rVar2;
                this.f5417c = new s(rVar2.d);
                this.f5421i = 0;
                this.f5426o = -9223372036854775807L;
                this.d = str;
                this.f5418e = i4;
                this.f5419f = str2;
                break;
        }
    }

    private final void b(boolean z4) {
    }

    private final void c(boolean z4) {
    }
}
