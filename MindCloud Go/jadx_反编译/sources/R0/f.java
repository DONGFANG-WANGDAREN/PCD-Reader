package R0;

import C1.l;
import U.AbstractC0081f;
import U.C0082g;
import U.C0086k;
import U.C0087l;
import U.C0090o;
import U.C0091p;
import U.C0093s;
import U.F;
import U.H;
import W0.j;
import X.AbstractC0126a;
import X.G;
import X.r;
import X.s;
import android.util.Pair;
import android.util.SparseArray;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import p091v2.I;
import p104z0.AbstractC0392b;
import p104z0.C0391a;
import p104z0.C0395e;
import p104z0.E;
import p104z0.o;
import p104z0.p;
import p104z0.q;
import p104z0.v;

/* JADX INFO: loaded from: classes.dex */
public final class f implements o {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final byte[] f1550k0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final byte[] f1551l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final byte[] f1552m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final byte[] f1553n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final UUID f1554o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final Map f1555p0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f1556A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f1557B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final SparseArray f1558C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f1559D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f1560E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f1561F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public long f1562G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f1563H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f1564I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f1565J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public long f1566K;
    public long L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public long f1567M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f1568N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f1569O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public long f1570P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public long f1571Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f1572R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f1573S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int[] f1574T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f1575U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f1576V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f1577W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f1578X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f1579Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f1580Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f1581a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f1582a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f1583b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f1584b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray f1585c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f1586c0;
    public final boolean d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f1587d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1588e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f1589e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f1590f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f1591f0;
    public final s g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f1592g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s f1593h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public byte f1594h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s f1595i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f1596i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s f1597j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public q f1598j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final s f1599k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final s f1600l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final s f1601m;
    public final s n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final s f1602o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final s f1603p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ByteBuffer f1604q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f1605r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f1606s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f1607t;
    public long u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f1608v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1609w;
    public boolean x;
    public e y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1610z;

