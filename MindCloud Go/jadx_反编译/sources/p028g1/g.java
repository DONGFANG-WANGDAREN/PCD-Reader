package p028g1;

import A2.j;
import U.C0090o;
import U.G;
import X.AbstractC0126a;
import X.s;
import java.util.Collections;
import java.util.List;
import p000a.a;
import p104z0.F;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f5472c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f5474f;
    public Object g;

    public g(List list) {
        this.f5470a = 0;
        this.f5474f = list;
        this.g = new F[list.size()];
        this.f5472c = -9223372036854775807L;
    }

    @Override // p028g1.h
    public final void a() {
        switch (this.f5470a) {
            case 0:
                this.f5471b = false;
                this.f5472c = -9223372036854775807L;
                break;
            default:
                this.f5471b = false;
                this.f5472c = -9223372036854775807L;
                break;
        }
    }

    @Override // p028g1.h
    public final void e(s sVar) {
        boolean z4;
        boolean z5;
        switch (this.f5470a) {
            case 0:
                if (this.f5471b) {
                    if (this.d == 2) {
                        if (sVar.a() == 0) {
                            z5 = false;
                        } else {
                            if (sVar.z() != 32) {
                                this.f5471b = false;
                            }
                            this.d--;
                            z5 = this.f5471b;
                        }
                        if (!z5) {
                        }
                    }
                    if (this.d == 1) {
                        if (sVar.a() == 0) {
                            z4 = false;
                        } else {
                            if (sVar.z() != 0) {
                                this.f5471b = false;
                            }
                            this.d--;
                            z4 = this.f5471b;
                        }
                        if (!z4) {
                        }
                    }
                    int i4 = sVar.f2799b;
                    int iA = sVar.a();
                    for (F f3 : (F[]) this.g) {
                        sVar.M(i4);
                        f3.e(iA, sVar);
                    }
                    this.f5473e += iA;
                }
                break;
            default:
                s sVar2 = (s) this.f5474f;
                ((F) this.g).getClass();
                if (this.f5471b) {
                    int iA2 = sVar.a();
                    int i5 = this.f5473e;
                    if (i5 < 10) {
                        int iMin = Math.min(iA2, 10 - i5);
                        System.arraycopy(sVar.f2798a, sVar.f2799b, sVar2.f2798a, this.f5473e, iMin);
                        if (this.f5473e + iMin == 10) {
                            sVar2.M(0);
                            if (73 == sVar2.z() && 68 == sVar2.z() && 51 == sVar2.z()) {
                                sVar2.N(3);
                                this.d = sVar2.y() + 10;
                            } else {
                                AbstractC0126a.s("Id3Reader", "Discarding invalid ID3 tag");
                                this.f5471b = false;
                            }
                        }
                    }
                    int iMin2 = Math.min(iA2, this.d - this.f5473e);
                    ((F) this.g).e(iMin2, sVar);
                    this.f5473e += iMin2;
                    break;
                }
                break;
        }
    }

    @Override // p028g1.h
    public final void f(boolean z4) {
        int i4;
        switch (this.f5470a) {
            case 0:
                if (this.f5471b) {
                    a.u(this.f5472c != -9223372036854775807L);
                    for (F f3 : (F[]) this.g) {
                        f3.g(this.f5472c, 1, this.f5473e, 0, null);
                    }
                    this.f5471b = false;
                }
                break;
            default:
                ((F) this.g).getClass();
                if (this.f5471b && (i4 = this.d) != 0 && this.f5473e == i4) {
                    a.u(this.f5472c != -9223372036854775807L);
                    ((F) this.g).g(this.f5472c, 1, this.d, 0, null);
                    this.f5471b = false;
                    break;
                }
                break;
        }
    }

    @Override // p028g1.h
    public final void g(q qVar, E e5) {
        switch (this.f5470a) {
            case 0:
                F[] fArr = (F[]) this.g;
                for (int i4 = 0; i4 < fArr.length; i4++) {
                    D d = (D) ((List) this.f5474f).get(i4);
                    e5.a();
                    e5.c();
                    F fU = qVar.u(e5.f5410c, 3);
                    C0090o c0090o = new C0090o();
                    e5.c();
                    c0090o.f2220a = (String) e5.f5411e;
                    c0090o.f2229l = G.n("video/mp2t");
                    c0090o.f2230m = G.n("application/dvbsubs");
                    c0090o.f2232p = Collections.singletonList(d.f5407b);
                    c0090o.d = d.f5406a;
                    j.p(c0090o, fU);
                    fArr[i4] = fU;
                }
                break;
            default:
                e5.a();
                e5.c();
                F fU2 = qVar.u(e5.f5410c, 5);
                this.g = fU2;
                C0090o c0090o2 = new C0090o();
                e5.c();
                c0090o2.f2220a = (String) e5.f5411e;
                c0090o2.f2229l = G.n("video/mp2t");
                c0090o2.f2230m = G.n("application/id3");
                j.p(c0090o2, fU2);
                break;
        }
    }

    @Override // p028g1.h
    public final void h(long j4, int i4) {
        switch (this.f5470a) {
            case 0:
                if ((i4 & 4) != 0) {
                    this.f5471b = true;
                    this.f5472c = j4;
                    this.f5473e = 0;
                    this.d = 2;
                    break;
                }
                break;
            default:
                if ((i4 & 4) != 0) {
                    this.f5471b = true;
                    this.f5472c = j4;
                    this.d = 0;
                    this.f5473e = 0;
                    break;
                }
                break;
        }
    }

    public g() {
        this.f5470a = 1;
        this.f5474f = new s(10);
        this.f5472c = -9223372036854775807L;
    }
}
