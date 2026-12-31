package p028g1;

import B.k;
import B0.b;
import E0.c;
import U.C0093s;
import U.H;
import V.i;
import W0.j;
import X.E;
import X.s;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p000a.a;
import p104z0.l;
import p104z0.o;
import p104z0.p;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class C implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f5391c;
    public final s d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseIntArray f5392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f5393f;
    public final j g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SparseArray f5394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SparseBooleanArray f5395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SparseBooleanArray f5396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final w f5397k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c f5398l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public q f5399m;
    public int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5400o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5401p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5402q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public F f5403r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5404s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5405t;

    public C(int i4, int i5, j jVar, E e5, k kVar) {
        this.f5393f = kVar;
        this.f5389a = i4;
        this.f5390b = i5;
        this.g = jVar;
        if (i4 == 1 || i4 == 2) {
            this.f5391c = Collections.singletonList(e5);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f5391c = arrayList;
            arrayList.add(e5);
        }
        this.d = new s(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f5395i = sparseBooleanArray;
        this.f5396j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.f5394h = sparseArray;
        this.f5392e = new SparseIntArray();
        this.f5397k = new w(1);
        this.f5399m = q.f9365i;
        this.f5405t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i6 = 0; i6 < size; i6++) {
            sparseArray.put(sparseArray2.keyAt(i6), (F) sparseArray2.valueAt(i6));
        }
        sparseArray.put(0, new A(new p017d2.j(this)));
        this.f5403r = null;
    }

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        c cVar;
        long j6;
        SparseArray sparseArray = this.f5394h;
        List list = this.f5391c;
        a.u(this.f5389a != 2);
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            E e5 = (E) list.get(i4);
            synchronized (e5) {
                j6 = e5.f2728b;
            }
            boolean z4 = j6 == -9223372036854775807L;
            if (!z4) {
                long jD = e5.d();
                z4 = (jD == -9223372036854775807L || jD == 0 || jD == j5) ? false : true;
            }
            if (z4) {
                e5.f(j5);
            }
        }
        if (j5 != 0 && (cVar = this.f5398l) != null) {
            cVar.d(j5);
        }
        this.d.J(0);
        this.f5392e.clear();
        for (int i5 = 0; i5 < sparseArray.size(); i5++) {
            ((F) sparseArray.valueAt(i5)).a();
        }
        this.f5404s = 0;
    }

    @Override // p104z0.o
    public final boolean c(p pVar) throws EOFException, InterruptedIOException {
        byte[] bArr = this.d.f2798a;
        l lVar = (l) pVar;
        lVar.y(bArr, 0, 940, false);
        for (int i4 = 0; i4 < 188; i4++) {
            int i5 = 0;
            while (true) {
                if (i5 >= 5) {
                    lVar.w(i4, false);
                    return true;
                }
                if (bArr[(i5 * 188) + i4] != 71) {
                    break;
                }
                i5++;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.util.SparseArray] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.util.SparseBooleanArray] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [g1.F] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [int] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) throws H {
        p pVar2;
        ?? r4;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z4;
        long length = pVar.getLength();
        int i8 = this.f5389a;
        boolean z5 = i8 == 2;
        if (this.f5400o) {
            long j4 = -9223372036854775807L;
            w wVar = this.f5397k;
            if (length != -1 && !z5 && !wVar.d) {
                int i9 = this.f5405t;
                E e5 = wVar.f5635b;
                s sVar = wVar.f5636c;
                if (i9 <= 0) {
                    wVar.a(pVar);
                    return 0;
                }
                if (wVar.f5638f) {
                    if (wVar.f5639h == -9223372036854775807L) {
                        wVar.a(pVar);
                        return 0;
                    }
                    if (wVar.f5637e) {
                        long j5 = wVar.g;
                        if (j5 == -9223372036854775807L) {
                            wVar.a(pVar);
                            return 0;
                        }
                        wVar.f5640i = e5.c(wVar.f5639h) - e5.b(j5);
                        wVar.a(pVar);
                        return 0;
                    }
                    int iMin = (int) Math.min(112800, pVar.getLength());
                    long j6 = 0;
                    if (pVar.getPosition() != j6) {
                        c0093s.f2278a = j6;
                        return 1;
                    }
                    sVar.J(iMin);
                    pVar.p();
                    pVar.D(sVar.f2798a, 0, iMin);
                    int i10 = sVar.f2800c;
                    for (int i11 = sVar.f2799b; i11 < i10; i11++) {
                        if (sVar.f2798a[i11] == 71) {
                            long jZ = i.z(sVar, i11, i9);
                            if (jZ != -9223372036854775807L) {
                                j4 = jZ;
                                break;
                            }
                        }
                    }
                    wVar.g = j4;
                    wVar.f5637e = true;
                    return 0;
                }
                long length2 = pVar.getLength();
                int iMin2 = (int) Math.min(112800, length2);
                long j7 = length2 - ((long) iMin2);
                if (pVar.getPosition() != j7) {
                    c0093s.f2278a = j7;
                    return 1;
                }
                sVar.J(iMin2);
                pVar.p();
                pVar.D(sVar.f2798a, 0, iMin2);
                int i12 = sVar.f2799b;
                int i13 = sVar.f2800c;
                for (int i14 = i13 - 188; i14 >= i12; i14--) {
                    byte[] bArr = sVar.f2798a;
                    int i15 = 0;
                    for (int i16 = -4; i16 <= 4; i16++) {
                        int i17 = (i16 * 188) + i14;
                        if (i17 >= i12 && i17 < i13 && bArr[i17] == 71) {
                            i15++;
                            if (i15 == 5) {
                                long jZ2 = i.z(sVar, i14, i9);
                                if (jZ2 == -9223372036854775807L) {
                                    break;
                                }
                                j4 = jZ2;
                                break;
                            }
                        } else {
                            i15 = 0;
                        }
                    }
                }
                wVar.f5639h = j4;
                wVar.f5638f = true;
                return 0;
            }
            if (this.f5401p) {
                i4 = 1;
                z4 = false;
                i5 = i8;
            } else {
                this.f5401p = true;
                long j8 = wVar.f5640i;
                if (j8 != -9223372036854775807L) {
                    E e6 = wVar.f5635b;
                    int i18 = this.f5405t;
                    p054n1.k kVar = new p054n1.k();
                    p011c0.k kVar2 = new p011c0.k();
                    kVar2.f4441k = i18;
                    kVar2.f4442l = e6;
                    kVar2.f4443m = new s();
                    i4 = 1;
                    z4 = false;
                    i5 = i8;
                    c cVar = new c(kVar, kVar2, j8, 1 + j8, 0L, length, 188L, 940);
                    this.f5398l = cVar;
                    this.f5399m.o(cVar.f330a);
                } else {
                    i4 = 1;
                    z4 = false;
                    i5 = i8;
                    this.f5399m.o(new b(j8));
                }
            }
            if (this.f5402q) {
                this.f5402q = z4;
                a(0L, 0L);
                if (pVar.getPosition() != 0) {
                    c0093s.f2278a = 0L;
                    return i4;
                }
            }
            c cVar2 = this.f5398l;
            if (cVar2 != null && cVar2.f332c != null) {
                return cVar2.b(pVar, c0093s);
            }
            pVar2 = pVar;
            r4 = z4;
        } else {
            pVar2 = pVar;
            r4 = 0;
            i4 = 1;
            i5 = i8;
        }
        s sVar2 = this.d;
        byte[] bArr2 = sVar2.f2798a;
        if (9400 - sVar2.f2799b < 188) {
            int iA = sVar2.a();
            if (iA > 0) {
                System.arraycopy(bArr2, sVar2.f2799b, bArr2, r4, iA);
            }
            sVar2.K(bArr2, iA);
        }
        while (true) {
            int iA2 = sVar2.a();
            ?? r7 = this.f5394h;
            if (iA2 >= 188) {
                int i19 = sVar2.f2799b;
                int i20 = sVar2.f2800c;
                byte[] bArr3 = sVar2.f2798a;
                int i21 = i19;
                while (i21 < i20 && bArr3[i21] != 71) {
                    i21++;
                }
                sVar2.M(i21);
                int i22 = i21 + 188;
                if (i22 > i20) {
                    int i23 = (i21 - i19) + this.f5404s;
                    this.f5404s = i23;
                    i6 = i5;
                    i7 = 2;
                    if (i6 == 2 && i23 > 376) {
                        throw H.a(null, "Cannot find sync byte. Most likely not a Transport Stream.");
                    }
                } else {
                    i6 = i5;
                    i7 = 2;
                    this.f5404s = r4;
                }
                int i24 = sVar2.f2800c;
                if (i22 > i24) {
                    return r4;
                }
                int iM = sVar2.m();
                if ((8388608 & iM) != 0) {
                    sVar2.M(i22);
                    return r4;
                }
                ?? r9 = (4194304 & iM) != 0 ? 1 : r4;
                int i25 = (2096896 & iM) >> 8;
                ?? r11 = (iM & 32) != 0 ? 1 : r4;
                ?? r8 = (iM & 16) != 0 ? (F) r7.get(i25) : 0;
                if (r8 == 0) {
                    sVar2.M(i22);
                    return r4;
                }
                if (i6 != i7) {
                    int i26 = iM & 15;
                    SparseIntArray sparseIntArray = this.f5392e;
                    int i27 = sparseIntArray.get(i25, i26 - 1);
                    sparseIntArray.put(i25, i26);
                    if (i27 == i26) {
                        sVar2.M(i22);
                        return r4;
                    }
                    if (i26 != ((i27 + 1) & 15)) {
                        r8.a();
                    }
                }
                if (r11 != 0) {
                    int iZ = sVar2.z();
                    r9 = (r9 == true ? 1 : 0) | ((sVar2.z() & 64) != 0 ? i7 : r4);
                    sVar2.N(iZ - 1);
                }
                boolean z6 = this.f5400o;
                if (i6 == i7 || z6 || !this.f5396j.get(i25, r4)) {
                    sVar2.L(i22);
                    r8.c(r9, sVar2);
                    sVar2.L(i24);
                }
                if (i6 != i7 && !z6 && this.f5400o && length != -1) {
                    this.f5402q = true;
                }
                sVar2.M(i22);
                return r4;
            }
            int i28 = sVar2.f2800c;
            int i29 = pVar2.read(bArr2, i28, 9400 - i28);
            if (i29 == -1) {
                for (?? r5 = r4; r5 < r7.size(); r5++) {
                    F f3 = (F) r7.valueAt(r5);
                    if (f3 instanceof v) {
                        v vVar = (v) f3;
                        ?? r6 = (!z5 || vVar.e()) ? i4 : r4;
                        if (vVar.f5626c == 3 && vVar.f5631j == -1 && ((!z5 || !(vVar.f5624a instanceof j)) && r6 != 0)) {
                            vVar.c(i4, new s());
                        }
                    }
                    i4 = 1;
                }
                return -1;
            }
            sVar2.L(i28 + i29);
            i4 = 1;
        }
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        if ((this.f5390b & 1) == 0) {
            qVar = new V.b(qVar, this.g);
        }
        this.f5399m = qVar;
    }

    @Override // p104z0.o
    public final void release() {
    }
}
