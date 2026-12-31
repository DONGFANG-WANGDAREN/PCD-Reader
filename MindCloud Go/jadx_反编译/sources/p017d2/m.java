package p017d2;

import A2.j;
import B.b;
import C1.i;
import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import p006b0.f0;
import p008b2.a;
import p011c0.e;
import p013c2.c;
import p013c2.f;
import p013c2.g;
import p013c2.h;
import p013c2.k;
import p021e2.s;
import p053n0.n;
import p084t2.d;

/* JADX INFO: loaded from: classes.dex */
public final class m implements g, h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f4969c;
    public final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f4970e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4972h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w f4973i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4974j;
    public final /* synthetic */ d n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedList f4968b = new LinkedList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f4971f = new HashSet();
    public final HashMap g = new HashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f4975k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f4976l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4977m = 0;

    public m(d dVar, f fVar) {
        this.n = dVar;
        Looper looper = dVar.f4961w.getLooper();
        i iVarA = fVar.a();
        e eVar = new e((String) iVarA.f206m, (String) iVarA.n, (p057o.f) iVarA.f205l);
        p000a.a aVar = (p000a.a) fVar.f4528c.f2005l;
        s.d(aVar);
        c cVarD = aVar.d(fVar.f4526a, looper, eVar, fVar.d, this, this);
        String str = fVar.f4527b;
        if (str != null && (cVarD instanceof com.google.android.gms.common.internal.a)) {
            ((com.google.android.gms.common.internal.a) cVarD).f4588B = str;
        }
        if (str != null && (cVarD instanceof h)) {
            j.r(cVarD);
            throw null;
        }
        this.f4969c = cVarD;
        this.d = fVar.f4529e;
        this.f4970e = new j(1);
        this.f4972h = fVar.f4530f;
        if (!cVarD.l()) {
            this.f4973i = null;
            return;
        }
        Context context = dVar.f4954o;
        p052m2.f fVar2 = dVar.f4961w;
        i iVarA2 = fVar.a();
        this.f4973i = new w(context, fVar2, new e((String) iVarA2.f206m, (String) iVarA2.n, (p057o.f) iVarA2.f205l));
    }

    @Override // p013c2.h
    public final void a(a aVar) {
        o(aVar, null);
    }

    @Override // p013c2.g
    public final void b(int i4) {
        Looper looperMyLooper = Looper.myLooper();
        p052m2.f fVar = this.n.f4961w;
        if (looperMyLooper == fVar.getLooper()) {
            i(i4);
        } else {
            fVar.post(new I1.c(i4, 2, this));
        }
    }

    public final void c(a aVar) {
        HashSet hashSet = this.f4971f;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (s.f(aVar, a.f4327o)) {
                this.f4969c.h();
            }
            throw null;
        }
    }

    @Override // p013c2.g
    public final void d() {
        Looper looperMyLooper = Looper.myLooper();
        p052m2.f fVar = this.n.f4961w;
        if (looperMyLooper == fVar.getLooper()) {
            h();
        } else {
            fVar.post(new b(4, this));
        }
    }

    public final void e(Status status) {
        s.b(this.n.f4961w);
        f(status, null, false);
    }

    public final void f(Status status, Exception exc, boolean z4) {
        s.b(this.n.f4961w);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f4968b.iterator();
        while (it.hasNext()) {
            q qVar = (q) it.next();
            if (!z4 || qVar.f4985a == 2) {
                if (status != null) {
                    qVar.c(status);
                } else {
                    qVar.d(exc);
                }
                it.remove();
            }
        }
    }

    public final void g() {
        LinkedList linkedList = this.f4968b;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            q qVar = (q) arrayList.get(i4);
            if (!this.f4969c.isConnected()) {
                return;
            }
            if (k(qVar)) {
                linkedList.remove(qVar);
            }
        }
    }

    public final void h() {
        c cVar = this.f4969c;
        d dVar = this.n;
        s.b(dVar.f4961w);
        this.f4976l = null;
        c(a.f4327o);
        p052m2.f fVar = dVar.f4961w;
        if (this.f4974j) {
            b bVar = this.d;
            fVar.removeMessages(11, bVar);
            fVar.removeMessages(9, bVar);
            this.f4974j = false;
        }
        Iterator it = this.g.values().iterator();
        while (it.hasNext()) {
            j jVar = ((u) it.next()).f4996a;
            try {
                ((n) ((f0) jVar.f4966m).f4220b).accept(cVar, new d());
            } catch (DeadObjectException unused) {
                b(3);
                cVar.b("DeadObjectException thrown while calling register listener method.");
            } catch (RemoteException unused2) {
                it.remove();
            }
        }
        g();
        j();
    }

    public final void i(int i4) {
        d dVar = this.n;
        p052m2.f fVar = dVar.f4961w;
        s.b(dVar.f4961w);
        this.f4976l = null;
        this.f4974j = true;
        String strI = this.f4969c.i();
        j jVar = this.f4970e;
        jVar.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i4 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i4 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (strI != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(strI);
        }
        jVar.l0(true, new Status(20, sb.toString(), null, null));
        b bVar = this.d;
        fVar.sendMessageDelayed(Message.obtain(fVar, 9, bVar), 5000L);
        fVar.sendMessageDelayed(Message.obtain(fVar, 11, bVar), 120000L);
        ((SparseIntArray) dVar.f4956q.f4965l).clear();
        Iterator it = this.g.values().iterator();
        while (it.hasNext()) {
            ((u) it.next()).getClass();
        }
    }

    public final void j() {
        d dVar = this.n;
        p052m2.f fVar = dVar.f4961w;
        b bVar = this.d;
        fVar.removeMessages(12, bVar);
        fVar.sendMessageDelayed(fVar.obtainMessage(12, bVar), dVar.f4951k);
    }

    public final boolean k(q qVar) {
        p008b2.c cVar;
        if (qVar == null) {
            j jVar = this.f4970e;
            c cVar2 = this.f4969c;
            qVar.f(jVar, cVar2.l());
            try {
                qVar.e(this);
                return true;
            } catch (DeadObjectException unused) {
                b(1);
                cVar2.b("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        p008b2.c[] cVarArrB = qVar.b(this);
        if (cVarArrB == null || cVarArrB.length == 0) {
            cVar = null;
            break;
        }
        p008b2.c[] cVarArrG = this.f4969c.g();
        if (cVarArrG == null) {
            cVarArrG = new p008b2.c[0];
        }
        p057o.e eVar = new p057o.e(cVarArrG.length);
        for (p008b2.c cVar3 : cVarArrG) {
            eVar.put(cVar3.f4334k, Long.valueOf(cVar3.a()));
        }
        int length = cVarArrB.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                cVar = null;
                break;
            }
            cVar = cVarArrB[i4];
            Long l3 = (Long) eVar.get(cVar.f4334k);
            if (l3 == null || l3.longValue() < cVar.a()) {
                break;
            }
            i4++;
        }
        if (cVar == null) {
            j jVar2 = this.f4970e;
            c cVar4 = this.f4969c;
            qVar.f(jVar2, cVar4.l());
            try {
                qVar.e(this);
                return true;
            } catch (DeadObjectException unused2) {
                b(1);
                cVar4.b("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        Log.w("GoogleApiManager", this.f4969c.getClass().getName() + " could not execute call because it requires feature (" + cVar.f4334k + ", " + cVar.a() + ").");
        if (!this.n.x || !qVar.a(this)) {
            qVar.d(new k(cVar));
            return true;
        }
        n nVar = new n(this.d, cVar);
        int iIndexOf = this.f4975k.indexOf(nVar);
        if (iIndexOf >= 0) {
            n nVar2 = (n) this.f4975k.get(iIndexOf);
            this.n.f4961w.removeMessages(15, nVar2);
            p052m2.f fVar = this.n.f4961w;
            fVar.sendMessageDelayed(Message.obtain(fVar, 15, nVar2), 5000L);
        } else {
            this.f4975k.add(nVar);
            p052m2.f fVar2 = this.n.f4961w;
            fVar2.sendMessageDelayed(Message.obtain(fVar2, 15, nVar), 5000L);
            p052m2.f fVar3 = this.n.f4961w;
            fVar3.sendMessageDelayed(Message.obtain(fVar3, 16, nVar), 120000L);
            a aVar = new a(2, null);
            if (!l(aVar)) {
                this.n.b(aVar, this.f4972h);
            }
        }
        return false;
    }

    public final boolean l(a aVar) {
        synchronized (d.f4948A) {
        }
        return false;
    }

    public final void m() {
        d dVar = this.n;
        s.b(dVar.f4961w);
        c cVar = this.f4969c;
        if (cVar.isConnected() || cVar.f()) {
            return;
        }
        try {
            j jVar = dVar.f4956q;
            Context context = dVar.f4954o;
            SparseIntArray sparseIntArray = (SparseIntArray) jVar.f4965l;
            s.d(context);
            int iD = cVar.d();
            int iB = ((SparseIntArray) jVar.f4965l).get(iD, -1);
            if (iB == -1) {
                iB = 0;
                int i4 = 0;
                while (true) {
                    if (i4 >= sparseIntArray.size()) {
                        iB = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray.keyAt(i4);
                    if (iKeyAt > iD && sparseIntArray.get(iKeyAt) == 0) {
                        break;
                    } else {
                        i4++;
                    }
                }
                if (iB == -1) {
                    iB = ((p008b2.d) jVar.f4966m).b(context, iD);
                }
                sparseIntArray.put(iD, iB);
            }
            if (iB != 0) {
                a aVar = new a(iB, null);
                Log.w("GoogleApiManager", "The service for " + cVar.getClass().getName() + " is not available: " + aVar.toString());
                o(aVar, null);
                return;
            }
            o oVar = new o(dVar, cVar, this.d);
            if (cVar.l()) {
                w wVar = this.f4973i;
                s.d(wVar);
                Handler handler = wVar.d;
                e eVar = wVar.g;
                p079s2.a aVar2 = wVar.f5003h;
                if (aVar2 != null) {
                    aVar2.k();
                }
                eVar.f4421f = Integer.valueOf(System.identityHashCode(wVar));
                wVar.f5003h = (p079s2.a) wVar.f5001e.d(wVar.f5000c, handler.getLooper(), eVar, (p074r2.a) eVar.f4420e, wVar, wVar);
                wVar.f5004i = oVar;
                Set set = wVar.f5002f;
                if (set == null || set.isEmpty()) {
                    handler.post(new b(6, wVar));
                } else {
                    p079s2.a aVar3 = wVar.f5003h;
                    aVar3.getClass();
                    aVar3.e(new p021e2.h(aVar3));
                }
            }
            try {
                cVar.e(oVar);
            } catch (SecurityException e5) {
                o(new a(10), e5);
            }
        } catch (IllegalStateException e6) {
            o(new a(10), e6);
        }
    }

    public final void n(q qVar) {
        s.b(this.n.f4961w);
        boolean zIsConnected = this.f4969c.isConnected();
        LinkedList linkedList = this.f4968b;
        if (zIsConnected) {
            if (k(qVar)) {
                j();
                return;
            } else {
                linkedList.add(qVar);
                return;
            }
        }
        linkedList.add(qVar);
        a aVar = this.f4976l;
        if (aVar == null || aVar.f4329l == 0 || aVar.f4330m == null) {
            m();
        } else {
            o(aVar, null);
        }
    }

    public final void o(a aVar, RuntimeException runtimeException) {
        p079s2.a aVar2;
        s.b(this.n.f4961w);
        w wVar = this.f4973i;
        if (wVar != null && (aVar2 = wVar.f5003h) != null) {
            aVar2.k();
        }
        s.b(this.n.f4961w);
        this.f4976l = null;
        ((SparseIntArray) this.n.f4956q.f4965l).clear();
        c(aVar);
        if ((this.f4969c instanceof p029g2.d) && aVar.f4329l != 24) {
            d dVar = this.n;
            dVar.f4952l = true;
            p052m2.f fVar = dVar.f4961w;
            fVar.sendMessageDelayed(fVar.obtainMessage(19), 300000L);
        }
        if (aVar.f4329l == 4) {
            e(d.f4950z);
            return;
        }
        if (this.f4968b.isEmpty()) {
            this.f4976l = aVar;
            return;
        }
        if (runtimeException != null) {
            s.b(this.n.f4961w);
            f(null, runtimeException, false);
            return;
        }
        if (!this.n.x) {
            e(d.c(this.d, aVar));
            return;
        }
        f(d.c(this.d, aVar), null, true);
        if (this.f4968b.isEmpty() || l(aVar) || this.n.b(aVar, this.f4972h)) {
            return;
        }
        if (aVar.f4329l == 18) {
            this.f4974j = true;
        }
        if (!this.f4974j) {
            e(d.c(this.d, aVar));
            return;
        }
        d dVar2 = this.n;
        b bVar = this.d;
        p052m2.f fVar2 = dVar2.f4961w;
        fVar2.sendMessageDelayed(Message.obtain(fVar2, 9, bVar), 5000L);
    }

    public final void p(a aVar) {
        s.b(this.n.f4961w);
        c cVar = this.f4969c;
        cVar.b("onSignInFailed for " + cVar.getClass().getName() + " with " + String.valueOf(aVar));
        o(aVar, null);
    }

    public final void q() {
        s.b(this.n.f4961w);
        Status status = d.y;
        e(status);
        this.f4970e.l0(false, status);
        for (g gVar : (g[]) this.g.keySet().toArray(new g[0])) {
            n(new x(gVar, new d()));
        }
        c(new a(4));
        c cVar = this.f4969c;
        if (cVar.isConnected()) {
            cVar.j(new p004a3.b(7, this));
        }
    }
}
