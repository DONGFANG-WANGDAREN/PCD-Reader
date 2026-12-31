package c4;

import Z3.r;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class i extends r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f4557e;

    public i(long j4, i iVar, int i4) {
        super(j4, iVar, i4);
        this.f4557e = new AtomicReferenceArray(h.f4556f);
    }

    @Override // Z3.r
    public final int f() {
        return h.f4556f;
    }

    @Override // Z3.r
    public final void g(int i4, p106z3.h hVar) {
        this.f4557e.set(i4, h.f4555e);
        h();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f3310c + ", hashCode=" + hashCode() + ']';
    }
}
