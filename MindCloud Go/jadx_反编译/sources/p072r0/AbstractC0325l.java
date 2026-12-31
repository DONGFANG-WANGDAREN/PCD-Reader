package p072r0;

import U.T;
import Z.z;
import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p000a.a;
import p011c0.m;
import p027g0.d;
import p027g0.e;

/* JADX INFO: renamed from: r0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0325l extends AbstractC0314a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final HashMap f8263r = new HashMap();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Handler f8264s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public z f8265t;

    public abstract void A(Object obj, AbstractC0314a abstractC0314a, T t4);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [r0.C, r0.i] */
    public final void B(final Object obj, AbstractC0314a abstractC0314a) {
        HashMap map = this.f8263r;
        a.i(!map.containsKey(obj));
        ?? r4 = new C() { // from class: r0.i
            @Override // p072r0.C
            public final void a(AbstractC0314a abstractC0314a2, T t4) {
                this.f8248a.A(obj, abstractC0314a2, t4);
            }
        };
        C0323j c0323j = new C0323j(this, obj);
        map.put(obj, new C0324k(abstractC0314a, r4, c0323j));
        Handler handler = this.f8264s;
        handler.getClass();
        abstractC0314a.getClass();
        e eVar = abstractC0314a.f8180m;
        eVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = eVar.f5377c;
        G g = new G();
        g.f8072a = handler;
        g.f8073b = c0323j;
        copyOnWriteArrayList.add(g);
        this.f8264s.getClass();
        e eVar2 = abstractC0314a.n;
        eVar2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = eVar2.f5377c;
        d dVar = new d();
        dVar.f5374a = c0323j;
        copyOnWriteArrayList2.add(dVar);
        z zVar = this.f8265t;
        m mVar = this.f8183q;
        mVar.getClass();
        abstractC0314a.n(r4, zVar, mVar);
        if (this.f8179l.isEmpty()) {
            abstractC0314a.c(r4);
        }
    }

    @Override // p072r0.AbstractC0314a
    public final void f() {
        for (C0324k c0324k : this.f8263r.values()) {
            c0324k.f8257a.c(c0324k.f8258b);
        }
    }

    @Override // p072r0.AbstractC0314a
    public final void i() {
        for (C0324k c0324k : this.f8263r.values()) {
            c0324k.f8257a.h(c0324k.f8258b);
        }
    }

    @Override // p072r0.AbstractC0314a
    public void m() {
        Iterator it = this.f8263r.values().iterator();
        while (it.hasNext()) {
            ((C0324k) it.next()).f8257a.m();
        }
    }

    @Override // p072r0.AbstractC0314a
    public void s() {
        HashMap map = this.f8263r;
        for (C0324k c0324k : map.values()) {
            AbstractC0314a abstractC0314a = c0324k.f8257a;
            C0323j c0323j = c0324k.f8259c;
            abstractC0314a.r(c0324k.f8258b);
            abstractC0314a.u(c0323j);
            abstractC0314a.t(c0323j);
        }
        map.clear();
    }

    public abstract B x(Object obj, B b5);

    public long y(long j4, Object obj) {
        return j4;
    }

    public int z(int i4, Object obj) {
        return i4;
    }
}
