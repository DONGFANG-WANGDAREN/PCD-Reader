package S;

import X.E;
import X.G;
import X.r;
import X.s;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p006b0.f0;
import p028g1.C;
import p028g1.D;
import p028g1.F;
import p028g1.z;
import p104z0.q;
import u1.n;

/* JADX INFO: loaded from: classes.dex */
public final class i implements z {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1742k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f1743l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f1744m;
    public Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f1745o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f1746p;

    public i() {
        this.f1742k = 0;
        this.f1744m = new ArrayList();
        final int i4 = 0;
        this.f1745o = new j(0);
        new ArrayList();
        new p008b2.g();
        this.f1746p = new AtomicInteger();
        Collections.synchronizedMap(new HashMap());
        Collections.synchronizedMap(new HashMap());
        Collections.synchronizedMap(new HashMap());
        new ArrayList();
        new CopyOnWriteArrayList();
        new CopyOnWriteArrayList();
        new D.a(this) { // from class: S.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f1740b;

            {
                this.f1740b = this;
            }

            @Override // D.a
            public final void accept(Object obj) {
                switch (i4) {
                    case 0:
                        this.f1740b.a(false);
                        break;
                    default:
                        if (((Integer) obj).intValue() == 80) {
                            this.f1740b.d(false);
                        }
                        break;
                }
            }
        };
        final int i5 = 1;
        new D.a(this) { // from class: S.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f1740b;

            {
                this.f1740b = this;
            }

            @Override // D.a
            public final void accept(Object obj) {
                switch (i5) {
                    case 0:
                        this.f1740b.a(false);
                        break;
                    default:
                        if (((Integer) obj).intValue() == 80) {
                            this.f1740b.d(false);
                        }
                        break;
                }
            }
        };
        final int i6 = 0;
        new D.a(this) { // from class: S.f
            @Override // D.a
            public final void accept(Object obj) {
                switch (i6) {
                    case 0:
                        if (obj != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    default:
                        if (obj != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                }
            }
        };
        final int i7 = 1;
        new D.a(this) { // from class: S.f
            @Override // D.a
            public final void accept(Object obj) {
                switch (i7) {
                    case 0:
                        if (obj != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    default:
                        if (obj != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                }
            }
        };
        this.f1743l = -1;
        new ArrayDeque();
        new B.b(3, this);
    }

    public static boolean h(int i4) {
        return Log.isLoggable("FragmentManager", i4);
    }

    public static boolean i(d dVar) {
        return dVar == null || dVar.n;
    }

    public void a(boolean z4) {
        for (d dVar : ((j) this.f1745o).f()) {
            if (dVar != null && z4) {
                dVar.f1730m.a(true);
            }
        }
    }

    public boolean c() {
        if (this.f1743l < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z4 = false;
        for (d dVar : ((j) this.f1745o).f()) {
            if (dVar != null && i(dVar) && dVar.f1730m.c()) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(dVar);
                z4 = true;
            }
        }
        if (((ArrayList) this.n) != null) {
            for (int i4 = 0; i4 < ((ArrayList) this.n).size(); i4++) {
                d dVar2 = (d) ((ArrayList) this.n).get(i4);
                if (arrayList == null || !arrayList.contains(dVar2)) {
                    dVar2.getClass();
                }
            }
        }
        this.n = arrayList;
        return z4;
    }

    public void d(boolean z4) {
        for (d dVar : ((j) this.f1745o).f()) {
            if (dVar != null && z4) {
                dVar.f1730m.d(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0141  */
    @Override // p028g1.z
    public void e(s sVar) {
        E e5;
        E e6;
        SparseArray sparseArray;
        int i4;
        r rVar;
        char c5;
        SparseArray sparseArray2 = (SparseArray) this.n;
        SparseIntArray sparseIntArray = (SparseIntArray) this.f1745o;
        r rVar2 = (r) this.f1744m;
        C c6 = (C) this.f1746p;
        SparseArray sparseArray3 = c6.f5394h;
        SparseBooleanArray sparseBooleanArray = c6.f5395i;
        B.k kVar = c6.f5393f;
        List list = c6.f5391c;
        int i5 = c6.f5389a;
        if (sVar.z() == 2) {
            if (i5 == 1 || i5 == 2 || c6.n == 1) {
                e5 = (E) list.get(0);
            } else {
                e5 = new E(((E) list.get(0)).d());
                list.add(e5);
            }
            if ((sVar.z() & 128) != 0) {
                sVar.N(1);
                int iG = sVar.G();
                sVar.N(3);
                sVar.k(rVar2.d, 0, 2);
                rVar2.q(0);
                rVar2.t(3);
                c6.f5405t = rVar2.i(13);
                sVar.k(rVar2.d, 0, 2);
                rVar2.q(0);
                rVar2.t(4);
                sVar.N(rVar2.i(12));
                if (i5 == 2 && c6.f5403r == null) {
                    F fA = kVar.a(21, new f0(21, null, 0, null, G.f2731b));
                    c6.f5403r = fA;
                    if (fA != null) {
                        fA.b(e5, c6.f5399m, new p028g1.E(iG, 21, 8192));
                    }
                }
                sparseArray2.clear();
                sparseIntArray.clear();
                int iA = sVar.a();
                while (iA > 0) {
                    sVar.k(rVar2.d, 0, 5);
                    rVar2.q(0);
                    int i6 = rVar2.i(8);
                    rVar2.t(3);
                    int i7 = rVar2.i(13);
                    rVar2.t(4);
                    int i8 = rVar2.i(12);
                    int i9 = sVar.f2799b;
                    int i10 = i9 + i8;
                    int i11 = -1;
                    String strTrim = null;
                    ArrayList arrayList = null;
                    int iZ = 0;
                    int i12 = iA;
                    while (true) {
                        if (sVar.f2799b >= i10) {
                            rVar = rVar2;
                            break;
                        }
                        int iZ2 = sVar.z();
                        rVar = rVar2;
                        int iZ3 = sVar.f2799b + sVar.z();
                        if (iZ3 > i10) {
                            break;
                        }
                        SparseArray sparseArray4 = sparseArray3;
                        if (iZ2 == 5) {
                            long jB = sVar.B();
                            if (jB == 1094921523) {
                                i11 = 129;
                            } else if (jB == 1161904947) {
                                i11 = 135;
                            } else if (jB == 1094921524) {
                                i11 = 172;
                            } else if (jB == 1212503619) {
                                i11 = 36;
                            }
                        } else if (iZ2 == 106) {
                            iZ3 = iZ3;
                            i11 = 129;
                        } else if (iZ2 == 122) {
                            i11 = 135;
                            iZ3 = iZ3;
                        } else if (iZ2 == 127) {
                            int iZ4 = sVar.z();
                            if (iZ4 == 21) {
                                i11 = 172;
                            } else if (iZ4 == 14) {
                                i11 = 136;
                            } else if (iZ4 == 33) {
                                i11 = 139;
                            }
                        } else if (iZ2 == 123) {
                            i11 = 138;
                        } else if (iZ2 == 10) {
                            strTrim = sVar.x(3, StandardCharsets.UTF_8).trim();
                            iZ = sVar.z();
                        } else if (iZ2 == 89) {
                            ArrayList arrayList2 = new ArrayList();
                            while (sVar.f2799b < iZ3) {
                                String strTrim2 = sVar.x(3, StandardCharsets.UTF_8).trim();
                                sVar.z();
                                E e7 = e5;
                                byte[] bArr = new byte[4];
                                sVar.k(bArr, 0, 4);
                                arrayList2.add(new D(bArr, strTrim2));
                                e5 = e7;
                                iZ3 = iZ3;
                                iG = iG;
                            }
                            iZ3 = iZ3;
                            iG = iG;
                            e5 = e5;
                            arrayList = arrayList2;
                            i11 = 89;
                        } else {
                            iZ3 = iZ3;
                            iG = iG;
                            e5 = e5;
                            if (iZ2 == 111) {
                                i11 = 257;
                            }
                        }
                        sVar.N(iZ3 - sVar.f2799b);
                        e5 = e5;
                        rVar2 = rVar;
                        sparseArray3 = sparseArray4;
                        iG = iG;
                    }
                    SparseArray sparseArray5 = sparseArray3;
                    int i13 = iG;
                    E e8 = e5;
                    sVar.M(i10);
                    f0 f0Var = new f0(i11, strTrim, iZ, arrayList, Arrays.copyOfRange(sVar.f2798a, i9, i10));
                    if (i6 == 6 || i6 == 5) {
                        i6 = i11;
                    }
                    int i14 = i12 - (i8 + 5);
                    int i15 = i5 == 2 ? i6 : i7;
                    if (sparseBooleanArray.get(i15)) {
                        c5 = 21;
                    } else {
                        c5 = 21;
                        F fA2 = (i5 == 2 && i6 == 21) ? c6.f5403r : kVar.a(i6, f0Var);
                        if (i5 != 2 || i7 < sparseIntArray.get(i15, 8192)) {
                            sparseIntArray.put(i15, i7);
                            sparseArray2.put(i15, fA2);
                        }
                    }
                    iA = i14;
                    e5 = e8;
                    rVar2 = rVar;
                    sparseArray3 = sparseArray5;
                    iG = i13;
                }
                SparseArray sparseArray6 = sparseArray3;
                int i16 = iG;
                E e9 = e5;
                int size = sparseIntArray.size();
                int i17 = 0;
                while (i17 < size) {
                    int iKeyAt = sparseIntArray.keyAt(i17);
                    int iValueAt = sparseIntArray.valueAt(i17);
                    sparseBooleanArray.put(iKeyAt, true);
                    c6.f5396j.put(iValueAt, true);
                    F f3 = (F) sparseArray2.valueAt(i17);
                    if (f3 != null) {
                        if (f3 != c6.f5403r) {
                            i4 = i16;
                            e6 = e9;
                            f3.b(e6, c6.f5399m, new p028g1.E(i4, iKeyAt, 8192));
                        } else {
                            e6 = e9;
                            i4 = i16;
                        }
                        sparseArray = sparseArray6;
                        sparseArray.put(iValueAt, f3);
                    } else {
                        e6 = e9;
                        sparseArray = sparseArray6;
                        i4 = i16;
                    }
                    i17++;
                    sparseArray6 = sparseArray;
                    i16 = i4;
                    e9 = e6;
                }
                SparseArray sparseArray7 = sparseArray6;
                if (i5 == 2) {
                    if (c6.f5400o) {
                        return;
                    }
                    c6.f5399m.f();
                    c6.n = 0;
                    c6.f5400o = true;
                    return;
                }
                sparseArray7.remove(this.f1743l);
                int i18 = i5 == 1 ? 0 : c6.n - 1;
                c6.n = i18;
                if (i18 == 0) {
                    c6.f5399m.f();
                    c6.f5400o = true;
                }
            }
        }
    }

    public boolean f() {
        if (this.f1743l < 1) {
            return false;
        }
        for (d dVar : ((j) this.f1745o).f()) {
            if (dVar != null && dVar.f1730m.f()) {
                return true;
            }
        }
        return false;
    }

    public boolean g() {
        boolean z4 = false;
        if (this.f1743l < 1) {
            return false;
        }
        for (d dVar : ((j) this.f1745o).f()) {
            if (dVar != null && i(dVar) && dVar.f1730m.g()) {
                z4 = true;
            }
        }
        return z4;
    }

    public String toString() {
        switch (this.f1742k) {
            case 0:
                StringBuilder sb = new StringBuilder(128);
                sb.append("FragmentManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                sb.append("null");
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public i(p004a3.e eVar, n nVar, byte[] bArr, Y.r[] rVarArr, int i4) {
        this.f1742k = 1;
        this.f1744m = eVar;
        this.n = nVar;
        this.f1745o = bArr;
        this.f1746p = rVarArr;
        this.f1743l = i4;
    }

    public i(C c5, int i4) {
        this.f1742k = 2;
        this.f1746p = c5;
        this.f1744m = new r(new byte[5], 5);
        this.n = new SparseArray();
        this.f1745o = new SparseIntArray();
        this.f1743l = i4;
    }

    @Override // p028g1.z
    public void b(E e5, q qVar, p028g1.E e6) {
    }
}
