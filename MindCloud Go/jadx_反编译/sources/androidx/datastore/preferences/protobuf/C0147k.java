package androidx.datastore.preferences.protobuf;

import io.sentry.SentryLockReason;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0147k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3741c;
    public Object d;

    public C0147k() {
        int iHighestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.f3741c = iHighestOneBit - 1;
        this.d = new int[iHighestOneBit];
    }

    public void a(int i4) {
        int[] iArr = (int[]) this.d;
        int i5 = this.f3740b;
        iArr[i5] = i4;
        int i6 = this.f3741c & (i5 + 1);
        this.f3740b = i6;
        int i7 = this.f3739a;
        if (i6 == i7) {
            int length = iArr.length;
            int i8 = length - i7;
            int i9 = length << 1;
            if (i9 < 0) {
                throw new RuntimeException("Max array capacity exceeded");
            }
            int[] iArr2 = new int[i9];
            p100x3.f.r(0, i7, length, iArr, iArr2);
            p100x3.f.r(i8, 0, this.f3739a, (int[]) this.d, iArr2);
            this.d = iArr2;
            this.f3739a = 0;
            this.f3740b = length;
            this.f3741c = i9 - 1;
        }
    }

    public int b() {
        int i4 = this.f3741c;
        if (i4 != 0) {
            this.f3739a = i4;
            this.f3741c = 0;
        } else {
            this.f3739a = ((AbstractC0146j) this.d).u();
        }
        int i5 = this.f3739a;
        if (i5 == 0 || i5 == this.f3740b) {
            return Integer.MAX_VALUE;
        }
        return i5 >>> 3;
    }

    public void c(Object obj, V v4, C0150n c0150n) {
        int i4 = this.f3740b;
        this.f3740b = ((this.f3739a >>> 3) << 3) | 4;
        try {
            v4.g(obj, this, c0150n);
            if (this.f3739a != this.f3740b) {
                throw new C0161z("Failed to parse the message.");
            }
            this.f3740b = i4;
        } catch (Throwable th) {
            this.f3740b = i4;
            throw th;
        }
    }

    public void d(Object obj, V v4, C0150n c0150n) throws C0161z {
        AbstractC0146j abstractC0146j = (AbstractC0146j) this.d;
        int iV = abstractC0146j.v();
        if (abstractC0146j.f3736a >= 100) {
            throw new C0161z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iE = abstractC0146j.e(iV);
        abstractC0146j.f3736a++;
        v4.g(obj, this, c0150n);
        abstractC0146j.a(0);
        abstractC0146j.f3736a--;
        abstractC0146j.d(iE);
    }

    public void e(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iU;
        AbstractC0146j abstractC0146j = (AbstractC0146j) this.d;
        int i4 = this.f3739a & 7;
        if (i4 == 0) {
            do {
                ((T) interfaceC0158w).add(Boolean.valueOf(abstractC0146j.f()));
                if (abstractC0146j.c()) {
                    return;
                } else {
                    iU = abstractC0146j.u();
                }
            } while (iU == this.f3739a);
            this.f3741c = iU;
            return;
        }
        if (i4 != 2) {
            throw C0161z.b();
        }
        int iB = abstractC0146j.b() + abstractC0146j.v();
        do {
            ((T) interfaceC0158w).add(Boolean.valueOf(abstractC0146j.f()));
        } while (abstractC0146j.b() < iB);
        w(iB);
    }

    public C0143g f() throws C0160y {
        x(2);
        return ((AbstractC0146j) this.d).g();
    }

    public void g(InterfaceC0158w interfaceC0158w) throws C0160y {
        int iU;
        AbstractC0146j abstractC0146j = (AbstractC0146j) this.d;
        if ((this.f3739a & 7) != 2) {
            throw C0161z.b();
        }
        do {
            ((T) interfaceC0158w).add(f());
            if (abstractC0146j.c()) {
                return;
            } else {
                iU = abstractC0146j.u();
            }
        } while (iU == this.f3739a);
        this.f3741c = iU;
    }

    public void h(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iU;
        AbstractC0146j abstractC0146j = (AbstractC0146j) this.d;
        int i4 = this.f3739a & 7;
        if (i4 == 1) {
            do {
                ((T) interfaceC0158w).add(Double.valueOf(abstractC0146j.h()));
                if (abstractC0146j.c()) {
                    return;
                } else {
                    iU = abstractC0146j.u();
                }
            } while (iU == this.f3739a);
            this.f3741c = iU;
            return;
        }
        if (i4 != 2) {
            throw C0161z.b();
        }
        int iV = abstractC0146j.v();
        if ((iV & 7) != 0) {
            throw new C0161z("Failed to parse the message.");
        }
        int iB = abstractC0146j.b() + iV;
        do {
            ((T) interfaceC0158w).add(Double.valueOf(abstractC0146j.h()));
        } while (abstractC0146j.b() < iB);
    }

    public void i(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iU;
        AbstractC0146j abstractC0146j = (AbstractC0146j) this.d;
        int i4 = this.f3739a & 7;
        if (i4 == 0) {
            do {
                ((T) interfaceC0158w).add(Integer.valueOf(abstractC0146j.i()));
                if (abstractC0146j.c()) {
                    return;
                } else {
                    iU = abstractC0146j.u();
                }
            } while (iU == this.f3739a);
            this.f3741c = iU;
            return;
        }
        if (i4 != 2) {
            throw C0161z.b();
        }
        int iB = abstractC0146j.b() + abstractC0146j.v();
        do {
            ((T) interfaceC0158w).add(Integer.valueOf(abstractC0146j.i()));
        } while (abstractC0146j.b() < iB);
        w(iB);
    }

    public Object j(q0 q0Var, Class cls, C0150n c0150n) throws C0161z {
        AbstractC0146j abstractC0146j = (AbstractC0146j) this.d;
        switch (q0Var.ordinal()) {
            case 0:
                x(1);
                return Double.valueOf(abstractC0146j.h());
            case 1:
                x(5);
                return Float.valueOf(abstractC0146j.l());
            case 2:
                x(0);
                return Long.valueOf(abstractC0146j.n());
            case 3:
                x(0);
                return Long.valueOf(abstractC0146j.w());
            case 4:
                x(0);
                return Integer.valueOf(abstractC0146j.m());
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                x(1);
                return Long.valueOf(abstractC0146j.k());
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                x(5);
                return Integer.valueOf(abstractC0146j.j());
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                x(0);
                return Boolean.valueOf(abstractC0146j.f());
            case 8:
                x(2);
                return abstractC0146j.t();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                x(2);
                V vA = S.f3677c.a(cls);
                AbstractC0157v abstractC0157vI = vA.i();
                d(abstractC0157vI, vA, c0150n);
                vA.d(abstractC0157vI);
                return abstractC0157vI;
            case 11:
                return f();
            case 12:
                x(0);
                return Integer.valueOf(abstractC0146j.v());
            case 13:
                x(0);
                return Integer.valueOf(abstractC0146j.i());
            case 14:
                x(5);
                return Integer.valueOf(abstractC0146j.o());
            case SentryLockReason.ANY /* 15 */:
                x(1);
                return Long.valueOf(abstractC0146j.p());
            case 16:
                x(0);
                return Integer.valueOf(abstractC0146j.q());
            case 17:
                x(0);
                return Long.valueOf(abstractC0146j.r());
        }
    }

    public void k(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iU;
        AbstractC0146j abstractC0146j = (AbstractC0146j) this.d;
        int i4 = this.f3739a & 7;
        if (i4 == 2) {
            int iV = abstractC0146j.v();
            if ((iV & 3) != 0) {
                throw new C0161z("Failed to parse the message.");
            }
            int iB = abstractC0146j.b() + iV;
            do {
                ((T) interfaceC0158w).add(Integer.valueOf(abstractC0146j.j()));
            } while (abstractC0146j.b() < iB);
            return;
        }
        if (i4 != 5) {
            throw C0161z.b();
        }
        do {
            ((T) interfaceC0158w).add(Integer.valueOf(abstractC0146j.j()));
            if (abstractC0146j.c()) {
                return;
            } else {
                iU = abstractC0146j.u();
            }
        } while (iU == this.f3739a);
        this.f3741c = iU;
    }

    public void l(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iU;
        AbstractC0146j abstractC0146j = (AbstractC0146j) this.d;
        int i4 = this.f3739a & 7;
        if (i4 == 1) {
            do {
                ((T) interfaceC0158w).add(Long.valueOf(abstractC0146j.k()));
                if (abstractC0146j.c()) {
                    return;
                } else {
                    iU = abstractC0146j.u();
                }
            } while (iU == this.f3739a);
            this.f3741c = iU;
            return;
        }
        if (i4 != 2) {
            throw C0161z.b();
        }
        int iV = abstractC0146j.v();
        if ((iV & 7) != 0) {
            throw new C0161z("Failed to parse the message.");
        }
        int iB = abstractC0146j.b() + iV;
        do {
            ((T) interfaceC0158w).add(Long.valueOf(abstractC0146j.k()));
        } while (abstractC0146j.b() < iB);
    }

    public void m(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iU;
        AbstractC0146j abstractC0146j = (AbstractC0146j) this.d;
        int i4 = this.f3739a & 7;
        if (i4 == 2) {
            int iV = abstractC0146j.v();
            if ((iV & 3) != 0) {
                throw new C0161z("Failed to parse the message.");
            }
            int iB = abstractC0146j.b() + iV;
            do {
                ((T) interfaceC0158w).add(Float.valueOf(abstractC0146j.l()));
            } while (abstractC0146j.b() < iB);
            return;
        }
        if (i4 != 5) {
            throw C0161z.b();
        }
        do {
            ((T) interfaceC0158w).add(Float.valueOf(abstractC0146j.l()));
            if (abstractC0146j.c()) {
                return;
            } else {
                iU = abstractC0146j.u();
            }
        } while (iU == this.f3739a);
        this.f3741c = iU;
    }

    public void n(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iU;
        AbstractC0146j abstractC0146j = (AbstractC0146j) this.d;
        int i4 = this.f3739a & 7;
        if (i4 == 0) {
            do {
                ((T) interfaceC0158w).add(Integer.valueOf(abstractC0146j.m()));
                if (abstractC0146j.c()) {
                    return;
                } else {
                    iU = abstractC0146j.u();
                }
            } while (iU == this.f3739a);
            this.f3741c = iU;
            return;
        }
        if (i4 != 2) {
            throw C0161z.b();
        }
        int iB = abstractC0146j.b() + abstractC0146j.v();
        do {
            ((T) interfaceC0158w).add(Integer.valueOf(abstractC0146j.m()));
        } while (abstractC0146j.b() < iB);
        w(iB);
    }

    public void o(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iU;
        AbstractC0146j abstractC0146j = (AbstractC0146j) this.d;
        int i4 = this.f3739a & 7;
        if (i4 == 0) {
            do {
                ((T) interfaceC0158w).add(Long.valueOf(abstractC0146j.n()));
                if (abstractC0146j.c()) {
                    return;
                } else {
                    iU = abstractC0146j.u();
                }
            } while (iU == this.f3739a);
            this.f3741c = iU;
            return;
        }
        if (i4 != 2) {
            throw C0161z.b();
        }
        int iB = abstractC0146j.b() + abstractC0146j.v();
        do {
            ((T) interfaceC0158w).add(Long.valueOf(abstractC0146j.n()));
        } while (abstractC0146j.b() < iB);
        w(iB);
    }

    public void p(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iU;
        AbstractC0146j abstractC0146j = (AbstractC0146j) this.d;
        int i4 = this.f3739a & 7;
        if (i4 == 2) {
            int iV = abstractC0146j.v();
            if ((iV & 3) != 0) {
                throw new C0161z("Failed to parse the message.");
            }
            int iB = abstractC0146j.b() + iV;
            do {
                ((T) interfaceC0158w).add(Integer.valueOf(abstractC0146j.o()));
            } while (abstractC0146j.b() < iB);
            return;
        }
        if (i4 != 5) {
            throw C0161z.b();
        }
        do {
            ((T) interfaceC0158w).add(Integer.valueOf(abstractC0146j.o()));
            if (abstractC0146j.c()) {
                return;
            } else {
                iU = abstractC0146j.u();
            }
        } while (iU == this.f3739a);
        this.f3741c = iU;
    }

    public void q(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iU;
        AbstractC0146j abstractC0146j = (AbstractC0146j) this.d;
        int i4 = this.f3739a & 7;
        if (i4 == 1) {
            do {
                ((T) interfaceC0158w).add(Long.valueOf(abstractC0146j.p()));
                if (abstractC0146j.c()) {
                    return;
                } else {
                    iU = abstractC0146j.u();
                }
            } while (iU == this.f3739a);
            this.f3741c = iU;
            return;
        }
        if (i4 != 2) {
            throw C0161z.b();
        }
        int iV = abstractC0146j.v();
        if ((iV & 7) != 0) {
            throw new C0161z("Failed to parse the message.");
        }
        int iB = abstractC0146j.b() + iV;
        do {
            ((T) interfaceC0158w).add(Long.valueOf(abstractC0146j.p()));
        } while (abstractC0146j.b() < iB);
    }

    public void r(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iU;
        AbstractC0146j abstractC0146j = (AbstractC0146j) this.d;
        int i4 = this.f3739a & 7;
        if (i4 == 0) {
            do {
                ((T) interfaceC0158w).add(Integer.valueOf(abstractC0146j.q()));
                if (abstractC0146j.c()) {
                    return;
                } else {
                    iU = abstractC0146j.u();
                }
            } while (iU == this.f3739a);
            this.f3741c = iU;
            return;
        }
        if (i4 != 2) {
            throw C0161z.b();
        }
        int iB = abstractC0146j.b() + abstractC0146j.v();
        do {
            ((T) interfaceC0158w).add(Integer.valueOf(abstractC0146j.q()));
        } while (abstractC0146j.b() < iB);
        w(iB);
    }

    public void s(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iU;
        AbstractC0146j abstractC0146j = (AbstractC0146j) this.d;
        int i4 = this.f3739a & 7;
        if (i4 == 0) {
            do {
                ((T) interfaceC0158w).add(Long.valueOf(abstractC0146j.r()));
                if (abstractC0146j.c()) {
                    return;
                } else {
                    iU = abstractC0146j.u();
                }
            } while (iU == this.f3739a);
            this.f3741c = iU;
            return;
        }
        if (i4 != 2) {
            throw C0161z.b();
        }
        int iB = abstractC0146j.b() + abstractC0146j.v();
        do {
            ((T) interfaceC0158w).add(Long.valueOf(abstractC0146j.r()));
        } while (abstractC0146j.b() < iB);
        w(iB);
    }

    public void t(InterfaceC0158w interfaceC0158w, boolean z4) throws C0160y {
        String strS;
        int iU;
        AbstractC0146j abstractC0146j = (AbstractC0146j) this.d;
        if ((this.f3739a & 7) != 2) {
            throw C0161z.b();
        }
        do {
            if (z4) {
                x(2);
                strS = abstractC0146j.t();
            } else {
                x(2);
                strS = abstractC0146j.s();
            }
            ((T) interfaceC0158w).add(strS);
            if (abstractC0146j.c()) {
                return;
            } else {
                iU = abstractC0146j.u();
            }
        } while (iU == this.f3739a);
        this.f3741c = iU;
    }

    public void u(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iU;
        AbstractC0146j abstractC0146j = (AbstractC0146j) this.d;
        int i4 = this.f3739a & 7;
        if (i4 == 0) {
            do {
                ((T) interfaceC0158w).add(Integer.valueOf(abstractC0146j.v()));
                if (abstractC0146j.c()) {
                    return;
                } else {
                    iU = abstractC0146j.u();
                }
            } while (iU == this.f3739a);
            this.f3741c = iU;
            return;
        }
        if (i4 != 2) {
            throw C0161z.b();
        }
        int iB = abstractC0146j.b() + abstractC0146j.v();
        do {
            ((T) interfaceC0158w).add(Integer.valueOf(abstractC0146j.v()));
        } while (abstractC0146j.b() < iB);
        w(iB);
    }

    public void v(InterfaceC0158w interfaceC0158w) throws C0161z {
        int iU;
        AbstractC0146j abstractC0146j = (AbstractC0146j) this.d;
        int i4 = this.f3739a & 7;
        if (i4 == 0) {
            do {
                ((T) interfaceC0158w).add(Long.valueOf(abstractC0146j.w()));
                if (abstractC0146j.c()) {
                    return;
                } else {
                    iU = abstractC0146j.u();
                }
            } while (iU == this.f3739a);
            this.f3741c = iU;
            return;
        }
        if (i4 != 2) {
            throw C0161z.b();
        }
        int iB = abstractC0146j.b() + abstractC0146j.v();
        do {
            ((T) interfaceC0158w).add(Long.valueOf(abstractC0146j.w()));
        } while (abstractC0146j.b() < iB);
        w(iB);
    }

    public void w(int i4) throws C0161z {
        if (((AbstractC0146j) this.d).b() != i4) {
            throw C0161z.e();
        }
    }

    public void x(int i4) throws C0160y {
        if ((this.f3739a & 7) != i4) {
            throw C0161z.b();
        }
    }

    public boolean y() {
        int i4;
        AbstractC0146j abstractC0146j = (AbstractC0146j) this.d;
        if (abstractC0146j.c() || (i4 = this.f3739a) == this.f3740b) {
            return false;
        }
        return abstractC0146j.x(i4);
    }

    public C0147k(AbstractC0146j abstractC0146j) {
        this.f3741c = 0;
        Charset charset = AbstractC0159x.f3778a;
        this.d = abstractC0146j;
        abstractC0146j.f3737b = this;
    }
}
