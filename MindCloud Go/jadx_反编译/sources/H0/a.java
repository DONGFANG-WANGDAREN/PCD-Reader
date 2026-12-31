package H0;

import T0.s;
import U.C0090o;
import U.C0093s;
import U.G;
import U.H;
import W0.j;
import X.AbstractC0126a;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;
import p091v2.a0;
import p104z0.F;
import p104z0.l;
import p104z0.o;
import p104z0.p;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class a implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q f530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f531c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f532e;
    public I0.b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p f534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f535i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public s f536j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X.s f529a = new X.s(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f533f = -1;

    @Override // p104z0.o
    public final void a(long j4, long j5) {
        if (j4 == 0) {
            this.f531c = 0;
            this.f536j = null;
        } else if (this.f531c == 5) {
            s sVar = this.f536j;
            sVar.getClass();
            sVar.a(j4, j5);
        }
    }

    @Override // p104z0.o
    public final boolean c(p pVar) {
        String strU;
        l lVar = (l) pVar;
        X.s sVar = this.f529a;
        sVar.J(2);
        lVar.y(sVar.f2798a, 0, 2, false);
        if (sVar.G() == 65496) {
            while (true) {
                sVar.J(2);
                lVar.y(sVar.f2798a, 0, 2, false);
                int iG = sVar.G();
                this.d = iG;
                if (iG == 65498) {
                    break;
                }
                sVar.J(2);
                lVar.D(sVar.f2798a, 0, 2);
                int iG2 = sVar.G() - 2;
                if (iG2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    lVar.a(iG2, false);
                } else {
                    sVar.J(iG2);
                    lVar.y(sVar.f2798a, 0, iG2, false);
                    if (Objects.equals(sVar.u(), "http://ns.adobe.com/xap/1.0/") && (strU = sVar.u()) != null) {
                        for (int i4 = 0; i4 < 4; i4++) {
                            if (strU.contains(d.f543a[i4] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0100  */
    @Override // p104z0.o
    public final int d(p pVar, C0093s c0093s) throws H {
        String strU;
        c cVarA;
        a0 a0Var;
        int i4;
        I0.b bVar;
        long j4;
        int i5 = this.f531c;
        long j5 = -1;
        X.s sVar = this.f529a;
        if (i5 == 0) {
            sVar.J(2);
            pVar.readFully(sVar.f2798a, 0, 2);
            int iG = sVar.G();
            this.d = iG;
            if (iG == 65498) {
                if (this.f533f != -1) {
                    this.f531c = 4;
                    return 0;
                }
                f();
                return 0;
            }
            if ((iG < 65488 || iG > 65497) && iG != 65281) {
                this.f531c = 1;
            }
            return 0;
        }
        if (i5 == 1) {
            sVar.J(2);
            pVar.D(sVar.f2798a, 0, 2);
            this.f532e = sVar.G() - 2;
            pVar.q(2);
            this.f531c = 2;
            return 0;
        }
        if (i5 != 2) {
            if (i5 != 4) {
                if (i5 != 5) {
                    if (i5 == 6) {
                        return -1;
                    }
                    throw new IllegalStateException();
                }
                if (this.f535i == null || pVar != this.f534h) {
                    this.f534h = pVar;
                    this.f535i = new c(pVar, this.f533f);
                }
                s sVar2 = this.f536j;
                sVar2.getClass();
                int iD = sVar2.d(this.f535i, c0093s);
                if (iD == 1) {
                    c0093s.f2278a += this.f533f;
                }
                return iD;
            }
            long position = pVar.getPosition();
            long j6 = this.f533f;
            if (position != j6) {
                c0093s.f2278a = j6;
                return 1;
            }
            if (!pVar.y(sVar.f2798a, 0, 1, true)) {
                f();
                return 0;
            }
            pVar.p();
            if (this.f536j == null) {
                this.f536j = new s(j.f2583a, 8);
            }
            c cVar = new c(pVar, this.f533f);
            this.f535i = cVar;
            if (!this.f536j.c(cVar)) {
                f();
                return 0;
            }
            s sVar3 = this.f536j;
            long j7 = this.f533f;
            q qVar = this.f530b;
            qVar.getClass();
            sVar3.e(new c(j7, qVar, 5));
            I0.b bVar2 = this.g;
            bVar2.getClass();
            q qVar2 = this.f530b;
            qVar2.getClass();
            F fU = qVar2.u(1024, 4);
            C0090o c0090o = new C0090o();
            c0090o.f2229l = G.n("image/jpeg");
            c0090o.f2228k = new U.F(bVar2);
            A2.j.p(c0090o, fU);
            this.f531c = 5;
            return 0;
        }
        if (this.d == 65505) {
            X.s sVar4 = new X.s(this.f532e);
            pVar.readFully(sVar4.f2798a, 0, this.f532e);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(sVar4.u()) && (strU = sVar4.u()) != null) {
                long length = pVar.getLength();
                if (length == -1) {
                    bVar = null;
                } else {
                    try {
                        cVarA = d.a(strU);
                    } catch (H | NumberFormatException | XmlPullParserException unused) {
                        AbstractC0126a.s("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        cVarA = null;
                    }
                    if (cVarA != null && (i4 = (a0Var = (a0) cVarA.f542m).n) >= 2) {
                        int i6 = i4 - 1;
                        long j8 = -1;
                        long j9 = -1;
                        long j10 = -1;
                        long j11 = -1;
                        while (i6 >= 0) {
                            b bVar3 = (b) a0Var.get(i6);
                            String str = bVar3.f537a;
                            boolean z4 = str.equals("video/mp4") || str.equals("video/quicktime");
                            if (i6 == 0) {
                                length -= bVar3.f539c;
                                j4 = 0;
                            } else {
                                j4 = length - bVar3.f538b;
                            }
                            long j12 = length;
                            length = j4;
                            if (z4 && length != j12) {
                                j11 = j12 - length;
                                j10 = length;
                            }
                            if (i6 == 0) {
                                j9 = j12;
                                j8 = length;
                            }
                            i6--;
                            j5 = j5;
                        }
                        long j13 = j5;
                        if (j10 == j13 || j11 == j13 || j8 == j13 || j9 == j13) {
                            bVar = null;
                        } else {
                            bVar = new I0.b(j8, j9, cVarA.f541l, j10, j11);
                        }
                    } else {
                        bVar = null;
                    }
                }
                this.g = bVar;
                if (bVar != null) {
                    this.f533f = bVar.d;
                }
            }
        } else {
            pVar.q(this.f532e);
        }
        this.f531c = 0;
        return 0;
    }

    @Override // p104z0.o
    public final void e(q qVar) {
        this.f530b = qVar;
    }

    public final void f() {
        q qVar = this.f530b;
        qVar.getClass();
        qVar.f();
        this.f530b.o(new B0.b(-9223372036854775807L));
        this.f531c = 6;
    }

    @Override // p104z0.o
    public final void release() {
        s sVar = this.f536j;
        if (sVar != null) {
            sVar.getClass();
        }
    }
}
