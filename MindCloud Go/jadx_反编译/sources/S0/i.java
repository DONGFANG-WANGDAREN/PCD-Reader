package S0;

import X.G;
import p104z0.x;
import p104z0.z;

/* JADX INFO: loaded from: classes.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f1792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f1793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1794c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1795e;

    public i(long[] jArr, long[] jArr2, long j4, long j5, long j6, int i4) {
        this.f1792a = jArr;
        this.f1793b = jArr2;
        this.f1794c = j4;
        this.d = j6;
        this.f1795e = i4;
    }

    @Override // S0.h
    public final long a(long j4) {
        return this.f1792a[G.f(this.f1793b, j4, true)];
    }

    @Override // S0.h
    public final long b() {
        return this.d;
    }

    @Override // p104z0.y
    public final boolean d() {
        return true;
    }

    @Override // p104z0.y
    public final x e(long j4) {
        long[] jArr = this.f1792a;
        int iF = G.f(jArr, j4, true);
        long j5 = jArr[iF];
        long[] jArr2 = this.f1793b;
        z zVar = new z(j5, jArr2[iF]);
        if (j5 >= j4 || iF == jArr.length - 1) {
            return new x(zVar, zVar);
        }
        int i4 = iF + 1;
        return new x(zVar, new z(jArr[i4], jArr2[i4]));
    }

    @Override // S0.h
    public final int f() {
        return this.f1795e;
    }

    @Override // p104z0.y
    public final long g() {
        return this.f1794c;
    }
}
