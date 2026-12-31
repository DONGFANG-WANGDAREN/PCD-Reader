package U;

import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
public abstract class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final P f2116a = new P();

    static {
        X.G.G(0);
        X.G.G(1);
        X.G.G(2);
    }

    public int a(boolean z4) {
        return p() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z4) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i4, Q q4, S s4, int i5, boolean z4) {
        int i6 = f(i4, q4, false).f2098c;
        if (m(i6, s4, 0L).f2114o != i4) {
            return i4 + 1;
        }
        int iE = e(i6, i5, z4);
        if (iE == -1) {
            return -1;
        }
        return m(iE, s4, 0L).n;
    }

    public int e(int i4, int i5, boolean z4) {
        if (i5 == 0) {
            if (i4 == c(z4)) {
                return -1;
            }
            return i4 + 1;
        }
        if (i5 == 1) {
            return i4;
        }
        if (i5 == 2) {
            return i4 == c(z4) ? a(z4) : i4 + 1;
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        int iC;
        if (this != obj) {
            if (obj instanceof T) {
                T t4 = (T) obj;
                if (t4.o() == o() && t4.h() == h()) {
                    S s4 = new S();
                    Q q4 = new Q();
                    S s5 = new S();
                    Q q5 = new Q();
                    for (int i4 = 0; i4 < o(); i4++) {
                        if (m(i4, s4, 0L).equals(t4.m(i4, s5, 0L))) {
                        }
                    }
                    for (int i5 = 0; i5 < h(); i5++) {
                        if (f(i5, q4, true).equals(t4.f(i5, q5, true))) {
                        }
                    }
                    int iA = a(true);
                    if (iA == t4.a(true) && (iC = c(true)) == t4.c(true)) {
                        while (iA != iC) {
                            int iE = e(iA, 0, true);
                            if (iE == t4.e(iA, 0, true)) {
                                iA = iE;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public abstract Q f(int i4, Q q4, boolean z4);

    public Q g(Object obj, Q q4) {
        return f(b(obj), q4, true);
    }

    public abstract int h();

    public int hashCode() {
        S s4 = new S();
        Q q4 = new Q();
        int iO = o() + 217;
        for (int i4 = 0; i4 < o(); i4++) {
            iO = (iO * 31) + m(i4, s4, 0L).hashCode();
        }
        int iH = h() + (iO * 31);
        for (int i5 = 0; i5 < h(); i5++) {
            iH = (iH * 31) + f(i5, q4, true).hashCode();
        }
        int iA = a(true);
        while (iA != -1) {
            iH = (iH * 31) + iA;
            iA = e(iA, 0, true);
        }
        return iH;
    }

    public final Pair i(S s4, Q q4, int i4, long j4) {
        Pair pairJ = j(s4, q4, i4, j4, 0L);
        pairJ.getClass();
        return pairJ;
    }

    public final Pair j(S s4, Q q4, int i4, long j4, long j5) {
        p000a.a.o(i4, o());
        m(i4, s4, j5);
        if (j4 == -9223372036854775807L) {
            j4 = s4.f2112l;
            if (j4 == -9223372036854775807L) {
                return null;
            }
        }
        int i5 = s4.n;
        f(i5, q4, false);
        while (i5 < s4.f2114o && q4.f2099e != j4) {
            int i6 = i5 + 1;
            if (f(i6, q4, false).f2099e > j4) {
                break;
            }
            i5 = i6;
        }
        f(i5, q4, true);
        long jMin = j4 - q4.f2099e;
        long j6 = q4.d;
        if (j6 != -9223372036854775807L) {
            jMin = Math.min(jMin, j6 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = q4.f2097b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public int k(int i4, int i5) {
        if (i5 == 0) {
            if (i4 == a(false)) {
                return -1;
            }
            return i4 - 1;
        }
        if (i5 == 1) {
            return i4;
        }
        if (i5 == 2) {
            return i4 == a(false) ? c(false) : i4 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object l(int i4);

    public abstract S m(int i4, S s4, long j4);

    public final void n(int i4, S s4) {
        m(i4, s4, 0L);
    }

    public abstract int o();

    public final boolean p() {
        return o() == 0;
    }
}
