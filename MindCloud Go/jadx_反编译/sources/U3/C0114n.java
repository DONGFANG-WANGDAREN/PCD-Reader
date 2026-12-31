package U3;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: U3.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0114n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f2387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J3.o f2388c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f2389e;

    public C0114n(Object obj, D d, J3.o oVar, Object obj2, Throwable th) {
        this.f2386a = obj;
        this.f2387b = d;
        this.f2388c = oVar;
        this.d = obj2;
        this.f2389e = th;
    }

    public static C0114n a(C0114n c0114n, D d, CancellationException cancellationException, int i4) {
        Object obj = c0114n.f2386a;
        if ((i4 & 2) != 0) {
            d = c0114n.f2387b;
        }
        D d5 = d;
        J3.o oVar = c0114n.f2388c;
        Object obj2 = c0114n.d;
        Throwable th = cancellationException;
        if ((i4 & 16) != 0) {
            th = c0114n.f2389e;
        }
        c0114n.getClass();
        return new C0114n(obj, d5, oVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0114n)) {
            return false;
        }
        C0114n c0114n = (C0114n) obj;
        return K3.i.a(this.f2386a, c0114n.f2386a) && K3.i.a(this.f2387b, c0114n.f2387b) && K3.i.a(this.f2388c, c0114n.f2388c) && K3.i.a(this.d, c0114n.d) && K3.i.a(this.f2389e, c0114n.f2389e);
    }

    public final int hashCode() {
        Object obj = this.f2386a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        D d = this.f2387b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        J3.o oVar = this.f2388c;
        int iHashCode3 = (iHashCode2 + (oVar == null ? 0 : oVar.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f2389e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f2386a + ", cancelHandler=" + this.f2387b + ", onCancellation=" + this.f2388c + ", idempotentResume=" + this.d + ", cancelCause=" + this.f2389e + ')';
    }

    public /* synthetic */ C0114n(Object obj, D d, J3.o oVar, CancellationException cancellationException, int i4) {
        this(obj, (i4 & 2) != 0 ? null : d, (i4 & 4) != 0 ? null : oVar, (Object) null, (i4 & 16) != 0 ? null : cancellationException);
    }
}
