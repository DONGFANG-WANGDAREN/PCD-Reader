package Z3;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3303e = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f3304f = AtomicLongFieldUpdater.newUpdater(m.class, "_state$volatile");
    public static final Y.a g = new Y.a("REMOVE_FROZEN", 1);
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3307c;
    public final /* synthetic */ AtomicReferenceArray d;

    public m(int i4, boolean z4) {
        this.f3305a = i4;
        this.f3306b = z4;
        int i5 = i4 - 1;
        this.f3307c = i5;
        this.d = new AtomicReferenceArray(i4);
        if (i5 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i4 & i5) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final int a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f3304f;
            long j4 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j4) != 0) {
                return (2305843009213693952L & j4) != 0 ? 2 : 1;
            }
            int i4 = (int) (1073741823 & j4);
            int i5 = (int) ((1152921503533105152L & j4) >> 30);
            int i6 = this.f3307c;
            if (((i5 + 2) & i6) == (i4 & i6)) {
                return 1;
            }
            boolean z4 = this.f3306b;
            AtomicReferenceArray atomicReferenceArray = this.d;
            if (z4 || atomicReferenceArray.get(i5 & i6) == null) {
                if (f3304f.compareAndSet(this, j4, ((-1152921503533105153L) & j4) | (((long) ((i5 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i5 & i6, obj);
                    m mVarC = this;
                    while ((atomicLongFieldUpdater.get(mVarC) & 1152921504606846976L) != 0) {
                        mVarC = mVarC.c();
                        AtomicReferenceArray atomicReferenceArray2 = mVarC.d;
                        int i7 = mVarC.f3307c & i5;
                        Object obj2 = atomicReferenceArray2.get(i7);
                        if ((obj2 instanceof l) && ((l) obj2).f3302a == i5) {
                            atomicReferenceArray2.set(i7, obj);
                        } else {
                            mVarC = null;
                        }
                        if (mVarC == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
            } else {
                int i8 = this.f3305a;
                if (i8 < 1024 || ((i5 - i4) & 1073741823) > (i8 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j4;
        do {
            atomicLongFieldUpdater = f3304f;
            j4 = atomicLongFieldUpdater.get(this);
            if ((j4 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j4) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j4, 2305843009213693952L | j4));
        return true;
    }

    public final m c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j4;
        m mVar;
        while (true) {
            atomicLongFieldUpdater = f3304f;
            j4 = atomicLongFieldUpdater.get(this);
            if ((j4 & 1152921504606846976L) != 0) {
                mVar = this;
                break;
            }
            long j5 = 1152921504606846976L | j4;
            mVar = this;
            if (atomicLongFieldUpdater.compareAndSet(mVar, j4, j5)) {
                j4 = j5;
                break;
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3303e;
            m mVar2 = (m) atomicReferenceFieldUpdater.get(this);
            if (mVar2 != null) {
                return mVar2;
            }
            m mVar3 = new m(mVar.f3305a * 2, mVar.f3306b);
            int i4 = (int) (1073741823 & j4);
            int i5 = (int) ((1152921503533105152L & j4) >> 30);
            while (true) {
                int i6 = mVar.f3307c;
                int i7 = i4 & i6;
                if (i7 == (i6 & i5)) {
                    break;
                }
                Object lVar = mVar.d.get(i7);
                if (lVar == null) {
                    lVar = new l(i4);
                }
                mVar3.d.set(mVar3.f3307c & i4, lVar);
                i4++;
            }
            atomicLongFieldUpdater.set(mVar3, (-1152921504606846977L) & j4);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, mVar3) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    public final Object d() {
        m mVarC = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f3304f;
            long j4 = atomicLongFieldUpdater.get(mVarC);
            if ((j4 & 1152921504606846976L) != 0) {
                return g;
            }
            int i4 = (int) (j4 & 1073741823);
            int i5 = mVarC.f3307c;
            int i6 = i4 & i5;
            if ((((int) ((1152921503533105152L & j4) >> 30)) & i5) != i6) {
                AtomicReferenceArray atomicReferenceArray = mVarC.d;
                Object obj = atomicReferenceArray.get(i6);
                boolean z4 = mVarC.f3306b;
                if (obj == null) {
                    if (z4) {
                    }
                } else if (!(obj instanceof l)) {
                    long j5 = (i4 + 1) & 1073741823;
                    if (f3304f.compareAndSet(mVarC, j4, (j4 & (-1073741824)) | j5)) {
                        atomicReferenceArray.set(i6, null);
                        return obj;
                    }
                    mVarC = this;
                    if (z4) {
                        while (true) {
                            long j6 = atomicLongFieldUpdater.get(mVarC);
                            int i7 = (int) (j6 & 1073741823);
                            if ((j6 & 1152921504606846976L) != 0) {
                                mVarC = mVarC.c();
                            } else {
                                m mVar = mVarC;
                                if (f3304f.compareAndSet(mVar, j6, (j6 & (-1073741824)) | j5)) {
                                    mVar.d.set(i7 & mVar.f3307c, null);
                                    mVarC = null;
                                } else {
                                    mVarC = mVar;
                                }
                            }
                            if (mVarC == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
