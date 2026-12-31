package p077s0;

import U.C0091p;
import Z.h;
import Z.k;
import p053n0.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends m {
    public final long u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final long f8407v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public n f8408w;
    public int[] x;

    public a(h hVar, k kVar, C0091p c0091p, int i4, Object obj, long j4, long j5, long j6, long j7, long j8) {
        super(hVar, kVar, c0091p, i4, obj, j4, j5, j8);
        this.u = j6;
        this.f8407v = j7;
    }

    public final int c(int i4) {
        int[] iArr = this.x;
        iArr.getClass();
        return iArr[i4];
    }
}