    static {
        String str = G.f2730a;
        f1551l0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        f1552m0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        f1553n0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        f1554o0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        A2.j.o(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        A2.j.o(180, map, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        f1555p0 = Collections.unmodifiableMap(map);
    }

    public f(j jVar, int i4) {
        b bVar = new b();
        this.f1606s = -1L;
        this.f1607t = -9223372036854775807L;
        this.u = -9223372036854775807L;
        this.f1608v = -9223372036854775807L;
        this.f1560E = -9223372036854775807L;
        this.f1561F = -1;
        this.f1562G = -1L;
        this.f1563H = -1L;
        this.f1564I = -1;
        this.f1566K = -1L;
        this.L = -1L;
        this.f1567M = -9223372036854775807L;
        this.f1581a = bVar;
        bVar.d = new l(15, this);
        this.f1590f = jVar;
        this.f1558C = new SparseArray();
        this.d = (i4 & 1) == 0;
        this.f1588e = (i4 & 2) == 0;
        this.f1583b = new g();
        this.f1585c = new SparseArray();
        this.f1595i = new s(4);
        this.f1597j = new s(ByteBuffer.allocate(4).putInt(-1).array());
        this.f1599k = new s(4);
        this.g = new s(Y.q.f3075a);
        this.f1593h = new s(4);
        this.f1600l = new s();
        this.f1601m = new s();
        this.n = new s(8);
        this.f1602o = new s();
        this.f1603p = new s();
        this.f1574T = new int[1];
        this.x = true;
    }

    public static byte[] i(long j4, long j5, String str) {
        p000a.a.i(j4 != -9223372036854775807L);
        int i4 = (int) (j4 / 3600000000L);
        long j6 = j4 - (((long) i4) * 3600000000L);
        int i5 = (int) (j6 / 60000000);
        long j7 = j6 - (((long) i5) * 60000000);
        int i6 = (int) (j7 / 1000000);
        String str2 = String.format(Locale.US, str, Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf((int) ((j7 - (((long) i6) * 1000000)) / j5)));
        String str3 = G.f2730a;
        return str2.getBytes(StandardCharsets.UTF_8);
    }

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        this.f1567M = -9223372036854775807L;
        this.f1569O = 0;
        b bVar = this.f1581a;
        bVar.f1494e = 0;
        bVar.f1492b.clear();
        g gVar = bVar.f1493c;
        gVar.f1612b = 0;
        gVar.f1613c = 0;
        g gVar2 = this.f1583b;
        gVar2.f1612b = 0;
        gVar2.f1613c = 0;
        l();
        this.f1559D = false;
        this.f1560E = -9223372036854775807L;
        this.f1561F = -1;
        this.f1562G = -1L;
        this.f1563H = -1L;
        if (!this.f1610z) {
            this.f1558C.clear();
        }
        int i4 = 0;
        while (true) {
            SparseArray sparseArray = this.f1585c;
            if (i4 >= sparseArray.size()) {
                return;
            }
            p104z0.G g = ((e) sparseArray.valueAt(i4)).f1522V;
            if (g != null) {
                g.f9286b = false;
                g.f9287c = 0;
            }
            i4++;
        }
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        D.b bVar = new D.b();
        s sVar = (s) bVar.f227m;
        p104z0.l lVar = (p104z0.l) pVar;
        long j4 = lVar.f9353m;
        long j5 = 1024;
        if (j4 != -1 && j4 <= 1024) {
            j5 = j4;
        }
        int i4 = (int) j5;
        lVar.y(sVar.f2798a, 0, 4, false);
        bVar.f226l = 4;
        for (long jB = sVar.B(); jB != 440786851; jB = ((jB << 8) & (-256)) | ((long) (sVar.f2798a[0] & 255))) {
            int i5 = bVar.f226l + 1;
            bVar.f226l = i5;
            if (i5 == i4) {
                return false;
            }
            lVar.y(sVar.f2798a, 0, 1, false);
        }
        long jE = bVar.e(lVar);
        long j6 = bVar.f226l;
        if (jE != Long.MIN_VALUE && (j4 == -1 || j6 + jE < j4)) {
            while (true) {
                long j7 = bVar.f226l;
                long j8 = j6 + jE;
                if (j7 < j8) {
                    if (bVar.e(lVar) == Long.MIN_VALUE) {
                        break;
                    }
                    long jE2 = bVar.e(lVar);
                    if (jE2 < 0 || jE2 > 2147483647L) {
                        break;
                    }
                    if (jE2 != 0) {
                        int i6 = (int) jE2;
                        lVar.a(i6, false);
                        bVar.f226l += i6;
                    }
                } else if (j7 == j8) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:184:0x035d  */
    /* JADX WARN: Code duplicated, block: B:325:0x0522  */
    /* JADX WARN: Code duplicated, block: B:487:0x07ae A[PHI: r0
      0x07ae: PHI (r0v122 int) = (r0v66 int), (r0v118 int), (r0v119 int), (r0v120 int), (r0v124 int) binds: [B:609:0x0a16, B:499:0x07cd, B:496:0x07c6, B:493:0x07bf, B:484:0x0793] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:621:0x0a51  */
    /* JADX WARN: Code duplicated, block: B:626:0x0a68  */
    /* JADX WARN: Code duplicated, block: B:627:0x0a6b  */
    /* JADX WARN: Code duplicated, block: B:630:0x0a7e  */
    /* JADX WARN: Code duplicated, block: B:631:0x0a8a  */
    /* JADX WARN: Code duplicated, block: B:633:0x0a90  */
    /* JADX WARN: Code duplicated, block: B:635:0x0a94  */
    /* JADX WARN: Code duplicated, block: B:637:0x0a99  */
    /* JADX WARN: Code duplicated, block: B:640:0x0aa1  */
    /* JADX WARN: Code duplicated, block: B:642:0x0aa6  */
    /* JADX WARN: Code duplicated, block: B:645:0x0aad  */
    /* JADX WARN: Code duplicated, block: B:648:0x0abb  */
    /* JADX WARN: Code duplicated, block: B:651:0x0ac0  */
    /* JADX WARN: Code duplicated, block: B:653:0x0ac6  */
    /* JADX WARN: Code duplicated, block: B:673:0x0b7c  */
    /* JADX WARN: Code duplicated, block: B:675:0x0b98  */
    /* JADX WARN: Code duplicated, block: B:678:0x0b9d  */
    /* JADX WARN: Code duplicated, block: B:681:0x0bb0  */
    /* JADX WARN: Code duplicated, block: B:684:0x0bb5  */
    /* JADX WARN: Code duplicated, block: B:690:0x0bce  */
    /* JADX WARN: Code duplicated, block: B:691:0x0bd0  */
    /* JADX WARN: Code duplicated, block: B:693:0x0bda  */
    /* JADX WARN: Code duplicated, block: B:694:0x0bdd  */
    /* JADX WARN: Code duplicated, block: B:696:0x0be7  */
    /* JADX WARN: Code duplicated, block: B:702:0x0bff  */
    /* JADX WARN: Code duplicated, block: B:704:0x0c18  */
    /* JADX WARN: Code duplicated, block: B:706:0x0c1e  */
    /* JADX WARN: Code duplicated, block: B:721:0x0c49  */
    /* JADX WARN: Code duplicated, block: B:726:0x0c5d  */
    /* JADX WARN: Code duplicated, block: B:727:0x0c60  */
    /* JADX WARN: Code duplicated, block: B:76:0x0191  */
    /* JADX WARN: Code duplicated, block: B:79:0x019d  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [C1.l] */
    /* JADX WARN: Type inference failed for: r1v102 */
    /* JADX WARN: Type inference failed for: r1v103 */
    /* JADX WARN: Type inference failed for: r1v104 */
    /* JADX WARN: Type inference failed for: r1v105 */
    /* JADX WARN: Type inference failed for: r1v106 */
    /* JADX WARN: Type inference failed for: r1v107 */
    /* JADX WARN: Type inference failed for: r1v108 */
    /* JADX WARN: Type inference failed for: r1v12, types: [z0.p] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v4, types: [z0.p] */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r35v5, types: [int] */
    /* JADX WARN: Type inference failed for: r4v113 */
    /* JADX WARN: Type inference failed for: r4v119 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [int] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v36, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v1, types: [R0.b] */
    /* JADX WARN: Type inference failed for: r8v0, types: [R0.g] */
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
    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) throws H {
        boolean z4;
        int i4;
        int i5;
        int i6;
        String str;
        ?? r4;
        int i7;
        int iA;
        ?? r5;
        boolean z5;
        ?? r6;
        int i8;
        byte b5;
        List listSingletonList;
        int iB;
        ?? r7;
        int i9;
        ArrayList arrayList;
        RuntimeException runtimeException;
        Pair pair;
        String str2;
        List list;
        List listN;
        String str3;
        List list2;
        List list3;
        int i10;
        C0090o c0090o;
        boolean zI;
        int i11;
        int i12;
        float f3;
        C0082g c0082g;
        String str4;
        int iIntValue;
        byte[] bArr;
        int i13;
        int i14;
        int i15;
        String str5;
        String str6;
        Y.a aVarC;
        List list4;
        int i16;
        List list5;
        int i17;
        long j4;
        long j5;
        long j6;
        F f5;
        I0.c cVar;
        F fA;
        f fVar = this;
        boolean z6 = false;
        fVar.f1568N = false;
        boolean z7 = true;
        boolean z8 = true;
        while (z8 && !fVar.f1568N) {
            ?? r8 = fVar.f1581a;
            ?? r9 = r8.f1493c;
            ArrayDeque arrayDeque = r8.f1492b;
            r8.d.getClass();
            while (true) {
                a aVar = (a) arrayDeque.peek();
                if (aVar == null || pVar.getPosition() < aVar.f1490b) {
                    boolean z9 = z6 ? 1 : 0;
                    ?? r10 = pVar;
                    if (r8.f1494e == 0) {
                        int i18 = 4;
                        long jB = r9.b(r10, true, z9, 4);
                        if (jB == -2) {
                            byte[] bArr2 = r8.f1491a;
                            r10.p();
                            ?? r11 = z9;
                            while (true) {
                                r10.D(bArr2, r11, i18);
                                byte b6 = bArr2[r11];
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= 8) {
                                        i7 = -1;
                                    } else if ((g.d[i19] & ((long) b6)) != 0) {
                                        i7 = i19 + 1;
                                    } else {
                                        i19++;
                                    }
                                }
                                if (i7 != -1 && i7 <= 4) {
                                    iA = (int) g.a(i7, false, bArr2);
                                    Object obj = r8.d.f215l;
                                    if (iA == 357149030 || iA == 524531317 || iA == 475249515 || iA == 374648427) {
                                    }
                                }
                                r10.q(1);
                                i18 = 4;
                                r11 = 0;
                            }
                            r10.q(i7);
                            jB = iA;
                        }
                        z4 = true;
                        if (jB == -1) {
                            r4 = 0;
                            z8 = false;
                            r5 = r10;
                        } else {
                            r8.f1495f = (int) jB;
                            r8.f1494e = 1;
                        }
                    } else {
                        z4 = true;
                    }
                    if (r8.f1494e == z4) {
                        r8.g = r9.b(r10, false, z4, 8);
                        r8.f1494e = 2;
                    }
                    ?? r12 = r8.d;
                    int i20 = r8.f1495f;
                    Object obj2 = r12.f215l;
                    switch (i20) {
                        case 131:
                        case 136:
                        case 155:
                        case 159:
                        case 176:
                        case 179:
                        case 186:
                        case 215:
                        case 231:
                        case 238:
                        case 240:
                        case 241:
                        case 247:
                        case 251:
                        case 16871:
                        case 16980:
                        case 17029:
                        case 17143:
                        case 18401:
                        case 18408:
                        case 20529:
                        case 20530:
                        case 21420:
                        case 21432:
                        case 21680:
                        case 21682:
                        case 21690:
                        case 21930:
                        case 21938:
                        case 21945:
                        case 21946:
                        case 21947:
                        case 21948:
                        case 21949:
                        case 21998:
                        case 22186:
                        case 22203:
                        case 25188:
                        case 30114:
                        case 30321:
                        case 2352003:
                        case 2807729:
                            i4 = 2;
                            break;
                        case 134:
                        case 17026:
                        case 21358:
                        case 2274716:
                            i4 = 3;
                            break;
                        case 160:
                        case 166:
                        case 174:
                        case 183:
                        case 187:
                        case 224:
                        case 225:
                        case 16868:
                        case 18407:
                        case 19899:
                        case 20532:
                        case 20533:
                        case 21936:
                        case 21968:
                        case 25152:
                        case 28032:
                        case 30113:
                        case 30320:
                        case 290298740:
                        case 357149030:
                        case 374648427:
                        case 408125543:
                        case 440786851:
                        case 475249515:
                        case 524531317:
                            i4 = 1;
                            break;
                        case 161:
                        case 163:
                        case 165:
                        case 16877:
                        case 16981:
                        case 18402:
                        case 21419:
                        case 25506:
                        case 30322:
                            i4 = 4;
                            break;
                        case 181:
                        case 17545:
                        case 21969:
                        case 21970:
                        case 21971:
                        case 21972:
                        case 21973:
                        case 21974:
                        case 21975:
                        case 21976:
                        case 21977:
                        case 21978:
                        case 30323:
                        case 30324:
                        case 30325:
                            i4 = 5;
                            break;
                        default:
                            i4 = 0;
                            break;
                    }
                    if (i4 == 0) {
                        r10.q((int) r8.g);
                        r8.f1494e = 0;
                        z6 = false;
                        z7 = true;
                    } else if (i4 == 1) {
                        long position = r10.getPosition();
                        arrayDeque.push(new a(r8.g + position, r8.f1495f));
                        r8.d.m(r8.f1495f, position, r8.g);
                        i5 = 0;
                        r8.f1494e = 0;
                        r6 = r10;
                    } else if (i4 == 2) {
                        long j7 = r8.g;
                        if (j7 > 8) {
                            throw H.a(null, "Invalid integer size: " + r8.g);
                        }
                        r12.l(r8.a(r10, (int) j7), i20);
                        i5 = 0;
                        r8.f1494e = 0;
                        r6 = r10;
                    } else if (i4 == 3) {
                        long j8 = r8.g;
                        if (j8 > 2147483647L) {
                            throw H.a(null, "String element size: " + r8.g);
                        }
                        int i21 = (int) j8;
                        if (i21 == 0) {
                            str = "";
                            i6 = 0;
                        } else {
                            byte[] bArr3 = new byte[i21];
                            r10.readFully(bArr3, 0, i21);
                            while (i21 > 0 && bArr3[i21 - 1] == 0) {
                                i21--;
                            }
                            i6 = 0;
                            str = new String(bArr3, 0, i21);
                        }
                        r12.n(i20, str);
                        r8.f1494e = i6;
                        i5 = i6;
                        r6 = r10;
                    } else if (i4 == 4) {
                        r12.i(i20, (int) r8.g, r10);
                        i5 = 0;
                        r8.f1494e = 0;
                        r6 = r10;
                    } else {
                        if (i4 != 5) {
                            throw H.a(null, "Invalid element type " + i4);
                        }
                        long j9 = r8.g;
                        if (j9 != 4 && j9 != 8) {
                            throw H.a(null, "Invalid float size: " + r8.g);
                        }
                        int i22 = (int) j9;
                        long jA = r8.a(r10, i22);
                        double dIntBitsToFloat = i22 == 4 ? Float.intBitsToFloat((int) jA) : Double.longBitsToDouble(jA);
                        f fVar2 = (f) r12.f215l;
                        if (i20 == 181) {
                            fVar2.g(i20);
                            fVar2.y.f1519S = (int) dIntBitsToFloat;
                        } else if (i20 != 17545) {
                            switch (i20) {
                                case 21969:
                                    fVar2.g(i20);
                                    fVar2.y.f1507F = (float) dIntBitsToFloat;
                                    break;
                                case 21970:
                                    fVar2.g(i20);
                                    fVar2.y.f1508G = (float) dIntBitsToFloat;
                                    break;
                                case 21971:
                                    fVar2.g(i20);
                                    fVar2.y.f1509H = (float) dIntBitsToFloat;
                                    break;
                                case 21972:
                                    fVar2.g(i20);
                                    fVar2.y.f1510I = (float) dIntBitsToFloat;
                                    break;
                                case 21973:
                                    fVar2.g(i20);
                                    fVar2.y.f1511J = (float) dIntBitsToFloat;
                                    break;
                                case 21974:
                                    fVar2.g(i20);
                                    fVar2.y.f1512K = (float) dIntBitsToFloat;
                                    break;
                                case 21975:
                                    fVar2.g(i20);
                                    fVar2.y.L = (float) dIntBitsToFloat;
                                    break;
                                case 21976:
                                    fVar2.g(i20);
                                    fVar2.y.f1513M = (float) dIntBitsToFloat;
                                    break;
                                case 21977:
                                    fVar2.g(i20);
                                    fVar2.y.f1514N = (float) dIntBitsToFloat;
                                    break;
                                case 21978:
                                    fVar2.g(i20);
                                    fVar2.y.f1515O = (float) dIntBitsToFloat;
                                    break;
                                default:
                                    switch (i20) {
                                        case 30323:
                                            fVar2.g(i20);
                                            fVar2.y.u = (float) dIntBitsToFloat;
                                            break;
                                        case 30324:
                                            fVar2.g(i20);
                                            fVar2.y.f1547v = (float) dIntBitsToFloat;
                                            break;
                                        case 30325:
                                            fVar2.g(i20);
                                            fVar2.y.f1548w = (float) dIntBitsToFloat;
                                            break;
                                    }
                                    break;
                            }
                        } else {
                            fVar2.u = (long) dIntBitsToFloat;
                        }
                        i5 = 0;
                        r8.f1494e = 0;
                        r6 = r10;
                    }
                } else {
                    l lVar = r8.d;
                    int i23 = ((a) arrayDeque.pop()).f1489a;
                    f fVar3 = (f) lVar.f215l;
                    SparseArray sparseArray = fVar3.f1558C;
                    SparseArray sparseArray2 = fVar3.f1585c;
                    fVar3.f1598j0.getClass();
                    if (i23 != 160) {
                        if (i23 == 174) {
                            e eVar = fVar3.y;
                            eVar.getClass();
                            String str7 = eVar.f1531c;
                            if (str7 == null) {
                                throw H.a(null, "CodecId is missing in TrackEntry element");
                            }
                            switch (str7) {
                                case "V_MPEG4/ISO/AP":
                                case "V_MPEG4/ISO/SP":
                                case "A_MS/ACM":
                                case "A_TRUEHD":
                                case "A_VORBIS":
                                case "A_MPEG/L2":
                                case "A_MPEG/L3":
                                case "V_MS/VFW/FOURCC":
                                case "S_DVBSUB":
                                case "V_MPEG4/ISO/ASP":
                                case "V_MPEG4/ISO/AVC":
                                case "S_VOBSUB":
                                case "A_DTS/LOSSLESS":
                                case "A_AAC":
                                case "A_AC3":
                                case "A_DTS":
                                case "V_AV1":
                                case "V_VP8":
                                case "V_VP9":
                                case "S_HDMV/PGS":
                                case "V_THEORA":
                                case "A_DTS/EXPRESS":
                                case "A_PCM/FLOAT/IEEE":
                                case "A_PCM/INT/BIG":
                                case "A_PCM/INT/LIT":
                                case "S_TEXT/ASS":
                                case "S_TEXT/SSA":
                                case "V_MPEGH/ISO/HEVC":
                                case "S_TEXT/WEBVTT":
                                case "S_TEXT/UTF8":
                                case "V_MPEG2":
                                case "A_EAC3":
                                case "A_FLAC":
                                case "A_OPUS":
                                    int i24 = eVar.d;
                                    switch (str7) {
                                        case "V_MPEG4/ISO/AP":
                                            b5 = 0;
                                            break;
                                        case "V_MPEG4/ISO/SP":
                                            b5 = 1;
                                            break;
                                        case "A_MS/ACM":
                                            b5 = 2;
                                            break;
                                        case "A_TRUEHD":
                                            b5 = 3;
                                            break;
                                        case "A_VORBIS":
                                            b5 = 4;
                                            break;
                                        case "A_MPEG/L2":
                                            b5 = 5;
                                            break;
                                        case "A_MPEG/L3":
                                            b5 = 6;
                                            break;
                                        case "V_MS/VFW/FOURCC":
                                            b5 = 7;
                                            break;
                                        case "S_DVBSUB":
                                            b5 = 8;
                                            break;
                                        case "V_MPEG4/ISO/ASP":
                                            b5 = 9;
                                            break;
                                        case "V_MPEG4/ISO/AVC":
                                            b5 = 10;
                                            break;
                                        case "S_VOBSUB":
                                            b5 = 11;
                                            break;
                                        case "A_DTS/LOSSLESS":
                                            b5 = 12;
                                            break;
                                        case "A_AAC":
                                            b5 = 13;
                                            break;
                                        case "A_AC3":
                                            b5 = 14;
                                            break;
                                        case "A_DTS":
                                            b5 = 15;
                                            break;
                                        case "V_AV1":
                                            b5 = 16;
                                            break;
                                        case "V_VP8":
                                            b5 = 17;
                                            break;
                                        case "V_VP9":
                                            b5 = 18;
                                            break;
                                        case "S_HDMV/PGS":
                                            b5 = 19;
                                            break;
                                        case "V_THEORA":
                                            b5 = 20;
                                            break;
                                        case "A_DTS/EXPRESS":
                                            b5 = 21;
                                            break;
                                        case "A_PCM/FLOAT/IEEE":
                                            b5 = 22;
                                            break;
                                        case "A_PCM/INT/BIG":
                                            b5 = 23;
                                            break;
                                        case "A_PCM/INT/LIT":
                                            b5 = 24;
                                            break;
                                        case "S_TEXT/ASS":
                                            b5 = 25;
                                            break;
                                        case "S_TEXT/SSA":
                                            b5 = 26;
                                            break;
                                        case "V_MPEGH/ISO/HEVC":
                                            b5 = 27;
                                            break;
                                        case "S_TEXT/WEBVTT":
                                            b5 = 28;
                                            break;
                                        case "S_TEXT/UTF8":
                                            b5 = 29;
                                            break;
                                        case "V_MPEG2":
                                            b5 = 30;
                                            break;
                                        case "A_EAC3":
                                            b5 = 31;
                                            break;
                                        case "A_FLAC":
                                            b5 = 32;
                                            break;
                                        case "A_OPUS":
                                            b5 = 33;
                                            break;
                                        default:
                                            b5 = -1;
                                            break;
                                    }
                                    String str8 = "video/x-unknown";
                                    switch (b5) {
                                        case 0:
                                        case 1:
                                        case 9:
                                            byte[] bArr4 = eVar.f1539l;
                                            listSingletonList = bArr4 == null ? null : Collections.singletonList(bArr4);
                                            str8 = "video/mp4v-es";
                                            listN = listSingletonList;
                                            iB = -1;
                                            i9 = -1;
                                            list4 = listN;
                                            str2 = null;
                                            list3 = list4;
                                            if (eVar.f1516P != null && (aVarC = Y.a.c(new s(eVar.f1516P))) != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z10 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i25 = (z10 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11 || (i13 = eVar.f1544r) == i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = (eVar.f1541o * i12) / (eVar.n * i13);
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f || eVar.f1508G == -1.0f || eVar.f1509H == -1.0f || eVar.f1510I == -1.0f || eVar.f1511J == -1.0f || eVar.f1512K == -1.0f || eVar.L == -1.0f || eVar.f1513M == -1.0f || eVar.f1514N == -1.0f || eVar.f1515O == -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        byte[] bArr5 = new byte[25];
                                                        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr5).order(ByteOrder.LITTLE_ENDIAN);
                                                        byteBufferOrder.put((byte) 0);
                                                        byteBufferOrder.putShort((short) ((eVar.f1507F * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((eVar.f1508G * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((eVar.f1509H * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((eVar.f1510I * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((eVar.f1511J * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((eVar.f1512K * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((eVar.L * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) ((eVar.f1513M * 50000.0f) + 0.5f));
                                                        byteBufferOrder.putShort((short) (eVar.f1514N + 0.5f));
                                                        byteBufferOrder.putShort((short) (eVar.f1515O + 0.5f));
                                                        byteBufferOrder.putShort((short) eVar.f1505D);
                                                        byteBufferOrder.putShort((short) eVar.f1506E);
                                                        bArr = bArr5;
                                                    }
                                                    int i26 = eVar.f1502A;
                                                    int i27 = eVar.f1504C;
                                                    int i28 = eVar.f1503B;
                                                    int i29 = eVar.f1542p;
                                                    c0082g = new C0082g(i26, i27, i28, bArr, i29, i29);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null && map.containsKey(str4)) {
                                                    iIntValue = ((Integer) map.get(eVar.f1529b)).intValue();
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0 && Float.compare(eVar.u, 0.0f) == 0 && Float.compare(eVar.f1547v, 0.0f) == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0 || Float.compare(eVar.f1548w, 180.0f) == 0) {
                                                        iIntValue = 180;
                                                    } else if (Float.compare(eVar.f1548w, -90.0f) == 0) {
                                                        iIntValue = 270;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8) && !"text/x-ssa".equals(str8) && !"text/vtt".equals(str8) && !"application/vobsub".equals(str8) && !"application/pgs".equals(str8) && !"application/dvbsubs".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null && !map.containsKey(str5)) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i25;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 2:
                                            s sVar = new s(eVar.a(eVar.f1531c));
                                            try {
                                                int iS = sVar.s();
                                                if (iS != 1) {
                                                    if (iS == 65534) {
                                                        sVar.M(24);
                                                        long jT = sVar.t();
                                                        UUID uuid = f1554o0;
                                                        if (jT != uuid.getMostSignificantBits() || sVar.t() != uuid.getLeastSignificantBits()) {
                                                        }
                                                        str8 = "audio/x-unknown";
                                                        iB = -1;
                                                        i9 = -1;
                                                        str2 = null;
                                                        list3 = null;
                                                        if (eVar.f1516P != null) {
                                                            str2 = aVarC.f3015b;
                                                            str8 = "video/dolby-vision";
                                                        }
                                                        boolean z11 = eVar.f1525Y;
                                                        if (eVar.f1524X) {
                                                            i10 = 2;
                                                        } else {
                                                            i10 = 0;
                                                        }
                                                        int i210 = (z11 ? 1 : 0) | i10;
                                                        c0090o = new C0090o();
                                                        zI = U.G.i(str8);
                                                        Map map2 = f1555p0;
                                                        if (zI) {
                                                            c0090o.f2211E = eVar.f1517Q;
                                                            c0090o.f2212F = eVar.f1519S;
                                                            c0090o.f2213G = iB;
                                                        } else if (U.G.m(str8)) {
                                                            if (eVar.f1545s == 0) {
                                                                i14 = eVar.f1543q;
                                                                i11 = -1;
                                                                if (i14 == -1) {
                                                                    i14 = eVar.n;
                                                                }
                                                                eVar.f1543q = i14;
                                                                i15 = eVar.f1544r;
                                                                if (i15 == -1) {
                                                                    i15 = eVar.f1541o;
                                                                }
                                                                eVar.f1544r = i15;
                                                            } else {
                                                                i11 = -1;
                                                            }
                                                            i12 = eVar.f1543q;
                                                            if (i12 != i11) {
                                                                f3 = -1.0f;
                                                            } else {
                                                                f3 = -1.0f;
                                                            }
                                                            if (eVar.f1549z) {
                                                                if (eVar.f1507F != -1.0f) {
                                                                    bArr = null;
                                                                } else {
                                                                    bArr = null;
                                                                }
                                                                int i211 = eVar.f1502A;
                                                                int i212 = eVar.f1504C;
                                                                int i213 = eVar.f1503B;
                                                                int i214 = eVar.f1542p;
                                                                c0082g = new C0082g(i211, i212, i213, bArr, i214, i214);
                                                            } else {
                                                                c0082g = null;
                                                            }
                                                            str4 = eVar.f1529b;
                                                            if (str4 == null) {
                                                                iIntValue = -1;
                                                            } else {
                                                                iIntValue = -1;
                                                            }
                                                            if (eVar.f1546t == 0) {
                                                                if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                                    iIntValue = 0;
                                                                } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                                    iIntValue = 90;
                                                                } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                                    iIntValue = 180;
                                                                } else {
                                                                    iIntValue = 180;
                                                                }
                                                            }
                                                            c0090o.f2236t = eVar.n;
                                                            c0090o.u = eVar.f1541o;
                                                            c0090o.f2239z = f3;
                                                            c0090o.y = iIntValue;
                                                            c0090o.f2207A = eVar.x;
                                                            c0090o.f2208B = eVar.y;
                                                            c0090o.f2209C = c0082g;
                                                        } else if (!"application/x-subrip".equals(str8)) {
                                                            throw H.a(null, "Unexpected MIME type.");
                                                        }
                                                        str5 = eVar.f1529b;
                                                        if (str5 != null) {
                                                            c0090o.f2221b = eVar.f1529b;
                                                        }
                                                        c0090o.f2220a = Integer.toString(i24);
                                                        if (eVar.f1527a) {
                                                            str6 = "video/webm";
                                                        } else {
                                                            str6 = "video/x-matroska";
                                                        }
                                                        c0090o.f2229l = U.G.n(str6);
                                                        c0090o.f2230m = U.G.n(str8);
                                                        c0090o.n = i9;
                                                        c0090o.d = eVar.f1526Z;
                                                        c0090o.f2223e = i210;
                                                        c0090o.f2232p = list3;
                                                        c0090o.f2227j = str2;
                                                        c0090o.f2233q = eVar.f1540m;
                                                        eVar.f1530b0 = c0090o.a();
                                                        eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                                        sparseArray2.put(eVar.d, eVar);
                                                    }
                                                    AbstractC0126a.s("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                                    str8 = "audio/x-unknown";
                                                    iB = -1;
                                                    i9 = -1;
                                                    str2 = null;
                                                    list3 = null;
                                                    if (eVar.f1516P != null) {
                                                        str2 = aVarC.f3015b;
                                                        str8 = "video/dolby-vision";
                                                    }
                                                    boolean z12 = eVar.f1525Y;
                                                    if (eVar.f1524X) {
                                                        i10 = 2;
                                                    } else {
                                                        i10 = 0;
                                                    }
                                                    int i215 = (z12 ? 1 : 0) | i10;
                                                    c0090o = new C0090o();
                                                    zI = U.G.i(str8);
                                                    Map map3 = f1555p0;
                                                    if (zI) {
                                                        c0090o.f2211E = eVar.f1517Q;
                                                        c0090o.f2212F = eVar.f1519S;
                                                        c0090o.f2213G = iB;
                                                    } else if (U.G.m(str8)) {
                                                        if (eVar.f1545s == 0) {
                                                            i14 = eVar.f1543q;
                                                            i11 = -1;
                                                            if (i14 == -1) {
                                                                i14 = eVar.n;
                                                            }
                                                            eVar.f1543q = i14;
                                                            i15 = eVar.f1544r;
                                                            if (i15 == -1) {
                                                                i15 = eVar.f1541o;
                                                            }
                                                            eVar.f1544r = i15;
                                                        } else {
                                                            i11 = -1;
                                                        }
                                                        i12 = eVar.f1543q;
                                                        if (i12 != i11) {
                                                            f3 = -1.0f;
                                                        } else {
                                                            f3 = -1.0f;
                                                        }
                                                        if (eVar.f1549z) {
                                                            if (eVar.f1507F != -1.0f) {
                                                                bArr = null;
                                                            } else {
                                                                bArr = null;
                                                            }
                                                            int i216 = eVar.f1502A;
                                                            int i217 = eVar.f1504C;
                                                            int i218 = eVar.f1503B;
                                                            int i219 = eVar.f1542p;
                                                            c0082g = new C0082g(i216, i217, i218, bArr, i219, i219);
                                                        } else {
                                                            c0082g = null;
                                                        }
                                                        str4 = eVar.f1529b;
                                                        if (str4 == null) {
                                                            iIntValue = -1;
                                                        } else {
                                                            iIntValue = -1;
                                                        }
                                                        if (eVar.f1546t == 0) {
                                                            if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                                iIntValue = 0;
                                                            } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                                iIntValue = 90;
                                                            } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                                iIntValue = 180;
                                                            } else {
                                                                iIntValue = 180;
                                                            }
                                                        }
                                                        c0090o.f2236t = eVar.n;
                                                        c0090o.u = eVar.f1541o;
                                                        c0090o.f2239z = f3;
                                                        c0090o.y = iIntValue;
                                                        c0090o.f2207A = eVar.x;
                                                        c0090o.f2208B = eVar.y;
                                                        c0090o.f2209C = c0082g;
                                                    } else if (!"application/x-subrip".equals(str8)) {
                                                        throw H.a(null, "Unexpected MIME type.");
                                                    }
                                                    str5 = eVar.f1529b;
                                                    if (str5 != null) {
                                                        c0090o.f2221b = eVar.f1529b;
                                                    }
                                                    c0090o.f2220a = Integer.toString(i24);
                                                    if (eVar.f1527a) {
                                                        str6 = "video/webm";
                                                    } else {
                                                        str6 = "video/x-matroska";
                                                    }
                                                    c0090o.f2229l = U.G.n(str6);
                                                    c0090o.f2230m = U.G.n(str8);
                                                    c0090o.n = i9;
                                                    c0090o.d = eVar.f1526Z;
                                                    c0090o.f2223e = i215;
                                                    c0090o.f2232p = list3;
                                                    c0090o.f2227j = str2;
                                                    c0090o.f2233q = eVar.f1540m;
                                                    eVar.f1530b0 = c0090o.a();
                                                    eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                                    sparseArray2.put(eVar.d, eVar);
                                                    break;
                                                }
                                                int i30 = eVar.f1518R;
                                                String str9 = G.f2730a;
                                                iB = G.B(i30, ByteOrder.LITTLE_ENDIAN);
                                                if (iB == 0) {
                                                    AbstractC0126a.s("MatroskaExtractor", "Unsupported PCM bit depth: " + eVar.f1518R + ". Setting mimeType to audio/x-unknown");
                                                    str8 = "audio/x-unknown";
                                                    iB = -1;
                                                } else {
                                                    str8 = "audio/raw";
                                                }
                                                i9 = -1;
                                                str2 = null;
                                                list3 = null;
                                                if (eVar.f1516P != null) {
                                                    str2 = aVarC.f3015b;
                                                    str8 = "video/dolby-vision";
                                                }
                                                boolean z13 = eVar.f1525Y;
                                                if (eVar.f1524X) {
                                                    i10 = 2;
                                                } else {
                                                    i10 = 0;
                                                }
                                                int i2110 = (z13 ? 1 : 0) | i10;
                                                c0090o = new C0090o();
                                                zI = U.G.i(str8);
                                                Map map4 = f1555p0;
                                                if (zI) {
                                                    c0090o.f2211E = eVar.f1517Q;
                                                    c0090o.f2212F = eVar.f1519S;
                                                    c0090o.f2213G = iB;
                                                } else if (U.G.m(str8)) {
                                                    if (eVar.f1545s == 0) {
                                                        i14 = eVar.f1543q;
                                                        i11 = -1;
                                                        if (i14 == -1) {
                                                            i14 = eVar.n;
                                                        }
                                                        eVar.f1543q = i14;
                                                        i15 = eVar.f1544r;
                                                        if (i15 == -1) {
                                                            i15 = eVar.f1541o;
                                                        }
                                                        eVar.f1544r = i15;
                                                    } else {
                                                        i11 = -1;
                                                    }
                                                    i12 = eVar.f1543q;
                                                    if (i12 != i11) {
                                                        f3 = -1.0f;
                                                    } else {
                                                        f3 = -1.0f;
                                                    }
                                                    if (eVar.f1549z) {
                                                        if (eVar.f1507F != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i2111 = eVar.f1502A;
                                                        int i2112 = eVar.f1504C;
                                                        int i2113 = eVar.f1503B;
                                                        int i2114 = eVar.f1542p;
                                                        c0082g = new C0082g(i2111, i2112, i2113, bArr, i2114, i2114);
                                                    } else {
                                                        c0082g = null;
                                                    }
                                                    str4 = eVar.f1529b;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (eVar.f1546t == 0) {
                                                        if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                            iIntValue = 180;
                                                        } else {
                                                            iIntValue = 180;
                                                        }
                                                    }
                                                    c0090o.f2236t = eVar.n;
                                                    c0090o.u = eVar.f1541o;
                                                    c0090o.f2239z = f3;
                                                    c0090o.y = iIntValue;
                                                    c0090o.f2207A = eVar.x;
                                                    c0090o.f2208B = eVar.y;
                                                    c0090o.f2209C = c0082g;
                                                } else if (!"application/x-subrip".equals(str8)) {
                                                    throw H.a(null, "Unexpected MIME type.");
                                                }
                                                str5 = eVar.f1529b;
                                                if (str5 != null) {
                                                    c0090o.f2221b = eVar.f1529b;
                                                }
                                                c0090o.f2220a = Integer.toString(i24);
                                                if (eVar.f1527a) {
                                                    str6 = "video/webm";
                                                } else {
                                                    str6 = "video/x-matroska";
                                                }
                                                c0090o.f2229l = U.G.n(str6);
                                                c0090o.f2230m = U.G.n(str8);
                                                c0090o.n = i9;
                                                c0090o.d = eVar.f1526Z;
                                                c0090o.f2223e = i2110;
                                                c0090o.f2232p = list3;
                                                c0090o.f2227j = str2;
                                                c0090o.f2233q = eVar.f1540m;
                                                eVar.f1530b0 = c0090o.a();
                                                eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                                sparseArray2.put(eVar.d, eVar);
                                            } catch (ArrayIndexOutOfBoundsException unused) {
                                                throw H.a(null, "Error parsing MS/ACM codec private");
                                            }
                                            break;
                                        case 3:
                                            eVar.f1522V = new p104z0.G();
                                            str8 = "audio/true-hd";
                                            iB = -1;
                                            i9 = -1;
                                            str2 = null;
                                            list3 = null;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z14 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i2115 = (z14 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map5 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i2116 = eVar.f1502A;
                                                    int i2117 = eVar.f1504C;
                                                    int i2118 = eVar.f1503B;
                                                    int i2119 = eVar.f1542p;
                                                    c0082g = new C0082g(i2116, i2117, i2118, bArr, i2119, i2119);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i2115;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 4:
                                            byte[] bArrA = eVar.a(str7);
                                            try {
                                                r7 = bArrA[0];
                                                try {
                                                    if (r7 != 2) {
                                                        throw H.a(null, "Error parsing vorbis codec private");
                                                    }
                                                    int i31 = 0;
                                                    int i32 = 1;
                                                    while (true) {
                                                        int i33 = bArrA[i32] & 255;
                                                        if (i33 != 255) {
                                                            int i34 = i32 + 1;
                                                            int i35 = i31 + i33;
                                                            int i36 = 0;
                                                            while (true) {
                                                                int i37 = bArrA[i34] & 255;
                                                                if (i37 != 255) {
                                                                    int i38 = i34 + 1;
                                                                    int i39 = i36 + i37;
                                                                    if (bArrA[i38] != 1) {
                                                                        throw H.a(null, "Error parsing vorbis codec private");
                                                                    }
                                                                    byte[] bArr6 = new byte[i35];
                                                                    System.arraycopy(bArrA, i38, bArr6, 0, i35);
                                                                    int i40 = i38 + i35;
                                                                    if (bArrA[i40] != 3) {
                                                                        throw H.a(null, "Error parsing vorbis codec private");
                                                                    }
                                                                    int i41 = i40 + i39;
                                                                    if (bArrA[i41] != 5) {
                                                                        throw H.a(null, "Error parsing vorbis codec private");
                                                                    }
                                                                    byte[] bArr7 = new byte[bArrA.length - i41];
                                                                    System.arraycopy(bArrA, i41, bArr7, 0, bArrA.length - i41);
                                                                    ArrayList arrayList2 = new ArrayList(2);
                                                                    arrayList2.add(bArr6);
                                                                    arrayList2.add(bArr7);
                                                                    str8 = "audio/vorbis";
                                                                    i9 = 8192;
                                                                    arrayList = arrayList2;
                                                                    iB = -1;
                                                                    list4 = arrayList;
                                                                    str2 = null;
                                                                    list3 = list4;
                                                                    if (eVar.f1516P != null) {
                                                                        str2 = aVarC.f3015b;
                                                                        str8 = "video/dolby-vision";
                                                                    }
                                                                    boolean z15 = eVar.f1525Y;
                                                                    if (eVar.f1524X) {
                                                                        i10 = 2;
                                                                    } else {
                                                                        i10 = 0;
                                                                    }
                                                                    int i21110 = (z15 ? 1 : 0) | i10;
                                                                    c0090o = new C0090o();
                                                                    zI = U.G.i(str8);
                                                                    Map map6 = f1555p0;
                                                                    if (zI) {
                                                                        c0090o.f2211E = eVar.f1517Q;
                                                                        c0090o.f2212F = eVar.f1519S;
                                                                        c0090o.f2213G = iB;
                                                                    } else if (U.G.m(str8)) {
                                                                        if (eVar.f1545s == 0) {
                                                                            i14 = eVar.f1543q;
                                                                            i11 = -1;
                                                                            if (i14 == -1) {
                                                                                i14 = eVar.n;
                                                                            }
                                                                            eVar.f1543q = i14;
                                                                            i15 = eVar.f1544r;
                                                                            if (i15 == -1) {
                                                                                i15 = eVar.f1541o;
                                                                            }
                                                                            eVar.f1544r = i15;
                                                                        } else {
                                                                            i11 = -1;
                                                                        }
                                                                        i12 = eVar.f1543q;
                                                                        if (i12 != i11) {
                                                                            f3 = -1.0f;
                                                                        } else {
                                                                            f3 = -1.0f;
                                                                        }
                                                                        if (eVar.f1549z) {
                                                                            if (eVar.f1507F != -1.0f) {
                                                                                bArr = null;
                                                                            } else {
                                                                                bArr = null;
                                                                            }
                                                                            int i21111 = eVar.f1502A;
                                                                            int i21112 = eVar.f1504C;
                                                                            int i21113 = eVar.f1503B;
                                                                            int i21114 = eVar.f1542p;
                                                                            c0082g = new C0082g(i21111, i21112, i21113, bArr, i21114, i21114);
                                                                        } else {
                                                                            c0082g = null;
                                                                        }
                                                                        str4 = eVar.f1529b;
                                                                        if (str4 == null) {
                                                                            iIntValue = -1;
                                                                        } else {
                                                                            iIntValue = -1;
                                                                        }
                                                                        if (eVar.f1546t == 0) {
                                                                            if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                                                iIntValue = 0;
                                                                            } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                                                iIntValue = 90;
                                                                            } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                                                iIntValue = 180;
                                                                            } else {
                                                                                iIntValue = 180;
                                                                            }
                                                                        }
                                                                        c0090o.f2236t = eVar.n;
                                                                        c0090o.u = eVar.f1541o;
                                                                        c0090o.f2239z = f3;
                                                                        c0090o.y = iIntValue;
                                                                        c0090o.f2207A = eVar.x;
                                                                        c0090o.f2208B = eVar.y;
                                                                        c0090o.f2209C = c0082g;
                                                                    } else if (!"application/x-subrip".equals(str8)) {
                                                                        throw H.a(null, "Unexpected MIME type.");
                                                                    }
                                                                    str5 = eVar.f1529b;
                                                                    if (str5 != null) {
                                                                        c0090o.f2221b = eVar.f1529b;
                                                                    }
                                                                    c0090o.f2220a = Integer.toString(i24);
                                                                    if (eVar.f1527a) {
                                                                        str6 = "video/webm";
                                                                    } else {
                                                                        str6 = "video/x-matroska";
                                                                    }
                                                                    c0090o.f2229l = U.G.n(str6);
                                                                    c0090o.f2230m = U.G.n(str8);
                                                                    c0090o.n = i9;
                                                                    c0090o.d = eVar.f1526Z;
                                                                    c0090o.f2223e = i21110;
                                                                    c0090o.f2232p = list3;
                                                                    c0090o.f2227j = str2;
                                                                    c0090o.f2233q = eVar.f1540m;
                                                                    eVar.f1530b0 = c0090o.a();
                                                                    eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                                                    sparseArray2.put(eVar.d, eVar);
                                                                } else {
                                                                    i36 += 255;
                                                                    i34++;
                                                                }
                                                            }
                                                        } else {
                                                            i31 += 255;
                                                            i32++;
                                                        }
                                                    }
                                                } catch (ArrayIndexOutOfBoundsException unused2) {
                                                    throw H.a(r7, "Error parsing vorbis codec private");
                                                }
                                            } catch (ArrayIndexOutOfBoundsException unused3) {
                                                r7 = 0;
                                            }
                                            break;
                                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                                            str8 = "audio/mpeg-L2";
                                            iB = -1;
                                            i9 = 4096;
                                            str2 = null;
                                            list3 = null;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z16 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i21115 = (z16 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map7 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i21116 = eVar.f1502A;
                                                    int i21117 = eVar.f1504C;
                                                    int i21118 = eVar.f1503B;
                                                    int i21119 = eVar.f1542p;
                                                    c0082g = new C0082g(i21116, i21117, i21118, bArr, i21119, i21119);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i21115;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                            str8 = "audio/mpeg";
                                            iB = -1;
                                            i9 = 4096;
                                            str2 = null;
                                            list3 = null;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z17 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i211110 = (z17 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map8 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i211111 = eVar.f1502A;
                                                    int i211112 = eVar.f1504C;
                                                    int i211113 = eVar.f1503B;
                                                    int i211114 = eVar.f1542p;
                                                    c0082g = new C0082g(i211111, i211112, i211113, bArr, i211114, i211114);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i211110;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                            s sVar2 = new s(eVar.a(eVar.f1531c));
                                            try {
                                                sVar2.N(16);
                                                long jQ = sVar2.q();
                                                if (jQ != 1482049860) {
                                                    if (jQ != 859189832) {
                                                        if (jQ == 826496599) {
                                                            int i42 = sVar2.f2799b + 20;
                                                            byte[] bArr8 = sVar2.f2798a;
                                                            while (true) {
                                                                if (i42 >= bArr8.length - 4) {
                                                                    runtimeException = null;
                                                                    throw H.a(null, "Failed to find FourCC VC1 initialization data");
                                                                }
                                                                if (bArr8[i42] == 0 && bArr8[i42 + 1] == 0 && bArr8[i42 + 2] == 1) {
                                                                    if (bArr8[i42 + 3] == 15) {
                                                                        pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr8, i42, bArr8.length)));
                                                                    }
                                                                }
                                                                i42++;
                                                                throw H.a(runtimeException, "Error parsing FourCC private data");
                                                            }
                                                        }
                                                        AbstractC0126a.s("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                                                        str2 = null;
                                                        pair = new Pair("video/x-unknown", null);
                                                        str8 = (String) pair.first;
                                                        list = (List) pair.second;
                                                        iB = -1;
                                                        i9 = -1;
                                                        list3 = list;
                                                        if (eVar.f1516P != null) {
                                                            str2 = aVarC.f3015b;
                                                            str8 = "video/dolby-vision";
                                                        }
                                                        boolean z18 = eVar.f1525Y;
                                                        if (eVar.f1524X) {
                                                            i10 = 2;
                                                        } else {
                                                            i10 = 0;
                                                        }
                                                        int i211115 = (z18 ? 1 : 0) | i10;
                                                        c0090o = new C0090o();
                                                        zI = U.G.i(str8);
                                                        Map map9 = f1555p0;
                                                        if (zI) {
                                                            c0090o.f2211E = eVar.f1517Q;
                                                            c0090o.f2212F = eVar.f1519S;
                                                            c0090o.f2213G = iB;
                                                        } else if (U.G.m(str8)) {
                                                            if (eVar.f1545s == 0) {
                                                                i14 = eVar.f1543q;
                                                                i11 = -1;
                                                                if (i14 == -1) {
                                                                    i14 = eVar.n;
                                                                }
                                                                eVar.f1543q = i14;
                                                                i15 = eVar.f1544r;
                                                                if (i15 == -1) {
                                                                    i15 = eVar.f1541o;
                                                                }
                                                                eVar.f1544r = i15;
                                                            } else {
                                                                i11 = -1;
                                                            }
                                                            i12 = eVar.f1543q;
                                                            if (i12 != i11) {
                                                                f3 = -1.0f;
                                                            } else {
                                                                f3 = -1.0f;
                                                            }
                                                            if (eVar.f1549z) {
                                                                if (eVar.f1507F != -1.0f) {
                                                                    bArr = null;
                                                                } else {
                                                                    bArr = null;
                                                                }
                                                                int i211116 = eVar.f1502A;
                                                                int i211117 = eVar.f1504C;
                                                                int i211118 = eVar.f1503B;
                                                                int i211119 = eVar.f1542p;
                                                                c0082g = new C0082g(i211116, i211117, i211118, bArr, i211119, i211119);
                                                            } else {
                                                                c0082g = null;
                                                            }
                                                            str4 = eVar.f1529b;
                                                            if (str4 == null) {
                                                                iIntValue = -1;
                                                            } else {
                                                                iIntValue = -1;
                                                            }
                                                            if (eVar.f1546t == 0) {
                                                                if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                                    iIntValue = 0;
                                                                } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                                    iIntValue = 90;
                                                                } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                                    iIntValue = 180;
                                                                } else {
                                                                    iIntValue = 180;
                                                                }
                                                            }
                                                            c0090o.f2236t = eVar.n;
                                                            c0090o.u = eVar.f1541o;
                                                            c0090o.f2239z = f3;
                                                            c0090o.y = iIntValue;
                                                            c0090o.f2207A = eVar.x;
                                                            c0090o.f2208B = eVar.y;
                                                            c0090o.f2209C = c0082g;
                                                        } else if (!"application/x-subrip".equals(str8)) {
                                                            throw H.a(null, "Unexpected MIME type.");
                                                        }
                                                        str5 = eVar.f1529b;
                                                        if (str5 != null) {
                                                            c0090o.f2221b = eVar.f1529b;
                                                        }
                                                        c0090o.f2220a = Integer.toString(i24);
                                                        if (eVar.f1527a) {
                                                            str6 = "video/webm";
                                                        } else {
                                                            str6 = "video/x-matroska";
                                                        }
                                                        c0090o.f2229l = U.G.n(str6);
                                                        c0090o.f2230m = U.G.n(str8);
                                                        c0090o.n = i9;
                                                        c0090o.d = eVar.f1526Z;
                                                        c0090o.f2223e = i211115;
                                                        c0090o.f2232p = list3;
                                                        c0090o.f2227j = str2;
                                                        c0090o.f2233q = eVar.f1540m;
                                                        eVar.f1530b0 = c0090o.a();
                                                        eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                                        sparseArray2.put(eVar.d, eVar);
                                                    } else {
                                                        pair = new Pair("video/3gpp", null);
                                                    }
                                                    break;
                                                } else {
                                                    runtimeException = null;
                                                    try {
                                                        pair = new Pair("video/divx", null);
                                                    } catch (ArrayIndexOutOfBoundsException unused4) {
                                                    }
                                                }
                                                str2 = null;
                                                str8 = (String) pair.first;
                                                list = (List) pair.second;
                                                iB = -1;
                                                i9 = -1;
                                                list3 = list;
                                                if (eVar.f1516P != null) {
                                                    str2 = aVarC.f3015b;
                                                    str8 = "video/dolby-vision";
                                                }
                                                boolean z19 = eVar.f1525Y;
                                                if (eVar.f1524X) {
                                                    i10 = 2;
                                                } else {
                                                    i10 = 0;
                                                }
                                                int i2111110 = (z19 ? 1 : 0) | i10;
                                                c0090o = new C0090o();
                                                zI = U.G.i(str8);
                                                Map map10 = f1555p0;
                                                if (zI) {
                                                    c0090o.f2211E = eVar.f1517Q;
                                                    c0090o.f2212F = eVar.f1519S;
                                                    c0090o.f2213G = iB;
                                                } else if (U.G.m(str8)) {
                                                    if (eVar.f1545s == 0) {
                                                        i14 = eVar.f1543q;
                                                        i11 = -1;
                                                        if (i14 == -1) {
                                                            i14 = eVar.n;
                                                        }
                                                        eVar.f1543q = i14;
                                                        i15 = eVar.f1544r;
                                                        if (i15 == -1) {
                                                            i15 = eVar.f1541o;
                                                        }
                                                        eVar.f1544r = i15;
                                                    } else {
                                                        i11 = -1;
                                                    }
                                                    i12 = eVar.f1543q;
                                                    if (i12 != i11) {
                                                        f3 = -1.0f;
                                                    } else {
                                                        f3 = -1.0f;
                                                    }
                                                    if (eVar.f1549z) {
                                                        if (eVar.f1507F != -1.0f) {
                                                            bArr = null;
                                                        } else {
                                                            bArr = null;
                                                        }
                                                        int i2111111 = eVar.f1502A;
                                                        int i2111112 = eVar.f1504C;
                                                        int i2111113 = eVar.f1503B;
                                                        int i2111114 = eVar.f1542p;
                                                        c0082g = new C0082g(i2111111, i2111112, i2111113, bArr, i2111114, i2111114);
                                                    } else {
                                                        c0082g = null;
                                                    }
                                                    str4 = eVar.f1529b;
                                                    if (str4 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (eVar.f1546t == 0) {
                                                        if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                            iIntValue = 0;
                                                        } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                            iIntValue = 90;
                                                        } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                            iIntValue = 180;
                                                        } else {
                                                            iIntValue = 180;
                                                        }
                                                    }
                                                    c0090o.f2236t = eVar.n;
                                                    c0090o.u = eVar.f1541o;
                                                    c0090o.f2239z = f3;
                                                    c0090o.y = iIntValue;
                                                    c0090o.f2207A = eVar.x;
                                                    c0090o.f2208B = eVar.y;
                                                    c0090o.f2209C = c0082g;
                                                } else if (!"application/x-subrip".equals(str8)) {
                                                    throw H.a(null, "Unexpected MIME type.");
                                                }
                                                str5 = eVar.f1529b;
                                                if (str5 != null) {
                                                    c0090o.f2221b = eVar.f1529b;
                                                }
                                                c0090o.f2220a = Integer.toString(i24);
                                                if (eVar.f1527a) {
                                                    str6 = "video/webm";
                                                } else {
                                                    str6 = "video/x-matroska";
                                                }
                                                c0090o.f2229l = U.G.n(str6);
                                                c0090o.f2230m = U.G.n(str8);
                                                c0090o.n = i9;
                                                c0090o.d = eVar.f1526Z;
                                                c0090o.f2223e = i2111110;
                                                c0090o.f2232p = list3;
                                                c0090o.f2227j = str2;
                                                c0090o.f2233q = eVar.f1540m;
                                                eVar.f1530b0 = c0090o.a();
                                                eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                                sparseArray2.put(eVar.d, eVar);
                                            } catch (ArrayIndexOutOfBoundsException unused5) {
                                                runtimeException = null;
                                            }
                                            break;
                                        case 8:
                                            byte[] bArr9 = new byte[4];
                                            System.arraycopy(eVar.a(str7), 0, bArr9, 0, 4);
                                            listN = I.n(bArr9);
                                            str8 = "application/dvbsubs";
                                            iB = -1;
                                            i9 = -1;
                                            list4 = listN;
                                            str2 = null;
                                            list3 = list4;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z110 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i2111115 = (z110 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map11 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i2111116 = eVar.f1502A;
                                                    int i2111117 = eVar.f1504C;
                                                    int i2111118 = eVar.f1503B;
                                                    int i2111119 = eVar.f1542p;
                                                    c0082g = new C0082g(i2111116, i2111117, i2111118, bArr, i2111119, i2111119);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i2111115;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 10:
                                            C0395e c0395eA = C0395e.a(new s(eVar.a(eVar.f1531c)));
                                            ArrayList arrayList3 = c0395eA.f9322a;
                                            eVar.f1532c0 = c0395eA.f9323b;
                                            str3 = c0395eA.f9331l;
                                            str8 = "video/avc";
                                            list2 = arrayList3;
                                            str2 = str3;
                                            list = list2;
                                            iB = -1;
                                            i9 = -1;
                                            list3 = list;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z111 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i21111110 = (z111 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map12 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i21111111 = eVar.f1502A;
                                                    int i21111112 = eVar.f1504C;
                                                    int i21111113 = eVar.f1503B;
                                                    int i21111114 = eVar.f1542p;
                                                    c0082g = new C0082g(i21111111, i21111112, i21111113, bArr, i21111114, i21111114);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i21111110;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 11:
                                            listN = I.n(eVar.a(str7));
                                            str8 = "application/vobsub";
                                            iB = -1;
                                            i9 = -1;
                                            list4 = listN;
                                            str2 = null;
                                            list3 = list4;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z112 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i21111115 = (z112 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map13 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i21111116 = eVar.f1502A;
                                                    int i21111117 = eVar.f1504C;
                                                    int i21111118 = eVar.f1503B;
                                                    int i21111119 = eVar.f1542p;
                                                    c0082g = new C0082g(i21111116, i21111117, i21111118, bArr, i21111119, i21111119);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i21111115;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 12:
                                            str8 = "audio/vnd.dts.hd";
                                            iB = -1;
                                            i9 = -1;
                                            str2 = null;
                                            list3 = null;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z113 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i211111110 = (z113 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map14 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i211111111 = eVar.f1502A;
                                                    int i211111112 = eVar.f1504C;
                                                    int i211111113 = eVar.f1503B;
                                                    int i211111114 = eVar.f1542p;
                                                    c0082g = new C0082g(i211111111, i211111112, i211111113, bArr, i211111114, i211111114);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i211111110;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 13:
                                            List listSingletonList2 = Collections.singletonList(eVar.a(str7));
                                            byte[] bArr10 = eVar.f1539l;
                                            C0391a c0391aS = AbstractC0392b.s(new r(bArr10, bArr10.length), false);
                                            eVar.f1519S = c0391aS.f9291b;
                                            eVar.f1517Q = c0391aS.f9292c;
                                            str8 = "audio/mp4a-latm";
                                            list = listSingletonList2;
                                            str2 = c0391aS.f9290a;
                                            iB = -1;
                                            i9 = -1;
                                            list3 = list;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z114 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i211111115 = (z114 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map15 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i211111116 = eVar.f1502A;
                                                    int i211111117 = eVar.f1504C;
                                                    int i211111118 = eVar.f1503B;
                                                    int i211111119 = eVar.f1542p;
                                                    c0082g = new C0082g(i211111116, i211111117, i211111118, bArr, i211111119, i211111119);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i211111115;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 14:
                                            str8 = "audio/ac3";
                                            iB = -1;
                                            i9 = -1;
                                            str2 = null;
                                            list3 = null;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z115 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i2111111110 = (z115 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map16 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i2111111111 = eVar.f1502A;
                                                    int i2111111112 = eVar.f1504C;
                                                    int i2111111113 = eVar.f1503B;
                                                    int i2111111114 = eVar.f1542p;
                                                    c0082g = new C0082g(i2111111111, i2111111112, i2111111113, bArr, i2111111114, i2111111114);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i2111111110;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case SentryLockReason.ANY /* 15 */:
                                        case 21:
                                            eVar.f1523W = true;
                                            str8 = "audio/vnd.dts";
                                            iB = -1;
                                            i9 = -1;
                                            str2 = null;
                                            list3 = null;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z116 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i2111111115 = (z116 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map17 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i2111111116 = eVar.f1502A;
                                                    int i2111111117 = eVar.f1504C;
                                                    int i2111111118 = eVar.f1503B;
                                                    int i2111111119 = eVar.f1542p;
                                                    c0082g = new C0082g(i2111111116, i2111111117, i2111111118, bArr, i2111111119, i2111111119);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i2111111115;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 16:
                                            byte[] bArr11 = eVar.f1539l;
                                            listSingletonList = bArr11 == null ? null : I.n(bArr11);
                                            str8 = "video/av01";
                                            listN = listSingletonList;
                                            iB = -1;
                                            i9 = -1;
                                            list4 = listN;
                                            str2 = null;
                                            list3 = list4;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z117 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i21111111110 = (z117 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map18 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i21111111111 = eVar.f1502A;
                                                    int i21111111112 = eVar.f1504C;
                                                    int i21111111113 = eVar.f1503B;
                                                    int i21111111114 = eVar.f1542p;
                                                    c0082g = new C0082g(i21111111111, i21111111112, i21111111113, bArr, i21111111114, i21111111114);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i21111111110;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 17:
                                            str8 = "video/x-vnd.on2.vp8";
                                            iB = -1;
                                            i9 = -1;
                                            str2 = null;
                                            list3 = null;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z118 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i21111111115 = (z118 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map19 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i21111111116 = eVar.f1502A;
                                                    int i21111111117 = eVar.f1504C;
                                                    int i21111111118 = eVar.f1503B;
                                                    int i21111111119 = eVar.f1542p;
                                                    c0082g = new C0082g(i21111111116, i21111111117, i21111111118, bArr, i21111111119, i21111111119);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i21111111115;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 18:
                                            byte[] bArr12 = eVar.f1539l;
                                            listSingletonList = bArr12 == null ? null : I.n(bArr12);
                                            str8 = "video/x-vnd.on2.vp9";
                                            listN = listSingletonList;
                                            iB = -1;
                                            i9 = -1;
                                            list4 = listN;
                                            str2 = null;
                                            list3 = list4;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z119 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i211111111110 = (z119 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map110 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i211111111111 = eVar.f1502A;
                                                    int i211111111112 = eVar.f1504C;
                                                    int i211111111113 = eVar.f1503B;
                                                    int i211111111114 = eVar.f1542p;
                                                    c0082g = new C0082g(i211111111111, i211111111112, i211111111113, bArr, i211111111114, i211111111114);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i211111111110;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                                            str8 = "application/pgs";
                                            iB = -1;
                                            i9 = -1;
                                            str2 = null;
                                            list3 = null;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z1110 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i211111111115 = (z1110 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map111 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i211111111116 = eVar.f1502A;
                                                    int i211111111117 = eVar.f1504C;
                                                    int i211111111118 = eVar.f1503B;
                                                    int i211111111119 = eVar.f1542p;
                                                    c0082g = new C0082g(i211111111116, i211111111117, i211111111118, bArr, i211111111119, i211111111119);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i211111111115;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 20:
                                            iB = -1;
                                            i9 = -1;
                                            str2 = null;
                                            list3 = null;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z1111 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i2111111111110 = (z1111 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map112 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i2111111111111 = eVar.f1502A;
                                                    int i2111111111112 = eVar.f1504C;
                                                    int i2111111111113 = eVar.f1503B;
                                                    int i2111111111114 = eVar.f1542p;
                                                    c0082g = new C0082g(i2111111111111, i2111111111112, i2111111111113, bArr, i2111111111114, i2111111111114);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i2111111111110;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 22:
                                            if (eVar.f1518R == 32) {
                                                str8 = "audio/raw";
                                                iB = 4;
                                            } else {
                                                AbstractC0126a.s("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + eVar.f1518R + ". Setting mimeType to audio/x-unknown");
                                                str8 = "audio/x-unknown";
                                                iB = -1;
                                            }
                                            i9 = -1;
                                            str2 = null;
                                            list3 = null;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z1112 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i2111111111115 = (z1112 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map113 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i2111111111116 = eVar.f1502A;
                                                    int i2111111111117 = eVar.f1504C;
                                                    int i2111111111118 = eVar.f1503B;
                                                    int i2111111111119 = eVar.f1542p;
                                                    c0082g = new C0082g(i2111111111116, i2111111111117, i2111111111118, bArr, i2111111111119, i2111111111119);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i2111111111115;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 23:
                                            int i43 = eVar.f1518R;
                                            if (i43 == 8) {
                                                str8 = "audio/raw";
                                                iB = 3;
                                            } else {
                                                if (i43 == 16) {
                                                    iB = 268435456;
                                                } else if (i43 == 24) {
                                                    iB = 1342177280;
                                                } else if (i43 == 32) {
                                                    iB = 1610612736;
                                                } else {
                                                    AbstractC0126a.s("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + eVar.f1518R + ". Setting mimeType to audio/x-unknown");
                                                    str8 = "audio/x-unknown";
                                                    iB = -1;
                                                }
                                                str8 = "audio/raw";
                                            }
                                            i9 = -1;
                                            str2 = null;
                                            list3 = null;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z1113 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i21111111111110 = (z1113 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map114 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i21111111111111 = eVar.f1502A;
                                                    int i21111111111112 = eVar.f1504C;
                                                    int i21111111111113 = eVar.f1503B;
                                                    int i21111111111114 = eVar.f1542p;
                                                    c0082g = new C0082g(i21111111111111, i21111111111112, i21111111111113, bArr, i21111111111114, i21111111111114);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i21111111111110;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 24:
                                            int i44 = eVar.f1518R;
                                            String str10 = G.f2730a;
                                            iB = G.B(i44, ByteOrder.LITTLE_ENDIAN);
                                            if (iB == 0) {
                                                AbstractC0126a.s("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + eVar.f1518R + ". Setting mimeType to audio/x-unknown");
                                                str8 = "audio/x-unknown";
                                                iB = -1;
                                            } else {
                                                str8 = "audio/raw";
                                            }
                                            i9 = -1;
                                            str2 = null;
                                            list3 = null;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z1114 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i21111111111115 = (z1114 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map115 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i21111111111116 = eVar.f1502A;
                                                    int i21111111111117 = eVar.f1504C;
                                                    int i21111111111118 = eVar.f1503B;
                                                    int i21111111111119 = eVar.f1542p;
                                                    c0082g = new C0082g(i21111111111116, i21111111111117, i21111111111118, bArr, i21111111111119, i21111111111119);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i21111111111115;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 25:
                                        case 26:
                                            listN = I.o(f1551l0, eVar.a(str7));
                                            str8 = "text/x-ssa";
                                            iB = -1;
                                            i9 = -1;
                                            list4 = listN;
                                            str2 = null;
                                            list3 = list4;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z1115 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i211111111111110 = (z1115 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map116 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i211111111111111 = eVar.f1502A;
                                                    int i211111111111112 = eVar.f1504C;
                                                    int i211111111111113 = eVar.f1503B;
                                                    int i211111111111114 = eVar.f1542p;
                                                    c0082g = new C0082g(i211111111111111, i211111111111112, i211111111111113, bArr, i211111111111114, i211111111111114);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i211111111111110;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 27:
                                            v vVarA = v.a(new s(eVar.a(eVar.f1531c)), false, null);
                                            List list6 = vVarA.f9380a;
                                            eVar.f1532c0 = vVarA.f9381b;
                                            str3 = vVarA.n;
                                            str8 = "video/hevc";
                                            list2 = list6;
                                            str2 = str3;
                                            list = list2;
                                            iB = -1;
                                            i9 = -1;
                                            list3 = list;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z1116 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i211111111111115 = (z1116 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map117 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i211111111111116 = eVar.f1502A;
                                                    int i211111111111117 = eVar.f1504C;
                                                    int i211111111111118 = eVar.f1503B;
                                                    int i211111111111119 = eVar.f1542p;
                                                    c0082g = new C0082g(i211111111111116, i211111111111117, i211111111111118, bArr, i211111111111119, i211111111111119);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i211111111111115;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 28:
                                            str8 = "text/vtt";
                                            iB = -1;
                                            i9 = -1;
                                            str2 = null;
                                            list3 = null;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z1117 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i2111111111111110 = (z1117 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map118 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i2111111111111111 = eVar.f1502A;
                                                    int i2111111111111112 = eVar.f1504C;
                                                    int i2111111111111113 = eVar.f1503B;
                                                    int i2111111111111114 = eVar.f1542p;
                                                    c0082g = new C0082g(i2111111111111111, i2111111111111112, i2111111111111113, bArr, i2111111111111114, i2111111111111114);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i2111111111111110;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 29:
                                            str8 = "application/x-subrip";
                                            iB = -1;
                                            i9 = -1;
                                            str2 = null;
                                            list3 = null;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z1118 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i2111111111111115 = (z1118 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map119 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i2111111111111116 = eVar.f1502A;
                                                    int i2111111111111117 = eVar.f1504C;
                                                    int i2111111111111118 = eVar.f1503B;
                                                    int i2111111111111119 = eVar.f1542p;
                                                    c0082g = new C0082g(i2111111111111116, i2111111111111117, i2111111111111118, bArr, i2111111111111119, i2111111111111119);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i2111111111111115;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 30:
                                            str8 = "video/mpeg2";
                                            iB = -1;
                                            i9 = -1;
                                            str2 = null;
                                            list3 = null;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z1119 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i21111111111111110 = (z1119 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map1110 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i21111111111111111 = eVar.f1502A;
                                                    int i21111111111111112 = eVar.f1504C;
                                                    int i21111111111111113 = eVar.f1503B;
                                                    int i21111111111111114 = eVar.f1542p;
                                                    c0082g = new C0082g(i21111111111111111, i21111111111111112, i21111111111111113, bArr, i21111111111111114, i21111111111111114);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i21111111111111110;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 31:
                                            str8 = "audio/eac3";
                                            iB = -1;
                                            i9 = -1;
                                            str2 = null;
                                            list3 = null;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z11110 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i21111111111111115 = (z11110 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map1111 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i21111111111111116 = eVar.f1502A;
                                                    int i21111111111111117 = eVar.f1504C;
                                                    int i21111111111111118 = eVar.f1503B;
                                                    int i21111111111111119 = eVar.f1542p;
                                                    c0082g = new C0082g(i21111111111111116, i21111111111111117, i21111111111111118, bArr, i21111111111111119, i21111111111111119);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i21111111111111115;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 32:
                                            listSingletonList = Collections.singletonList(eVar.a(str7));
                                            str8 = "audio/flac";
                                            listN = listSingletonList;
                                            iB = -1;
                                            i9 = -1;
                                            list4 = listN;
                                            str2 = null;
                                            list3 = list4;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z11111 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i211111111111111110 = (z11111 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map1112 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i211111111111111111 = eVar.f1502A;
                                                    int i211111111111111112 = eVar.f1504C;
                                                    int i211111111111111113 = eVar.f1503B;
                                                    int i211111111111111114 = eVar.f1542p;
                                                    c0082g = new C0082g(i211111111111111111, i211111111111111112, i211111111111111113, bArr, i211111111111111114, i211111111111111114);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i211111111111111110;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        case 33:
                                            ArrayList arrayList4 = new ArrayList(3);
                                            arrayList4.add(eVar.a(eVar.f1531c));
                                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                                            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                            arrayList4.add(byteBufferAllocate.order(byteOrder).putLong(eVar.f1520T).array());
                                            arrayList4.add(ByteBuffer.allocate(8).order(byteOrder).putLong(eVar.f1521U).array());
                                            str8 = "audio/opus";
                                            i9 = 5760;
                                            arrayList = arrayList4;
                                            iB = -1;
                                            list4 = arrayList;
                                            str2 = null;
                                            list3 = list4;
                                            if (eVar.f1516P != null) {
                                                str2 = aVarC.f3015b;
                                                str8 = "video/dolby-vision";
                                            }
                                            boolean z11112 = eVar.f1525Y;
                                            if (eVar.f1524X) {
                                                i10 = 2;
                                            } else {
                                                i10 = 0;
                                            }
                                            int i211111111111111115 = (z11112 ? 1 : 0) | i10;
                                            c0090o = new C0090o();
                                            zI = U.G.i(str8);
                                            Map map1113 = f1555p0;
                                            if (zI) {
                                                c0090o.f2211E = eVar.f1517Q;
                                                c0090o.f2212F = eVar.f1519S;
                                                c0090o.f2213G = iB;
                                            } else if (U.G.m(str8)) {
                                                if (eVar.f1545s == 0) {
                                                    i14 = eVar.f1543q;
                                                    i11 = -1;
                                                    if (i14 == -1) {
                                                        i14 = eVar.n;
                                                    }
                                                    eVar.f1543q = i14;
                                                    i15 = eVar.f1544r;
                                                    if (i15 == -1) {
                                                        i15 = eVar.f1541o;
                                                    }
                                                    eVar.f1544r = i15;
                                                } else {
                                                    i11 = -1;
                                                }
                                                i12 = eVar.f1543q;
                                                if (i12 != i11) {
                                                    f3 = -1.0f;
                                                } else {
                                                    f3 = -1.0f;
                                                }
                                                if (eVar.f1549z) {
                                                    if (eVar.f1507F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    int i211111111111111116 = eVar.f1502A;
                                                    int i211111111111111117 = eVar.f1504C;
                                                    int i211111111111111118 = eVar.f1503B;
                                                    int i211111111111111119 = eVar.f1542p;
                                                    c0082g = new C0082g(i211111111111111116, i211111111111111117, i211111111111111118, bArr, i211111111111111119, i211111111111111119);
                                                } else {
                                                    c0082g = null;
                                                }
                                                str4 = eVar.f1529b;
                                                if (str4 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (eVar.f1546t == 0) {
                                                    if (Float.compare(eVar.f1548w, 0.0f) == 0) {
                                                        iIntValue = 0;
                                                    } else if (Float.compare(eVar.f1548w, 90.0f) == 0) {
                                                        iIntValue = 90;
                                                    } else if (Float.compare(eVar.f1548w, -180.0f) != 0) {
                                                        iIntValue = 180;
                                                    } else {
                                                        iIntValue = 180;
                                                    }
                                                }
                                                c0090o.f2236t = eVar.n;
                                                c0090o.u = eVar.f1541o;
                                                c0090o.f2239z = f3;
                                                c0090o.y = iIntValue;
                                                c0090o.f2207A = eVar.x;
                                                c0090o.f2208B = eVar.y;
                                                c0090o.f2209C = c0082g;
                                            } else if (!"application/x-subrip".equals(str8)) {
                                                throw H.a(null, "Unexpected MIME type.");
                                            }
                                            str5 = eVar.f1529b;
                                            if (str5 != null) {
                                                c0090o.f2221b = eVar.f1529b;
                                            }
                                            c0090o.f2220a = Integer.toString(i24);
                                            if (eVar.f1527a) {
                                                str6 = "video/webm";
                                            } else {
                                                str6 = "video/x-matroska";
                                            }
                                            c0090o.f2229l = U.G.n(str6);
                                            c0090o.f2230m = U.G.n(str8);
                                            c0090o.n = i9;
                                            c0090o.d = eVar.f1526Z;
                                            c0090o.f2223e = i211111111111111115;
                                            c0090o.f2232p = list3;
                                            c0090o.f2227j = str2;
                                            c0090o.f2233q = eVar.f1540m;
                                            eVar.f1530b0 = c0090o.a();
                                            eVar.f1528a0 = fVar3.f1598j0.u(eVar.d, eVar.f1533e);
                                            sparseArray2.put(eVar.d, eVar);
                                            break;
                                        default:
                                            throw H.a(null, "Unrecognized codec identifier.");
                                    }
                                default:
                                    fVar3.y = null;
                                    break;
                            }
                        } else if (i23 != 183) {
                            if (i23 == 19899) {
                                int i45 = fVar3.f1556A;
                                if (i45 != -1) {
                                    long j10 = fVar3.f1557B;
                                    if (j10 != -1) {
                                        if (i45 == 475249515) {
                                            fVar3.f1566K = j10;
                                        }
                                    }
                                }
                                throw H.a(null, "Mandatory element SeekID or SeekPosition not found");
                            }
                            if (i23 == 25152) {
                                fVar3.g(i23);
                                e eVar2 = fVar3.y;
                                if (eVar2.f1536i) {
                                    E e5 = eVar2.f1538k;
                                    if (e5 == null) {
                                        throw H.a(null, "Encrypted Track found but ContentEncKeyID was not found");
                                    }
                                    eVar2.f1540m = new C0087l(new C0086k(AbstractC0081f.f2183a, null, "video/webm", e5.f9283b));
                                }
                            } else if (i23 == 28032) {
                                fVar3.g(i23);
                                e eVar3 = fVar3.y;
                                if (eVar3.f1536i && eVar3.f1537j != null) {
                                    throw H.a(null, "Combining encryption and compression is not supported");
                                }
                            } else if (i23 == 357149030) {
                                if (fVar3.f1607t == -9223372036854775807L) {
                                    fVar3.f1607t = 1000000L;
                                }
                                long j11 = fVar3.u;
                                if (j11 != -9223372036854775807L) {
                                    fVar3.f1608v = fVar3.m(j11);
                                }
                            } else if (i23 == 374648427) {
                                boolean z20 = z6 ? 1 : 0;
                                if (sparseArray2.size() == 0) {
                                    throw H.a(null, "No valid tracks were found");
                                }
                                boolean z21 = (!fVar3.d || fVar3.f1566K == -1) ? true : z20 ? 1 : 0;
                                int i46 = -1;
                                int i47 = -1;
                                int i48 = -1;
                                int i49 = -1;
                                for (int i50 = z20 ? 1 : 0; i50 < sparseArray2.size(); i50++) {
                                    e eVar4 = (e) sparseArray2.valueAt(i50);
                                    int i51 = eVar4.f1533e;
                                    if (i51 == 2) {
                                        if (eVar4.f1525Y) {
                                            i46 = eVar4.d;
                                        }
                                        if (i47 == -1) {
                                            i47 = eVar4.d;
                                        }
                                    } else if (i51 == 1) {
                                        if (eVar4.f1525Y) {
                                            i48 = eVar4.d;
                                        }
                                        if (i49 == -1) {
                                            i49 = eVar4.d;
                                        }
                                    }
                                    if (z21) {
                                        eVar4.f1528a0.getClass();
                                        if (!eVar4.f1523W) {
                                            p104z0.F f6 = eVar4.f1528a0;
                                            C0091p c0091p = eVar4.f1530b0;
                                            c0091p.getClass();
                                            f6.a(c0091p);
                                        }
                                    }
                                }
                                if (i46 != -1) {
                                    fVar3.f1564I = i46;
                                } else if (i47 != -1) {
                                    fVar3.f1564I = i47;
                                } else if (i48 != -1) {
                                    fVar3.f1564I = i48;
                                } else if (i49 != -1) {
                                    fVar3.f1564I = i49;
                                } else {
                                    fVar3.f1564I = sparseArray2.size() > 0 ? ((e) sparseArray2.valueAt(z20 ? 1 : 0)).d : -1;
                                }
                                if (z21) {
                                    fVar3.j();
                                }
                            } else if (i23 == 475249515 && !fVar3.f1610z) {
                                int i52 = z6 ? 1 : 0;
                                while (true) {
                                    if (i52 < sparseArray.size()) {
                                        if (((List) sparseArray.valueAt(i52)).isEmpty()) {
                                            i52++;
                                        } else if (fVar3.f1608v != -9223372036854775807L) {
                                            for (int i53 = z6 ? 1 : 0; i53 < sparseArray.size(); i53++) {
                                                Collections.sort((List) sparseArray.valueAt(i53));
                                            }
                                            fVar3.f1598j0.o(new d(sparseArray, fVar3.f1608v, fVar3.f1564I, fVar3.f1606s, fVar3.f1605r));
                                        }
                                    }
                                    fVar3.f1598j0.o(new B0.b(fVar3.f1608v));
                                }
                                fVar3.f1610z = z7;
                                fVar3.f1559D = z6;
                                int i54 = z6 ? 1 : 0;
                                while (i54 < sparseArray2.size()) {
                                    e eVar5 = (e) sparseArray2.valueAt(i54);
                                    long j12 = fVar3.f1608v;
                                    long j13 = fVar3.f1606s;
                                    long j14 = fVar3.f1605r;
                                    boolean z22 = z6;
                                    int i55 = z7;
                                    if (eVar5.f1533e != 2 || (list5 = (List) sparseArray.get(eVar5.d)) == null || list5.isEmpty()) {
                                        i17 = i54;
                                    } else {
                                        if (list5.isEmpty()) {
                                            i17 = i54;
                                        } else {
                                            i17 = i54;
                                            int iMin = Math.min(list5.size(), 20);
                                            double d = 0.0d;
                                            int i56 = z22 ? 1 : 0;
                                            int i57 = -1;
                                            while (i56 < iMin) {
                                                c cVar2 = (c) list5.get(i56);
                                                long j15 = j13;
                                                long j16 = cVar2.f1496k;
                                                long j17 = cVar2.f1498m;
                                                long j18 = cVar2.f1497l;
                                                if (j16 > 10000000) {
                                                    if (i57 == -1) {
                                                        j4 = ((c) list5.get(i57 == true ? 1 : 0)).f1496k;
                                                    }
                                                    if (j4 != -9223372036854775807L) {
                                                        C0091p c0091p2 = eVar5.f1530b0;
                                                        c0091p2.getClass();
                                                        f5 = c0091p2.f2264l;
                                                        cVar = new I0.c(j4);
                                                        if (f5 == null) {
                                                            U.E[] eArr = new U.E[i55];
                                                            eArr[z22 ? 1 : 0] = cVar;
                                                            fA = new F(eArr);
                                                        } else {
                                                            U.E[] eArr2 = new U.E[i55];
                                                            eArr2[z22 ? 1 : 0] = cVar;
                                                            fA = f5.a(eArr2);
                                                        }
                                                        C0090o c0090oA = eVar5.f1530b0.a();
                                                        c0090oA.f2228k = fA;
                                                        eVar5.f1530b0 = new C0091p(c0090oA);
                                                    }
                                                } else {
                                                    if (i56 < list5.size() - 1) {
                                                        c cVar3 = (c) list5.get(i56 + 1);
                                                        j5 = (cVar3.f1497l + cVar3.f1498m) - (j18 + j17);
                                                        j6 = cVar3.f1496k - j16;
                                                    } else {
                                                        j5 = (j15 + j14) - (j18 + j17);
                                                        j6 = j12 - j16;
                                                    }
                                                    if (j6 > 0) {
                                                        double d5 = j5 / j6;
                                                        if (d5 > d) {
                                                            d = d5;
                                                            i57 = i56;
                                                        }
                                                    }
                                                    i56++;
                                                    j13 = j15;
                                                }
                                            }
                                            if (i57 == -1) {
                                                j4 = ((c) list5.get(i57 == true ? 1 : 0)).f1496k;
                                            }
                                            if (j4 != -9223372036854775807L) {
                                                C0091p c0091p3 = eVar5.f1530b0;
                                                c0091p3.getClass();
                                                f5 = c0091p3.f2264l;
                                                cVar = new I0.c(j4);
                                                if (f5 == null) {
                                                    U.E[] eArr3 = new U.E[i55];
                                                    eArr3[z22 ? 1 : 0] = cVar;
                                                    fA = new F(eArr3);
                                                } else {
                                                    U.E[] eArr4 = new U.E[i55];
                                                    eArr4[z22 ? 1 : 0] = cVar;
                                                    fA = f5.a(eArr4);
                                                }
                                                C0090o c0090oA2 = eVar5.f1530b0.a();
                                                c0090oA2.f2228k = fA;
                                                eVar5.f1530b0 = new C0091p(c0090oA2);
                                            }
                                        }
                                        j4 = -9223372036854775807L;
                                        if (j4 != -9223372036854775807L) {
                                            C0091p c0091p4 = eVar5.f1530b0;
                                            c0091p4.getClass();
                                            f5 = c0091p4.f2264l;
                                            cVar = new I0.c(j4);
                                            if (f5 == null) {
                                                U.E[] eArr5 = new U.E[i55];
                                                eArr5[z22 ? 1 : 0] = cVar;
                                                fA = new F(eArr5);
                                            } else {
                                                U.E[] eArr6 = new U.E[i55];
                                                eArr6[z22 ? 1 : 0] = cVar;
                                                fA = f5.a(eArr6);
                                            }
                                            C0090o c0090oA3 = eVar5.f1530b0.a();
                                            c0090oA3.f2228k = fA;
                                            eVar5.f1530b0 = new C0091p(c0090oA3);
                                        }
                                    }
                                    if (!eVar5.f1523W) {
                                        eVar5.f1528a0.getClass();
                                        p104z0.F f7 = eVar5.f1528a0;
                                        C0091p c0091p5 = eVar5.f1530b0;
                                        c0091p5.getClass();
                                        f7.a(c0091p5);
                                    }
                                    i54 = i17 + 1;
                                    z6 = z22 ? 1 : 0;
                                    z7 = true;
                                }
                                fVar3.j();
                                i8 = z6 ? 1 : 0;
                            }
                        } else if (!fVar3.f1610z) {
                            fVar3.f(i23);
                            if (fVar3.f1560E != -9223372036854775807L && (i16 = fVar3.f1561F) != -1 && fVar3.f1562G != -1) {
                                List arrayList5 = (List) sparseArray.get(i16);
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                    sparseArray.put(fVar3.f1561F, arrayList5);
                                }
                                arrayList5.add(new c(fVar3.f1560E, fVar3.f1606s + fVar3.f1562G, fVar3.f1563H));
                            }
                        }
                        i8 = 0;
                    } else if (fVar3.f1569O != 2) {
                        i8 = 0;
                    } else {
                        e eVar6 = (e) sparseArray2.get(fVar3.f1575U);
                        eVar6.f1528a0.getClass();
                        if (fVar3.f1580Z > 0 && "A_OPUS".equals(eVar6.f1531c)) {
                            s sVar3 = fVar3.f1603p;
                            byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(fVar3.f1580Z).array();
                            sVar3.getClass();
                            sVar3.K(bArrArray, bArrArray.length);
                        }
                        int i58 = 0;
                        for (int i59 = 0; i59 < fVar3.f1573S; i59++) {
                            i58 += fVar3.f1574T[i59];
                        }
                        int i60 = 0;
                        while (i60 < fVar3.f1573S) {
                            long j19 = fVar3.f1570P + ((long) ((eVar6.f1534f * i60) / 1000));
                            int i61 = fVar3.f1577W;
                            if (i60 == 0 && !fVar3.f1579Y) {
                                i61 |= 1;
                            }
                            int i62 = fVar3.f1574T[i60];
                            int i63 = i58 - i62;
                            fVar3.h(eVar6, j19, i61, i62, i63);
                            i60++;
                            i58 = i63;
                        }
                        i8 = 0;
                        fVar3.f1569O = 0;
                    }
                    r6 = pVar;
                    i5 = i8;
                }
                z8 = true;
                r5 = r6;
                r4 = i5;
            }
            if (z8) {
                long position2 = r5.getPosition();
                fVar = this;
                if (fVar.f1565J) {
                    fVar.L = position2;
                    c0093s.f2278a = fVar.f1566K;
                    fVar.f1565J = r4;
                    return 1;
                }
                z5 = true;
                if (fVar.f1610z) {
                    long j20 = fVar.L;
                    if (j20 != -1) {
                        c0093s.f2278a = j20;
                        fVar.L = -1L;
                        return 1;
                    }
                } else {
                    continue;
                }
            } else {
                z5 = true;
                fVar = this;
            }
            z7 = z5;
            z6 = false;
        }
        if (z8) {
            return 0;
        }
        int i64 = 0;
        while (true) {
            SparseArray sparseArray3 = fVar.f1585c;
            if (i64 >= sparseArray3.size()) {
                return -1;
            }
            e eVar7 = (e) sparseArray3.valueAt(i64);
            eVar7.f1528a0.getClass();
            p104z0.G g = eVar7.f1522V;
            if (g != null) {
                g.a(eVar7.f1528a0, eVar7.f1538k);
            }
            i64++;
        }
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        if (this.f1588e) {
            qVar = new V.b(qVar, this.f1590f);
        }
        this.f1598j0 = qVar;
    }

    public final void f(int i4) {
        if (this.f1559D) {
            return;
        }
        throw H.a(null, "Element " + i4 + " must be in a Cues");
    }

    public final void g(int i4) {
        if (this.y != null) {
            return;
        }
        throw H.a(null, "Element " + i4 + " must be in a TrackEntry");
    }

    public final void h(e eVar, long j4, int i4, int i5, int i6) {
        byte[] bArrI;
        int i7;
        int i8;
        p104z0.G g = eVar.f1522V;
        if (g != null) {
            g.b(eVar.f1528a0, j4, i4, i5, i6, eVar.f1538k);
        } else {
            if ("S_TEXT/UTF8".equals(eVar.f1531c) || "S_TEXT/ASS".equals(eVar.f1531c) || "S_TEXT/SSA".equals(eVar.f1531c) || "S_TEXT/WEBVTT".equals(eVar.f1531c)) {
                if (this.f1573S > 1) {
                    AbstractC0126a.s("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j5 = this.f1571Q;
                    if (j5 == -9223372036854775807L) {
                        AbstractC0126a.s("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = eVar.f1531c;
                        s sVar = this.f1601m;
                        byte[] bArr = sVar.f2798a;
                        str.getClass();
                        switch (str) {
                            case "S_TEXT/ASS":
                            case "S_TEXT/SSA":
                                bArrI = i(j5, 10000L, "%01d:%02d:%02d:%02d");
                                i7 = 21;
                                break;
                            case "S_TEXT/WEBVTT":
                                bArrI = i(j5, 1000L, "%02d:%02d:%02d.%03d");
                                i7 = 25;
                                break;
                            case "S_TEXT/UTF8":
                                bArrI = i(j5, 1000L, "%02d:%02d:%02d,%03d");
                                i7 = 19;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                        System.arraycopy(bArrI, 0, bArr, i7, bArrI.length);
                        for (int i9 = sVar.f2799b; i9 < sVar.f2800c; i9++) {
                            if (sVar.f2798a[i9] == 0) {
                                sVar.L(i9);
                                eVar.f1528a0.e(sVar.f2800c, sVar);
                                i8 = i5 + sVar.f2800c;
                            }
                        }
                        eVar.f1528a0.e(sVar.f2800c, sVar);
                        i8 = i5 + sVar.f2800c;
                    }
                }
                i8 = i5;
            } else {
                i8 = i5;
            }
            if ((i4 & 268435456) != 0) {
                int i10 = this.f1573S;
                s sVar2 = this.f1603p;
                if (i10 > 1) {
                    sVar2.J(0);
                } else {
                    int i11 = sVar2.f2800c;
                    eVar.f1528a0.c(sVar2, i11, 2);
                    i8 += i11;
                }
            }
            eVar.f1528a0.g(j4, i4, i8, i6, eVar.f1538k);
        }
        this.f1568N = true;
    }

    public final void j() {
        if (!this.x) {
            return;
        }
        int i4 = 0;
        while (true) {
            SparseArray sparseArray = this.f1585c;
            if (i4 >= sparseArray.size()) {
                q qVar = this.f1598j0;
                qVar.getClass();
                qVar.f();
                this.x = false;
                return;
            }
            if (((e) sparseArray.valueAt(i4)).f1523W) {
                return;
            } else {
                i4++;
            }
        }
    }

    public final void k(p pVar, int i4) {
        s sVar = this.f1595i;
        if (sVar.f2800c >= i4) {
            return;
        }
        byte[] bArr = sVar.f2798a;
        if (bArr.length < i4) {
            sVar.c(Math.max(bArr.length * 2, i4));
        }
        byte[] bArr2 = sVar.f2798a;
        int i5 = sVar.f2800c;
        pVar.readFully(bArr2, i5, i4 - i5);
        sVar.L(i4);
    }

    public final void l() {
        this.f1582a0 = 0;
        this.f1584b0 = 0;
        this.f1586c0 = 0;
        this.f1587d0 = false;
        this.f1589e0 = false;
        this.f1591f0 = false;
        this.f1592g0 = 0;
        this.f1594h0 = (byte) 0;
        this.f1596i0 = false;
        this.f1600l.J(0);
    }

    public final long m(long j4) throws H {
        long j5 = this.f1607t;
        if (j5 == -9223372036854775807L) {
            throw H.a(null, "Can't scale timecode prior to timecodeScale being set.");
        }
        String str = G.f2730a;
        return G.U(j4, j5, 1000L, RoundingMode.DOWN);
    }

    public final int n(p pVar, e eVar, int i4, boolean z4) {
        int iB;
        int iB2;
        boolean z5;
        int i5;
        if ("S_TEXT/UTF8".equals(eVar.f1531c)) {
            o(pVar, f1550k0, i4);
            int i6 = this.f1584b0;
            l();
            return i6;
        }
        if ("S_TEXT/ASS".equals(eVar.f1531c) || "S_TEXT/SSA".equals(eVar.f1531c)) {
            o(pVar, f1552m0, i4);
            int i7 = this.f1584b0;
            l();
            return i7;
        }
        if ("S_TEXT/WEBVTT".equals(eVar.f1531c)) {
            o(pVar, f1553n0, i4);
            int i8 = this.f1584b0;
            l();
            return i8;
        }
        if (eVar.f1523W) {
            eVar.f1530b0.getClass();
            s sVar = new s(i4);
            if (pVar.y(sVar.f2798a, 0, i4, true)) {
                pVar.p();
                if (AbstractC0392b.l(sVar.i()) == 1 && sVar.a() >= 10) {
                    byte[] bArr = new byte[10];
                    sVar.k(bArr, 0, 10);
                    sVar.M(0);
                    int iJ = AbstractC0392b.j(bArr);
                    if (iJ > 0 && sVar.a() >= iJ + 4) {
                        sVar.N(iJ);
                        if (AbstractC0392b.l(sVar.m()) == 2) {
                            C0090o c0090oA = eVar.f1530b0.a();
                            c0090oA.f2230m = U.G.n("audio/vnd.dts.hd");
                            eVar.f1530b0 = new C0091p(c0090oA);
                        }
                    }
                }
            }
            eVar.f1528a0.a(eVar.f1530b0);
            eVar.f1523W = false;
            j();
        }
        p104z0.F f3 = eVar.f1528a0;
        boolean z6 = this.f1587d0;
        s sVar2 = this.f1600l;
        if (!z6) {
            boolean z7 = eVar.f1536i;
            s sVar3 = this.f1595i;
            if (z7) {
                this.f1577W &= -1073741825;
                if (!this.f1589e0) {
                    pVar.readFully(sVar3.f2798a, 0, 1);
                    this.f1582a0++;
                    byte b5 = sVar3.f2798a[0];
                    if ((b5 & 128) == 128) {
                        throw H.a(null, "Extension bit is set in signal byte");
                    }
                    this.f1594h0 = b5;
                    this.f1589e0 = true;
                }
                byte b6 = this.f1594h0;
                if ((b6 & 1) == 1) {
                    boolean z8 = (b6 & 2) == 2;
                    this.f1577W |= 1073741824;
                    if (!this.f1596i0) {
                        s sVar4 = this.n;
                        pVar.readFully(sVar4.f2798a, 0, 8);
                        this.f1582a0 += 8;
                        this.f1596i0 = true;
                        sVar3.f2798a[0] = (byte) ((z8 ? 128 : 0) | 8);
                        sVar3.M(0);
                        f3.c(sVar3, 1, 1);
                        this.f1584b0++;
                        sVar4.M(0);
                        f3.c(sVar4, 8, 1);
                        this.f1584b0 += 8;
                    }
                    if (z8) {
                        if (!this.f1591f0) {
                            pVar.readFully(sVar3.f2798a, 0, 1);
                            this.f1582a0++;
                            sVar3.M(0);
                            this.f1592g0 = sVar3.z();
                            this.f1591f0 = true;
                        }
                        int i9 = this.f1592g0 * 4;
                        sVar3.J(i9);
                        pVar.readFully(sVar3.f2798a, 0, i9);
                        this.f1582a0 += i9;
                        short s4 = (short) ((this.f1592g0 / 2) + 1);
                        int i10 = (s4 * 6) + 2;
                        ByteBuffer byteBuffer = this.f1604q;
                        if (byteBuffer == null || byteBuffer.capacity() < i10) {
                            this.f1604q = ByteBuffer.allocate(i10);
                        }
                        this.f1604q.position(0);
                        this.f1604q.putShort(s4);
                        int i11 = 0;
                        int i12 = 0;
                        while (true) {
                            i5 = this.f1592g0;
                            if (i11 >= i5) {
                                break;
                            }
                            int iD = sVar3.D();
                            if (i11 % 2 == 0) {
                                this.f1604q.putShort((short) (iD - i12));
                            } else {
                                this.f1604q.putInt(iD - i12);
                            }
                            i11++;
                            i12 = iD;
                        }
                        int i13 = (i4 - this.f1582a0) - i12;
                        if (i5 % 2 == 1) {
                            this.f1604q.putInt(i13);
                        } else {
                            this.f1604q.putShort((short) i13);
                            this.f1604q.putInt(0);
                        }
                        byte[] bArrArray = this.f1604q.array();
                        s sVar5 = this.f1602o;
                        sVar5.K(bArrArray, i10);
                        f3.c(sVar5, i10, 1);
                        this.f1584b0 += i10;
                    }
                }
            } else {
                byte[] bArr2 = eVar.f1537j;
                if (bArr2 != null) {
                    sVar2.K(bArr2, bArr2.length);
                }
            }
            if ("A_OPUS".equals(eVar.f1531c)) {
                z5 = z4;
            } else {
                z5 = eVar.g > 0;
            }
            if (z5) {
                this.f1577W |= 268435456;
                this.f1603p.J(0);
                int i14 = (sVar2.f2800c + i4) - this.f1582a0;
                sVar3.J(4);
                byte[] bArr3 = sVar3.f2798a;
                bArr3[0] = (byte) ((i14 >> 24) & 255);
                bArr3[1] = (byte) ((i14 >> 16) & 255);
                bArr3[2] = (byte) ((i14 >> 8) & 255);
                bArr3[3] = (byte) (i14 & 255);
                f3.c(sVar3, 4, 2);
                this.f1584b0 += 4;
            }
            this.f1587d0 = true;
        }
        int i15 = i4 + sVar2.f2800c;
        if (!"V_MPEG4/ISO/AVC".equals(eVar.f1531c) && !"V_MPEGH/ISO/HEVC".equals(eVar.f1531c)) {
            if (eVar.f1522V != null) {
                p000a.a.u(sVar2.f2800c == 0);
                eVar.f1522V.c(pVar);
            }
            while (true) {
                int i16 = this.f1582a0;
                if (i16 >= i15) {
                    break;
                }
                int i17 = i15 - i16;
                int iA = sVar2.a();
                if (iA > 0) {
                    iB2 = Math.min(i17, iA);
                    f3.e(iB2, sVar2);
                } else {
                    iB2 = f3.b(pVar, i17, false);
                }
                this.f1582a0 += iB2;
                this.f1584b0 += iB2;
            }
        } else {
            s sVar6 = this.f1593h;
            byte[] bArr4 = sVar6.f2798a;
            bArr4[0] = 0;
            bArr4[1] = 0;
            bArr4[2] = 0;
            int i18 = eVar.f1532c0;
            int i19 = 4 - i18;
            while (this.f1582a0 < i15) {
                int i20 = this.f1586c0;
                if (i20 == 0) {
                    int iMin = Math.min(i18, sVar2.a());
                    pVar.readFully(bArr4, i19 + iMin, i18 - iMin);
                    if (iMin > 0) {
                        sVar2.k(bArr4, i19, iMin);
                    }
                    this.f1582a0 += i18;
                    sVar6.M(0);
                    this.f1586c0 = sVar6.D();
                    s sVar7 = this.g;
                    sVar7.M(0);
                    f3.e(4, sVar7);
                    this.f1584b0 += 4;
                } else {
                    int iA2 = sVar2.a();
                    if (iA2 > 0) {
                        iB = Math.min(i20, iA2);
                        f3.e(iB, sVar2);
                    } else {
                        iB = f3.b(pVar, i20, false);
                    }
                    this.f1582a0 += iB;
                    this.f1584b0 += iB;
                    this.f1586c0 -= iB;
                }
            }
        }
        if ("A_VORBIS".equals(eVar.f1531c)) {
            s sVar8 = this.f1597j;
            sVar8.M(0);
            f3.e(4, sVar8);
            this.f1584b0 += 4;
        }
        int i21 = this.f1584b0;
        l();
        return i21;
    }

    public final void o(p pVar, byte[] bArr, int i4) {
        int length = bArr.length + i4;
        s sVar = this.f1601m;
        byte[] bArr2 = sVar.f2798a;
        if (bArr2.length < length) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + i4);
            sVar.getClass();
            sVar.K(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        pVar.readFully(sVar.f2798a, bArr.length, i4);
        sVar.M(0);
        sVar.L(length);
    }

    @Override // p104z0.o
    public final void release() {
    }
}
