package p006b0;

import U.T;
import X.D;
import X.G;
import Z.z;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p011c0.f;
import p011c0.m;
import p027g0.d;
import p027g0.e;
import p072r0.AbstractC0314a;
import p072r0.C;
import p072r0.C0333u;
import p072r0.C0336x;
import p072r0.InterfaceC0338z;
import p072r0.f0;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f4176a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final L f4179e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f4181h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final D f4182i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4184k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public z f4185l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f0 f4183j = new f0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IdentityHashMap f4178c = new IdentityHashMap();
    public final HashMap d = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4177b = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f4180f = new HashMap();
    public final HashSet g = new HashSet();

    public d0(L l3, f fVar, D d, m mVar) {
        this.f4176a = mVar;
        this.f4179e = l3;
        this.f4181h = fVar;
        this.f4182i = d;
    }

    public final T a(int i4, ArrayList arrayList, f0 f0Var) {
        if (!arrayList.isEmpty()) {
            this.f4183j = f0Var;
            for (int i5 = i4; i5 < arrayList.size() + i4; i5++) {
                c0 c0Var = (c0) arrayList.get(i5 - i4);
                ArrayList arrayList2 = this.f4177b;
                if (i5 > 0) {
                    c0 c0Var2 = (c0) arrayList2.get(i5 - 1);
                    c0Var.d = c0Var2.f4168a.y.f8281b.o() + c0Var2.d;
                    c0Var.f4171e = false;
                    c0Var.f4170c.clear();
                } else {
                    c0Var.d = 0;
                    c0Var.f4171e = false;
                    c0Var.f4170c.clear();
                }
                int iO = c0Var.f4168a.y.f8281b.o();
                for (int i6 = i5; i6 < arrayList2.size(); i6++) {
                    ((c0) arrayList2.get(i6)).d += iO;
                }
                arrayList2.add(i5, c0Var);
                this.d.put(c0Var.f4169b, c0Var);
                if (this.f4184k) {
                    e(c0Var);
                    if (this.f4178c.isEmpty()) {
                        this.g.add(c0Var);
                    } else {
                        b0 b0Var = (b0) this.f4180f.get(c0Var);
                        if (b0Var != null) {
                            b0Var.f4155a.c(b0Var.f4156b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final T b() {
        ArrayList arrayList = this.f4177b;
        if (arrayList.isEmpty()) {
            return T.f2116a;
        }
        int iO = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            c0 c0Var = (c0) arrayList.get(i4);
            c0Var.d = iO;
            iO += c0Var.f4168a.y.f8281b.o();
        }
        return new k0(arrayList, this.f4183j);
    }

    public final void c() {
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            c0 c0Var = (c0) it.next();
            if (c0Var.f4170c.isEmpty()) {
                b0 b0Var = (b0) this.f4180f.get(c0Var);
                if (b0Var != null) {
                    b0Var.f4155a.c(b0Var.f4156b);
                }
                it.remove();
            }
        }
    }

    public final void d(c0 c0Var) {
        if (c0Var.f4171e && c0Var.f4170c.isEmpty()) {
            b0 b0Var = (b0) this.f4180f.remove(c0Var);
            b0Var.getClass();
            a0 a0Var = b0Var.f4157c;
            AbstractC0314a abstractC0314a = b0Var.f4155a;
            abstractC0314a.r(b0Var.f4156b);
            abstractC0314a.u(a0Var);
            abstractC0314a.t(a0Var);
            this.g.remove(c0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [b0.W, r0.C] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e(c0 c0Var) {
        C0336x c0336x = c0Var.f4168a;
        ?? r4 = new C() { // from class: b0.W
            @Override // p072r0.C
            public final void a(AbstractC0314a abstractC0314a, T t4) {
                D d = this.f4124a.f4179e.f4073r;
                d.d(2);
                d.e(22);
            }
        };
        a0 a0Var = new a0(this, c0Var);
        this.f4180f.put(c0Var, new b0(c0336x, r4, a0Var));
        String str = G.f2730a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        Handler handler = new Handler(looperMyLooper, null);
        c0336x.getClass();
        e eVar = c0336x.f8180m;
        eVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = eVar.f5377c;
        p072r0.G g = new p072r0.G();
        g.f8072a = handler;
        g.f8073b = a0Var;
        copyOnWriteArrayList.add(g);
        Looper looperMyLooper2 = Looper.myLooper();
        if (looperMyLooper2 == null) {
            looperMyLooper2 = Looper.getMainLooper();
        }
        new Handler(looperMyLooper2, null);
        e eVar2 = c0336x.n;
        eVar2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = eVar2.f5377c;
        d dVar = new d();
        dVar.f5374a = a0Var;
        copyOnWriteArrayList2.add(dVar);
        c0336x.n(r4, this.f4185l, this.f4176a);
    }

    public final void f(InterfaceC0338z interfaceC0338z) {
        IdentityHashMap identityHashMap = this.f4178c;
        c0 c0Var = (c0) identityHashMap.remove(interfaceC0338z);
        c0Var.getClass();
        c0Var.f4168a.q(interfaceC0338z);
        c0Var.f4170c.remove(((C0333u) interfaceC0338z).f8288k);
        if (!identityHashMap.isEmpty()) {
            c();
        }
        d(c0Var);
    }

    public final void g(int i4, int i5) {
        for (int i6 = i5 - 1; i6 >= i4; i6--) {
            ArrayList arrayList = this.f4177b;
            c0 c0Var = (c0) arrayList.remove(i6);
            this.d.remove(c0Var.f4169b);
            int i7 = -c0Var.f4168a.y.f8281b.o();
            for (int i8 = i6; i8 < arrayList.size(); i8++) {
                ((c0) arrayList.get(i8)).d += i7;
            }
            c0Var.f4171e = true;
            if (this.f4184k) {
                d(c0Var);
            }
        }
    }
}
