package p024f0;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o extends n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f5301j;

    public o(j jVar, long j4, long j5, long j6, long j7, List list, long j8, List list2, long j9, long j10) {
        super(jVar, j4, j5, j6, j7, list, j8, j9, j10);
        this.f5301j = list2;
    }

    @Override // p024f0.n
    public final long d(long j4) {
        return this.f5301j.size();
    }

    @Override // p024f0.n
    public final j h(k kVar, long j4) {
        return (j) this.f5301j.get((int) (j4 - this.d));
    }

    @Override // p024f0.n
    public final boolean i() {
        return true;
    }
}
