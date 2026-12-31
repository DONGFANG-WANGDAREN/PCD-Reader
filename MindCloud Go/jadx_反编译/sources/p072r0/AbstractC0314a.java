package p072r0;

import C1.i;
import U.A;
import U.T;
import Z.z;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p000a.a;
import p011c0.m;
import p027g0.d;
import p027g0.e;
import p027g0.f;

/* JADX INFO: renamed from: r0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0314a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f8178k = new ArrayList(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashSet f8179l = new HashSet(1);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e f8180m;
    public final e n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Looper f8181o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public T f8182p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public m f8183q;

    public AbstractC0314a() {
        int i4 = 0;
        B b5 = null;
        this.f8180m = new e(new CopyOnWriteArrayList(), i4, b5);
        this.n = new e(new CopyOnWriteArrayList(), i4, b5);
    }

    public final e a(B b5) {
        return new e(this.f8180m.f5377c, 0, b5);
    }

    public abstract InterfaceC0338z b(B b5, i iVar, long j4);

    public final void c(C c5) {
        HashSet hashSet = this.f8179l;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(c5);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        f();
    }

    public final void h(C c5) {
        this.f8181o.getClass();
        HashSet hashSet = this.f8179l;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(c5);
        if (zIsEmpty) {
            i();
        }
    }

    public T j() {
        return null;
    }

    public abstract A k();

    public boolean l() {
        return true;
    }

    public abstract void m();

    public final void n(C c5, z zVar, m mVar) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f8181o;
        a.i(looper == null || looper == looperMyLooper);
        this.f8183q = mVar;
        T t4 = this.f8182p;
        this.f8178k.add(c5);
        if (this.f8181o == null) {
            this.f8181o = looperMyLooper;
            this.f8179l.add(c5);
            o(zVar);
        } else if (t4 != null) {
            h(c5);
            c5.a(this, t4);
        }
    }

    public abstract void o(z zVar);

    public final void p(T t4) {
        this.f8182p = t4;
        Iterator it = this.f8178k.iterator();
        while (it.hasNext()) {
            ((C) it.next()).a(this, t4);
        }
    }

    public abstract void q(InterfaceC0338z interfaceC0338z);

    public final void r(C c5) {
        ArrayList arrayList = this.f8178k;
        arrayList.remove(c5);
        if (!arrayList.isEmpty()) {
            c(c5);
            return;
        }
        this.f8181o = null;
        this.f8182p = null;
        this.f8183q = null;
        this.f8179l.clear();
        s();
    }

    public abstract void s();

    public final void t(f fVar) {
        CopyOnWriteArrayList<d> copyOnWriteArrayList = this.n.f5377c;
        for (d dVar : copyOnWriteArrayList) {
            if (dVar.f5374a == fVar) {
                copyOnWriteArrayList.remove(dVar);
            }
        }
    }

    public final void u(H h5) {
        CopyOnWriteArrayList<G> copyOnWriteArrayList = this.f8180m.f5377c;
        for (G g : copyOnWriteArrayList) {
            if (g.f8073b == h5) {
                copyOnWriteArrayList.remove(g);
            }
        }
    }

    public abstract void v(A a4);

    public void f() {
    }

    public void i() {
    }
}
