package p046l0;

import I0.a;
import T2.d;
import U.C;
import U.C0091p;
import U.D;
import U.E;
import U.F;
import X.G;
import X.n;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import p006b0.AbstractC0166a;
import p006b0.SurfaceHolderCallbackC0190z;
import p072r0.B;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractC0166a implements Handler.Callback {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final a f7277C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final SurfaceHolderCallbackC0190z f7278D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Handler f7279E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final a f7280F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public d4.a f7281G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f7282H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f7283I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public long f7284J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public F f7285K;
    public long L;

    public b(SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z, Looper looper) {
        super(5);
        this.f7278D = surfaceHolderCallbackC0190z;
        this.f7279E = looper == null ? null : new Handler(looper, this);
        this.f7277C = a.f7276a;
        this.f7280F = new a(1);
        this.L = -9223372036854775807L;
    }

    @Override // p006b0.AbstractC0166a
    public final int D(C0091p c0091p) {
        if (this.f7277C.b(c0091p)) {
            return AbstractC0166a.f(c0091p.f2253O == 0 ? 4 : 2, 0, 0, 0);
        }
        return AbstractC0166a.f(0, 0, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003e  */
    public final void G(F f3, ArrayList arrayList) {
        int i4 = 0;
        while (true) {
            E[] eArr = f3.f2074a;
            if (i4 >= eArr.length) {
                return;
            }
            C0091p c0091pA = eArr[i4].a();
            if (c0091pA != null) {
                a aVar = this.f7277C;
                if (aVar.b(c0091pA)) {
                    d4.a aVarA = aVar.a(c0091pA);
                    byte[] bArrB = eArr[i4].b();
                    bArrB.getClass();
                    a aVar2 = this.f7280F;
                    aVar2.e();
                    aVar2.h(bArrB.length);
                    aVar2.f3326o.put(bArrB);
                    aVar2.i();
                    F fJ = aVarA.j(aVar2);
                    if (fJ != null) {
                        G(fJ, arrayList);
                    }
                } else {
                    arrayList.add(eArr[i4]);
                }
            } else {
                arrayList.add(eArr[i4]);
            }
            i4++;
        }
    }

    public final long H(long j4) {
        p000a.a.u(j4 != -9223372036854775807L);
        p000a.a.u(this.L != -9223372036854775807L);
        return j4 - this.L;
    }

    public final void I(F f3) {
        SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z = this.f7278D;
        p006b0.E e5 = surfaceHolderCallbackC0190z.f4322k;
        D d = e5.f3989h0;
        n nVar = e5.n;
        C cA = d.a();
        int i4 = 0;
        while (true) {
            E[] eArr = f3.f2074a;
            if (i4 >= eArr.length) {
                break;
            }
            eArr[i4].c(cA);
            i4++;
        }
        e5.f3989h0 = new D(cA);
        D dJ = e5.j();
        if (!dJ.equals(e5.f3969R)) {
            e5.f3969R = dJ;
            nVar.c(14, new E0.a(12, surfaceHolderCallbackC0190z));
        }
        nVar.c(28, new E0.a(13, f3));
        nVar.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        I((F) message.obj);
        return true;
    }

    @Override // p006b0.AbstractC0166a
    public final String k() {
        return "MetadataRenderer";
    }

    @Override // p006b0.AbstractC0166a
    public final boolean m() {
        return this.f7283I;
    }

    @Override // p006b0.AbstractC0166a
    public final boolean o() {
        return true;
    }

    @Override // p006b0.AbstractC0166a
    public final void p() {
        this.f7285K = null;
        this.f7281G = null;
        this.L = -9223372036854775807L;
    }

    @Override // p006b0.AbstractC0166a
    public final void r(long j4, boolean z4, boolean z5) {
        this.f7285K = null;
        this.f7282H = false;
        this.f7283I = false;
    }

    @Override // p006b0.AbstractC0166a
    public final void w(C0091p[] c0091pArr, long j4, long j5, B b5) {
        this.f7281G = this.f7277C.a(c0091pArr[0]);
        F f3 = this.f7285K;
        if (f3 != null) {
            long j6 = f3.f2075b;
            long j7 = (this.L + j6) - j5;
            if (j6 != j7) {
                f3 = new F(j7, f3.f2074a);
            }
            this.f7285K = f3;
        }
        this.L = j5;
    }

    @Override // p006b0.AbstractC0166a
    public final void z(long j4, long j5) {
        boolean z4 = true;
        while (z4) {
            if (!this.f7282H && this.f7285K == null) {
                a aVar = this.f7280F;
                aVar.e();
                d dVar = this.f4141m;
                dVar.e();
                int iY = y(dVar, aVar, 0);
                if (iY == -4) {
                    if (aVar.d(4)) {
                        this.f7282H = true;
                    } else if (aVar.f3328q >= this.f4148v) {
                        aVar.f560t = this.f7284J;
                        aVar.i();
                        d4.a aVar2 = this.f7281G;
                        String str = G.f2730a;
                        F fJ = aVar2.j(aVar);
                        if (fJ != null) {
                            ArrayList arrayList = new ArrayList(fJ.f2074a.length);
                            G(fJ, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.f7285K = new F(H(aVar.f3328q), (E[]) arrayList.toArray(new E[0]));
                            }
                        }
                    }
                } else if (iY == -5) {
                    C0091p c0091p = (C0091p) dVar.f2006m;
                    c0091p.getClass();
                    this.f7284J = c0091p.f2270s;
                }
            }
            F f3 = this.f7285K;
            if (f3 == null || f3.f2075b > H(j4)) {
                z4 = false;
            } else {
                F f5 = this.f7285K;
                Handler handler = this.f7279E;
                if (handler != null) {
                    handler.obtainMessage(1, f5).sendToTarget();
                } else {
                    I(f5);
                }
                this.f7285K = null;
                z4 = true;
            }
            if (this.f7282H && this.f7285K == null) {
                this.f7283I = true;
            }
        }
    }
}
