package B0;

import U.C0090o;
import U.C0091p;
import U.C0093s;
import U.H;
import X.AbstractC0126a;
import X.G;
import X.s;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import p054n1.k;
import p104z0.F;
import p104z0.o;
import p104z0.p;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class d implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f115c;
    public final L1.g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q f117f;
    public e g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g[] f119i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f120j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g f121k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f122l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f123m;
    public long n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f124o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f125p;

    public d(int i4, L1.g gVar) {
        this.d = gVar;
        this.f115c = (i4 & 1) == 0;
        this.f113a = new s(12);
        this.f114b = new c();
        this.f117f = new k();
        this.f119i = new g[0];
        this.f123m = -1L;
        this.n = -1L;
        this.f122l = -1;
        this.f118h = -9223372036854775807L;
    }

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        this.f120j = -1L;
        this.f121k = null;
        for (g gVar : this.f119i) {
            if (gVar.f142k == 0) {
                gVar.f140i = 0;
            } else {
                gVar.f140i = gVar.n[G.f(gVar.f144m, j4, true)];
            }
        }
        if (j4 != 0) {
            this.f116e = 6;
        } else if (this.f119i.length == 0) {
            this.f116e = 0;
        } else {
            this.f116e = 3;
        }
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        s sVar = this.f113a;
        pVar.D(sVar.f2798a, 0, 12);
        sVar.M(0);
        if (sVar.o() != 1179011410) {
            return false;
        }
        sVar.N(4);
        return sVar.o() == 541677121;
    }

    /* JADX WARN: Code duplicated, block: B:178:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x0107  */
    /* JADX WARN: Code duplicated, block: B:67:0x0110  */
    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) throws H {
        boolean z4;
        int i4;
        g gVar;
        long j4;
        int i5;
        g gVar2;
        int i6 = 0;
        if (this.f120j != -1) {
            long position = pVar.getPosition();
            long j5 = this.f120j;
            if (j5 < position || j5 > 262144 + position) {
                c0093s.f2278a = j5;
                z4 = true;
            } else {
                pVar.q((int) (j5 - position));
                z4 = false;
            }
        } else {
            z4 = false;
        }
        this.f120j = -1L;
        if (z4) {
            return 1;
        }
        int i7 = this.f116e;
        int i8 = 4;
        g gVar3 = null;
        c cVar = this.f114b;
        int i9 = 2;
        s sVar = this.f113a;
        switch (i7) {
            case 0:
                if (!c(pVar)) {
                    throw H.a(null, "AVI Header List not found");
                }
                pVar.q(12);
                this.f116e = 1;
                return 0;
            case 1:
                pVar.readFully(sVar.f2798a, 0, 12);
                sVar.M(0);
                cVar.getClass();
                cVar.f110a = sVar.o();
                cVar.f111b = sVar.o();
                cVar.f112c = 0;
                if (cVar.f110a != 1414744396) {
                    throw H.a(null, "LIST expected, found: " + cVar.f110a);
                }
                int iO = sVar.o();
                cVar.f112c = iO;
                if (iO == 1819436136) {
                    this.f122l = cVar.f111b;
                    this.f116e = 2;
                    return 0;
                }
                throw H.a(null, "hdrl expected, found: " + cVar.f112c);
            case 2:
                int i10 = this.f122l - 4;
                s sVar2 = new s(i10);
                pVar.readFully(sVar2.f2798a, 0, i10);
                h hVarB = h.b(1819436136, sVar2);
                int i11 = hVarB.f146b;
                if (i11 != 1819436136) {
                    throw H.a(null, "Unexpected header list type " + i11);
                }
                e eVar = (e) hVarB.a(e.class);
                if (eVar == null) {
                    throw H.a(null, "AviHeader not found");
                }
                this.g = eVar;
                this.f118h = ((long) eVar.f128c) * ((long) eVar.f126a);
                ArrayList arrayList = new ArrayList();
                p091v2.G gListIterator = hVarB.f145a.listIterator(0);
                int i12 = 0;
                while (gListIterator.hasNext()) {
                    a aVar = (a) gListIterator.next();
                    if (aVar.getType() == 1819440243) {
                        h hVar = (h) aVar;
                        int i13 = i12 + 1;
                        f fVar = (f) hVar.a(f.class);
                        i iVar = (i) hVar.a(i.class);
                        if (fVar == null) {
                            AbstractC0126a.s("AviExtractor", "Missing Stream Header");
                        } else {
                            if (iVar == null) {
                                AbstractC0126a.s("AviExtractor", "Missing Stream Format");
                            } else {
                                long j6 = fVar.d;
                                long j7 = ((long) fVar.f130b) * 1000000;
                                i4 = i13;
                                long j8 = fVar.f131c;
                                String str = G.f2730a;
                                long jU = G.U(j6, j7, j8, RoundingMode.DOWN);
                                C0091p c0091p = iVar.f147a;
                                C0090o c0090oA = c0091p.a();
                                c0090oA.f2220a = Integer.toString(i12);
                                int i14 = fVar.f132e;
                                if (i14 != 0) {
                                    c0090oA.n = i14;
                                }
                                j jVar = (j) hVar.a(j.class);
                                if (jVar != null) {
                                    c0090oA.f2221b = jVar.f148a;
                                }
                                int iH = U.G.h(c0091p.n);
                                if (iH == 1 || iH == i9) {
                                    F fU = this.f117f.u(i12, iH);
                                    fU.a(new C0091p(c0090oA));
                                    fU.f(jU);
                                    this.f118h = Math.max(this.f118h, jU);
                                    gVar = new g(i12, fVar, fU);
                                } else {
                                    gVar = null;
                                }
                            }
                            if (gVar != null) {
                                arrayList.add(gVar);
                            }
                            i12 = i4;
                        }
                        i4 = i13;
                        gVar = null;
                        if (gVar != null) {
                            arrayList.add(gVar);
                        }
                        i12 = i4;
                    }
                    i6 = 0;
                    i9 = 2;
                }
                int i15 = i6;
                this.f119i = (g[]) arrayList.toArray(new g[i15]);
                this.f117f.f();
                this.f116e = 3;
                return i15;
            case 3:
                if (this.f123m != -1) {
                    long position2 = pVar.getPosition();
                    long j9 = this.f123m;
                    if (position2 != j9) {
                        this.f120j = j9;
                        return 0;
                    }
                }
                pVar.D(sVar.f2798a, 0, 12);
                pVar.p();
                sVar.M(0);
                cVar.getClass();
                cVar.f110a = sVar.o();
                cVar.f111b = sVar.o();
                cVar.f112c = 0;
                int iO2 = sVar.o();
                int i16 = cVar.f110a;
                if (i16 == 1179011410) {
                    pVar.q(12);
                    return 0;
                }
                if (i16 != 1414744396 || iO2 != 1769369453) {
                    this.f120j = pVar.getPosition() + ((long) cVar.f111b) + 8;
                    return 0;
                }
                long position3 = pVar.getPosition();
                this.f123m = position3;
                this.n = position3 + ((long) cVar.f111b) + 8;
                if (!this.f125p) {
                    e eVar2 = this.g;
                    eVar2.getClass();
                    if ((eVar2.f127b & 16) == 16) {
                        this.f116e = 4;
                        this.f120j = this.n;
                        return 0;
                    }
                    this.f117f.o(new b(this.f118h));
                    this.f125p = true;
                }
                this.f120j = pVar.getPosition() + 12;
                this.f116e = 6;
                return 0;
            case 4:
                pVar.readFully(sVar.f2798a, 0, 8);
                sVar.M(0);
                int iO3 = sVar.o();
                int iO4 = sVar.o();
                if (iO3 != 829973609) {
                    this.f120j = pVar.getPosition() + ((long) iO4);
                    return 0;
                }
                this.f116e = 5;
                this.f124o = iO4;
                return 0;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                s sVar3 = new s(this.f124o);
                pVar.readFully(sVar3.f2798a, 0, this.f124o);
                if (sVar3.a() < 16) {
                    j4 = 0;
                } else {
                    int i17 = sVar3.f2799b;
                    sVar3.N(8);
                    long jO = sVar3.o();
                    long j10 = this.f123m;
                    j4 = jO > j10 ? 0L : j10 + 8;
                    sVar3.M(i17);
                }
                while (sVar3.a() >= 16) {
                    int iO5 = sVar3.o();
                    int iO6 = sVar3.o();
                    long jO2 = ((long) sVar3.o()) + j4;
                    sVar3.N(i8);
                    g[] gVarArr = this.f119i;
                    int length = gVarArr.length;
                    int i18 = 0;
                    while (true) {
                        if (i18 < length) {
                            gVar2 = gVarArr[i18];
                            if (gVar2.f136c != iO5 && gVar2.d != iO5) {
                                i18++;
                            }
                        } else {
                            gVar2 = null;
                        }
                    }
                    if (gVar2 != null) {
                        boolean z5 = (iO6 & 16) == 16;
                        if (gVar2.f143l == -1) {
                            gVar2.f143l = jO2;
                        }
                        if (z5) {
                            if (gVar2.f142k == gVar2.n.length) {
                                long[] jArr = gVar2.f144m;
                                gVar2.f144m = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                int[] iArr = gVar2.n;
                                gVar2.n = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                            }
                            long[] jArr2 = gVar2.f144m;
                            int i19 = gVar2.f142k;
                            jArr2[i19] = jO2;
                            gVar2.n[i19] = gVar2.f141j;
                            gVar2.f142k = i19 + 1;
                        }
                        gVar2.f141j++;
                    }
                    i8 = 4;
                }
                for (g gVar4 : this.f119i) {
                    gVar4.f144m = Arrays.copyOf(gVar4.f144m, gVar4.f142k);
                    gVar4.n = Arrays.copyOf(gVar4.n, gVar4.f142k);
                    if ((gVar4.f136c & 1651965952) == 1651965952 && gVar4.f134a.f133f != 0 && (i5 = gVar4.f142k) > 0) {
                        gVar4.f138f = i5;
                    }
                }
                this.f125p = true;
                if (this.f119i.length == 0) {
                    this.f117f.o(new b(this.f118h));
                } else {
                    this.f117f.o(new b(this, this.f118h, 0));
                }
                this.f116e = 6;
                this.f120j = this.f123m;
                return 0;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                if (pVar.getPosition() >= this.n) {
                    return -1;
                }
                g gVar5 = this.f121k;
                if (gVar5 != null) {
                    int i20 = gVar5.f139h;
                    int iB = i20 - gVar5.f135b.b(pVar, i20, false);
                    gVar5.f139h = iB;
                    boolean z6 = iB == 0;
                    if (z6) {
                        if (gVar5.g > 0) {
                            F f3 = gVar5.f135b;
                            int i21 = gVar5.f140i;
                            f3.g((gVar5.f137e * ((long) i21)) / ((long) gVar5.f138f), Arrays.binarySearch(gVar5.n, i21) >= 0 ? 1 : 0, gVar5.g, 0, null);
                        }
                        gVar5.f140i++;
                    }
                    if (z6) {
                        this.f121k = null;
                    }
                    return 0;
                }
                if ((pVar.getPosition() & 1) == 1) {
                    pVar.q(1);
                }
                pVar.D(sVar.f2798a, 0, 12);
                sVar.M(0);
                int iO7 = sVar.o();
                if (iO7 == 1414744396) {
                    sVar.M(8);
                    pVar.q(sVar.o() == 1769369453 ? 12 : 8);
                    pVar.p();
                    return 0;
                }
                int iO8 = sVar.o();
                if (iO7 == 1263424842) {
                    this.f120j = pVar.getPosition() + ((long) iO8) + 8;
                    return 0;
                }
                pVar.q(8);
                pVar.p();
                for (g gVar6 : this.f119i) {
                    if (gVar6.f136c == iO7 || gVar6.d == iO7) {
                        gVar3 = gVar6;
                        if (gVar3 == null) {
                            this.f120j = pVar.getPosition() + ((long) iO8);
                            return 0;
                        }
                        gVar3.g = iO8;
                        gVar3.f139h = iO8;
                        this.f121k = gVar3;
                        return 0;
                    }
                }
                if (gVar3 == null) {
                    this.f120j = pVar.getPosition() + ((long) iO8);
                    return 0;
                }
                gVar3.g = iO8;
                gVar3.f139h = iO8;
                this.f121k = gVar3;
                return 0;
            default:
                throw new AssertionError();
        }
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        this.f116e = 0;
        if (this.f115c) {
            qVar = new V.b(qVar, this.d);
        }
        this.f117f = qVar;
        this.f120j = -1L;
    }

    @Override // p104z0.o
    public final void release() {
    }
}
