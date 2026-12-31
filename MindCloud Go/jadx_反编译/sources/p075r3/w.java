package p075r3;

import C1.i;
import F0.e;
import L2.b0;
import U.A;
import U.C0079d;
import U.C0092q;
import U.J;
import U.U;
import U.V;
import U.Z;
import X.AbstractC0126a;
import X.C;
import X.C0131f;
import X.D;
import X.G;
import X.k;
import X.l;
import X.m;
import X.n;
import X.z;
import Y.r;
import android.content.Context;
import android.os.Build;
import android.view.Surface;
import h3.f;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import p000a.a;
import p006b0.B;
import p006b0.C0176k;
import p006b0.C0178m;
import p006b0.C0185u;
import p006b0.E;
import p006b0.H;
import p006b0.InterfaceC0180o;
import p006b0.L;
import p006b0.c0;
import p006b0.e0;
import p006b0.k0;
import p011c0.b;
import p072r0.AbstractC0314a;
import p072r0.f0;
import p080s3.c;
import p086u0.j;
import p086u0.p;
import p086u0.u;
import p091v2.C0377q;
import p091v2.I;
import p091v2.a0;
import v0.d;
import v0.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class w implements A {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f8361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextureRegistry$SurfaceProducer f8362c;
    public b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC0180o f8363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f8364f;

    /* JADX WARN: Code duplicated, block: B:29:0x0156  */
    public w(x xVar, A a4, r rVar, TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer, c cVar) {
        E e5;
        this.f8361b = xVar;
        this.f8362c = textureRegistry$SurfaceProducer;
        switch (cVar.f8493a) {
            case 0:
                Context context = cVar.f8494b;
                e eVar = cVar.f8495c;
                p pVar = new p(context);
                C0178m c0178m = new C0178m(context);
                a.u(!c0178m.f4282v);
                c0178m.f4268e = new C0176k(0, pVar);
                p072r0.A aF = eVar.f(context);
                a.u(!c0178m.f4282v);
                c0178m.d = new C0176k(1, aF);
                a.u(!c0178m.f4282v);
                c0178m.f4282v = true;
                e5 = new E(c0178m);
                break;
            default:
                Context context2 = cVar.f8494b;
                e eVar2 = cVar.f8495c;
                p pVar2 = new p(context2);
                C0178m c0178m2 = new C0178m(context2);
                a.u(!c0178m2.f4282v);
                c0178m2.f4268e = new C0176k(0, pVar2);
                p072r0.A aF2 = eVar2.f(context2);
                a.u(!c0178m2.f4282v);
                c0178m2.d = new C0176k(1, aF2);
                a.u(!c0178m2.f4282v);
                c0178m2.f4282v = true;
                e5 = new E(c0178m2);
                break;
        }
        E e6 = e5;
        this.f8363e = e6;
        e6.N();
        u uVar = e6.f3992j;
        if (uVar instanceof p) {
            e6.N();
            this.f8364f = (p) uVar;
        }
        a0 a0VarN = I.n(a4);
        e6.N();
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < a0VarN.n; i4++) {
            arrayList.add(e6.f4002s.d((A) a0VarN.get(i4)));
        }
        e6.N();
        e6.t(e6.f3991i0);
        e6.q();
        e6.f3962J++;
        ArrayList arrayList2 = e6.f4000q;
        arrayList2.clear();
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            c0 c0Var = new c0((AbstractC0314a) arrayList.get(i5), e6.f4001r);
            arrayList3.add(c0Var);
            arrayList2.add(i5, new B(c0Var.f4169b, c0Var.f4168a));
        }
        f0 f0Var = e6.f3966O;
        int size = arrayList3.size();
        f0Var.getClass();
        e6.f3966O = new f0(new Random(f0Var.f8227a.nextLong())).a(size);
        k0 k0Var = new k0(arrayList2, e6.f3966O);
        boolean zP = k0Var.p();
        int i6 = k0Var.d;
        if (!zP && -1 >= i6) {
            throw new C0092q();
        }
        int iA = k0Var.a(false);
        e0 e0VarA = e6.A(e6.f3991i0, k0Var, e6.B(k0Var, iA, -9223372036854775807L));
        int i7 = e0VarA.f4200e;
        if (i7 == 1) {
            i7 = 1;
        } else if (k0Var.p()) {
            i7 = 4;
        } else if (iA != -1) {
            if (iA >= i6) {
                i7 = 4;
            } else {
                i7 = 2;
            }
        }
        e0 e0VarZ = E.z(e0VarA, i7);
        e6.f3997m.f4073r.a(17, new H(arrayList3, e6.f3966O, iA, G.M(-9223372036854775807L))).b();
        e6.L(e0VarZ, 0, (e6.f3991i0.f4198b.f8058a.equals(e0VarZ.f4198b.f8058a) || e6.f3991i0.f4197a.p()) ? false : true, 4, e6.r(e0VarZ), -1);
        ((E) this.f8363e).D();
        InterfaceC0180o interfaceC0180o = this.f8363e;
        ((E) interfaceC0180o).n.a(a(interfaceC0180o, textureRegistry$SurfaceProducer));
        InterfaceC0180o interfaceC0180o2 = this.f8363e;
        boolean z4 = rVar.f3078a;
        C0079d c0079d = new C0079d(3);
        int i8 = !z4 ? 1 : 0;
        E e7 = (E) interfaceC0180o2;
        n nVar = e7.n;
        e7.N();
        if (e7.f3986f0) {
            return;
        }
        if (!Objects.equals(e7.f3977Z, c0079d)) {
            e7.f3977Z = c0079d;
            e7.F(1, 3, c0079d);
            nVar.c(20, new E0.a(10, c0079d));
        }
        L l3 = e7.f3997m;
        C0079d c0079d2 = e7.f3977Z;
        D d = l3.f4073r;
        d.getClass();
        C cB = D.b();
        cB.f2724a = d.f2726a.obtainMessage(31, i8, 0, c0079d2);
        cB.b();
        nVar.b();
    }

    public abstract h a(InterfaceC0180o interfaceC0180o, TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer);

    public void b() {
        String str;
        boolean zB;
        Context context;
        b bVar = this.d;
        if (bVar != null) {
            f fVar = (f) bVar.f4413k;
            String str2 = (String) bVar.f4414l;
            A.f8305a.getClass();
            z.b(fVar, null, str2);
        }
        E e5 = (E) this.f8363e;
        e5.getClass();
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(e5)));
        sb.append(" [AndroidXMedia3/1.9.2] [");
        sb.append(G.f2730a);
        sb.append("] [");
        HashSet hashSet = U.B.f2030a;
        synchronized (U.B.class) {
            str = U.B.f2031b;
        }
        sb.append(str);
        sb.append("]");
        AbstractC0126a.j("ExoPlayerImpl", sb.toString());
        e5.N();
        e5.f4006z.a();
        e5.f3953A.d(false);
        e5.f3954B.d(false);
        i iVar = e5.f3958F;
        if (iVar != null && Build.VERSION.SDK_INT >= 34 && (context = (Context) ((WeakReference) iVar.f205l).get()) != null) {
            context.unregisterDeviceIdChangeListener((p006b0.C) iVar.f206m);
        }
        z zVar = e5.f3957E;
        zVar.f2831f.f2726a.removeCallbacksAndMessages(null);
        E e6 = zVar.f2827a;
        X.u uVar = zVar.f2828b;
        e6.N();
        n nVar = e6.n;
        uVar.getClass();
        nVar.f();
        CopyOnWriteArraySet<m> copyOnWriteArraySet = nVar.d;
        for (m mVar : copyOnWriteArraySet) {
            if (mVar.f2773a.equals(uVar)) {
                l lVar = nVar.f2778c;
                mVar.d = true;
                if (lVar != null && mVar.f2775c) {
                    mVar.f2775c = false;
                    lVar.a(mVar.f2773a, mVar.f2774b.b());
                }
                copyOnWriteArraySet.remove(mVar);
            }
        }
        L l3 = e5.f3997m;
        if (l3.f4044T || !l3.f4075t.getThread().isAlive()) {
            zB = true;
        } else {
            l3.f4044T = true;
            C0131f c0131f = new C0131f(l3.f4078z);
            l3.f4073r.a(7, c0131f).b();
            zB = c0131f.b(l3.f4030E);
        }
        if (!zB) {
            e5.n.e(10, new A0.a(17));
        }
        e5.n.d();
        e5.f3994k.f2726a.removeCallbacksAndMessages(null);
        d dVar = e5.f4004v;
        p011c0.f fVar2 = e5.f4003t;
        CopyOnWriteArrayList<v0.c> copyOnWriteArrayList = ((g) dVar).f8855c.f299a;
        for (v0.c cVar : copyOnWriteArrayList) {
            if (cVar.f8839b == fVar2) {
                cVar.f8840c = true;
                copyOnWriteArrayList.remove(cVar);
            }
        }
        e0 e0Var = e5.f3991i0;
        if (e0Var.f4209p) {
            e5.f3991i0 = e0Var.a();
        }
        e0 e0VarZ = E.z(e5.f3991i0, 1);
        e5.f3991i0 = e0VarZ;
        e0 e0VarC = e0VarZ.c(e0VarZ.f4198b);
        e5.f3991i0 = e0VarC;
        e0VarC.f4210q = e0VarC.f4212s;
        e5.f3991i0.f4211r = 0L;
        p011c0.f fVar3 = e5.f4003t;
        D d = fVar3.f4427h;
        d.getClass();
        d.c(new b0(13, fVar3));
        e5.E();
        Surface surface = e5.f3972U;
        if (surface != null) {
            surface.release();
            e5.f3972U = null;
        }
        C0377q c0377q = W.c.f2546b;
        e5.f3986f0 = true;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v0 ??, still in use, count: 1, list:
          (r9v0 ?? I:??[OBJECT, ARRAY]) from 0x0089: INVOKE (r0v0 ?? I:java.util.ArrayList), (r9v0 ?? I:??[OBJECT, ARRAY]) VIRTUAL call: java.util.ArrayList.add(java.lang.Object):boolean A[MD:(E):boolean (c)] (LINE:138)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public final p075r3.n c() {
        /*
            r22 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = r22
            b0.o r2 = r1.f8363e
            b0.E r2 = (p006b0.E) r2
            r2.N()
            b0.e0 r2 = r2.f3991i0
            u0.v r2 = r2.f4203i
            U.a0 r2 = r2.d
            r4 = 0
        L15:
            v2.I r5 = r2.f2171a
            int r5 = r5.size()
            if (r4 >= r5) goto L97
            v2.I r5 = r2.f2171a
            java.lang.Object r5 = r5.get(r4)
            U.Z r5 = (U.Z) r5
            U.U r6 = r5.f2161b
            int r6 = r6.f2119c
            r7 = 1
            if (r6 != r7) goto L91
            r6 = 0
        L2d:
            int r7 = r5.f2160a
            if (r6 >= r7) goto L91
            U.U r7 = r5.f2161b
            U.p[] r7 = r7.d
            r7 = r7[r6]
            boolean[] r8 = r5.f2163e
            boolean r16 = r8[r6]
            r3.g r9 = new r3.g
            long r10 = (long) r4
            long r12 = (long) r6
            java.lang.String r14 = r7.f2256b
            java.lang.String r15 = r7.d
            int r8 = r7.f2262j
            r3 = -1
            r17 = 0
            r21 = r4
            if (r8 == r3) goto L52
            long r3 = (long) r8
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            goto L54
        L52:
            r3 = r17
        L54:
            int r4 = r7.f2246G
            r8 = -1
            r18 = r9
            if (r4 == r8) goto L61
            long r8 = (long) r4
            java.lang.Long r4 = java.lang.Long.valueOf(r8)
            goto L63
        L61:
            r4 = r17
        L63:
            int r8 = r7.f2245F
            r9 = -1
            if (r8 == r9) goto L70
            long r8 = (long) r8
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            r19 = r8
            goto L72
        L70:
            r19 = r17
        L72:
            java.lang.String r7 = r7.f2263k
            if (r7 == 0) goto L7f
            r20 = r7
            r17 = r3
            r9 = r18
        L7c:
            r18 = r4
            goto L86
        L7f:
            r20 = r17
            r9 = r18
            r17 = r3
            goto L7c
        L86:
            r9.<init>(r10, r12, r14, r15, r16, r17, r18, r19, r20)
            r0.add(r9)
            int r6 = r6 + 1
            r4 = r21
            goto L2d
        L91:
            r21 = r4
            int r4 = r21 + 1
            goto L15
        L97:
            r3.n r2 = new r3.n
            r2.<init>(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p075r3.w.c():r3.n");
    }

    public final void d(long j4, long j5) {
        int i4;
        j jVar;
        j jVar2;
        p pVar = this.f8364f;
        if (pVar == null) {
            throw new IllegalStateException("Cannot select audio track: track selector is null");
        }
        E e5 = (E) this.f8363e;
        e5.N();
        U.a0 a0Var = e5.f3991i0.f4203i.d;
        if (j4 < 0 || j4 >= a0Var.f2171a.size()) {
            throw new IllegalArgumentException("Cannot select audio track: groupIndex " + j4 + " is out of bounds (available groups: " + a0Var.f2171a.size() + ")");
        }
        Z z4 = (Z) a0Var.f2171a.get((int) j4);
        U u = z4.f2161b;
        int i5 = z4.f2160a;
        if (u.f2119c != 1) {
            StringBuilder sb = new StringBuilder("Cannot select audio track: group at index ");
            sb.append(j4);
            sb.append(" is not an audio track (type: ");
            throw new IllegalArgumentException(p066q.a.e(sb, z4.f2161b.f2119c, ")"));
        }
        if (j5 < 0 || (i4 = (int) j5) >= i5) {
            throw new IllegalArgumentException("Cannot select audio track: trackIndex " + j5 + " is out of bounds (available tracks in group: " + i5 + ")");
        }
        V v4 = new V(u, i4);
        U u4 = v4.f2121a;
        synchronized (pVar.f8626c) {
            jVar = pVar.f8628f;
        }
        jVar.getClass();
        p086u0.i iVar = new p086u0.i(jVar);
        int i6 = u4.f2119c;
        Iterator it = iVar.u.values().iterator();
        while (it.hasNext()) {
            if (((V) it.next()).f2121a.f2119c == i6) {
                it.remove();
            }
        }
        iVar.u.put(u4, v4);
        j jVar3 = new j(iVar);
        pVar.h(jVar3);
        synchronized (pVar.f8626c) {
            jVar2 = pVar.f8628f;
        }
        p086u0.i iVar2 = new p086u0.i(jVar2);
        iVar2.a(jVar3);
        pVar.h(new j(iVar2));
    }

    public final void e(boolean z4) {
        int i4 = z4 ? 2 : 0;
        E e5 = (E) this.f8363e;
        n nVar = e5.n;
        e5.N();
        if (e5.f3961I != i4) {
            e5.f3961I = i4;
            D d = e5.f3997m.f4073r;
            d.getClass();
            C cB = D.b();
            cB.f2724a = d.f2726a.obtainMessage(11, i4, 0);
            cB.b();
            nVar.c(8, new C0185u(i4, 0));
            e5.J();
            nVar.b();
        }
    }

    public final void f(double d) {
        J j4 = new J((float) d);
        E e5 = (E) this.f8363e;
        e5.N();
        if (e5.f3991i0.f4208o.equals(j4)) {
            return;
        }
        e0 e0VarG = e5.f3991i0.g(j4);
        e5.f3962J++;
        e5.f3997m.f4073r.a(4, j4).b();
        e5.L(e0VarG, 0, false, 5, -9223372036854775807L, -1);
    }

    public final void g(double d) {
        float fMax = (float) Math.max(0.0d, Math.min(1.0d, d));
        E e5 = (E) this.f8363e;
        e5.N();
        final float fI = G.i(fMax, 0.0f, 1.0f);
        if (e5.f3978a0 == fI) {
            return;
        }
        e5.f3978a0 = fI;
        e5.f3997m.f4073r.a(32, Float.valueOf(fI)).b();
        e5.n.e(22, new k() { // from class: b0.t
            @Override // X.k
            public final void invoke(Object obj) {
                ((U.L) obj).q(fI);
            }
        });
    }
}
