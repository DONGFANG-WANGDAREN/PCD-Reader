package p017d2;

import X.AbstractC0126a;
import X.G;
import X.s;
import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import java.util.Locale;
import p013c2.c;
import p013c2.d;
import p021e2.C0207d;
import p021e2.g;
import p021e2.h;
import p021e2.y;
import p052m2.f;
import p053n0.C0288i;
import p053n0.C0290k;
import p058o0.i;
import p084t2.a;
import p104z0.F;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class r implements a, i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f4986k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f4987l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4988m;
    public final Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object f4989o;

    public r(d dVar, int i4, b bVar, long j4, long j5) {
        this.n = dVar;
        this.f4988m = i4;
        this.f4989o = bVar;
        this.f4986k = j4;
        this.f4987l = j5;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0031 A[RETURN] */
    public static C0207d e(m mVar, com.google.android.gms.common.internal.a aVar, int i4) {
        y yVar = aVar.f4591E;
        C0207d c0207d = yVar == null ? null : yVar.n;
        if (c0207d != null && c0207d.f5160l) {
            int[] iArr = c0207d.n;
            int i5 = 0;
            if (iArr == null) {
                int[] iArr2 = c0207d.f5163p;
                if (iArr2 != null) {
                    while (i5 < iArr2.length) {
                        if (iArr2[i5] != i4) {
                            i5++;
                        }
                    }
                    if (mVar.f4977m < c0207d.f5162o) {
                        return c0207d;
                    }
                } else if (mVar.f4977m < c0207d.f5162o) {
                    return c0207d;
                }
            } else {
                while (i5 < iArr.length) {
                    if (iArr[i5] != i4) {
                        i5++;
                    } else if (mVar.f4977m < c0207d.f5162o) {
                        return c0207d;
                    }
                }
            }
        }
        return null;
    }

    @Override // p084t2.a
    public void K(p084t2.i iVar) {
        int i4;
        int i5;
        int i6;
        Exception exc;
        int i7;
        int i8;
        long j4;
        long j5;
        if (((d) this.n).a()) {
            p021e2.i iVar2 = (p021e2.i) h.b().f5186a;
            if (iVar2 == null || iVar2.f5188l) {
                m mVar = (m) ((d) this.n).f4959t.get((b) this.f4989o);
                if (mVar != null) {
                    c cVar = mVar.f4969c;
                    if (cVar instanceof com.google.android.gms.common.internal.a) {
                        com.google.android.gms.common.internal.a aVar = (com.google.android.gms.common.internal.a) cVar;
                        int i9 = 0;
                        boolean z4 = this.f4986k > 0;
                        int i10 = aVar.f4605z;
                        if (iVar2 != null) {
                            z4 &= iVar2.f5189m;
                            int i11 = iVar2.n;
                            int i12 = iVar2.f5190o;
                            i4 = iVar2.f5187k;
                            if (aVar.f4591E != null && !aVar.f()) {
                                C0207d c0207dE = e(mVar, aVar, this.f4988m);
                                if (c0207dE == null) {
                                    return;
                                }
                                boolean z5 = c0207dE.f5161m && this.f4986k > 0;
                                i12 = c0207dE.f5162o;
                                z4 = z5;
                            }
                            i6 = i11;
                            i5 = i12;
                        } else {
                            i4 = 0;
                            i5 = 100;
                            i6 = 5000;
                        }
                        d dVar = (d) this.n;
                        int iElapsedRealtime = -1;
                        if (iVar.b()) {
                            i8 = 0;
                        } else {
                            if (iVar.d) {
                                i8 = 100;
                            } else {
                                synchronized (iVar.f8531a) {
                                    exc = iVar.f8535f;
                                }
                                if (exc instanceof d) {
                                    Status status = ((d) exc).f4523k;
                                    i7 = status.f4583k;
                                    p008b2.a aVar2 = status.n;
                                    if (aVar2 != null) {
                                        i8 = i7;
                                        i9 = aVar2.f4329l;
                                    }
                                } else {
                                    i7 = 101;
                                }
                                i8 = i7;
                            }
                            i9 = -1;
                        }
                        if (z4) {
                            long j6 = this.f4986k;
                            long j7 = this.f4987l;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j7);
                            j5 = jCurrentTimeMillis;
                            j4 = j6;
                        } else {
                            j4 = 0;
                            j5 = 0;
                        }
                        s sVar = new s(new g(this.f4988m, i8, i9, j4, j5, null, null, i10, iElapsedRealtime), i4, i6, i5);
                        f fVar = dVar.f4961w;
                        fVar.sendMessage(fVar.obtainMessage(18, sVar));
                    }
                }
            }
        }
    }

    @Override // p058o0.i
    public void a(long j4, long j5) {
        this.f4986k = j4;
        this.f4987l = j5;
    }

    @Override // p058o0.i
    public void b(q qVar, int i4) {
        F fU = qVar.u(i4, 1);
        this.f4989o = fU;
        fU.a(((C0290k) this.n).f7434c);
    }

    @Override // p058o0.i
    public void c(long j4) {
        this.f4986k = j4;
    }

    @Override // p058o0.i
    public void d(s sVar, long j4, int i4, boolean z4) {
        int iA;
        ((F) this.f4989o).getClass();
        int i5 = this.f4988m;
        if (i5 != -1 && i4 != (iA = C0288i.a(i5))) {
            String str = G.f2730a;
            Locale locale = Locale.US;
            AbstractC0126a.s("RtpPcmReader", "Received RTP packet with unexpected sequence number. Expected: " + iA + "; received: " + i4 + ".");
        }
        long jG0 = p000a.a.g0(this.f4987l, ((C0290k) this.n).f7433b, j4, this.f4986k);
        int iA2 = sVar.a();
        ((F) this.f4989o).e(iA2, sVar);
        ((F) this.f4989o).g(jG0, 1, iA2, 0, null);
        this.f4988m = i4;
    }

    public r(C0290k c0290k) {
        this.n = c0290k;
        this.f4986k = -9223372036854775807L;
        this.f4987l = 0L;
        this.f4988m = -1;
    }
}
