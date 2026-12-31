package p032h0;

import android.os.SystemClock;
import java.util.List;
import p077s0.n;
import p086u0.c;

/* JADX INFO: loaded from: classes.dex */
public final class h extends c {
    public int g;

    @Override // p086u0.r
    public final void b(long j4, long j5, long j6, List list, n[] nVarArr) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (q(jElapsedRealtime, this.g)) {
            for (int i4 = this.f8551b - 1; i4 >= 0; i4--) {
                if (!q(jElapsedRealtime, i4)) {
                    this.g = i4;
                    return;
                }
            }
            throw new IllegalStateException();
        }
    }

    @Override // p086u0.r
    public final int l() {
        return 0;
    }

    @Override // p086u0.r
    public final int m() {
        return this.g;
    }

    @Override // p086u0.r
    public final Object o() {
        return null;
    }
}
