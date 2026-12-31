package p020e0;

import B2.b;
import D0.a;
import L1.g;
import R0.f;
import U.C0088m;
import U.C0091p;
import U.G;
import Z.h;
import Z.u;
import android.os.SystemClock;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import p006b0.o0;
import p024f0.c;
import p024f0.m;
import p053n0.K;
import p072r0.C0315b;
import p077s0.e;
import p077s0.j;
import p086u0.r;
import p091v2.I;
import p104z0.k;
import v0.o;

/* JADX INFO: loaded from: classes.dex */
public final class l implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f5102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f5103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f5104c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f5105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5106f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f5107h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j[] f5108i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public r f5109j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f5110k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5111l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0315b f5112m;
    public boolean n;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [e0.l, java.lang.Object] */
    public l(C0088m c0088m, o oVar, c cVar, b bVar, int i4, int[] iArr, r rVar, int i5, h hVar, long j4, int i6, boolean z4, ArrayList arrayList, o oVar2) {
        int i7;
        p104z0.o oVar3;
        e eVar;
        ?? obj = new Object();
        obj.f5102a = oVar;
        obj.f5110k = cVar;
        obj.f5103b = bVar;
        obj.f5104c = iArr;
        obj.f5109j = rVar;
        obj.d = i5;
        obj.f5105e = hVar;
        obj.f5111l = i4;
        obj.f5106f = j4;
        obj.g = i6;
        o oVar4 = oVar2;
        obj.f5107h = oVar4;
        long jD = cVar.d(i4);
        ArrayList arrayListH = obj.h();
        obj.f5108i = new j[rVar.length()];
        int i8 = 0;
        int i9 = 0;
        l lVar = obj;
        while (i9 < lVar.f5108i.length) {
            m mVar = (m) arrayListH.get(rVar.e(i9));
            p024f0.b bVarM = bVar.m(mVar.f5294l);
            j[] jVarArr = lVar.f5108i;
            p024f0.b bVar2 = bVarM == null ? (p024f0.b) mVar.f5294l.get(i8) : bVarM;
            C0091p c0091p = mVar.f5293k;
            c0088m.getClass();
            String str = c0091p.f2265m;
            if (G.l(str)) {
                if (c0088m.f2204a) {
                    oVar3 = new W0.h(((g) c0088m.f2205b).m(c0091p), c0091p);
                } else {
                    eVar = null;
                    i7 = i9;
                    mVar = mVar;
                    jVarArr = jVarArr;
                }
                long j5 = jD;
                jVarArr[i7] = new j(j5, mVar, bVar2, eVar, 0L, mVar.d());
                i9 = i7 + 1;
                lVar = this;
                oVar4 = oVar2;
                jD = j5;
                i8 = 0;
            } else {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    i7 = i9;
                    oVar3 = new f((g) c0088m.f2205b, c0088m.f2204a ? 1 : 3);
                } else if (Objects.equals(str, "image/jpeg")) {
                    oVar3 = new a(1);
                } else if (Objects.equals(str, "image/png")) {
                    oVar3 = new a(1, (byte) 0);
                } else {
                    int i10 = z4 ? 4 : 0;
                    i7 = i9;
                    oVar3 = new T0.o((g) c0088m.f2205b, c0088m.f2204a ? i10 : i10 | 32, null, null, arrayList, oVar4);
                }
                eVar = new e(oVar3, i5, c0091p);
                long j6 = jD;
                jVarArr[i7] = new j(j6, mVar, bVar2, eVar, 0L, mVar.d());
                i9 = i7 + 1;
                lVar = this;
                oVar4 = oVar2;
                jD = j6;
                i8 = 0;
            }
            i7 = i9;
            eVar = new e(oVar3, i5, c0091p);
            long j7 = jD;
            jVarArr[i7] = new j(j7, mVar, bVar2, eVar, 0L, mVar.d());
            i9 = i7 + 1;
            lVar = this;
            oVar4 = oVar2;
            jD = j7;
            i8 = 0;
        }
    }

    @Override // p077s0.j
    public final void a() throws C0315b {
        C0315b c0315b = this.f5112m;
        if (c0315b != null) {
            throw c0315b;
        }
        this.f5102a.a();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    @Override // p077s0.j
    public final long b(long j4, o0 o0Var) {
        long jE;
        for (j jVar : this.f5108i) {
            i iVar = jVar.d;
            long j5 = jVar.f5100f;
            i iVar2 = jVar.d;
            if (iVar != null) {
                long jC = jVar.c();
                if (jC != 0) {
                    iVar2.getClass();
                    long jB = iVar2.b(j4, jVar.f5099e) + j5;
                    long jE2 = jVar.e(jB);
                    if (jE2 >= j4) {
                        jE = jE2;
                    } else {
                        if (jC != -1) {
                            iVar2.getClass();
                            if (jB >= ((iVar2.v() + j5) + jC) - 1) {
                                jE = jE2;
                            }
                        }
                        jE = jVar.e(jB + 1);
                    }
                    return o0Var.a(j4, jE2, jE);
                }
            }
        }
        return j4;
    }

    @Override // p077s0.j
    public final boolean c(long j4, p077s0.f fVar, List list) {
        if (this.f5112m != null) {
            return false;
        }
        return this.f5109j.h(j4, fVar, list);
    }

    @Override // p077s0.j
    public final void d(p077s0.f fVar) {
        if (fVar instanceof p077s0.l) {
            int iR = this.f5109j.r(((p077s0.l) fVar).n);
            j[] jVarArr = this.f5108i;
            j jVar = jVarArr[iR];
            if (jVar.d == null) {
                e eVar = jVar.f5096a;
                eVar.getClass();
                k kVarA = eVar.a();
                if (kVarA != null) {
                    m mVar = jVar.f5097b;
                    jVarArr[iR] = new j(jVar.f5099e, mVar, jVar.f5098c, jVar.f5096a, jVar.f5100f, new H0.c(kVarA, mVar.f5295m, 1));
                }
            }
        }
        o oVar = this.f5107h;
        if (oVar != null) {
            long j4 = oVar.d;
            if (j4 == -9223372036854775807L || fVar.f8433r > j4) {
                oVar.d = fVar.f8433r;
            }
            oVar.f5125e.f5131q = true;
        }
    }

    @Override // p077s0.j
    public final boolean e(p077s0.f fVar, boolean z4, D.b bVar, K k4) {
        long jMax;
        if (z4) {
            o oVar = this.f5107h;
            if (oVar != null) {
                long j4 = oVar.d;
                boolean z5 = j4 != -9223372036854775807L && j4 < fVar.f8432q;
                p pVar = oVar.f5125e;
                if (pVar.f5130p.d) {
                    if (!pVar.f5132r) {
                        if (z5) {
                            if (pVar.f5131q) {
                                pVar.f5132r = true;
                                pVar.f5131q = false;
                                h hVar = pVar.f5127l.f5053k;
                                hVar.f5077N.removeCallbacks(hVar.f5071G);
                                hVar.D();
                                return true;
                            }
                        }
                    }
                    return true;
                }
            }
            boolean z6 = this.f5110k.d;
            j[] jVarArr = this.f5108i;
            if (!z6 && (fVar instanceof p077s0.m)) {
                IOException iOException = (IOException) bVar.f227m;
                if ((iOException instanceof u) && ((u) iOException).f3261m == 404) {
                    j jVar = jVarArr[this.f5109j.r(fVar.n)];
                    long jC = jVar.c();
                    if (jC != -1 && jC != 0) {
                        i iVar = jVar.d;
                        iVar.getClass();
                        if (((p077s0.m) fVar).a() > ((iVar.v() + jVar.f5100f) + jC) - 1) {
                            this.n = true;
                            return true;
                        }
                    }
                }
            }
            j jVar2 = jVarArr[this.f5109j.r(fVar.n)];
            m mVar = jVar2.f5097b;
            p024f0.b bVar2 = jVar2.f5098c;
            I i4 = mVar.f5294l;
            b bVar3 = this.f5103b;
            p024f0.b bVarM = bVar3.m(i4);
            if (bVarM == null || bVar2.equals(bVarM)) {
                r rVar = this.f5109j;
                I i5 = jVar2.f5097b.f5294l;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                int length = rVar.length();
                int i6 = 0;
                for (int i7 = 0; i7 < length; i7++) {
                    if (rVar.q(jElapsedRealtime, i7)) {
                        i6++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i8 = 0; i8 < i5.size(); i8++) {
                    hashSet.add(Integer.valueOf(((p024f0.b) i5.get(i8)).f5252c));
                }
                int size = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList arrayListD = bVar3.d(i5);
                for (int i9 = 0; i9 < arrayListD.size(); i9++) {
                    hashSet2.add(Integer.valueOf(((p024f0.b) arrayListD.get(i9)).f5252c));
                }
                v0.h hVar2 = new v0.h(size, size - hashSet2.size(), length, i6);
                if (hVar2.a(2) || hVar2.a(1)) {
                    k4.getClass();
                    h1.e eVarI = K.i(hVar2, bVar);
                    if (eVarI != null) {
                        long j5 = eVarI.f5958b;
                        int i10 = eVarI.f5957a;
                        if (hVar2.a(i10)) {
                            if (i10 == 2) {
                                r rVar2 = this.f5109j;
                                return rVar2.f(j5, rVar2.r(fVar.n));
                            }
                            if (i10 == 1) {
                                long jElapsedRealtime2 = SystemClock.elapsedRealtime() + j5;
                                String str = bVar2.f5251b;
                                HashMap map = (HashMap) bVar3.f162l;
                                if (map.containsKey(str)) {
                                    Long l3 = (Long) map.get(str);
                                    String str2 = X.G.f2730a;
                                    jMax = Math.max(jElapsedRealtime2, l3.longValue());
                                } else {
                                    jMax = jElapsedRealtime2;
                                }
                                map.put(str, Long.valueOf(jMax));
                                int i11 = bVar2.f5252c;
                                if (i11 != Integer.MIN_VALUE) {
                                    Integer numValueOf = Integer.valueOf(i11);
                                    HashMap map2 = (HashMap) bVar3.f163m;
                                    if (map2.containsKey(numValueOf)) {
                                        Long l4 = (Long) map2.get(numValueOf);
                                        String str3 = X.G.f2730a;
                                        jElapsedRealtime2 = Math.max(jElapsedRealtime2, l4.longValue());
                                    }
                                    map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Failed to calculate best type for var: r15v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v17 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v4 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v4 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v5 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v6 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r22v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v4 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    @Override // p077s0.j
    public final void f(p006b0.P r63, long r64, java.util.List r66, U.C0088m r67) {
        /*
            Method dump skipped, instruction units count: 937
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p020e0.l.f(b0.P, long, java.util.List, U.m):void");
    }

    @Override // p077s0.j
    public final int g(List list, long j4) {
        return (this.f5112m != null || this.f5109j.length() < 2) ? list.size() : this.f5109j.t(list, j4);
    }

    public final ArrayList h() {
        List list = this.f5110k.b(this.f5111l).f5282c;
        ArrayList arrayList = new ArrayList();
        for (int i4 : this.f5104c) {
            arrayList.addAll(((p024f0.a) list.get(i4)).f5247c);
        }
        return arrayList;
    }

    public final j i(int i4) {
        j[] jVarArr = this.f5108i;
        j jVar = jVarArr[i4];
        p024f0.b bVarM = this.f5103b.m(jVar.f5097b.f5294l);
        if (bVarM == null || bVarM.equals(jVar.f5098c)) {
            return jVar;
        }
        j jVar2 = new j(jVar.f5099e, jVar.f5097b, bVarM, jVar.f5096a, jVar.f5100f, jVar.d);
        jVarArr[i4] = jVar2;
        return jVar2;
    }

    @Override // p077s0.j
    public final void release() {
        for (j jVar : this.f5108i) {
            e eVar = jVar.f5096a;
            if (eVar != null) {
                eVar.f8418k.release();
            }
        }
    }
}
