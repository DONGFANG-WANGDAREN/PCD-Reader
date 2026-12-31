package p086u0;

import U.C0091p;
import U.U;
import X.AbstractC0126a;
import X.B;
import X.G;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import p077s0.m;
import p077s0.n;
import p091v2.F;
import p091v2.I;
import p091v2.r;
import v0.d;
import v0.g;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {
    public final d g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f8538h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f8539i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f8540j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8541k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f8542l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f8543m;
    public final float n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final I f8544o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final B f8545p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f8546q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f8547r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8548s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f8549t;
    public m u;

    public b(U u, int[] iArr, d dVar, long j4, long j5, long j6, I i4) {
        super(u, iArr);
        if (j6 < j4) {
            AbstractC0126a.s("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j6 = j4;
        }
        this.g = dVar;
        this.f8538h = j4 * 1000;
        this.f8539i = j5 * 1000;
        this.f8540j = j6 * 1000;
        this.f8541k = 1279;
        this.f8542l = 719;
        this.f8543m = 0.7f;
        this.n = 0.75f;
        this.f8544o = I.j(i4);
        this.f8545p = B.f2723a;
        this.f8546q = 1.0f;
        this.f8548s = 0;
        this.f8549t = -9223372036854775807L;
    }

    public static void v(ArrayList arrayList, long[] jArr) {
        long j4 = 0;
        for (long j5 : jArr) {
            j4 += j5;
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            F f3 = (F) arrayList.get(i4);
            if (f3 != null) {
                f3.b(new a(j4, jArr[i4]));
            }
        }
    }

    public static long x(List list) {
        if (!list.isEmpty()) {
            m mVar = (m) r.j(list);
            long j4 = mVar.f8432q;
            if (j4 != -9223372036854775807L) {
                long j5 = mVar.f8433r;
                if (j5 != -9223372036854775807L) {
                    return j5 - j4;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // p086u0.r
    public final void b(long j4, long j5, long j6, List list, n[] nVarArr) {
        long jX;
        this.f8545p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i4 = this.f8547r;
        if (i4 >= nVarArr.length || !nVarArr[i4].next()) {
            int length = nVarArr.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    jX = x(list);
                    break;
                }
                n nVar = nVarArr[i5];
                if (nVar.next()) {
                    jX = nVar.a() - nVar.d();
                    break;
                }
                i5++;
            }
        } else {
            n nVar2 = nVarArr[this.f8547r];
            jX = nVar2.a() - nVar2.d();
        }
        int i6 = this.f8548s;
        if (i6 == 0) {
            this.f8548s = 1;
            this.f8547r = w(jElapsedRealtime);
            return;
        }
        int i7 = this.f8547r;
        int iR = list.isEmpty() ? -1 : r(((m) r.j(list)).n);
        if (iR != -1) {
            i6 = ((m) r.j(list)).f8430o;
            i7 = iR;
        }
        int iW = w(jElapsedRealtime);
        if (iW != i7 && !q(jElapsedRealtime, i7)) {
            C0091p[] c0091pArr = this.d;
            C0091p c0091p = c0091pArr[i7];
            C0091p c0091p2 = c0091pArr[iW];
            long jMin = this.f8538h;
            if (j6 != -9223372036854775807L) {
                jMin = Math.min((long) ((jX != -9223372036854775807L ? j6 - jX : j6) * this.n), jMin);
            }
            int i8 = c0091p2.f2262j;
            int i9 = c0091p.f2262j;
            if ((i8 > i9 && j5 < jMin) || (i8 < i9 && j5 >= this.f8539i)) {
                iW = i7;
            }
        }
        if (iW != i7) {
            i6 = 3;
        }
        this.f8548s = i6;
        this.f8547r = iW;
    }

    @Override // p086u0.c, p086u0.r
    public final void d() {
        this.f8549t = -9223372036854775807L;
        this.u = null;
    }

    @Override // p086u0.c, p086u0.r
    public final void g() {
        this.u = null;
    }

    @Override // p086u0.r
    public final int l() {
        return this.f8548s;
    }

    @Override // p086u0.r
    public final int m() {
        return this.f8547r;
    }

    @Override // p086u0.c, p086u0.r
    public final void n(float f3) {
        this.f8546q = f3;
    }

    @Override // p086u0.r
    public final Object o() {
        return null;
    }

    @Override // p086u0.c, p086u0.r
    public final int t(List list, long j4) {
        int i4;
        int i5;
        this.f8545p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j5 = this.f8549t;
        if (j5 != -9223372036854775807L && jElapsedRealtime - j5 < 1000 && (list.isEmpty() || ((m) r.j(list)).equals(this.u))) {
            return list.size();
        }
        this.f8549t = jElapsedRealtime;
        this.u = list.isEmpty() ? null : (m) r.j(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jC = G.C(((m) list.get(size - 1)).f8432q - j4, this.f8546q);
        long j6 = this.f8540j;
        if (jC >= j6) {
            x(list);
            C0091p c0091p = this.d[w(jElapsedRealtime)];
            for (int i6 = 0; i6 < size; i6++) {
                m mVar = (m) list.get(i6);
                C0091p c0091p2 = mVar.n;
                if (G.C(mVar.f8432q - j4, this.f8546q) >= j6 && c0091p2.f2262j < c0091p.f2262j && (i4 = c0091p2.f2272v) != -1 && i4 <= this.f8542l && (i5 = c0091p2.u) != -1 && i5 <= this.f8541k && i4 < c0091p.f2272v) {
                    return i6;
                }
            }
        }
        return size;
    }

    public final int w(long j4) {
        long j5;
        g gVar = (g) this.g;
        synchronized (gVar) {
            j5 = gVar.f8862l;
        }
        long j6 = (long) (j5 * this.f8543m);
        this.g.getClass();
        long j7 = (long) (j6 / this.f8546q);
        if (!this.f8544o.isEmpty()) {
            int i4 = 1;
            while (i4 < this.f8544o.size() - 1 && ((a) this.f8544o.get(i4)).f8536a < j7) {
                i4++;
            }
            a aVar = (a) this.f8544o.get(i4 - 1);
            a aVar2 = (a) this.f8544o.get(i4);
            long j8 = aVar.f8536a;
            float f3 = (j7 - j8) / (aVar2.f8536a - j8);
            long j9 = aVar.f8537b;
            j7 = j9 + ((long) (f3 * (aVar2.f8537b - j9)));
        }
        int i5 = 0;
        for (int i6 = 0; i6 < this.f8551b; i6++) {
            if (j4 == Long.MIN_VALUE || !q(j4, i6)) {
                if (this.d[i6].f2262j <= j7) {
                    return i6;
                }
                i5 = i6;
            }
        }
        return i5;
    }
}
