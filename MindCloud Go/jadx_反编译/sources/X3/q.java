package X3;

import U3.C0107g;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class q extends Y3.b implements d, e, Y3.i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3009o = AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;
    public int n;

    public q(Object obj) {
        this._state$volatile = obj;
    }

    public final Object a() {
        Object obj = f3009o.get(this);
        if (obj == Y3.k.f3184a) {
            return null;
        }
        return obj;
    }

    @Override // X3.e
    public final Object b(Object obj, p106z3.c cVar) {
        c(obj);
        return p097w3.h.f9088a;
    }

    public final void c(Object obj) {
        if (obj == null) {
            obj = Y3.k.f3184a;
        }
        d(null, obj);
    }

    public final boolean d(Object obj, Object obj2) {
        int i4;
        s[] sVarArr;
        Y.a aVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3009o;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !K3.i.a(obj3, obj)) {
                return false;
            }
            if (K3.i.a(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i5 = this.n;
            if ((i5 & 1) != 0) {
                this.n = i5 + 2;
                return true;
            }
            int i6 = i5 + 1;
            this.n = i6;
            s[] sVarArr2 = this.f3165k;
            while (true) {
                if (sVarArr2 != null) {
                    for (s sVar : sVarArr2) {
                        if (sVar != null) {
                            AtomicReference atomicReference = sVar.f3012a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 == null || obj4 == (aVar = r.f3011b)) {
                                    break;
                                }
                                Y.a aVar2 = r.f3010a;
                                if (obj4 != aVar2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, aVar2)) {
                                            ((C0107g) obj4).resumeWith(p097w3.h.f9088a);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, aVar)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i4 = this.n;
                    if (i4 == i6) {
                        this.n = i6 + 1;
                        return true;
                    }
                    sVarArr = this.f3165k;
                }
                sVarArr2 = sVarArr;
                i6 = i4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00cf A[Catch: all -> 0x003f, TryCatch #2 {all -> 0x003f, blocks: (B:14:0x0039, B:50:0x00c7, B:52:0x00cf, B:55:0x00d6, B:56:0x00dc, B:58:0x00df, B:68:0x0100, B:71:0x0110, B:72:0x012c, B:78:0x013c, B:75:0x0133, B:77:0x0139, B:60:0x00e5, B:64:0x00ec, B:21:0x0054, B:24:0x005f, B:49:0x00b7), top: B:102:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00df A[Catch: all -> 0x003f, TryCatch #2 {all -> 0x003f, blocks: (B:14:0x0039, B:50:0x00c7, B:52:0x00cf, B:55:0x00d6, B:56:0x00dc, B:58:0x00df, B:68:0x0100, B:71:0x0110, B:72:0x012c, B:78:0x013c, B:75:0x0133, B:77:0x0139, B:60:0x00e5, B:64:0x00ec, B:21:0x0054, B:24:0x005f, B:49:0x00b7), top: B:102:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ff A[PHI: r4 r5 r8 r10 r11 r12 r13
      0x00ff: PHI (r4v14 java.lang.Object) = (r4v20 java.lang.Object), (r4v22 java.lang.Object) binds: [B:65:0x00fc, B:21:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r5v1 int) = (r5v6 int), (r5v0 int) binds: [B:65:0x00fc, B:21:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r8v1 int) = (r8v6 int), (r8v0 int) binds: [B:65:0x00fc, B:21:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r10v6 U3.O) = (r10v8 U3.O), (r10v11 U3.O) binds: [B:65:0x00fc, B:21:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r11v5 X3.s) = (r11v7 X3.s), (r11v10 X3.s) binds: [B:65:0x00fc, B:21:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r12v2 X3.e) = (r12v4 X3.e), (r12v6 X3.e) binds: [B:65:0x00fc, B:21:0x0054] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r13v3 X3.q) = (r13v5 X3.q), (r13v8 X3.q) binds: [B:65:0x00fc, B:21:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x010f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x010f -> B:50:0x00c7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    @Override // X3.d
    public final java.lang.Object o(X3.e r18, p106z3.c r19) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X3.q.o(X3.e, z3.c):java.lang.Object");
    }
}
