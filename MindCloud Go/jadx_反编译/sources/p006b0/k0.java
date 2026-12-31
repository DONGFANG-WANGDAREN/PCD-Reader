package p006b0;

import U.Q;
import U.S;
import U.T;
import X.G;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p072r0.f0;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends T {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f4253k = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f0 f4255c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f4257f;
    public final int[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final T[] f4258h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object[] f4259i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f4260j;

    /* JADX WARN: Illegal instructions before constructor call */
    public k0(ArrayList arrayList, f0 f0Var) {
        T[] tArr = new T[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i4 = 0;
        int i5 = 0;
        while (it.hasNext()) {
            tArr[i5] = ((V) it.next()).b();
            i5++;
        }
        Object[] objArr = new Object[arrayList.size()];
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            objArr[i4] = ((V) it2.next()).a();
            i4++;
        }
        this(tArr, objArr, f0Var);
    }

    @Override // U.T
    public final int a(boolean z4) {
        if (this.f4254b != 0) {
            int iQ = 0;
            if (z4) {
                int[] iArr = this.f4255c.f8228b;
                iQ = iArr.length > 0 ? iArr[0] : -1;
            }
            do {
                T[] tArr = this.f4258h;
                if (!tArr[iQ].p()) {
                    return tArr[iQ].a(z4) + this.g[iQ];
                }
                iQ = q(iQ, z4);
            } while (iQ != -1);
        }
        return -1;
    }

    @Override // U.T
    public final int b(Object obj) {
        int iB;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            Integer num = (Integer) this.f4260j.get(obj2);
            int iIntValue = num == null ? -1 : num.intValue();
            if (iIntValue != -1 && (iB = this.f4258h[iIntValue].b(obj3)) != -1) {
                return this.f4257f[iIntValue] + iB;
            }
        }
        return -1;
    }

    @Override // U.T
    public final int c(boolean z4) {
        int iR;
        int i4 = this.f4254b;
        if (i4 != 0) {
            if (z4) {
                int[] iArr = this.f4255c.f8228b;
                iR = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
            } else {
                iR = i4 - 1;
            }
            do {
                T[] tArr = this.f4258h;
                if (!tArr[iR].p()) {
                    return tArr[iR].c(z4) + this.g[iR];
                }
                iR = r(iR, z4);
            } while (iR != -1);
        }
        return -1;
    }

    @Override // U.T
    public final int e(int i4, int i5, boolean z4) {
        int[] iArr = this.g;
        int iE = G.e(iArr, i4 + 1, false, false);
        int i6 = iArr[iE];
        T[] tArr = this.f4258h;
        int iE2 = tArr[iE].e(i4 - i6, i5 != 2 ? i5 : 0, z4);
        if (iE2 != -1) {
            return i6 + iE2;
        }
        int iQ = q(iE, z4);
        while (iQ != -1 && tArr[iQ].p()) {
            iQ = q(iQ, z4);
        }
        if (iQ != -1) {
            return tArr[iQ].a(z4) + iArr[iQ];
        }
        if (i5 == 2) {
            return a(z4);
        }
        return -1;
    }

    @Override // U.T
    public final Q f(int i4, Q q4, boolean z4) {
        int[] iArr = this.f4257f;
        int iE = G.e(iArr, i4 + 1, false, false);
        int i5 = this.g[iE];
        this.f4258h[iE].f(i4 - iArr[iE], q4, z4);
        q4.f2098c += i5;
        if (z4) {
            Object obj = this.f4259i[iE];
            Object obj2 = q4.f2097b;
            obj2.getClass();
            q4.f2097b = Pair.create(obj, obj2);
        }
        return q4;
    }

    @Override // U.T
    public final Q g(Object obj, Q q4) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.f4260j.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        int i4 = this.g[iIntValue];
        this.f4258h[iIntValue].g(obj3, q4);
        q4.f2098c += i4;
        q4.f2097b = obj;
        return q4;
    }

    @Override // U.T
    public final int h() {
        return this.f4256e;
    }

    @Override // U.T
    public final int k(int i4, int i5) {
        int[] iArr = this.g;
        int iE = G.e(iArr, i4 + 1, false, false);
        int i6 = iArr[iE];
        T[] tArr = this.f4258h;
        int iK = tArr[iE].k(i4 - i6, i5 == 2 ? 0 : i5);
        if (iK != -1) {
            return i6 + iK;
        }
        int iR = r(iE, false);
        while (iR != -1 && tArr[iR].p()) {
            iR = r(iR, false);
        }
        if (iR != -1) {
            return tArr[iR].c(false) + iArr[iR];
        }
        if (i5 == 2) {
            return c(false);
        }
        return -1;
    }

    @Override // U.T
    public final Object l(int i4) {
        int[] iArr = this.f4257f;
        int iE = G.e(iArr, i4 + 1, false, false);
        return Pair.create(this.f4259i[iE], this.f4258h[iE].l(i4 - iArr[iE]));
    }

    @Override // U.T
    public final S m(int i4, S s4, long j4) {
        int[] iArr = this.g;
        int iE = G.e(iArr, i4 + 1, false, false);
        int i5 = iArr[iE];
        int i6 = this.f4257f[iE];
        this.f4258h[iE].m(i4 - i5, s4, j4);
        Object objCreate = this.f4259i[iE];
        if (!S.f2101q.equals(s4.f2103a)) {
            objCreate = Pair.create(objCreate, s4.f2103a);
        }
        s4.f2103a = objCreate;
        s4.n += i6;
        s4.f2114o += i6;
        return s4;
    }

    @Override // U.T
    public final int o() {
        return this.d;
    }

    public final int q(int i4, boolean z4) {
        if (!z4) {
            if (i4 < this.f4254b - 1) {
                return i4 + 1;
            }
            return -1;
        }
        f0 f0Var = this.f4255c;
        int i5 = f0Var.f8229c[i4] + 1;
        int[] iArr = f0Var.f8228b;
        if (i5 < iArr.length) {
            return iArr[i5];
        }
        return -1;
    }

    public final int r(int i4, boolean z4) {
        if (!z4) {
            if (i4 > 0) {
                return i4 - 1;
            }
            return -1;
        }
        f0 f0Var = this.f4255c;
        int i5 = f0Var.f8229c[i4] - 1;
        if (i5 >= 0) {
            return f0Var.f8228b[i5];
        }
        return -1;
    }

    public k0(T[] tArr, Object[] objArr, f0 f0Var) {
        this.f4255c = f0Var;
        this.f4254b = f0Var.f8228b.length;
        int length = tArr.length;
        this.f4258h = tArr;
        this.f4257f = new int[length];
        this.g = new int[length];
        this.f4259i = objArr;
        this.f4260j = new HashMap();
        int length2 = tArr.length;
        int i4 = 0;
        int iO = 0;
        int iH = 0;
        int i5 = 0;
        while (i4 < length2) {
            T t4 = tArr[i4];
            this.f4258h[i5] = t4;
            this.g[i5] = iO;
            this.f4257f[i5] = iH;
            iO += t4.o();
            iH += this.f4258h[i5].h();
            this.f4260j.put(objArr[i5], Integer.valueOf(i5));
            i4++;
            i5++;
        }
        this.d = iO;
        this.f4256e = iH;
    }
}
