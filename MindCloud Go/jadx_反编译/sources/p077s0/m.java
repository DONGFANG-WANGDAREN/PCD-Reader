package p077s0;

import U.C0091p;
import Z.h;
import Z.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends f {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f8468t;

    public m(h hVar, k kVar, C0091p c0091p, int i4, Object obj, long j4, long j5, long j6) {
        super(hVar, kVar, 1, c0091p, i4, obj, j4, j5);
        c0091p.getClass();
        this.f8468t = j6;
    }

    public long a() {
        long j4 = this.f8468t;
        if (j4 != -1) {
            return j4 + 1;
        }
        return -1L;
    }

    public abstract boolean b();
}
