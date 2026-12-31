package p065p3;

import A3.a;
import B3.c;
import B3.h;
import C1.i;
import N.e;
import T3.o;
import U3.AbstractC0121v;
import X3.r;
import android.content.Context;
import android.util.Log;
import h3.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p018d3.b;
import p030g3.n;
import p054n1.k;
import p095w1.g;

/* JADX INFO: loaded from: classes.dex */
public final class I implements b, InterfaceC0306f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Context f7869k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public i f7870l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k f7871m = new k();

    public static final Object a(I i4, String str, String str2, h hVar) {
        e eVar = new e(str);
        Context context = i4.f7869k;
        if (context != null) {
            Object objA = J.a(context).a(new N.i(new C0310j(eVar, str2, null), null), hVar);
            return objA == a.f67k ? objA : p097w3.h.f9088a;
        }
        K3.i.g("context");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0076, code lost:
    
        if (r13 == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b5, code lost:
    
        if (r13 == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b7, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00b5 -> B:35:0x00b8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(I i4, List list, c cVar) {
        u uVar;
        Set setD;
        Map linkedHashMap;
        Map map;
        Set set;
        int i5;
        Iterator it;
        e eVar;
        Context context;
        Object objC;
        if (cVar instanceof u) {
            uVar = (u) cVar;
            int i6 = uVar.u;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                uVar.u = i6 - Integer.MIN_VALUE;
            } else {
                uVar = new u(i4, cVar);
            }
        } else {
            uVar = new u(i4, cVar);
        }
        Object objC2 = uVar.f7938s;
        a aVar = a.f67k;
        int i7 = uVar.u;
        if (i7 != 0) {
            if (i7 == 1) {
                linkedHashMap = uVar.f7934o;
                setD = uVar.n;
                g.n(objC2);
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i5 = uVar.f7937r;
                eVar = uVar.f7936q;
                it = uVar.f7935p;
                map = uVar.f7934o;
                set = uVar.n;
                g.n(objC2);
            }
            if (J.b(eVar.f1250a, objC2, set) && (objC = J.c(objC2, i4.f7871m)) != null) {
                map.put(eVar.f1250a, objC);
            }
            if (it.hasNext()) {
                return map;
            }
            eVar = (e) it.next();
            uVar.n = set;
            uVar.f7934o = map;
            uVar.f7935p = it;
            uVar.f7936q = eVar;
            uVar.f7937r = i5;
            uVar.u = 2;
            context = i4.f7869k;
            if (context == null) {
                K3.i.g("context");
                throw null;
            }
            objC2 = r.c(new n(J.a(context).getData(), eVar, 3), uVar);
        } else {
            g.n(objC2);
            setD = list != null ? p100x3.g.D(list) : null;
            linkedHashMap = new LinkedHashMap();
            uVar.n = setD;
            uVar.f7934o = linkedHashMap;
            uVar.u = 1;
            Context context2 = i4.f7869k;
            if (context2 == null) {
                K3.i.g("context");
                throw null;
            }
            objC2 = r.c(new n(24, J.a(context2).getData()), uVar);
        }
        Set set2 = (Set) objC2;
        if (set2 == null) {
            return linkedHashMap;
        }
        map = linkedHashMap;
        set = setD;
        i5 = 0;
        it = set2.iterator();
        if (it.hasNext()) {
            return map;
        }
        eVar = (e) it.next();
        uVar.n = set;
        uVar.f7934o = map;
        uVar.f7935p = it;
        uVar.f7936q = eVar;
        uVar.f7937r = i5;
        uVar.u = 2;
        context = i4.f7869k;
        if (context == null) {
            K3.i.g("context");
            throw null;
        }
        objC2 = r.c(new n(J.a(context).getData(), eVar, 3), uVar);
    }

    @Override // p065p3.InterfaceC0306f
    public final Double c(String str, C0307g c0307g) throws Throwable {
        K3.r rVar = new K3.r();
        AbstractC0121v.j(new q(str, this, rVar, null));
        return (Double) rVar.f900k;
    }

    @Override // p065p3.InterfaceC0306f
    public final void d(String str, boolean z4, C0307g c0307g) throws Throwable {
        AbstractC0121v.j(new A(str, this, z4, null));
    }

    @Override // p065p3.InterfaceC0306f
    public final void f(String str, String str2, C0307g c0307g) throws Throwable {
        AbstractC0121v.j(new H(this, str, str2, null));
    }

    @Override // p065p3.InterfaceC0306f
    public final void h(List list, C0307g c0307g) throws Throwable {
        AbstractC0121v.j(new C0309i(this, list, null));
    }

    @Override // p065p3.InterfaceC0306f
    public final void i(String str, String str2, C0307g c0307g) throws Throwable {
        AbstractC0121v.j(new E(this, str, str2, null));
    }

    @Override // p065p3.InterfaceC0306f
    public final List j(List list, C0307g c0307g) {
        return p100x3.g.B(((Map) AbstractC0121v.j(new t(this, list, null))).keySet());
    }

    @Override // p065p3.InterfaceC0306f
    public final Long k(String str, C0307g c0307g) throws Throwable {
        K3.r rVar = new K3.r();
        AbstractC0121v.j(new s(str, this, rVar, null));
        return (Long) rVar.f900k;
    }

    @Override // p065p3.InterfaceC0306f
    public final void l(String str, double d, C0307g c0307g) throws Throwable {
        AbstractC0121v.j(new D(str, this, d, null));
    }

    @Override // p065p3.InterfaceC0306f
    public final ArrayList m(String str, C0307g c0307g) throws Throwable {
        List list;
        String strQ = q(str, c0307g);
        if (strQ == null || o.i0(strQ, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!") || !o.i0(strQ, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") || (list = (List) J.c(strQ, this.f7871m)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof String) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p065p3.InterfaceC0306f
    public final Boolean n(String str, C0307g c0307g) throws Throwable {
        K3.r rVar = new K3.r();
        AbstractC0121v.j(new o(str, this, rVar, null));
        return (Boolean) rVar.f900k;
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        K3.i.e(aVar, "binding");
        f fVar = aVar.f5011b;
        K3.i.d(fVar, "getBinaryMessenger(...)");
        Context context = aVar.f5010a;
        K3.i.d(context, "getApplicationContext(...)");
        this.f7869k = context;
        try {
            InterfaceC0306f.f7890e.getClass();
            C0305e.b(fVar, this, "data_store");
            this.f7870l = new i(fVar, context, this.f7871m);
        } catch (Exception e5) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesPlugin", e5);
        }
        new C0301a().onAttachedToEngine(aVar);
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        K3.i.e(aVar, "binding");
        f fVar = aVar.f5011b;
        K3.i.d(fVar, "getBinaryMessenger(...)");
        InterfaceC0306f.f7890e.getClass();
        C0305e.b(fVar, null, "data_store");
        i iVar = this.f7870l;
        if (iVar != null) {
            C0305e.b((f) iVar.f205l, null, "shared_preferences");
        }
        this.f7870l = null;
    }

    @Override // p065p3.InterfaceC0306f
    public final String q(String str, C0307g c0307g) throws Throwable {
        K3.r rVar = new K3.r();
        AbstractC0121v.j(new w(str, this, rVar, null));
        return (String) rVar.f900k;
    }

    @Override // p065p3.InterfaceC0306f
    public final Map t(List list, C0307g c0307g) {
        return (Map) AbstractC0121v.j(new C0311k(this, list, null));
    }

    @Override // p065p3.InterfaceC0306f
    public final void u(String str, long j4, C0307g c0307g) throws Throwable {
        AbstractC0121v.j(new G(str, this, j4, null));
    }

    @Override // p065p3.InterfaceC0306f
    public final M v(String str, C0307g c0307g) throws Throwable {
        String strQ = q(str, c0307g);
        if (strQ == null) {
            return null;
        }
        if (o.i0(strQ, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
            return new M(strQ, K.JSON_ENCODED);
        }
        return o.i0(strQ, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") ? new M(null, K.PLATFORM_ENCODED) : new M(null, K.UNEXPECTED_STRING);
    }

    @Override // p065p3.InterfaceC0306f
    public final void w(String str, List list, C0307g c0307g) throws Throwable {
        AbstractC0121v.j(new B(this, str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu".concat(this.f7871m.c(list)), null));
    }
}
