package p028g1;

import A2.j;
import U.C0082g;
import U.C0090o;
import U.G;
import X.AbstractC0129d;
import X.C0128c;
import X.r;
import X.s;
import Y.o;
import Y.q;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import p006b0.I;
import p104z0.F;

/* JADX INFO: loaded from: classes.dex */
public final class p implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f5544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5546c;
    public long g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f5550i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public F f5551j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public o f5552k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5553l;
    public boolean n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f5549h = new boolean[3];
    public final I d = new I(7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I f5547e = new I(8);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final I f5548f = new I(6);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f5554m = -9223372036854775807L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final s f5555o = new s();

    public p(B b5, boolean z4, boolean z5) {
        this.f5544a = b5;
        this.f5545b = z4;
        this.f5546c = z5;
    }

    @Override // p028g1.h
    public final void a() {
        this.g = 0L;
        this.n = false;
        this.f5554m = -9223372036854775807L;
        q.a(this.f5549h);
        this.d.d();
        this.f5547e.d();
        this.f5548f.d();
        this.f5544a.d.c(0);
        o oVar = this.f5552k;
        if (oVar != null) {
            oVar.f5536k = false;
            oVar.f5539o = false;
            n nVar = oVar.n;
            nVar.f5516b = false;
            nVar.f5515a = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01df  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:75:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:94:0x023b  */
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
    public final void b(int i4, int i5, long j4, long j5) {
        long j6;
        int i6;
        long j7;
        long j8;
        boolean z4;
        boolean z5;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z6;
        C0128c c0128c = this.f5544a.d;
        if (!this.f5553l || this.f5552k.f5530c) {
            I i11 = this.d;
            i11.b(i5);
            I i12 = this.f5547e;
            i12.b(i5);
            if (this.f5553l) {
                if (i11.f4015c) {
                    Y.p pVarK = q.k((byte[]) i11.f4016e, 3, i11.d);
                    c0128c.h(pVarK.f3074s);
                    this.f5552k.d.append(pVarK.d, pVarK);
                    i11.d();
                } else if (i12.f4015c) {
                    r rVar = new r((byte[]) i12.f4016e, 4, i12.d);
                    int iM = rVar.m();
                    int iM2 = rVar.m();
                    rVar.s();
                    this.f5552k.f5531e.append(iM, new o(iM, iM2, rVar.h()));
                    i12.d();
                }
            } else if (i11.f4015c && i12.f4015c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf((byte[]) i11.f4016e, i11.d));
                arrayList.add(Arrays.copyOf((byte[]) i12.f4016e, i12.d));
                Y.p pVarK2 = q.k((byte[]) i11.f4016e, 3, i11.d);
                int i13 = pVarK2.f3074s;
                r rVar2 = new r((byte[]) i12.f4016e, 4, i12.d);
                int iM3 = rVar2.m();
                int iM4 = rVar2.m();
                rVar2.s();
                o oVar = new o(iM3, iM4, rVar2.h());
                String strA = AbstractC0129d.a(pVarK2.f3059a, pVarK2.f3060b, pVarK2.f3061c);
                F f3 = this.f5551j;
                C0090o c0090o = new C0090o();
                c0090o.f2220a = this.f5550i;
                c0090o.f2229l = G.n("video/mp2t");
                c0090o.f2230m = G.n("video/avc");
                c0090o.f2227j = strA;
                c0090o.f2236t = pVarK2.f3062e;
                c0090o.u = pVarK2.f3063f;
                c0090o.f2209C = new C0082g(pVarK2.f3071p, pVarK2.f3072q, pVarK2.f3073r, null, pVarK2.f3064h + 8, pVarK2.f3065i + 8);
                c0090o.f2239z = pVarK2.g;
                c0090o.f2232p = arrayList;
                c0090o.f2231o = i13;
                j.p(c0090o, f3);
                this.f5553l = true;
                c0128c.h(i13);
                this.f5552k.d.append(pVarK2.d, pVarK2);
                this.f5552k.f5531e.append(iM3, oVar);
                i11.d();
                i12.d();
            }
        }
        I i14 = this.f5548f;
        if (i14.b(i5)) {
            int iN = q.n((byte[]) i14.f4016e, i14.d);
            byte[] bArr = (byte[]) i14.f4016e;
            s sVar = this.f5555o;
            sVar.K(bArr, iN);
            sVar.M(4);
            c0128c.a(j5, sVar);
        }
        o oVar2 = this.f5552k;
        boolean z7 = this.f5553l;
        if (oVar2.f5534i == 9) {
            if (z7 && oVar2.f5539o) {
                j6 = oVar2.f5535j;
                i6 = i4 + ((int) (j4 - j6));
                j7 = oVar2.f5541q;
                if (j7 != -9223372036854775807L) {
                    j8 = oVar2.f5540p;
                    if (j6 != j8) {
                        oVar2.f5528a.g(j7, oVar2.f5542r ? 1 : 0, (int) (j6 - j8), i6, null);
                    }
                }
            }
            oVar2.f5540p = oVar2.f5535j;
            oVar2.f5541q = oVar2.f5537l;
            oVar2.f5542r = false;
            oVar2.f5539o = true;
        } else if (oVar2.f5530c) {
            n nVar = oVar2.n;
            n nVar2 = oVar2.f5538m;
            if (nVar.f5515a) {
                if (nVar2.f5515a) {
                    Y.p pVar = nVar.f5517c;
                    pVar.getClass();
                    Y.p pVar2 = nVar2.f5517c;
                    pVar2.getClass();
                    int i15 = pVar2.f3069m;
                    if (nVar.f5519f != nVar2.f5519f || nVar.g != nVar2.g || nVar.f5520h != nVar2.f5520h || ((nVar.f5521i && nVar2.f5521i && nVar.f5522j != nVar2.f5522j) || (((i8 = nVar.d) != (i9 = nVar2.d) && (i8 == 0 || i9 == 0)) || (((i10 = pVar.f3069m) == 0 && i15 == 0 && (nVar.f5525m != nVar2.f5525m || nVar.n != nVar2.n)) || ((i10 == 1 && i15 == 1 && (nVar.f5526o != nVar2.f5526o || nVar.f5527p != nVar2.f5527p)) || (z6 = nVar.f5523k) != nVar2.f5523k || (z6 && nVar.f5524l != nVar2.f5524l)))))) {
                        if (z7) {
                            j6 = oVar2.f5535j;
                            i6 = i4 + ((int) (j4 - j6));
                            j7 = oVar2.f5541q;
                            if (j7 != -9223372036854775807L) {
                                j8 = oVar2.f5540p;
                                if (j6 != j8) {
                                    oVar2.f5528a.g(j7, oVar2.f5542r ? 1 : 0, (int) (j6 - j8), i6, null);
                                }
                            }
                        }
                        oVar2.f5540p = oVar2.f5535j;
                        oVar2.f5541q = oVar2.f5537l;
                        oVar2.f5542r = false;
                        oVar2.f5539o = true;
                    }
                } else {
                    if (z7) {
                        j6 = oVar2.f5535j;
                        i6 = i4 + ((int) (j4 - j6));
                        j7 = oVar2.f5541q;
                        if (j7 != -9223372036854775807L) {
                            j8 = oVar2.f5540p;
                            if (j6 != j8) {
                                oVar2.f5528a.g(j7, oVar2.f5542r ? 1 : 0, (int) (j6 - j8), i6, null);
                            }
                        }
                    }
                    oVar2.f5540p = oVar2.f5535j;
                    oVar2.f5541q = oVar2.f5537l;
                    oVar2.f5542r = false;
                    oVar2.f5539o = true;
                }
            }
        }
        if (oVar2.f5529b) {
            n nVar3 = oVar2.n;
            z4 = nVar3.f5516b && ((i7 = nVar3.f5518e) == 7 || i7 == 2);
        } else {
            z4 = oVar2.f5543s;
        }
        boolean z8 = oVar2.f5542r;
        int i16 = oVar2.f5534i;
        if (i16 == 5) {
            z5 = true;
        } else if (z4) {
            z5 = true;
            if (i16 != 1) {
                z5 = false;
            }
        } else {
            z5 = false;
        }
        boolean z9 = z8 | z5;
        oVar2.f5542r = z9;
        oVar2.f5534i = 24;
        if (z9) {
            this.n = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0102  */
    /* JADX WARN: Code duplicated, block: B:59:0x0104  */
    /* JADX WARN: Code duplicated, block: B:61:0x0107  */
    /* JADX WARN: Code duplicated, block: B:64:0x010e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0113  */
    /* JADX WARN: Code duplicated, block: B:68:0x0118  */
    /* JADX WARN: Code duplicated, block: B:71:0x011f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0135  */
    /* JADX WARN: Code duplicated, block: B:81:0x0137  */
    public final void c(byte[] bArr, int i4, int i5) {
        boolean zH;
        boolean zH2;
        boolean z4;
        boolean z5;
        int iM;
        int i6;
        int iN;
        int iN2;
        int i7;
        int iN3;
        if (!this.f5553l || this.f5552k.f5530c) {
            this.d.a(bArr, i4, i5);
            this.f5547e.a(bArr, i4, i5);
        }
        this.f5548f.a(bArr, i4, i5);
        o oVar = this.f5552k;
        SparseArray sparseArray = oVar.f5531e;
        r rVar = oVar.f5532f;
        if (oVar.f5536k) {
            int i8 = i5 - i4;
            byte[] bArr2 = oVar.g;
            int length = bArr2.length;
            int i9 = oVar.f5533h + i8;
            if (length < i9) {
                oVar.g = Arrays.copyOf(bArr2, i9 * 2);
            }
            System.arraycopy(bArr, i4, oVar.g, oVar.f5533h, i8);
            int i10 = oVar.f5533h + i8;
            oVar.f5533h = i10;
            rVar.d = oVar.g;
            rVar.f2794c = 0;
            rVar.f2793b = i10;
            rVar.f2795e = 0;
            rVar.a();
            if (rVar.d(8)) {
                rVar.s();
                int i11 = rVar.i(2);
                rVar.t(5);
                if (rVar.e()) {
                    rVar.m();
                    if (rVar.e()) {
                        int iM2 = rVar.m();
                        if (!oVar.f5530c) {
                            oVar.f5536k = false;
                            n nVar = oVar.n;
                            nVar.f5518e = iM2;
                            nVar.f5516b = true;
                            return;
                        }
                        if (rVar.e()) {
                            int iM3 = rVar.m();
                            if (sparseArray.indexOfKey(iM3) < 0) {
                                oVar.f5536k = false;
                                return;
                            }
                            o oVar2 = (o) sparseArray.get(iM3);
                            SparseArray sparseArray2 = oVar.d;
                            int i12 = oVar2.f3057a;
                            boolean z6 = oVar2.f3058b;
                            Y.p pVar = (Y.p) sparseArray2.get(i12);
                            boolean z7 = pVar.f3066j;
                            int i13 = pVar.n;
                            int i14 = pVar.f3068l;
                            if (z7) {
                                if (!rVar.d(2)) {
                                    return;
                                } else {
                                    rVar.t(2);
                                }
                            }
                            if (rVar.d(i14)) {
                                int i15 = rVar.i(i14);
                                if (!pVar.f3067k) {
                                    if (rVar.d(1)) {
                                        zH = rVar.h();
                                        if (!zH) {
                                            zH2 = false;
                                        } else {
                                            if (!rVar.d(1)) {
                                                return;
                                            }
                                            zH2 = rVar.h();
                                            z4 = true;
                                        }
                                        if (oVar.f5534i == 5) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (z5) {
                                            iM = 0;
                                        } else if (!rVar.e()) {
                                            return;
                                        } else {
                                            iM = rVar.m();
                                        }
                                        i6 = pVar.f3069m;
                                        if (i6 == 0) {
                                            if (i6 == 1 || pVar.f3070o) {
                                                iN = 0;
                                                iN2 = 0;
                                                i7 = 0;
                                            } else {
                                                if (!rVar.e()) {
                                                    return;
                                                }
                                                iN3 = rVar.n();
                                                if (!z6 || zH) {
                                                    iN = 0;
                                                    iN2 = 0;
                                                } else {
                                                    if (!rVar.e()) {
                                                        return;
                                                    }
                                                    iN2 = rVar.n();
                                                    iN = 0;
                                                }
                                                i7 = 0;
                                            }
                                            n nVar2 = oVar.n;
                                            nVar2.f5517c = pVar;
                                            nVar2.d = i11;
                                            nVar2.f5518e = iM2;
                                            nVar2.f5519f = i15;
                                            nVar2.g = iM3;
                                            nVar2.f5520h = zH;
                                            nVar2.f5521i = z4;
                                            nVar2.f5522j = zH2;
                                            nVar2.f5523k = z5;
                                            nVar2.f5524l = iM;
                                            nVar2.f5525m = i7;
                                            nVar2.n = iN;
                                            nVar2.f5526o = iN3;
                                            nVar2.f5527p = iN2;
                                            nVar2.f5515a = true;
                                            nVar2.f5516b = true;
                                            oVar.f5536k = false;
                                        }
                                        if (!rVar.d(i13)) {
                                            return;
                                        }
                                        i7 = rVar.i(i13);
                                        if (z6 || zH) {
                                            iN = 0;
                                        } else if (!rVar.e()) {
                                            return;
                                        } else {
                                            iN = rVar.n();
                                        }
                                        iN2 = 0;
                                        iN3 = 0;
                                        n nVar3 = oVar.n;
                                        nVar3.f5517c = pVar;
                                        nVar3.d = i11;
                                        nVar3.f5518e = iM2;
                                        nVar3.f5519f = i15;
                                        nVar3.g = iM3;
                                        nVar3.f5520h = zH;
                                        nVar3.f5521i = z4;
                                        nVar3.f5522j = zH2;
                                        nVar3.f5523k = z5;
                                        nVar3.f5524l = iM;
                                        nVar3.f5525m = i7;
                                        nVar3.n = iN;
                                        nVar3.f5526o = iN3;
                                        nVar3.f5527p = iN2;
                                        nVar3.f5515a = true;
                                        nVar3.f5516b = true;
                                        oVar.f5536k = false;
                                    }
                                    return;
                                }
                                zH = false;
                                zH2 = false;
                                z4 = zH2;
                                if (oVar.f5534i == 5) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z5) {
                                    iM = 0;
                                } else if (!rVar.e()) {
                                    return;
                                } else {
                                    iM = rVar.m();
                                }
                                i6 = pVar.f3069m;
                                if (i6 == 0) {
                                    if (i6 == 1) {
                                    }
                                    iN = 0;
                                    iN2 = 0;
                                    i7 = 0;
                                } else {
                                    if (!rVar.d(i13)) {
                                        return;
                                    }
                                    i7 = rVar.i(i13);
                                    if (z6) {
                                        iN = 0;
                                    } else {
                                        iN = 0;
                                    }
                                    iN2 = 0;
                                }
                                iN3 = 0;
                                n nVar4 = oVar.n;
                                nVar4.f5517c = pVar;
                                nVar4.d = i11;
                                nVar4.f5518e = iM2;
                                nVar4.f5519f = i15;
                                nVar4.g = iM3;
                                nVar4.f5520h = zH;
                                nVar4.f5521i = z4;
                                nVar4.f5522j = zH2;
                                nVar4.f5523k = z5;
                                nVar4.f5524l = iM;
                                nVar4.f5525m = i7;
                                nVar4.n = iN;
                                nVar4.f5526o = iN3;
                                nVar4.f5527p = iN2;
                                nVar4.f5515a = true;
                                nVar4.f5516b = true;
                                oVar.f5536k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    public final void d(int i4, long j4, long j5) {
        if (!this.f5553l || this.f5552k.f5530c) {
            this.d.e(i4);
            this.f5547e.e(i4);
        }
        this.f5548f.e(i4);
        o oVar = this.f5552k;
        boolean z4 = this.n;
        oVar.f5534i = i4;
        oVar.f5537l = j5;
        oVar.f5535j = j4;
        oVar.f5543s = z4;
        if (!oVar.f5529b || i4 != 1) {
            if (!oVar.f5530c) {
                return;
            }
            if (i4 != 5 && i4 != 1 && i4 != 2) {
                return;
            }
        }
        n nVar = oVar.f5538m;
        oVar.f5538m = oVar.n;
        oVar.n = nVar;
        nVar.f5516b = false;
        nVar.f5515a = false;
        oVar.f5533h = 0;
        oVar.f5536k = true;
    }

    @Override // p028g1.h
    public final void e(s sVar) {
        int i4;
        this.f5551j.getClass();
        String str = X.G.f2730a;
        int i5 = sVar.f2799b;
        int i6 = sVar.f2800c;
        byte[] bArr = sVar.f2798a;
        this.g += (long) sVar.a();
        this.f5551j.e(sVar.a(), sVar);
        while (true) {
            int iB = q.b(bArr, i5, i6, this.f5549h);
            if (iB == i6) {
                c(bArr, i5, i6);
                return;
            }
            int i7 = bArr[iB + 3] & 31;
            if (iB <= 0 || bArr[iB - 1] != 0) {
                i4 = 3;
            } else {
                iB--;
                i4 = 4;
            }
            int i8 = iB - i5;
            if (i8 > 0) {
                c(bArr, i5, iB);
            }
            int i9 = i6 - iB;
            long j4 = this.g - ((long) i9);
            b(i9, i8 < 0 ? -i8 : 0, j4, this.f5554m);
            d(i7, j4, this.f5554m);
            i5 = iB + i4;
        }
    }

    @Override // p028g1.h
    public final void f(boolean z4) {
        this.f5551j.getClass();
        String str = X.G.f2730a;
        if (z4) {
            this.f5544a.d.c(0);
            b(0, 0, this.g, this.f5554m);
            d(9, this.g, this.f5554m);
            b(0, 0, this.g, this.f5554m);
        }
    }

    @Override // p028g1.h
    public final void g(p104z0.q qVar, E e5) {
        e5.a();
        e5.c();
        this.f5550i = (String) e5.f5411e;
        e5.c();
        F fU = qVar.u(e5.f5410c, 2);
        this.f5551j = fU;
        this.f5552k = new o(fU, this.f5545b, this.f5546c);
        this.f5544a.b(qVar, e5);
    }

    @Override // p028g1.h
    public final void h(long j4, int i4) {
        this.f5554m = j4;
        this.n |= (i4 & 2) != 0;
    }
}
