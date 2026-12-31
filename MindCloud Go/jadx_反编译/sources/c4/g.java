package c4;

import U3.C0106f;
import U3.C0107g;
import U3.InterfaceC0105e;
import Z3.r;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4547b = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4548c = AtomicLongFieldUpdater.newUpdater(g.class, "deqIdx$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4549e = AtomicLongFieldUpdater.newUpdater(g.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4550f = AtomicIntegerFieldUpdater.newUpdater(g.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0106f f4551a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public g() {
        i iVar = new i(0L, null, 2);
        this.head$volatile = iVar;
        this.tail$volatile = iVar;
        this._availablePermits$volatile = 1;
        this.f4551a = new C0106f(2, this);
    }

    public final void a(b bVar) {
        Object objB;
        i iVar;
        C0107g c0107g = bVar.f4542k;
        c cVar = bVar.f4543l;
        while (true) {
            int andDecrement = f4550f.getAndDecrement(this);
            if (andDecrement <= 1) {
                p097w3.h hVar = p097w3.h.f9088a;
                if (andDecrement > 0) {
                    c.g.set(cVar, null);
                    c0107g.A(hVar, c0107g.f2341m, new C0106f(0, new B2.d(cVar, bVar)));
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
                i iVar2 = (i) atomicReferenceFieldUpdater.get(this);
                long andIncrement = f4549e.getAndIncrement(this);
                e eVar = e.f4545s;
                long j4 = andIncrement / ((long) h.f4556f);
                while (true) {
                    objB = Z3.a.b(iVar2, j4, eVar);
                    if (Z3.a.e(objB)) {
                        break;
                    }
                    r rVarC = Z3.a.c(objB);
                    while (true) {
                        r rVar = (r) atomicReferenceFieldUpdater.get(this);
                        iVar = iVar2;
                        if (rVar.f3310c >= rVarC.f3310c) {
                            break;
                        }
                        if (!rVarC.i()) {
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, rVar, rVarC)) {
                                if (!rVar.e()) {
                                    break;
                                }
                                rVar.d();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == rVar);
                        if (rVarC.e()) {
                            rVarC.d();
                        }
                        iVar2 = iVar;
                    }
                    iVar2 = iVar;
                }
                i iVar3 = (i) Z3.a.c(objB);
                AtomicReferenceArray atomicReferenceArray = iVar3.f4557e;
                int i4 = (int) (andIncrement % ((long) h.f4556f));
                do {
                    if (atomicReferenceArray.compareAndSet(i4, null, bVar)) {
                        bVar.a(iVar3, i4);
                        return;
                    }
                } while (atomicReferenceArray.get(i4) == null);
                Y.a aVar = h.f4553b;
                Y.a aVar2 = h.f4554c;
                do {
                    if (atomicReferenceArray.compareAndSet(i4, aVar, aVar2)) {
                        c.g.set(cVar, null);
                        c0107g.A(hVar, c0107g.f2341m, new C0106f(0, new B2.d(cVar, bVar)));
                        return;
                    }
                } while (atomicReferenceArray.get(i4) == aVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    public final void b() {
        boolean z4;
        int i4;
        Object objB;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4550f;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            z4 = true;
            if (andIncrement >= 1) {
                do {
                    i4 = atomicIntegerFieldUpdater.get(this);
                    if (i4 <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, 1));
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4547b;
            i iVar = (i) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f4548c.getAndIncrement(this);
            long j4 = andIncrement2 / ((long) h.f4556f);
            f fVar = f.f4546s;
            while (true) {
                objB = Z3.a.b(iVar, j4, fVar);
                if (!Z3.a.e(objB)) {
                    r rVarC = Z3.a.c(objB);
                    while (true) {
                        r rVar = (r) atomicReferenceFieldUpdater.get(this);
                        if (rVar.f3310c >= rVarC.f3310c) {
                            break;
                        }
                        if (!rVarC.i()) {
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, rVar, rVarC)) {
                                if (!rVar.e()) {
                                    break;
                                }
                                rVar.d();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == rVar);
                        if (rVarC.e()) {
                            rVarC.d();
                        }
                    }
                } else {
                    break;
                }
            }
            i iVar2 = (i) Z3.a.c(objB);
            AtomicReferenceArray atomicReferenceArray = iVar2.f4557e;
            iVar2.a();
            boolean z5 = false;
            if (iVar2.f3310c <= j4) {
                int i5 = (int) (andIncrement2 % ((long) h.f4556f));
                Object andSet = atomicReferenceArray.getAndSet(i5, h.f4553b);
                if (andSet == null) {
                    int i6 = h.f4552a;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= i6) {
                            Y.a aVar = h.f4553b;
                            Y.a aVar2 = h.d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i5, aVar, aVar2)) {
                                    z5 = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i5) == aVar);
                            z4 = true ^ z5;
                            break;
                        }
                        if (atomicReferenceArray.get(i5) == h.f4554c) {
                            break;
                        } else {
                            i7++;
                        }
                    }
                } else if (andSet == h.f4555e) {
                    z4 = false;
                } else {
                    if (!(andSet instanceof InterfaceC0105e)) {
                        throw new IllegalStateException(("unexpected: " + andSet).toString());
                    }
                    InterfaceC0105e interfaceC0105e = (InterfaceC0105e) andSet;
                    Y.a aVarH = interfaceC0105e.h(p097w3.h.f9088a, this.f4551a);
                    if (aVarH != null) {
                        interfaceC0105e.k(aVarH);
                    } else {
                        z4 = false;
                    }
                }
            } else {
                z4 = false;
            }
        } while (!z4);
    }
}
