package androidx.lifecycle;

import android.os.Looper;
import io.sentry.protocol.SentryThread;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class s extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p049m.a f3816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f3817c;
    public final WeakReference d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3819f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f3820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final X3.q f3821i;

    public s(q qVar) {
        new AtomicReference();
        this.f3815a = true;
        this.f3816b = new p049m.a();
        k kVar = k.f3808l;
        this.f3817c = kVar;
        this.f3820h = new ArrayList();
        this.d = new WeakReference(qVar);
        this.f3821i = new X3.q(kVar);
    }

    @Override // androidx.lifecycle.l
    public final void a(p pVar) {
        o eVar;
        Object obj;
        q qVar;
        j jVar;
        K3.i.e(pVar, "observer");
        d("addObserver");
        k kVar = this.f3817c;
        k kVar2 = k.f3807k;
        if (kVar != kVar2) {
            kVar2 = k.f3808l;
        }
        r rVar = new r();
        HashMap map = t.f3822a;
        boolean z4 = pVar instanceof o;
        boolean z5 = pVar instanceof DefaultLifecycleObserver;
        int i4 = 1;
        if (z4 && z5) {
            eVar = new e((DefaultLifecycleObserver) pVar, (o) pVar);
        } else if (z5) {
            eVar = new e((DefaultLifecycleObserver) pVar, null);
        } else if (z4) {
            eVar = (o) pVar;
        } else {
            Class<?> cls = pVar.getClass();
            if (t.b(cls) == 2) {
                Object obj2 = t.f3823b.get(cls);
                K3.i.b(obj2);
                List list = (List) obj2;
                if (list.size() == 1) {
                    t.a((Constructor) list.get(0), pVar);
                    throw null;
                }
                int size = list.size();
                g[] gVarArr = new g[size];
                if (size > 0) {
                    t.a((Constructor) list.get(0), pVar);
                    throw null;
                }
                eVar = new p059o1.a(i4, gVarArr);
            } else {
                eVar = new e(pVar);
            }
        }
        rVar.f3814b = eVar;
        rVar.f3813a = kVar2;
        p049m.a aVar = this.f3816b;
        p049m.c cVarA = aVar.a(pVar);
        if (cVarA != null) {
            obj = cVarA.f7320l;
        } else {
            HashMap map2 = aVar.f7315o;
            p049m.c cVar = new p049m.c(pVar, rVar);
            aVar.n++;
            p049m.c cVar2 = aVar.f7326l;
            if (cVar2 == null) {
                aVar.f7325k = cVar;
                aVar.f7326l = cVar;
            } else {
                cVar2.f7321m = cVar;
                cVar.n = cVar2;
                aVar.f7326l = cVar;
            }
            map2.put(pVar, cVar);
            obj = null;
        }
        if (((r) obj) == null && (qVar = (q) this.d.get()) != null) {
            boolean z6 = this.f3818e != 0 || this.f3819f;
            k kVarC = c(pVar);
            this.f3818e++;
            while (rVar.f3813a.compareTo(kVarC) < 0 && this.f3816b.f7315o.containsKey(pVar)) {
                k kVar3 = rVar.f3813a;
                ArrayList arrayList = this.f3820h;
                arrayList.add(kVar3);
                h hVar = j.Companion;
                k kVar4 = rVar.f3813a;
                hVar.getClass();
                K3.i.e(kVar4, SentryThread.JsonKeys.STATE);
                int iOrdinal = kVar4.ordinal();
                if (iOrdinal == 1) {
                    jVar = j.ON_CREATE;
                } else if (iOrdinal != 2) {
                    jVar = iOrdinal != 3 ? null : j.ON_RESUME;
                } else {
                    jVar = j.ON_START;
                }
                if (jVar == null) {
                    throw new IllegalStateException("no event up from " + rVar.f3813a);
                }
                rVar.a(qVar, jVar);
                arrayList.remove(arrayList.size() - 1);
                kVarC = c(pVar);
            }
            if (!z6) {
                f();
            }
            this.f3818e--;
        }
    }

    @Override // androidx.lifecycle.l
    public final void b(p pVar) {
        K3.i.e(pVar, "observer");
        d("removeObserver");
        this.f3816b.b(pVar);
    }

    public final k c(p pVar) {
        HashMap map = this.f3816b.f7315o;
        p049m.c cVar = map.containsKey(pVar) ? ((p049m.c) map.get(pVar)).n : null;
        k kVar = cVar != null ? ((r) cVar.f7320l).f3813a : null;
        ArrayList arrayList = this.f3820h;
        k kVar2 = arrayList.isEmpty() ? null : (k) arrayList.get(arrayList.size() - 1);
        k kVar3 = this.f3817c;
        K3.i.e(kVar3, "state1");
        if (kVar == null || kVar.compareTo(kVar3) >= 0) {
            kVar = kVar3;
        }
        return (kVar2 == null || kVar2.compareTo(kVar) >= 0) ? kVar : kVar2;
    }

    public final void d(String str) {
        l.a aVar;
        if (this.f3815a) {
            if (l.a.f7271i != null) {
                aVar = l.a.f7271i;
            } else {
                synchronized (l.a.class) {
                    try {
                        if (l.a.f7271i == null) {
                            l.a.f7271i = new l.a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                aVar = l.a.f7271i;
            }
            aVar.f7272h.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(p066q.a.d("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void e(j jVar) {
        K3.i.e(jVar, "event");
        d("handleLifecycleEvent");
        k kVarA = jVar.a();
        k kVar = this.f3817c;
        if (kVar == kVarA) {
            return;
        }
        k kVar2 = k.f3808l;
        k kVar3 = k.f3807k;
        if (kVar == kVar2 && kVarA == kVar3) {
            throw new IllegalStateException(("no event down from " + this.f3817c + " in component " + this.d.get()).toString());
        }
        this.f3817c = kVarA;
        if (this.f3819f || this.f3818e != 0) {
            this.g = true;
            return;
        }
        this.f3819f = true;
        f();
        this.f3819f = false;
        if (this.f3817c == kVar3) {
            this.f3816b = new p049m.a();
        }
    }

    public final void f() {
        j jVar;
        j jVar2;
        q qVar = (q) this.d.get();
        if (qVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            p049m.a aVar = this.f3816b;
            if (aVar.n != 0) {
                p049m.c cVar = aVar.f7325k;
                K3.i.b(cVar);
                k kVar = ((r) cVar.f7320l).f3813a;
                p049m.c cVar2 = this.f3816b.f7326l;
                K3.i.b(cVar2);
                k kVar2 = ((r) cVar2.f7320l).f3813a;
                if (kVar == kVar2 && this.f3817c == kVar2) {
                    break;
                }
                this.g = false;
                k kVar3 = this.f3817c;
                p049m.c cVar3 = this.f3816b.f7325k;
                K3.i.b(cVar3);
                if (kVar3.compareTo(((r) cVar3.f7320l).f3813a) < 0) {
                    p049m.a aVar2 = this.f3816b;
                    p049m.b bVar = new p049m.b(aVar2.f7326l, aVar2.f7325k, 1);
                    aVar2.f7327m.put(bVar, Boolean.FALSE);
                    while (bVar.hasNext() && !this.g) {
                        Map.Entry entry = (Map.Entry) bVar.next();
                        K3.i.d(entry, "next()");
                        p pVar = (p) entry.getKey();
                        r rVar = (r) entry.getValue();
                        while (rVar.f3813a.compareTo(this.f3817c) > 0 && !this.g && this.f3816b.f7315o.containsKey(pVar)) {
                            h hVar = j.Companion;
                            k kVar4 = rVar.f3813a;
                            hVar.getClass();
                            K3.i.e(kVar4, SentryThread.JsonKeys.STATE);
                            int iOrdinal = kVar4.ordinal();
                            if (iOrdinal == 2) {
                                jVar2 = j.ON_DESTROY;
                            } else if (iOrdinal != 3) {
                                jVar2 = iOrdinal != 4 ? null : j.ON_PAUSE;
                            } else {
                                jVar2 = j.ON_STOP;
                            }
                            if (jVar2 == null) {
                                throw new IllegalStateException("no event down from " + rVar.f3813a);
                            }
                            this.f3820h.add(jVar2.a());
                            rVar.a(qVar, jVar2);
                            ArrayList arrayList = this.f3820h;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                p049m.c cVar4 = this.f3816b.f7326l;
                if (!this.g && cVar4 != null && this.f3817c.compareTo(((r) cVar4.f7320l).f3813a) > 0) {
                    p049m.a aVar3 = this.f3816b;
                    aVar3.getClass();
                    p049m.d dVar = new p049m.d(aVar3);
                    aVar3.f7327m.put(dVar, Boolean.FALSE);
                    while (dVar.hasNext() && !this.g) {
                        Map.Entry entry2 = (Map.Entry) dVar.next();
                        p pVar2 = (p) entry2.getKey();
                        r rVar2 = (r) entry2.getValue();
                        while (rVar2.f3813a.compareTo(this.f3817c) < 0 && !this.g && this.f3816b.f7315o.containsKey(pVar2)) {
                            this.f3820h.add(rVar2.f3813a);
                            h hVar2 = j.Companion;
                            k kVar5 = rVar2.f3813a;
                            hVar2.getClass();
                            K3.i.e(kVar5, SentryThread.JsonKeys.STATE);
                            int iOrdinal2 = kVar5.ordinal();
                            if (iOrdinal2 == 1) {
                                jVar = j.ON_CREATE;
                            } else if (iOrdinal2 != 2) {
                                jVar = iOrdinal2 != 3 ? null : j.ON_RESUME;
                            } else {
                                jVar = j.ON_START;
                            }
                            if (jVar == null) {
                                throw new IllegalStateException("no event up from " + rVar2.f3813a);
                            }
                            rVar2.a(qVar, jVar);
                            ArrayList arrayList2 = this.f3820h;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.g = false;
        this.f3821i.c(this.f3817c);
    }
}
