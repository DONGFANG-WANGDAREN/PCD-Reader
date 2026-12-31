package p082t0;

import A2.j;
import L1.g;
import T2.d;
import U.C0091p;
import U.G;
import W0.c;
import W0.i;
import W0.l;
import X.AbstractC0126a;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import d4.a;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;
import p001a0.f;
import p006b0.AbstractC0166a;
import p006b0.SurfaceHolderCallbackC0190z;
import p030g3.n;
import p072r0.B;
import p072r0.c0;
import p091v2.F;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AbstractC0166a implements Handler.Callback {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final g f8506C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final f f8507D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public a f8508E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final d f8509F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f8510G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f8511H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public W0.e f8512I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public i f8513J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public c f8514K;
    public c L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f8515M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final Handler f8516N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final SurfaceHolderCallbackC0190z f8517O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final d f8518P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f8519Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f8520R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public C0091p f8521S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public long f8522T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public long f8523U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z, Looper looper) {
        super(3);
        n nVar = d.f8505h;
        this.f8517O = surfaceHolderCallbackC0190z;
        this.f8516N = looper == null ? null : new Handler(looper, this);
        this.f8509F = nVar;
        this.f8506C = new g();
        this.f8507D = new f(1);
        this.f8518P = new d(27, false);
        this.f8523U = -9223372036854775807L;
        this.f8522T = -9223372036854775807L;
    }

    @Override // p006b0.AbstractC0166a
    public final int D(C0091p c0091p) {
        boolean zEquals = Objects.equals(c0091p.n, "application/x-media3-cues");
        String str = c0091p.n;
        if (!zEquals) {
            n nVar = (n) this.f8509F;
            nVar.getClass();
            if (!((g) nVar.f5707l).b(c0091p) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return G.l(str) ? AbstractC0166a.f(1, 0, 0, 0) : AbstractC0166a.f(0, 0, 0, 0);
            }
        }
        return AbstractC0166a.f(c0091p.f2253O == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void G() {
        boolean z4 = Objects.equals(this.f8521S.n, "application/cea-608") || Objects.equals(this.f8521S.n, "application/x-mp4-cea-608") || Objects.equals(this.f8521S.n, "application/cea-708");
        String str = this.f8521S.n;
        if (!z4) {
            throw new IllegalStateException(a.A("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
        }
    }

    public final long H() {
        if (this.f8515M == -1) {
            return Long.MAX_VALUE;
        }
        this.f8514K.getClass();
        if (this.f8515M >= this.f8514K.x()) {
            return Long.MAX_VALUE;
        }
        return this.f8514K.g(this.f8515M);
    }

    public final long I(long j4) {
        p000a.a.u(j4 != -9223372036854775807L);
        return j4 - this.u;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    public final void J() {
        W0.e bVar;
        byte b5 = 1;
        this.f8510G = true;
        C0091p c0091p = this.f8521S;
        c0091p.getClass();
        g gVar = (g) ((n) this.f8509F).f5707l;
        String str = c0091p.n;
        int i4 = c0091p.f2250K;
        if (str != null) {
            switch (str.hashCode()) {
                case 930165504:
                    b5 = !str.equals("application/x-mp4-cea-608") ? (byte) -1 : (byte) 0;
                    break;
                case 1566015601:
                    if (!str.equals("application/cea-608")) {
                        b5 = -1;
                    }
                    break;
                case 1566016562:
                    b5 = !str.equals("application/cea-708") ? (byte) -1 : (byte) 2;
                    break;
                default:
                    b5 = -1;
                    break;
            }
            switch (b5) {
                case 0:
                case 1:
                    bVar = new X0.c(str, i4);
                    break;
                case 2:
                    bVar = new X0.f(i4, c0091p.f2268q);
                    break;
                default:
                    if (gVar.b(c0091p)) {
                        throw new IllegalArgumentException(j.k("Attempted to create decoder for unsupported MIME type: ", str));
                    }
                    l lVarM = gVar.m(c0091p);
                    lVarM.getClass().getSimpleName().concat("Decoder");
                    bVar = new b(lVarM);
                    break;
                    break;
            }
        } else {
            if (gVar.b(c0091p)) {
                throw new IllegalArgumentException(j.k("Attempted to create decoder for unsupported MIME type: ", str));
            }
            l lVarM2 = gVar.m(c0091p);
            lVarM2.getClass().getSimpleName().concat("Decoder");
            bVar = new b(lVarM2);
        }
        this.f8512I = bVar;
        bVar.b(this.f4148v);
    }

    public final void K(W.c cVar) {
        a0 a0Var = cVar.f2547a;
        SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z = this.f8517O;
        surfaceHolderCallbackC0190z.f4322k.n.e(27, new E0.a(14, a0Var));
        surfaceHolderCallbackC0190z.f4322k.n.e(27, new E0.a(11, cVar));
    }

    public final void L() {
        this.f8513J = null;
        this.f8515M = -1;
        c cVar = this.f8514K;
        if (cVar != null) {
            cVar.f();
            this.f8514K = null;
        }
        c cVar2 = this.L;
        if (cVar2 != null) {
            cVar2.f();
            this.L = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        K((W.c) message.obj);
        return true;
    }

    @Override // p006b0.AbstractC0166a
    public final String k() {
        return "TextRenderer";
    }

    @Override // p006b0.AbstractC0166a
    public final boolean m() {
        return this.f8520R;
    }

    @Override // p006b0.AbstractC0166a
    public final boolean o() {
        C0091p c0091p = this.f8521S;
        if (c0091p != null) {
            if (Objects.equals(c0091p.n, "application/x-media3-cues")) {
                a aVar = this.f8508E;
                aVar.getClass();
                if (aVar.b(this.f8522T) == Long.MIN_VALUE) {
                    try {
                        c0 c0Var = this.f4146s;
                        c0Var.getClass();
                        c0Var.a();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else {
                if (this.f8520R) {
                    return false;
                }
                if (this.f8519Q) {
                    c cVar = this.f8514K;
                    long j4 = this.f8522T;
                    if (cVar == null || cVar.x() <= 0 || cVar.g(cVar.x() - 1) <= j4) {
                        c cVar2 = this.L;
                        long j5 = this.f8522T;
                        if ((cVar2 == null || cVar2.x() <= 0 || cVar2.g(cVar2.x() - 1) <= j5) && this.f8513J != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // p006b0.AbstractC0166a
    public final void p() {
        this.f8521S = null;
        this.f8523U = -9223372036854775807L;
        a0 a0Var = a0.f8942o;
        I(this.f8522T);
        W.c cVar = new W.c(a0Var);
        Handler handler = this.f8516N;
        if (handler != null) {
            handler.obtainMessage(1, cVar).sendToTarget();
        } else {
            K(cVar);
        }
        this.f8522T = -9223372036854775807L;
        if (this.f8512I != null) {
            L();
            W0.e eVar = this.f8512I;
            eVar.getClass();
            eVar.release();
            this.f8512I = null;
            this.f8511H = 0;
        }
    }

    @Override // p006b0.AbstractC0166a
    public final void r(long j4, boolean z4, boolean z5) {
        this.f8522T = j4;
        a aVar = this.f8508E;
        if (aVar != null) {
            aVar.clear();
        }
        a0 a0Var = a0.f8942o;
        I(this.f8522T);
        W.c cVar = new W.c(a0Var);
        Handler handler = this.f8516N;
        if (handler != null) {
            handler.obtainMessage(1, cVar).sendToTarget();
        } else {
            K(cVar);
        }
        this.f8519Q = false;
        this.f8520R = false;
        this.f8523U = -9223372036854775807L;
        C0091p c0091p = this.f8521S;
        if (c0091p == null || Objects.equals(c0091p.n, "application/x-media3-cues")) {
            return;
        }
        if (this.f8511H == 0) {
            L();
            W0.e eVar = this.f8512I;
            eVar.getClass();
            eVar.flush();
            eVar.b(this.f4148v);
            return;
        }
        L();
        W0.e eVar2 = this.f8512I;
        eVar2.getClass();
        eVar2.release();
        this.f8512I = null;
        this.f8511H = 0;
        J();
    }

    @Override // p006b0.AbstractC0166a
    public final void w(C0091p[] c0091pArr, long j4, long j5, B b5) {
        C0091p c0091p = c0091pArr[0];
        this.f8521S = c0091p;
        if (Objects.equals(c0091p.n, "application/x-media3-cues")) {
            this.f8508E = this.f8521S.L == 1 ? new c() : new S.j(2);
            return;
        }
        G();
        if (this.f8512I != null) {
            this.f8511H = 1;
        } else {
            J();
        }
    }

    @Override // p006b0.AbstractC0166a
    public final void z(long j4, long j5) {
        boolean z4;
        d dVar;
        boolean z5;
        long jG;
        if (this.x) {
            long j6 = this.f8523U;
            if (j6 != -9223372036854775807L && j4 >= j6) {
                L();
                this.f8520R = true;
            }
        }
        if (this.f8520R) {
            return;
        }
        C0091p c0091p = this.f8521S;
        c0091p.getClass();
        boolean zEquals = Objects.equals(c0091p.n, "application/x-media3-cues");
        Handler handler = this.f8516N;
        d dVar2 = this.f8518P;
        boolean zD = false;
        zD = false;
        zD = false;
        if (zEquals) {
            this.f8508E.getClass();
            if (!this.f8519Q) {
                f fVar = this.f8507D;
                if (y(dVar2, fVar, 0) == -4) {
                    if (fVar.d(4)) {
                        this.f8519Q = true;
                    } else {
                        fVar.i();
                        ByteBuffer byteBuffer = fVar.f3326o;
                        byteBuffer.getClass();
                        long j7 = fVar.f3328q;
                        byte[] bArrArray = byteBuffer.array();
                        int iArrayOffset = byteBuffer.arrayOffset();
                        int iLimit = byteBuffer.limit();
                        this.f8506C.getClass();
                        Parcel parcelObtain = Parcel.obtain();
                        parcelObtain.unmarshall(bArrArray, iArrayOffset, iLimit);
                        parcelObtain.setDataPosition(0);
                        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
                        parcelObtain.recycle();
                        ArrayList parcelableArrayList = bundle.getParcelableArrayList("c");
                        parcelableArrayList.getClass();
                        A0.a aVar = new A0.a(12);
                        F fI = I.i();
                        for (int i4 = 0; i4 < parcelableArrayList.size(); i4++) {
                            Bundle bundle2 = (Bundle) parcelableArrayList.get(i4);
                            bundle2.getClass();
                            fI.b(aVar.apply(bundle2));
                        }
                        W0.a aVar2 = new W0.a(j7, bundle.getLong("d"), fI.f());
                        fVar.e();
                        zD = this.f8508E.d(aVar2, j4);
                    }
                }
            }
            long jB = this.f8508E.b(this.f8522T);
            if (jB == Long.MIN_VALUE && this.f8519Q && !zD) {
                this.f8520R = true;
            }
            if (jB != Long.MIN_VALUE && jB <= j4) {
                zD = true;
            }
            if (zD) {
                I iA = this.f8508E.a(j4);
                long jC = this.f8508E.c(j4);
                I(jC);
                W.c cVar = new W.c(iA);
                if (handler != null) {
                    handler.obtainMessage(1, cVar).sendToTarget();
                } else {
                    K(cVar);
                }
                this.f8508E.e(jC);
            }
            this.f8522T = j4;
            return;
        }
        G();
        this.f8522T = j4;
        if (this.L == null) {
            W0.e eVar = this.f8512I;
            eVar.getClass();
            eVar.c(j4);
            try {
                W0.e eVar2 = this.f8512I;
                eVar2.getClass();
                this.L = (c) eVar2.d();
            } catch (W0.f e5) {
                AbstractC0126a.f("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f8521S, e5);
                a0 a0Var = a0.f8942o;
                I(this.f8522T);
                W.c cVar2 = new W.c(a0Var);
                if (handler != null) {
                    handler.obtainMessage(1, cVar2).sendToTarget();
                } else {
                    K(cVar2);
                }
                L();
                W0.e eVar3 = this.f8512I;
                eVar3.getClass();
                eVar3.release();
                this.f8512I = null;
                this.f8511H = 0;
                J();
                return;
            }
        }
        if (this.f4145r != 2) {
            return;
        }
        if (this.f8514K != null) {
            long jH = H();
            z4 = false;
            while (jH <= j4) {
                this.f8515M++;
                jH = H();
                z4 = true;
            }
        } else {
            z4 = false;
        }
        c cVar3 = this.L;
        if (cVar3 == null) {
            dVar = dVar2;
            z5 = z4;
        } else if (cVar3.d(4)) {
            if (!z4 && H() == Long.MAX_VALUE) {
                if (this.f8511H == 2) {
                    L();
                    W0.e eVar4 = this.f8512I;
                    eVar4.getClass();
                    eVar4.release();
                    this.f8512I = null;
                    this.f8511H = 0;
                    J();
                } else {
                    L();
                    this.f8520R = true;
                }
            }
            dVar = dVar2;
            z5 = z4;
        } else {
            dVar = dVar2;
            z5 = z4;
            if (cVar3.f3331m <= j4) {
                c cVar4 = this.f8514K;
                if (cVar4 != null) {
                    cVar4.f();
                }
                this.f8515M = cVar3.a(j4);
                this.f8514K = cVar3;
                this.L = null;
                z5 = true;
            }
        }
        if (z5) {
            this.f8514K.getClass();
            int iA2 = this.f8514K.a(j4);
            if (iA2 == 0 || this.f8514K.x() == 0) {
                jG = this.f8514K.f3331m;
            } else if (iA2 == -1) {
                c cVar5 = this.f8514K;
                jG = cVar5.g(cVar5.x() - 1);
            } else {
                jG = this.f8514K.g(iA2 - 1);
            }
            I(jG);
            W.c cVar6 = new W.c(this.f8514K.r(j4));
            if (handler != null) {
                handler.obtainMessage(1, cVar6).sendToTarget();
            } else {
                K(cVar6);
            }
        }
        if (this.f8511H == 2) {
            return;
        }
        while (!this.f8519Q) {
            try {
                i iVar = this.f8513J;
                if (iVar == null) {
                    W0.e eVar5 = this.f8512I;
                    eVar5.getClass();
                    iVar = (i) eVar5.e();
                    if (iVar == null) {
                        return;
                    } else {
                        this.f8513J = iVar;
                    }
                }
                if (this.f8511H == 1) {
                    iVar.f3024l = 4;
                    W0.e eVar6 = this.f8512I;
                    eVar6.getClass();
                    eVar6.a(iVar);
                    this.f8513J = null;
                    this.f8511H = 2;
                    return;
                }
                int iY = y(dVar, iVar, 0);
                if (iY == -4) {
                    if (iVar.d(4)) {
                        this.f8519Q = true;
                        this.f8510G = false;
                    } else {
                        C0091p c0091p2 = (C0091p) dVar.f2006m;
                        if (c0091p2 == null) {
                            return;
                        }
                        iVar.f2582t = c0091p2.f2270s;
                        iVar.i();
                        this.f8510G &= !iVar.d(1);
                    }
                    if (!this.f8510G) {
                        W0.e eVar7 = this.f8512I;
                        eVar7.getClass();
                        eVar7.a(iVar);
                        this.f8513J = null;
                    }
                } else if (iY == -3) {
                    return;
                }
            } catch (W0.f e6) {
                AbstractC0126a.f("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f8521S, e6);
                a0 a0Var2 = a0.f8942o;
                I(this.f8522T);
                W.c cVar7 = new W.c(a0Var2);
                if (handler != null) {
                    handler.obtainMessage(1, cVar7).sendToTarget();
                } else {
                    K(cVar7);
                }
                L();
                W0.e eVar8 = this.f8512I;
                eVar8.getClass();
                eVar8.release();
                this.f8512I = null;
                this.f8511H = 0;
                J();
                return;
            }
        }
    }
}
