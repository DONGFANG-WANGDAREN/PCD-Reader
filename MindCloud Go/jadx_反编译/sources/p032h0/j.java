package p032h0;

import U.C0091p;
import U.U;
import X.AbstractC0126a;
import X.G;
import Z.g;
import Z.h;
import Z.k;
import Z.z;
import android.net.Uri;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p011c0.m;
import p030g3.n;
import p035i0.c;
import p035i0.i;
import p035i0.l;
import p072r0.C0315b;
import p086u0.r;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f5792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f5793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f5794c;
    public final n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri[] f5795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0091p[] f5796f;
    public final c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final U f5797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f5798i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final m f5800k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5801l;
    public C0315b n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Uri f5803o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Uri f5804p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5805q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public r f5806r;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final n f5799j = new n(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f5802m = G.f2731b;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f5807s = -9223372036854775807L;

    public j(c cVar, c cVar2, Uri[] uriArr, C0091p[] c0091pArr, n nVar, z zVar, n nVar2, List list, m mVar) {
        this.f5792a = cVar;
        this.g = cVar2;
        this.f5795e = uriArr;
        this.f5796f = c0091pArr;
        this.d = nVar2;
        this.f5798i = list;
        this.f5800k = mVar;
        h hVarB = ((g) nVar.f5707l).b();
        this.f5793b = hVarB;
        if (zVar != null) {
            hVarB.r(zVar);
        }
        this.f5794c = ((g) nVar.f5707l).b();
        this.f5797h = new U("", c0091pArr);
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < uriArr.length; i4++) {
            if ((c0091pArr[i4].f2259f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i4));
            }
        }
        U u = this.f5797h;
        int[] iArrO = p095w1.g.o(arrayList);
        h hVar = new h(u, iArrO);
        hVar.g = hVar.r(u.d[iArrO[0]]);
        this.f5806r = hVar;
    }

    public static i d(l lVar, long j4, int i4) {
        long j5 = lVar.f6108k;
        I i5 = lVar.f6115s;
        int i6 = (int) (j4 - j5);
        I i7 = lVar.f6114r;
        if (i6 == i7.size()) {
            if (i4 == -1) {
                i4 = 0;
            }
            if (i4 < i5.size()) {
                return new i((p035i0.j) i5.get(i4), j4, i4);
            }
            return null;
        }
        i iVar = (i) i7.get(i6);
        if (i4 == -1) {
            return new i(iVar, j4, -1);
        }
        if (i4 < iVar.f6089w.size()) {
            return new i((p035i0.j) iVar.f6089w.get(i4), j4, i4);
        }
        int i8 = i6 + 1;
        if (i8 < i7.size()) {
            return new i((p035i0.j) i7.get(i8), j4 + 1, -1);
        }
        if (i5.isEmpty()) {
            return null;
        }
        return new i((p035i0.j) i5.get(0), j4 + 1, 0);
    }

    public final p077s0.n[] a(k kVar, long j4) {
        List listUnmodifiableList;
        j jVar = this;
        k kVar2 = kVar;
        int iA = kVar2 == null ? -1 : jVar.f5797h.a(kVar2.n);
        int length = jVar.f5806r.length();
        p077s0.n[] nVarArr = new p077s0.n[length];
        boolean z4 = false;
        int i4 = 0;
        while (i4 < length) {
            int iE = jVar.f5806r.e(i4);
            Uri uri = jVar.f5795e[iE];
            c cVar = jVar.g;
            if (cVar.c(uri)) {
                l lVarA = cVar.a(z4, uri);
                lVarA.getClass();
                long j5 = lVarA.f6105h - cVar.x;
                Pair pairC = jVar.c(kVar2, iE != iA ? true : z4, lVarA, j5, j4);
                long jLongValue = ((Long) pairC.first).longValue();
                int iIntValue = ((Integer) pairC.second).intValue();
                long j6 = lVarA.f6108k;
                I i5 = lVarA.f6115s;
                I i6 = lVarA.f6114r;
                int i7 = (int) (jLongValue - j6);
                if (i7 < 0 || i6.size() < i7) {
                    p091v2.G g = I.f8912l;
                    listUnmodifiableList = a0.f8942o;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i7 < i6.size()) {
                        if (iIntValue != -1) {
                            i iVar = (i) i6.get(i7);
                            if (iIntValue == 0) {
                                arrayList.add(iVar);
                            } else if (iIntValue < iVar.f6089w.size()) {
                                I i8 = iVar.f6089w;
                                arrayList.addAll(i8.subList(iIntValue, i8.size()));
                            }
                            i7++;
                        }
                        arrayList.addAll(i6.subList(i7, i6.size()));
                        iIntValue = 0;
                    }
                    if (lVarA.n != -9223372036854775807L) {
                        if (iIntValue == -1) {
                            iIntValue = 0;
                        }
                        if (iIntValue < i5.size()) {
                            arrayList.addAll(i5.subList(iIntValue, i5.size()));
                        }
                    }
                    listUnmodifiableList = Collections.unmodifiableList(arrayList);
                }
                nVarArr[i4] = new g(listUnmodifiableList, j5);
            } else {
                nVarArr[i4] = p077s0.n.g;
            }
            i4++;
            jVar = this;
            kVar2 = kVar;
            z4 = false;
        }
        return nVarArr;
    }

    public final int b(k kVar) {
        int i4 = kVar.y;
        if (i4 == -1) {
            return 1;
        }
        l lVarA = this.g.a(false, this.f5795e[this.f5797h.a(kVar.n)]);
        lVarA.getClass();
        I i5 = lVarA.f6114r;
        int i6 = (int) (kVar.f8468t - lVarA.f6108k);
        if (i6 < 0) {
            return 1;
        }
        I i7 = i6 < i5.size() ? ((i) i5.get(i6)).f6089w : lVarA.f6115s;
        if (i4 >= i7.size()) {
            return 2;
        }
        p035i0.g gVar = (p035i0.g) i7.get(i4);
        if (gVar.f6084w) {
            return 0;
        }
        return Objects.equals(Uri.parse(AbstractC0126a.p(lVarA.f6134a, gVar.f6090k)), kVar.f8428l.f3229a) ? 1 : 2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ac  */
    public final Pair c(k kVar, boolean z4, l lVar, long j4, long j5) {
        I i4;
        int i5 = -1;
        boolean z5 = true;
        if (kVar != null) {
            long jA = kVar.f8468t;
            int i6 = kVar.y;
            if (!z4) {
                if (!kVar.f5825R) {
                    return new Pair(Long.valueOf(jA), Integer.valueOf(i6));
                }
                if (i6 == -1) {
                    jA = kVar.a();
                }
                return new Pair(Long.valueOf(jA), Integer.valueOf(i6 != -1 ? i6 + 1 : -1));
            }
        }
        long j6 = lVar.u;
        long j7 = lVar.f6108k;
        I i7 = lVar.f6115s;
        I i8 = lVar.f6114r;
        long j8 = j4 + j6;
        long j9 = (kVar == null || this.f5805q) ? j5 : kVar.f8432q;
        if (!lVar.f6111o && j9 >= j8) {
            return new Pair(Long.valueOf(j7 + ((long) i8.size())), -1);
        }
        long j10 = j9 - j4;
        Long lValueOf = Long.valueOf(j10);
        c cVar = this.g;
        if (cVar.f6045w && kVar != null) {
            z5 = false;
        }
        int iD = G.d(i8, lValueOf, z5);
        long j11 = ((long) iD) + j7;
        if (!cVar.f6045w) {
            return new Pair(Long.valueOf(j11), -1);
        }
        if (iD >= 0) {
            if (i8.isEmpty()) {
                i4 = i7;
            } else {
                i iVar = (i) i8.get(iD);
                if (j10 < iVar.f6093o + iVar.f6092m) {
                    i4 = iVar.f6089w;
                } else {
                    i4 = i7;
                }
            }
            for (int i9 = 0; i9 < i4.size(); i9++) {
                p035i0.g gVar = (p035i0.g) i4.get(i9);
                if (j10 < gVar.f6093o + gVar.f6092m) {
                    if (!gVar.f6083v) {
                        break;
                    }
                    j11 += (i4 != i7 || i8.isEmpty()) ? 0L : 1L;
                    i5 = i9;
                    break;
                }
            }
        }
        return new Pair(Long.valueOf(j11), Integer.valueOf(i5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e e(Uri uri, int i4, boolean z4) {
        if (uri == null) {
            return null;
        }
        n nVar = this.f5799j;
        byte[] bArr = (byte[]) ((d) nVar.f5707l).remove(uri);
        if (bArr != null) {
            return null;
        }
        k kVar = new k(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        C0091p c0091p = this.f5796f[i4];
        int iL = this.f5806r.l();
        Object objO = this.f5806r.o();
        byte[] bArr2 = this.f5802m;
        e eVar = new e(this.f5794c, kVar, 3, c0091p, iL, objO, -9223372036854775807L, -9223372036854775807L);
        if (bArr2 == null) {
            bArr2 = G.f2731b;
        }
        eVar.f5783t = bArr2;
        return eVar;
    }
}
