package B;

import U.C0090o;
import U.C0091p;
import U.G;
import X.AbstractC0129d;
import io.sentry.SentryLockReason;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p006b0.f0;
import p028g1.A;
import p028g1.B;
import p028g1.C0209b;
import p028g1.C0212e;
import p028g1.C0213f;
import p028g1.F;
import p028g1.p;
import p028g1.r;
import p028g1.s;
import p028g1.t;
import p028g1.u;
import p028g1.v;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f96a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f97b;

    public k(int i4, List list) {
        this.f96a = i4;
        this.f97b = list;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x005f  */
    public F a(int i4, f0 f0Var) {
        String str = (String) f0Var.f4220b;
        if (i4 != 2) {
            if (i4 == 3 || i4 == 4) {
                return new v(new t(str, f0Var.c(), "video/mp2t"));
            }
            if (i4 == 21) {
                return new v(new p028g1.g());
            }
            if (i4 == 27) {
                if (c(4)) {
                    return null;
                }
                return new v(new p(new B(0, b(f0Var)), c(1), c(8)));
            }
            if (i4 == 36) {
                return new v(new r(new B(0, b(f0Var))));
            }
            if (i4 == 45) {
                return new v(new u());
            }
            if (i4 == 89) {
                return new v(new p028g1.g((List) f0Var.f4221c));
            }
            if (i4 == 172) {
                return new v(new C0209b(f0Var.c(), 1, str, "video/mp2t"));
            }
            if (i4 == 257) {
                return new A(new C1.i("application/vnd.dvb.ait"));
            }
            if (i4 != 138) {
                if (i4 == 139) {
                    return new v(new C0213f(str, f0Var.c(), 5408));
                }
                switch (i4) {
                    case SentryLockReason.ANY /* 15 */:
                        if (c(2)) {
                            return null;
                        }
                        return new v(new C0212e(f0Var.c(), str, "video/mp2t", false));
                    case 16:
                        return new v(new p028g1.m(new B(1, b(f0Var))));
                    case 17:
                        if (c(2)) {
                            return null;
                        }
                        return new v(new s(str, f0Var.c()));
                    default:
                        switch (i4) {
                            case 128:
                                break;
                            case 129:
                                return new v(new C0209b(f0Var.c(), 0, str, "video/mp2t"));
                            case 130:
                                if (!c(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i4) {
                                    case 134:
                                        if (c(16)) {
                                            return null;
                                        }
                                        return new A(new C1.i("application/x-scte35"));
                                    case 135:
                                        return new v(new C0209b(f0Var.c(), 0, str, "video/mp2t"));
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                        break;
                }
            }
            return new v(new C0213f(str, f0Var.c(), 4096));
        }
        return new v(new p028g1.j(new B(1, b(f0Var)), "video/mp2t"));
    }

    public List b(f0 f0Var) {
        String str;
        int i4;
        List listSingletonList;
        boolean zC = c(32);
        List list = this.f97b;
        if (zC) {
            return list;
        }
        X.s sVar = new X.s((byte[]) f0Var.d);
        while (sVar.a() > 0) {
            int iZ = sVar.z();
            int iZ2 = sVar.f2799b + sVar.z();
            if (iZ == 134) {
                ArrayList arrayList = new ArrayList();
                int iZ3 = sVar.z() & 31;
                for (int i5 = 0; i5 < iZ3; i5++) {
                    String strX = sVar.x(3, StandardCharsets.UTF_8);
                    int iZ4 = sVar.z();
                    boolean z4 = (iZ4 & 128) != 0;
                    if (z4) {
                        i4 = iZ4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i4 = 1;
                    }
                    byte bZ = (byte) sVar.z();
                    sVar.N(1);
                    if (z4) {
                        boolean z5 = (bZ & 64) != 0;
                        byte[] bArr = AbstractC0129d.f2757a;
                        listSingletonList = Collections.singletonList(z5 ? new byte[]{1} : new byte[]{0});
                    } else {
                        listSingletonList = null;
                    }
                    C0090o c0090o = new C0090o();
                    c0090o.f2230m = G.n(str);
                    c0090o.d = strX;
                    c0090o.f2216J = i4;
                    c0090o.f2232p = listSingletonList;
                    arrayList.add(new C0091p(c0090o));
                }
                list = arrayList;
            }
            sVar.M(iZ2);
        }
        return list;
    }

    public boolean c(int i4) {
        return (i4 & this.f96a) != 0;
    }

    public k() {
        this.f96a = 1;
        this.f97b = Collections.singletonList(null);
    }

    public k(ArrayList arrayList) {
        this.f96a = 0;
        this.f97b = arrayList;
    }
}
