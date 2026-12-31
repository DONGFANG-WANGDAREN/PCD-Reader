package p006b0;

import B.c;
import C1.i;
import U.C0091p;
import U.T;
import U.U;
import U.V;
import U.Z;
import V.b;
import X.AbstractC0126a;
import X.G;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import io.sentry.android.core.C0222r;
import io.sentry.metrics.MetricsBatchProcessor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import p000a.a;
import p054n1.k;
import p072r0.B;
import p072r0.C0317d;
import p072r0.C0330q;
import p072r0.InterfaceC0338z;
import p072r0.c0;
import p072r0.k0;
import p086u0.h;
import p086u0.j;
import p086u0.m;
import p086u0.p;
import p086u0.q;
import p086u0.r;
import p086u0.s;
import p086u0.t;
import p086u0.u;
import p086u0.v;
import p091v2.AbstractC0385z;
import p091v2.C0374n;
import p091v2.F;
import p091v2.I;
import p091v2.W;
import p091v2.Y;
import p091v2.a0;
import p095w1.g;
import v0.d;

/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0[] f4091c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4093f;
    public T g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4094h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean[] f4095i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AbstractC0166a[] f4096j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final u f4097k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d0 f4098l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public S f4099m;
    public k0 n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public v f4100o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f4101p;

    public S(AbstractC0166a[] abstractC0166aArr, long j4, u uVar, i iVar, d0 d0Var, T t4, v vVar) {
        this.f4096j = abstractC0166aArr;
        this.f4101p = j4;
        this.f4097k = uVar;
        this.f4098l = d0Var;
        B b5 = t4.f4102a;
        this.f4090b = b5.f8058a;
        this.g = t4;
        this.n = k0.d;
        this.f4100o = vVar;
        this.f4091c = new c0[abstractC0166aArr.length];
        this.f4095i = new boolean[abstractC0166aArr.length];
        long j5 = t4.f4103b;
        long j6 = t4.d;
        boolean z4 = t4.f4106f;
        d0Var.getClass();
        Object obj = b5.f8058a;
        int i4 = k0.f4253k;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        B bA = b5.a(pair.second);
        c0 c0Var = (c0) d0Var.d.get(obj2);
        c0Var.getClass();
        d0Var.g.add(c0Var);
        b0 b0Var = (b0) d0Var.f4180f.get(c0Var);
        if (b0Var != null) {
            b0Var.f4155a.h(b0Var.f4156b);
        }
        c0Var.f4170c.add(bA);
        InterfaceC0338z interfaceC0338zB = c0Var.f4168a.b(bA, iVar, j5);
        d0Var.f4178c.put(interfaceC0338zB, c0Var);
        d0Var.c();
        this.f4089a = j6 != -9223372036854775807L ? new C0317d(interfaceC0338zB, !z4, 0L, j6) : interfaceC0338zB;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, r0.z] */
    public final long a(v vVar, long j4, boolean z4, boolean[] zArr) {
        AbstractC0166a[] abstractC0166aArr;
        c0[] c0VarArr;
        int i4 = 0;
        while (true) {
            boolean z5 = true;
            if (i4 >= vVar.f8641a) {
                break;
            }
            if (z4 || !vVar.a(this.f4100o, i4)) {
                z5 = false;
            }
            this.f4095i[i4] = z5;
            i4++;
        }
        int i5 = 0;
        while (true) {
            abstractC0166aArr = this.f4096j;
            int length = abstractC0166aArr.length;
            c0VarArr = this.f4091c;
            if (i5 >= length) {
                break;
            }
            if (abstractC0166aArr[i5].f4140l == -2) {
                c0VarArr[i5] = null;
            }
            i5++;
        }
        b();
        this.f4100o = vVar;
        c();
        long jN = this.f4089a.n(vVar.f8643c, this.f4095i, this.f4091c, zArr, j4);
        for (int i6 = 0; i6 < abstractC0166aArr.length; i6++) {
            if (abstractC0166aArr[i6].f4140l == -2 && this.f4100o.b(i6)) {
                c0VarArr[i6] = new C0330q();
            }
        }
        this.f4093f = false;
        for (int i7 = 0; i7 < c0VarArr.length; i7++) {
            if (c0VarArr[i7] != null) {
                a.u(vVar.b(i7));
                if (abstractC0166aArr[i7].f4140l != -2) {
                    this.f4093f = true;
                }
            } else {
                a.u(vVar.f8643c[i7] == null);
            }
        }
        return jN;
    }

    public final void b() {
        if (this.f4099m != null) {
            return;
        }
        int i4 = 0;
        while (true) {
            v vVar = this.f4100o;
            if (i4 >= vVar.f8641a) {
                return;
            }
            boolean zB = vVar.b(i4);
            r rVar = this.f4100o.f8643c[i4];
            if (zB && rVar != null) {
                rVar.g();
            }
            i4++;
        }
    }

    public final void c() {
        if (this.f4099m != null) {
            return;
        }
        int i4 = 0;
        while (true) {
            v vVar = this.f4100o;
            if (i4 >= vVar.f8641a) {
                return;
            }
            boolean zB = vVar.b(i4);
            r rVar = this.f4100o.f8643c[i4];
            if (zB && rVar != null) {
                rVar.d();
            }
            i4++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, r0.e0] */
    public final long d() {
        if (!this.f4092e) {
            return this.g.f4103b;
        }
        long jQ = this.f4093f ? this.f4089a.q() : Long.MIN_VALUE;
        return jQ == Long.MIN_VALUE ? this.g.f4105e : jQ;
    }

    public final long e() {
        return this.g.f4103b + this.f4101p;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, r0.z] */
    public final void f(float f3, T t4, boolean z4) {
        this.f4092e = true;
        this.n = this.f4089a.l();
        v vVarJ = j(f3, t4, z4);
        T t5 = this.g;
        long jMax = t5.f4103b;
        long j4 = t5.f4105e;
        if (j4 != -9223372036854775807L && jMax >= j4) {
            jMax = Math.max(0L, j4 - 1);
        }
        long jA = a(vVarJ, jMax, false, new boolean[this.f4096j.length]);
        long j5 = this.f4101p;
        T t6 = this.g;
        this.f4101p = (t6.f4103b - jA) + j5;
        this.g = t6.b(jA);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, r0.e0] */
    public final boolean g() {
        if (this.f4092e) {
            return !this.f4093f || this.f4089a.q() == Long.MIN_VALUE;
        }
        return false;
    }

    public final boolean h() {
        if (this.f4092e) {
            return g() || d() - this.g.f4103b >= -9223372036854775807L;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, r0.z] */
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
    public final void i() {
        b();
        ?? r4 = this.f4089a;
        try {
            boolean z4 = r4 instanceof C0317d;
            d0 d0Var = this.f4098l;
            if (z4) {
                d0Var.f(((C0317d) r4).f8214k);
            } else {
                d0Var.f(r4);
            }
        } catch (RuntimeException e5) {
            AbstractC0126a.f("MediaPeriodHolder", "Period release failed.", e5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v31, types: [u0.q] */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v57, types: [u0.h] */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r5v3, types: [u0.q[]] */
    /* JADX WARN: Type inference failed for: r6v45, types: [u0.q] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v87 */
    /* JADX WARN: Type inference failed for: r7v43, types: [u0.q] */
    public final v j(float f3, T t4, boolean z4) {
        final j jVar;
        ?? r6;
        final String str;
        U u;
        Pair pairG;
        Object languageTag;
        long j4;
        boolean z5;
        a0 a0VarN;
        r bVar;
        int i4;
        int[] iArr;
        U u4;
        int i5;
        int[] iArr2;
        int[][] iArr3;
        int[] iArr4;
        CaptioningManager captioningManager;
        Locale locale;
        Context context;
        int[] iArr5;
        u uVar = this.f4097k;
        AbstractC0166a[] abstractC0166aArr = this.f4096j;
        k0 k0Var = this.n;
        uVar.getClass();
        int i6 = 1;
        int[] iArr6 = new int[abstractC0166aArr.length + 1];
        int length = abstractC0166aArr.length + 1;
        U[][] uArr = new U[length][];
        int[][][] iArr7 = new int[abstractC0166aArr.length + 1][][];
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = k0Var.f8260a;
            uArr[i7] = new U[i8];
            iArr7[i7] = new int[i8][];
        }
        int length2 = abstractC0166aArr.length;
        final int[] iArr8 = new int[length2];
        for (int i9 = 0; i9 < length2; i9++) {
            iArr8[i9] = abstractC0166aArr[i9].E();
        }
        int i10 = 0;
        while (i10 < k0Var.f8260a) {
            U uA = k0Var.a(i10);
            int i11 = uA.f2119c == 5 ? i6 : 0;
            int length3 = abstractC0166aArr.length;
            int i12 = i6;
            int i13 = 0;
            int i14 = 0;
            while (i13 < abstractC0166aArr.length) {
                AbstractC0166a abstractC0166a = abstractC0166aArr[i13];
                u uVar2 = uVar;
                k0 k0Var2 = k0Var;
                int i15 = i6;
                int iMax = 0;
                for (int i16 = 0; i16 < uA.f2117a; i16++) {
                    iMax = Math.max(iMax, abstractC0166a.D(uA.d[i16]) & 7);
                }
                int i17 = iArr6[i13] == 0 ? i15 : 0;
                if (iMax > i14 || (iMax == i14 && i11 != 0 && i12 == 0 && i17 != 0)) {
                    i14 = iMax;
                    i12 = i17;
                    length3 = i13;
                }
                i13++;
                i6 = i15;
                uVar = uVar2;
                k0Var = k0Var2;
            }
            u uVar3 = uVar;
            k0 k0Var3 = k0Var;
            int i18 = i6;
            if (length3 == abstractC0166aArr.length) {
                iArr5 = new int[uA.f2117a];
            } else {
                AbstractC0166a abstractC0166a2 = abstractC0166aArr[length3];
                int[] iArr9 = new int[uA.f2117a];
                for (int i19 = 0; i19 < uA.f2117a; i19++) {
                    iArr9[i19] = abstractC0166a2.D(uA.d[i19]);
                }
                iArr5 = iArr9;
            }
            int i20 = iArr6[length3];
            uArr[length3][i20] = uA;
            iArr7[length3][i20] = iArr5;
            iArr6[length3] = i20 + 1;
            i10++;
            i6 = i18;
            uVar = uVar3;
            k0Var = k0Var3;
        }
        u uVar4 = uVar;
        int i21 = i6;
        int i22 = 0;
        k0[] k0VarArr = new k0[abstractC0166aArr.length];
        String[] strArr = new String[abstractC0166aArr.length];
        int[] iArr10 = new int[abstractC0166aArr.length];
        for (int i23 = 0; i23 < abstractC0166aArr.length; i23++) {
            int i24 = iArr6[i23];
            k0VarArr[i23] = new k0((U[]) G.O(i24, uArr[i23]));
            iArr7[i23] = (int[][]) G.O(i24, iArr7[i23]);
            strArr[i23] = abstractC0166aArr[i23].k();
            iArr10[i23] = abstractC0166aArr[i23].f4140l;
        }
        t tVar = new t(iArr10, k0VarArr, iArr8, iArr7, new k0((U[]) G.O(iArr6[abstractC0166aArr.length], uArr[abstractC0166aArr.length])));
        p pVar = (p) uVar4;
        synchronized (pVar.f8626c) {
            pVar.g = Thread.currentThread();
            jVar = pVar.f8628f;
        }
        if (pVar.f8631j == null && (context = pVar.d) != null) {
            pVar.f8631j = Boolean.valueOf(G.K(context));
        }
        if (jVar.f8590A && Build.VERSION.SDK_INT >= 32 && pVar.f8629h == null) {
            pVar.f8629h = new b(pVar.d, pVar, pVar.f8631j);
        }
        int i25 = tVar.f8634a;
        Context context2 = pVar.d;
        ?? r5 = new q[i25];
        int i26 = 0;
        while (true) {
            if (i26 >= tVar.f8634a) {
                r6 = 0;
                break;
            }
            if (2 == iArr10[i26] && k0VarArr[i26].f8260a > 0) {
                r6 = i21;
                break;
            }
            i26++;
        }
        Pair pairG2 = p.g(i21, tVar, iArr7, new C0222r(pVar, jVar, (boolean) r6, iArr8), new c(12));
        if (pairG2 != null) {
            r5[((Integer) pairG2.second).intValue()] = (q) pairG2.first;
        }
        if (pairG2 == null) {
            str = null;
        } else {
            q qVar = (q) pairG2.first;
            str = qVar.f8632a.d[qVar.f8633b[0]].d;
        }
        jVar.f2155q.getClass();
        final Point pointW = (!jVar.g || context2 == null) ? null : G.w(context2);
        Pair pairG3 = p.g(2, tVar, iArr7, new m() { // from class: u0.d
            /* JADX WARN: Code duplicated, block: B:28:0x0048  */
            @Override // p086u0.m
            public final a0 a(int i27, U u5, int[] iArr11) {
                int i28;
                int i29;
                int i30;
                int i31;
                U u6 = u5;
                int i32 = iArr8[i27];
                j jVar2 = jVar;
                Point point = pointW;
                int i33 = point != null ? point.x : jVar2.f2145e;
                int i34 = point != null ? point.y : jVar2.f2146f;
                boolean z6 = jVar2.f2147h;
                if (i33 == Integer.MAX_VALUE || i34 == Integer.MAX_VALUE) {
                    i28 = Integer.MAX_VALUE;
                } else {
                    int i35 = Integer.MAX_VALUE;
                    for (int i36 = 0; i36 < u6.f2117a; i36++) {
                        C0091p c0091p = u6.d[i36];
                        int i37 = c0091p.u;
                        int i38 = c0091p.f2272v;
                        if (i37 > 0 && i38 > 0) {
                            if (!z6) {
                                i30 = i34;
                                i31 = i33;
                            } else if ((i37 > i38) != (i33 > i34)) {
                                i31 = i34;
                                i30 = i33;
                            } else {
                                i30 = i34;
                                i31 = i33;
                            }
                            int i39 = i37 * i30;
                            int i40 = i38 * i31;
                            Point point2 = i39 >= i40 ? new Point(i31, G.g(i40, i37)) : new Point(G.g(i39, i38), i30);
                            int i41 = c0091p.u;
                            int i42 = i41 * i38;
                            if (i41 >= ((int) (point2.x * 0.98f)) && i38 >= ((int) (point2.y * 0.98f)) && i42 < i35) {
                                i35 = i42;
                            }
                        }
                    }
                    i28 = i35;
                }
                F fI = I.i();
                int i43 = 0;
                while (i43 < u6.f2117a) {
                    C0091p c0091p2 = u6.d[i43];
                    int i44 = c0091p2.u;
                    int i45 = (i44 == -1 || (i29 = c0091p2.f2272v) == -1) ? -1 : i44 * i29;
                    fI.b(new o(i27, u6, i43, jVar2, iArr11[i43], str, i32, i28 == Integer.MAX_VALUE || (i45 != -1 && i45 <= i28)));
                    i43++;
                    u6 = u5;
                }
                return fI.f();
            }
        }, new c(11));
        int i27 = 4;
        if (pairG3 == null) {
            u = null;
            pairG = p.g(4, tVar, iArr7, new io.sentry.util.b(6, jVar), new c(10));
        } else {
            u = null;
            pairG = null;
        }
        if (pairG != null) {
            r5[((Integer) pairG.second).intValue()] = (q) pairG.first;
        } else if (pairG3 != null) {
            r5[((Integer) pairG3.second).intValue()] = (q) pairG3.first;
        }
        if (!jVar.f2158t || context2 == null || (captioningManager = (CaptioningManager) context2.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
            languageTag = u;
        } else {
            String str2 = G.f2730a;
            languageTag = locale.toLanguageTag();
        }
        int i28 = 3;
        Pair pairG4 = p.g(3, tVar, iArr7, new L1.c(jVar, str, languageTag), new c(13));
        if (pairG4 != null) {
            r5[((Integer) pairG4.second).intValue()] = (q) pairG4.first;
        }
        int i29 = 0;
        while (i29 < i25) {
            int i30 = iArr10[i29];
            if (i30 == 2 || i30 == 1 || i30 == i28 || i30 == i27) {
                i5 = i29;
                iArr2 = iArr10;
            } else {
                k0 k0Var4 = k0VarArr[i29];
                int[][] iArr11 = iArr7[i29];
                int i31 = i22;
                int i32 = i31;
                U u5 = u;
                ?? r20 = u5;
                while (i31 < k0Var4.f8260a) {
                    U uA2 = k0Var4.a(i31);
                    int[] iArr12 = iArr11[i31];
                    int i33 = i29;
                    k0 k0Var5 = k0Var4;
                    ?? r4 = r20;
                    int i34 = i32;
                    U u6 = u5;
                    int i35 = i22;
                    while (i35 < uA2.f2117a) {
                        int i36 = i35;
                        if (AbstractC0166a.n(iArr12[i35], jVar.f8591B)) {
                            iArr3 = iArr11;
                            h hVar = new h(uA2.d[i36], iArr12[i36]);
                            if (r4 != 0) {
                                iArr4 = iArr10;
                                if (AbstractC0385z.f9014a.c(hVar.f8581l, r4.f8581l).c(hVar.f8580k, r4.f8580k).e() > 0) {
                                }
                            } else {
                                iArr4 = iArr10;
                            }
                            r4 = hVar;
                            u6 = uA2;
                            i34 = i36;
                        } else {
                            iArr3 = iArr11;
                            iArr4 = iArr10;
                        }
                        i35 = i36 + 1;
                        iArr11 = iArr3;
                        iArr10 = iArr4;
                        r4 = r4;
                    }
                    i31++;
                    u5 = u6;
                    i32 = i34;
                    k0Var4 = k0Var5;
                    r20 = r4;
                    i29 = i33;
                }
                i5 = i29;
                iArr2 = iArr10;
                r5[i5] = u5 == null ? u : new q(i22, u5, new int[]{i32});
            }
            i29 = i5 + 1;
            iArr10 = iArr2;
            i22 = 0;
            i28 = 3;
            i27 = 4;
        }
        int i37 = tVar.f8634a;
        k0[] k0VarArr2 = tVar.f8636c;
        HashMap map = new HashMap();
        for (int i38 = 0; i38 < i37; i38++) {
            p.c(k0VarArr2[i38], jVar, map);
        }
        p.c(tVar.f8638f, jVar, map);
        for (int i39 = 0; i39 < i37; i39++) {
            V v4 = (V) map.get(Integer.valueOf(tVar.f8635b[i39]));
            if (v4 != null) {
                U u7 = v4.f2121a;
                I i40 = v4.f2122b;
                r5[i39] = (i40.isEmpty() || k0VarArr2[i39].b(u7) == -1) ? u : new q(0, u7, g.o(i40));
            }
        }
        int i41 = tVar.f8634a;
        for (int i42 = 0; i42 < i41; i42++) {
            k0 k0Var6 = tVar.f8636c[i42];
            Map map2 = (Map) jVar.f8593D.get(i42);
            if (map2 != null && map2.containsKey(k0Var6)) {
                Map map3 = (Map) jVar.f8593D.get(i42);
                if (map3 != null && map3.get(k0Var6) != null) {
                    throw new ClassCastException();
                }
                r5[i42] = u;
            }
        }
        for (int i43 = 0; i43 < i25; i43++) {
            int i44 = tVar.f8635b[i43];
            if (jVar.f8594E.get(i43) || jVar.f2159v.contains(Integer.valueOf(i44))) {
                r5[i43] = u;
            }
        }
        k kVar = pVar.f8627e;
        d dVar = pVar.f8640b;
        dVar.getClass();
        kVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i45 = 0;
        while (i45 < r5.length) {
            ?? r7 = r5[i45];
            if (r7 == 0 || r7.f8633b.length <= 1) {
                u4 = u;
                arrayList.add(u4);
            } else {
                F fI = I.i();
                fI.b(new p086u0.a(0L, 0L));
                arrayList.add(fI);
                u4 = u;
            }
            i45++;
            u = u4;
        }
        int length4 = r5.length;
        long[][] jArr = new long[length4][];
        int i46 = 0;
        while (true) {
            j4 = -1;
            if (i46 >= r5.length) {
                break;
            }
            ?? r14 = r5[i46];
            if (r14 == 0) {
                jArr[i46] = new long[0];
            } else {
                int[] iArr13 = r14.f8633b;
                jArr[i46] = new long[iArr13.length];
                int i47 = 0;
                while (i47 < iArr13.length) {
                    int i48 = i47;
                    long j5 = r14.f8632a.d[iArr13[i47]].f2262j;
                    long[] jArr2 = jArr[i46];
                    if (j5 == -1) {
                        j5 = 0;
                    }
                    jArr2[i48] = j5;
                    i47 = i48 + 1;
                }
                Arrays.sort(jArr[i46]);
            }
            i46++;
        }
        int[] iArr14 = new int[length4];
        long[] jArr3 = new long[length4];
        for (int i49 = 0; i49 < length4; i49++) {
            long[] jArr4 = jArr[i49];
            jArr3[i49] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        p086u0.b.v(arrayList, jArr3);
        p091v2.r.d(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(Y.f8935l);
        p091v2.V v5 = new p091v2.V();
        W w4 = new W(treeMap);
        w4.f8934p = v5;
        int i50 = 0;
        while (i50 < length4) {
            long[] jArr5 = jArr[i50];
            long j6 = j4;
            if (jArr5.length <= 1) {
                i4 = length4;
                iArr = iArr14;
            } else {
                int length5 = jArr5.length;
                double[] dArr = new double[length5];
                int i51 = 0;
                while (true) {
                    long[] jArr6 = jArr[i50];
                    i4 = length4;
                    double dLog = 0.0d;
                    if (i51 >= jArr6.length) {
                        break;
                    }
                    int[] iArr15 = iArr14;
                    long j7 = jArr6[i51];
                    if (j7 != j6) {
                        dLog = Math.log(j7);
                    }
                    dArr[i51] = dLog;
                    i51++;
                    length4 = i4;
                    iArr14 = iArr15;
                }
                iArr = iArr14;
                int i52 = length5 - 1;
                double d = dArr[i52] - dArr[0];
                int i53 = 0;
                while (i53 < i52) {
                    double d5 = dArr[i53];
                    int i54 = i53 + 1;
                    Double dValueOf = Double.valueOf(d == 0.0d ? 1.0d : (((d5 + dArr[i54]) * 0.5d) - dArr[0]) / d);
                    Integer numValueOf = Integer.valueOf(i50);
                    double d6 = d;
                    Map map4 = w4.n;
                    Collection collection = (Collection) map4.get(dValueOf);
                    if (collection == null) {
                        Collection collectionG = w4.g();
                        if (!collectionG.add(numValueOf)) {
                            throw new AssertionError("New Collection violated the Collection spec");
                        }
                        w4.f8933o++;
                        map4.put(dValueOf, collectionG);
                    } else if (collection.add(numValueOf)) {
                        w4.f8933o++;
                    }
                    i53 = i54;
                    d = d6;
                }
            }
            i50++;
            length4 = i4;
            iArr14 = iArr;
            j4 = j6;
            dVar = dVar;
        }
        d dVar2 = dVar;
        int[] iArr16 = iArr14;
        Collection c0374n = w4.f8989l;
        if (c0374n == null) {
            c0374n = new C0374n(0, w4);
            w4.f8989l = c0374n;
        }
        I iJ = I.j(c0374n);
        for (int i55 = 0; i55 < iJ.size(); i55++) {
            int iIntValue = ((Integer) iJ.get(i55)).intValue();
            int i56 = iArr16[iIntValue] + 1;
            iArr16[iIntValue] = i56;
            jArr3[iIntValue] = jArr[iIntValue][i56];
            p086u0.b.v(arrayList, jArr3);
        }
        for (int i57 = 0; i57 < r5.length; i57++) {
            if (arrayList.get(i57) != null) {
                jArr3[i57] = jArr3[i57] * 2;
            }
        }
        p086u0.b.v(arrayList, jArr3);
        F fI2 = I.i();
        for (int i58 = 0; i58 < arrayList.size(); i58++) {
            F f5 = (F) arrayList.get(i58);
            fI2.b(f5 == null ? a0.f8942o : f5.f());
        }
        a0 a0VarF = fI2.f();
        r[] rVarArr = new r[r5.length];
        for (int i59 = 0; i59 < r5.length; i59++) {
            ?? r8 = r5[i59];
            if (r8 != 0) {
                int[] iArr17 = r8.f8633b;
                if (iArr17.length != 0) {
                    if (iArr17.length == 1) {
                        bVar = new s(r8.f8632a, new int[]{iArr17[0]});
                    } else {
                        long j8 = 25000;
                        bVar = new p086u0.b(r8.f8632a, iArr17, dVar2, MetricsBatchProcessor.MAX_QUEUE_SIZE, j8, j8, (I) a0VarF.get(i59));
                    }
                    rVarArr[i59] = bVar;
                }
            }
        }
        l0[] l0VarArr = new l0[i25];
        for (int i60 = 0; i60 < i25; i60++) {
            l0VarArr[i60] = (jVar.f8594E.get(i60) || jVar.f2159v.contains(Integer.valueOf(tVar.f8635b[i60])) || (tVar.f8635b[i60] != -2 && rVarArr[i60] == null)) ? null : l0.f4262c;
        }
        jVar.f2155q.getClass();
        Pair pairCreate = Pair.create(l0VarArr, rVarArr);
        r[] rVarArr2 = (r[]) pairCreate.second;
        List[] listArr = new List[rVarArr2.length];
        for (int i61 = 0; i61 < rVarArr2.length; i61++) {
            r rVar = rVarArr2[i61];
            if (rVar != null) {
                a0VarN = I.n(rVar);
            } else {
                p091v2.G g = I.f8912l;
                a0VarN = a0.f8942o;
            }
            listArr[i61] = a0VarN;
        }
        F f6 = new F(4);
        int i62 = 0;
        while (true) {
            int i63 = tVar.f8634a;
            k0[] k0VarArr3 = tVar.f8636c;
            if (i62 >= i63) {
                break;
            }
            k0 k0Var7 = k0VarArr3[i62];
            List list = listArr[i62];
            int i64 = 0;
            while (i64 < k0Var7.f8260a) {
                U uA3 = k0Var7.a(i64);
                int i65 = k0VarArr3[i62].a(i64).f2117a;
                int[] iArr18 = new int[i65];
                int i66 = 0;
                int i67 = 0;
                while (i66 < i65) {
                    List[] listArr2 = listArr;
                    if ((tVar.f8637e[i62][i64][i66] & 7) == 4) {
                        iArr18[i67] = i66;
                        i67++;
                    }
                    i66++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] iArrCopyOf = Arrays.copyOf(iArr18, i67);
                k0 k0Var8 = k0Var7;
                int iMin = 16;
                String str3 = null;
                int i68 = 0;
                boolean z6 = false;
                int i69 = 0;
                while (i68 < iArrCopyOf.length) {
                    String str4 = k0VarArr3[i62].a(i64).d[iArrCopyOf[i68]].n;
                    int i70 = i69 + 1;
                    if (i69 == 0) {
                        str3 = str4;
                    } else {
                        z6 = (!Objects.equals(str3, str4)) | z6;
                    }
                    iMin = Math.min(iMin, tVar.f8637e[i62][i64][i68] & 24);
                    i68++;
                    i69 = i70;
                }
                if (z6) {
                    iMin = Math.min(iMin, tVar.d[i62]);
                }
                boolean z7 = iMin != 0;
                int i71 = uA3.f2117a;
                int[] iArr19 = new int[i71];
                boolean[] zArr = new boolean[i71];
                for (int i72 = 0; i72 < uA3.f2117a; i72++) {
                    iArr19[i72] = tVar.f8637e[i62][i64][i72] & 7;
                    int i73 = 0;
                    while (true) {
                        if (i73 >= list.size()) {
                            z5 = false;
                            break;
                        }
                        r rVar2 = (r) list.get(i73);
                        if (rVar2.j().equals(uA3) && rVar2.u(i72) != -1) {
                            z5 = true;
                            break;
                        }
                        i73++;
                    }
                    zArr[i72] = z5;
                }
                f6.b(new Z(uA3, z7, iArr19, zArr));
                i64++;
                listArr = listArr3;
                k0Var7 = k0Var8;
            }
            i62++;
        }
        k0 k0Var9 = tVar.f8638f;
        for (int i74 = 0; i74 < k0Var9.f8260a; i74++) {
            U uA4 = k0Var9.a(i74);
            int[] iArr20 = new int[uA4.f2117a];
            Arrays.fill(iArr20, 0);
            f6.b(new Z(uA4, false, iArr20, new boolean[uA4.f2117a]));
        }
        v vVar = new v((l0[]) pairCreate.first, (r[]) pairCreate.second, new U.a0(f6.f()), tVar);
        for (int i75 = 0; i75 < vVar.f8641a; i75++) {
            if (vVar.b(i75)) {
                a.u(vVar.f8643c[i75] != null || this.f4096j[i75].f4140l == -2);
            } else {
                a.u(vVar.f8643c[i75] == null);
            }
        }
        for (r rVar3 : vVar.f8643c) {
            if (rVar3 != null) {
                rVar3.n(f3);
                rVar3.a(z4);
            }
        }
        return vVar;
    }

    public final void k() {
        Object obj = this.f4089a;
        if (obj instanceof C0317d) {
            long j4 = this.g.d;
            if (j4 == -9223372036854775807L) {
                j4 = Long.MIN_VALUE;
            }
            C0317d c0317d = (C0317d) obj;
            c0317d.f8218p = 0L;
            c0317d.f8219q = j4;
        }
    }
}
