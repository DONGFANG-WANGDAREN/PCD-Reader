package F0;

import A2.j;
import U.C0090o;
import U.C0093s;
import U.G;
import U.H;
import X.r;
import X.s;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p104z0.AbstractC0392b;
import p104z0.C0391a;
import p104z0.C0395e;
import p104z0.F;
import p104z0.l;
import p104z0.n;
import p104z0.o;
import p104z0.p;
import p104z0.q;
import p104z0.w;

/* JADX INFO: loaded from: classes.dex */
public final class b implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f366a = new s(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f367b = new s(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f368c = new s(11);
    public final s d = new s();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q f370f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f372i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f373j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f374k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f375l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f376m;
    public boolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f377o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public f f378p;

    public b() {
        c cVar = new c(new n());
        cVar.f379c = -9223372036854775807L;
        cVar.d = new long[0];
        cVar.f380e = new long[0];
        this.f369e = cVar;
        this.g = 1;
    }

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        if (j4 == 0) {
            this.g = 1;
            this.f371h = false;
        } else {
            this.g = 3;
        }
        this.f373j = 0;
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        s sVar = this.f366a;
        l lVar = (l) pVar;
        lVar.y(sVar.f2798a, 0, 3, false);
        sVar.M(0);
        if (sVar.C() == 4607062) {
            lVar.y(sVar.f2798a, 0, 2, false);
            sVar.M(0);
            if ((sVar.G() & 250) == 0) {
                lVar.y(sVar.f2798a, 0, 4, false);
                sVar.M(0);
                int iM = sVar.m();
                lVar.f9355p = 0;
                lVar.a(iM, false);
                lVar.y(sVar.f2798a, 0, 4, false);
                sVar.M(0);
                if (sVar.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:102:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:145:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:146:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:184:0x03bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x017b  */
    /* JADX WARN: Code duplicated, block: B:61:0x017f  */
    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) throws H {
        long j4;
        long j5;
        int i4;
        int i5;
        long j6;
        boolean z4;
        boolean z5;
        long j7;
        boolean z6;
        this.f370f.getClass();
        while (true) {
            int i6 = this.g;
            if (i6 == 1) {
                s sVar = this.f367b;
                if (!pVar.h(sVar.f2798a, 0, 9, true)) {
                    return -1;
                }
                sVar.M(0);
                sVar.N(4);
                int iZ = sVar.z();
                boolean z7 = (iZ & 4) != 0;
                boolean z8 = (iZ & 1) != 0;
                if (z7 && this.f377o == null) {
                    this.f377o = new a(this.f370f.u(8, 1));
                }
                if (z8 && this.f378p == null) {
                    this.f378p = new f(this.f370f.u(9, 2));
                }
                this.f370f.f();
                this.f373j = sVar.m() - 5;
                this.g = 2;
            } else if (i6 == 2) {
                pVar.q(this.f373j);
                this.f373j = 0;
                this.g = 3;
            } else if (i6 == 3) {
                s sVar2 = this.f368c;
                if (!pVar.h(sVar2.f2798a, 0, 11, true)) {
                    return -1;
                }
                sVar2.M(0);
                this.f374k = sVar2.z();
                this.f375l = sVar2.C();
                this.f376m = sVar2.C();
                this.f376m = (((long) (sVar2.z() << 24)) | this.f376m) * 1000;
                sVar2.N(3);
                this.g = 4;
            } else {
                if (i6 != 4) {
                    throw new IllegalStateException();
                }
                boolean z9 = this.f371h;
                c cVar = this.f369e;
                if (z9) {
                    j4 = this.f372i + this.f376m;
                } else {
                    if (cVar.f379c == -9223372036854775807L) {
                        j5 = 0;
                    } else {
                        j4 = this.f376m;
                    }
                    i4 = this.f374k;
                    if (i4 == 8 || this.f377o == null) {
                        i5 = 0;
                        if (i4 == 9 || this.f378p == null) {
                            j6 = -9223372036854775807L;
                            if (i4 == 18 || this.n) {
                                pVar.q(this.f375l);
                                z4 = false;
                                z5 = false;
                            } else {
                                s sVarF = f(pVar);
                                cVar.getClass();
                                cVar.getClass();
                                if (sVarF.z() == 2 && "onMetaData".equals(c.l(sVarF)) && sVarF.a() != 0 && sVarF.z() == 8) {
                                    HashMap mapK = c.k(sVarF);
                                    Object obj = mapK.get("duration");
                                    double d = 1000000.0d;
                                    if (obj instanceof Double) {
                                        double dDoubleValue = ((Double) obj).doubleValue();
                                        if (dDoubleValue > 0.0d) {
                                            cVar.f379c = (long) (dDoubleValue * 1000000.0d);
                                        }
                                    }
                                    Object obj2 = mapK.get("keyframes");
                                    if (obj2 instanceof Map) {
                                        Map map = (Map) obj2;
                                        Object obj3 = map.get("filepositions");
                                        Object obj4 = map.get("times");
                                        if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                            List list = (List) obj3;
                                            List list2 = (List) obj4;
                                            int size = list2.size();
                                            cVar.d = new long[size];
                                            cVar.f380e = new long[size];
                                            int i7 = 0;
                                            while (i7 < size) {
                                                Object obj5 = list.get(i7);
                                                Object obj6 = list2.get(i7);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    cVar.d = new long[0];
                                                    cVar.f380e = new long[0];
                                                    break;
                                                }
                                                double d5 = d;
                                                cVar.d[i7] = (long) (((Double) obj6).doubleValue() * d5);
                                                cVar.f380e[i7] = ((Double) obj5).longValue();
                                                i7++;
                                                d = d5;
                                            }
                                        }
                                    }
                                }
                                long j8 = cVar.f379c;
                                if (j8 != -9223372036854775807L) {
                                    this.f370f.o(new w(j8, cVar.f380e, cVar.d));
                                    this.n = true;
                                }
                            }
                        } else {
                            if (!this.n) {
                                this.f370f.o(new B0.b(-9223372036854775807L));
                                this.n = true;
                            }
                            f fVar = this.f378p;
                            s sVarF2 = f(pVar);
                            fVar.getClass();
                            int iZ2 = sVarF2.z();
                            int i8 = (iZ2 >> 4) & 15;
                            int i9 = iZ2 & 15;
                            if (i9 != 7) {
                                throw new d(j.i(i9, "Video format not supported: "), 0);
                            }
                            fVar.f385h = i8;
                            if (i8 != 5) {
                                s sVar3 = fVar.f382c;
                                F f3 = (F) fVar.f381b;
                                s sVar4 = fVar.d;
                                int iZ3 = sVarF2.z();
                                sVarF2.f(3);
                                byte[] bArr = sVarF2.f2798a;
                                j6 = -9223372036854775807L;
                                int i10 = sVarF2.f2799b;
                                int i11 = i10 + 1;
                                sVarF2.f2799b = i11;
                                int i12 = ((bArr[i10] & 255) << 24) >> 8;
                                int i13 = i10 + 2;
                                sVarF2.f2799b = i13;
                                int i14 = ((bArr[i11] & 255) << 8) | i12;
                                sVarF2.f2799b = i10 + 3;
                                long j9 = (((long) ((bArr[i13] & 255) | i14)) * 1000) + j5;
                                boolean z10 = false;
                                if (iZ3 == 0 && !fVar.f384f) {
                                    byte[] bArr2 = new byte[sVarF2.a()];
                                    s sVar5 = new s(bArr2);
                                    sVarF2.k(bArr2, 0, sVarF2.a());
                                    C0395e c0395eA = C0395e.a(sVar5);
                                    fVar.f383e = c0395eA.f9323b;
                                    C0090o c0090o = new C0090o();
                                    c0090o.f2229l = G.n("video/x-flv");
                                    c0090o.f2230m = G.n("video/avc");
                                    c0090o.f2227j = c0395eA.f9331l;
                                    c0090o.f2236t = c0395eA.f9324c;
                                    c0090o.u = c0395eA.d;
                                    c0090o.f2239z = c0395eA.f9330k;
                                    c0090o.f2232p = c0395eA.f9322a;
                                    j.p(c0090o, f3);
                                    fVar.f384f = true;
                                } else if (iZ3 == 1 && fVar.f384f) {
                                    int i15 = fVar.f385h == 1 ? 1 : 0;
                                    if (fVar.g || i15 != 0) {
                                        byte[] bArr3 = sVar4.f2798a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i16 = 4 - fVar.f383e;
                                        int i17 = 0;
                                        while (sVarF2.a() > 0) {
                                            sVarF2.k(sVar4.f2798a, i16, fVar.f383e);
                                            sVar4.M(0);
                                            int iD = sVar4.D();
                                            sVar3.M(0);
                                            f3.e(4, sVar3);
                                            f3.e(iD, sVarF2);
                                            i17 = i17 + 4 + iD;
                                        }
                                        ((F) fVar.f381b).g(j9, i15, i17, 0, null);
                                        fVar.g = true;
                                        z10 = true;
                                    }
                                }
                                if (z10) {
                                    z4 = true;
                                }
                                z5 = true;
                            } else {
                                j6 = -9223372036854775807L;
                            }
                        }
                        z4 = false;
                        z5 = true;
                    } else {
                        if (!this.n) {
                            this.f370f.o(new B0.b(-9223372036854775807L));
                            this.n = true;
                        }
                        a aVar = this.f377o;
                        s sVarF3 = f(pVar);
                        F f5 = (F) aVar.f381b;
                        if (aVar.f364c) {
                            i5 = 0;
                            sVarF3.N(1);
                        } else {
                            int iZ4 = sVarF3.z();
                            int i18 = (iZ4 >> 4) & 15;
                            aVar.f365e = i18;
                            i5 = 0;
                            if (i18 == 2) {
                                int i19 = a.f363f[(iZ4 >> 2) & 3];
                                C0090o c0090o2 = new C0090o();
                                c0090o2.f2229l = G.n("video/x-flv");
                                c0090o2.f2230m = G.n("audio/mpeg");
                                c0090o2.f2211E = 1;
                                c0090o2.f2212F = i19;
                                j.p(c0090o2, f5);
                                aVar.d = true;
                            } else if (i18 == 7 || i18 == 8) {
                                String str = i18 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
                                C0090o c0090o3 = new C0090o();
                                c0090o3.f2229l = G.n("video/x-flv");
                                c0090o3.f2230m = G.n(str);
                                c0090o3.f2211E = 1;
                                c0090o3.f2212F = 8000;
                                j.p(c0090o3, f5);
                                aVar.d = true;
                            } else if (i18 != 10) {
                                throw new d("Audio format not supported: " + aVar.f365e, 0);
                            }
                            aVar.f364c = true;
                        }
                        F f6 = (F) aVar.f381b;
                        if (aVar.f365e == 2) {
                            int iA = sVarF3.a();
                            f6.e(iA, sVarF3);
                            ((F) aVar.f381b).g(j5, 1, iA, 0, null);
                        } else {
                            int iZ5 = sVarF3.z();
                            z6 = false;
                            if (iZ5 == 0 && !aVar.d) {
                                int iA2 = sVarF3.a();
                                byte[] bArr4 = new byte[iA2];
                                sVarF3.k(bArr4, 0, iA2);
                                C0391a c0391aS = AbstractC0392b.s(new r(bArr4, iA2), false);
                                C0090o c0090o4 = new C0090o();
                                c0090o4.f2229l = G.n("video/x-flv");
                                c0090o4.f2230m = G.n("audio/mp4a-latm");
                                c0090o4.f2227j = c0391aS.f9290a;
                                c0090o4.f2211E = c0391aS.f9292c;
                                c0090o4.f2212F = c0391aS.f9291b;
                                c0090o4.f2232p = Collections.singletonList(bArr4);
                                j.p(c0090o4, f6);
                                aVar.d = true;
                            } else if (aVar.f365e != 10 || iZ5 == 1) {
                                int iA3 = sVarF3.a();
                                f6.e(iA3, sVarF3);
                                ((F) aVar.f381b).g(j5, 1, iA3, 0, null);
                            }
                            z5 = true;
                            j6 = -9223372036854775807L;
                            z4 = z6;
                        }
                        z6 = true;
                        z5 = true;
                        j6 = -9223372036854775807L;
                        z4 = z6;
                    }
                    if (!this.f371h && z4) {
                        this.f371h = true;
                        if (cVar.f379c == j6) {
                            j7 = -this.f376m;
                        } else {
                            j7 = 0;
                        }
                        this.f372i = j7;
                    }
                    this.f373j = 4;
                    this.g = 2;
                    if (z5) {
                        return i5;
                    }
                }
                j5 = j4;
                i4 = this.f374k;
                if (i4 == 8) {
                    i5 = 0;
                    if (i4 == 9) {
                        j6 = -9223372036854775807L;
                        if (i4 == 18) {
                        }
                        pVar.q(this.f375l);
                        z4 = false;
                        z5 = false;
                    } else {
                        j6 = -9223372036854775807L;
                        if (i4 == 18) {
                        }
                        pVar.q(this.f375l);
                        z4 = false;
                        z5 = false;
                    }
                } else {
                    i5 = 0;
                    if (i4 == 9) {
                        j6 = -9223372036854775807L;
                        if (i4 == 18) {
                        }
                        pVar.q(this.f375l);
                        z4 = false;
                        z5 = false;
                    } else {
                        j6 = -9223372036854775807L;
                        if (i4 == 18) {
                        }
                        pVar.q(this.f375l);
                        z4 = false;
                        z5 = false;
                    }
                }
                if (!this.f371h) {
                    this.f371h = true;
                    if (cVar.f379c == j6) {
                        j7 = -this.f376m;
                    } else {
                        j7 = 0;
                    }
                    this.f372i = j7;
                }
                this.f373j = 4;
                this.g = 2;
                if (z5) {
                    return i5;
                }
            }
        }
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        this.f370f = qVar;
    }

    public final s f(p pVar) {
        int i4 = this.f375l;
        s sVar = this.d;
        byte[] bArr = sVar.f2798a;
        if (i4 > bArr.length) {
            sVar.K(new byte[Math.max(bArr.length * 2, i4)], 0);
        } else {
            sVar.M(0);
        }
        sVar.L(this.f375l);
        pVar.readFully(sVar.f2798a, 0, this.f375l);
        return sVar;
    }

    @Override // p104z0.o
    public final void release() {
    }
}
