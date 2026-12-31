package p086u0;

import U.C0091p;
import U.U;
import X.G;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f8550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f8552c;
    public final C0091p[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f8553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8554f;

    public c(U u, int[] iArr) {
        int i4 = 0;
        a.u(iArr.length > 0);
        u.getClass();
        this.f8550a = u;
        int length = iArr.length;
        this.f8551b = length;
        this.d = new C0091p[length];
        for (int i5 = 0; i5 < iArr.length; i5++) {
            this.d[i5] = u.d[iArr[i5]];
        }
        Arrays.sort(this.d, new B.c(8));
        this.f8552c = new int[this.f8551b];
        while (true) {
            int i6 = this.f8551b;
            if (i4 >= i6) {
                this.f8553e = new long[i6];
                return;
            } else {
                this.f8552c[i4] = u.a(this.d[i4]);
                i4++;
            }
        }
    }

    @Override // p086u0.r
    public final C0091p c(int i4) {
        return this.d[i4];
    }

    @Override // p086u0.r
    public final int e(int i4) {
        return this.f8552c[i4];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f8550a.equals(cVar.f8550a) && Arrays.equals(this.f8552c, cVar.f8552c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p086u0.r
    public final boolean f(long j4, int i4) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zQ = q(jElapsedRealtime, i4);
        int i5 = 0;
        while (i5 < this.f8551b && !zQ) {
            zQ = (i5 == i4 || q(jElapsedRealtime, i5)) ? false : true;
            i5++;
        }
        if (!zQ) {
            return false;
        }
        long[] jArr = this.f8553e;
        jArr[i4] = Math.max(jArr[i4], G.a(jElapsedRealtime, j4));
        return true;
    }

    public final int hashCode() {
        if (this.f8554f == 0) {
            this.f8554f = Arrays.hashCode(this.f8552c) + (System.identityHashCode(this.f8550a) * 31);
        }
        return this.f8554f;
    }

    @Override // p086u0.r
    public final int i() {
        return this.f8552c[m()];
    }

    @Override // p086u0.r
    public final U j() {
        return this.f8550a;
    }

    @Override // p086u0.r
    public final C0091p k() {
        return this.d[m()];
    }

    @Override // p086u0.r
    public final int length() {
        return this.f8552c.length;
    }

    @Override // p086u0.r
    public final boolean q(long j4, int i4) {
        return this.f8553e[i4] > j4;
    }

    @Override // p086u0.r
    public final int r(C0091p c0091p) {
        for (int i4 = 0; i4 < this.f8551b; i4++) {
            if (this.d[i4] == c0091p) {
                return i4;
            }
        }
        return -1;
    }

    @Override // p086u0.r
    public int t(List list, long j4) {
        return list.size();
    }

    @Override // p086u0.r
    public final int u(int i4) {
        for (int i5 = 0; i5 < this.f8551b; i5++) {
            if (this.f8552c[i5] == i4) {
                return i5;
            }
        }
        return -1;
    }

    @Override // p086u0.r
    public void d() {
    }

    @Override // p086u0.r
    public void g() {
    }

    @Override // p086u0.r
    public final void a(boolean z4) {
    }

    @Override // p086u0.r
    public void n(float f3) {
    }
}
