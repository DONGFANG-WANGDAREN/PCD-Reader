package b4;

import K3.r;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4365s = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl$volatile");
    private volatile int indexInArray;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final m f4366k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r f4367l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f4368m;
    public long n;
    private volatile Object nextParkedWorker;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f4369o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4370p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4371q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ c f4372r;
    private volatile /* synthetic */ int workerCtl$volatile;

    public a(c cVar, int i4) {
        this.f4372r = cVar;
        setDaemon(true);
        setContextClassLoader(c.class.getClassLoader());
        this.f4366k = new m();
        this.f4367l = new r();
        this.f4368m = b.n;
        this.nextParkedWorker = c.u;
        int iNanoTime = (int) System.nanoTime();
        this.f4370p = iNanoTime == 0 ? 42 : iNanoTime;
        f(i4);
    }

    public final i a(boolean z4) {
        i iVarE;
        i iVarE2;
        long j4;
        b bVar = this.f4368m;
        b bVar2 = b.f4373k;
        c cVar = this.f4372r;
        i iVar = null;
        m mVar = this.f4366k;
        if (bVar != bVar2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.f4379s;
            do {
                j4 = atomicLongFieldUpdater.get(cVar);
                if (((int) ((9223367638808264704L & j4) >> 42)) == 0) {
                    mVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f4399b;
                        i iVar2 = (i) atomicReferenceFieldUpdater.get(mVar);
                        if (iVar2 == null || !iVar2.f4391l) {
                            int i4 = m.d.get(mVar);
                            int i5 = m.f4400c.get(mVar);
                            while (i4 != i5 && m.f4401e.get(mVar) != 0) {
                                i5--;
                                i iVarB = mVar.b(i5, true);
                                if (iVarB != null) {
                                    iVar = iVarB;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(mVar, iVar2, null)) {
                                iVar = iVar2;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(mVar) == iVar2);
                    }
                    if (iVar != null) {
                        return iVar;
                    }
                    i iVar3 = (i) cVar.f4385p.d();
                    return iVar3 == null ? i(1) : iVar3;
                }
            } while (!c.f4379s.compareAndSet(cVar, j4, j4 - 4398046511104L));
            this.f4368m = b.f4373k;
        }
        if (z4) {
            boolean z5 = d(cVar.f4381k * 2) == 0;
            if (z5 && (iVarE2 = e()) != null) {
                return iVarE2;
            }
            mVar.getClass();
            i iVarA = (i) m.f4399b.getAndSet(mVar, null);
            if (iVarA == null) {
                iVarA = mVar.a();
            }
            if (iVarA != null) {
                return iVarA;
            }
            if (!z5 && (iVarE = e()) != null) {
                return iVarE;
            }
        } else {
            i iVarE3 = e();
            if (iVarE3 != null) {
                return iVarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i4) {
        int i5 = this.f4370p;
        int i6 = i5 ^ (i5 << 13);
        int i7 = i6 ^ (i6 >> 17);
        int i8 = i7 ^ (i7 << 5);
        this.f4370p = i8;
        int i9 = i4 - 1;
        return (i9 & i4) == 0 ? i8 & i9 : (i8 & Integer.MAX_VALUE) % i4;
    }

    public final i e() {
        int iD = d(2);
        c cVar = this.f4372r;
        if (iD == 0) {
            i iVar = (i) cVar.f4384o.d();
            return iVar != null ? iVar : (i) cVar.f4385p.d();
        }
        i iVar2 = (i) cVar.f4385p.d();
        return iVar2 != null ? iVar2 : (i) cVar.f4384o.d();
    }

    public final void f(int i4) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4372r.n);
        sb.append("-worker-");
        sb.append(i4 == 0 ? "TERMINATED" : String.valueOf(i4));
        setName(sb.toString());
        this.indexInArray = i4;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(b bVar) {
        b bVar2 = this.f4368m;
        boolean z4 = bVar2 == b.f4373k;
        if (z4) {
            c.f4379s.addAndGet(this.f4372r, 4398046511104L);
        }
        if (bVar2 != bVar) {
            this.f4368m = bVar;
        }
        return z4;
    }

    public final i i(int i4) {
        long j4;
        i iVarB;
        long j5;
        long j6;
        i iVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c.f4379s;
        c cVar = this.f4372r;
        int i5 = (int) (atomicLongFieldUpdater.get(cVar) & 2097151);
        i iVar2 = null;
        if (i5 < 2) {
            return null;
        }
        int iD = d(i5);
        int i6 = 0;
        long jMin = Long.MAX_VALUE;
        while (i6 < i5) {
            iD++;
            if (iD > i5) {
                iD = 1;
            }
            a aVar = (a) cVar.f4386q.b(iD);
            if (aVar != null && aVar != this) {
                m mVar = aVar.f4366k;
                if (i4 != 3) {
                    mVar.getClass();
                    int i7 = m.d.get(mVar);
                    int i8 = m.f4400c.get(mVar);
                    boolean z4 = i4 == 1;
                    while (true) {
                        if (i7 != i8) {
                            j4 = 0;
                            if (!z4 || m.f4401e.get(mVar) != 0) {
                                int i9 = i7 + 1;
                                iVarB = mVar.b(i7, z4);
                                if (iVarB != null) {
                                    break;
                                }
                                i7 = i9;
                            }
                        } else {
                            j4 = 0;
                        }
                        iVarB = iVar2;
                        break;
                    }
                } else {
                    iVarB = mVar.a();
                    j4 = 0;
                }
                r rVar = this.f4367l;
                if (iVarB == null) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f4399b;
                        i iVar3 = (i) atomicReferenceFieldUpdater.get(mVar);
                        if (iVar3 == null) {
                            j5 = -1;
                        } else {
                            j5 = -1;
                            if (((iVar3.f4391l ? 1 : 2) & i4) != 0) {
                                k.f4397f.getClass();
                                m mVar2 = mVar;
                                long jNanoTime = System.nanoTime() - iVar3.f4390k;
                                long j7 = k.f4394b;
                                if (jNanoTime < j7) {
                                    j6 = j7 - jNanoTime;
                                    iVar = null;
                                    break;
                                }
                                do {
                                    iVar = null;
                                    if (atomicReferenceFieldUpdater.compareAndSet(mVar2, iVar3, null)) {
                                        rVar.f900k = iVar3;
                                        j6 = -1;
                                        break;
                                    }
                                } while (atomicReferenceFieldUpdater.get(mVar2) == iVar3);
                                mVar = mVar2;
                                iVar2 = null;
                            }
                        }
                        j6 = -2;
                        iVar = iVar2;
                        break;
                    }
                } else {
                    rVar.f900k = iVarB;
                    iVar = iVar2;
                    j6 = -1;
                    j5 = -1;
                }
                if (j6 == j5) {
                    i iVar4 = (i) rVar.f900k;
                    rVar.f900k = iVar;
                    return iVar4;
                }
                if (j6 > j4) {
                    jMin = Math.min(jMin, j6);
                }
            }
            i6++;
            iVar2 = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f4369o = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long j4;
        loop0: while (true) {
            boolean z4 = false;
            while (true) {
                if (c.f4380t.get(this.f4372r) == 0) {
                    b bVar = this.f4368m;
                    b bVar2 = b.f4376o;
                    if (bVar == bVar2) {
                        break loop0;
                    }
                    i iVarA = a(this.f4371q);
                    if (iVarA != null) {
                        this.f4369o = 0L;
                        c cVar = this.f4372r;
                        this.n = 0L;
                        if (this.f4368m == b.f4375m) {
                            this.f4368m = b.f4374l;
                        }
                        if (!iVarA.f4391l) {
                            try {
                                iVarA.run();
                                break;
                            } catch (Throwable th) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                                break;
                            }
                        }
                        if (h(b.f4374l) && !cVar.e() && !cVar.d(c.f4379s.get(cVar))) {
                            cVar.e();
                        }
                        try {
                            iVarA.run();
                        } catch (Throwable th2) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                        }
                        c.f4379s.addAndGet(cVar, -2097152L);
                        if (this.f4368m == bVar2) {
                            break;
                        }
                        this.f4368m = b.n;
                        break;
                    }
                    this.f4371q = false;
                    if (this.f4369o == 0) {
                        Object obj = this.nextParkedWorker;
                        Y.a aVar = c.u;
                        if (obj != aVar) {
                            f4365s.set(this, -1);
                            while (this.nextParkedWorker != c.u) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4365s;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                c cVar2 = this.f4372r;
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = c.f4380t;
                                if (atomicIntegerFieldUpdater2.get(cVar2) != 0) {
                                    break;
                                }
                                b bVar3 = this.f4368m;
                                b bVar4 = b.f4376o;
                                if (bVar3 == bVar4) {
                                    break;
                                }
                                h(b.f4375m);
                                Thread.interrupted();
                                if (this.n == 0) {
                                    j4 = 2097151;
                                    this.n = System.nanoTime() + this.f4372r.f4383m;
                                } else {
                                    j4 = 2097151;
                                }
                                LockSupport.parkNanos(this.f4372r.f4383m);
                                if (System.nanoTime() - this.n >= 0) {
                                    this.n = 0L;
                                    c cVar3 = this.f4372r;
                                    synchronized (cVar3.f4386q) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(cVar3) != 0)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = c.f4379s;
                                                if (((int) (atomicLongFieldUpdater.get(cVar3) & j4)) > cVar3.f4381k) {
                                                    if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                        int i4 = this.indexInArray;
                                                        f(0);
                                                        cVar3.c(this, i4, 0);
                                                        int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(cVar3) & j4);
                                                        if (andDecrement != i4) {
                                                            Object objB = cVar3.f4386q.b(andDecrement);
                                                            K3.i.b(objB);
                                                            a aVar2 = (a) objB;
                                                            cVar3.f4386q.c(i4, aVar2);
                                                            aVar2.f(i4);
                                                            cVar3.c(aVar2, andDecrement, i4);
                                                        }
                                                        cVar3.f4386q.c(andDecrement, null);
                                                        this.f4368m = bVar4;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                }
                            }
                        } else {
                            c cVar4 = this.f4372r;
                            if (this.nextParkedWorker == aVar) {
                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = c.f4378r;
                                while (true) {
                                    long j5 = atomicLongFieldUpdater2.get(cVar4);
                                    int i5 = this.indexInArray;
                                    this.nextParkedWorker = cVar4.f4386q.b((int) (j5 & 2097151));
                                    c cVar5 = cVar4;
                                    if (c.f4378r.compareAndSet(cVar5, j5, ((j5 + 2097152) & (-2097152)) | ((long) i5))) {
                                        break;
                                    } else {
                                        cVar4 = cVar5;
                                    }
                                }
                            }
                        }
                    } else {
                        if (z4) {
                            h(b.f4375m);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f4369o);
                            this.f4369o = 0L;
                            break;
                        }
                        z4 = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        h(b.f4376o);
    }
}
