package p072r0;

import U.A;
import U.C0078c;
import U.C0093s;
import U.C0096v;
import U.C0097w;
import U.C0098x;
import U.C0099y;
import U.D;
import U.Q;
import U.S;
import U.T;
import android.net.Uri;
import java.util.Collections;
import java.util.List;
import p000a.a;
import p091v2.G;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends T {
    public static final Object n = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8231c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f8232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f8233f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f8234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f8235i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f8236j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f8237k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final A f8238l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0097w f8239m;

    static {
        C0093s c0093s = new C0093s();
        G g = I.f8912l;
        a0 a0Var = a0.f8942o;
        List list = Collections.EMPTY_LIST;
        a0 a0Var2 = a0.f8942o;
        C0096v c0096v = new C0096v();
        C0099y c0099y = C0099y.f2292a;
        Uri uri = Uri.EMPTY;
        if (uri != null) {
            new C0098x(uri, null, null, list, a0Var2, -9223372036854775807L);
        }
        c0093s.a();
        c0096v.a();
        D d = D.f2052B;
    }

    public g0(long j4, boolean z4, boolean z5, A a4) {
        this(j4, j4, 0L, 0L, z4, false, z5, null, a4);
    }

    @Override // U.T
    public final int b(Object obj) {
        return n.equals(obj) ? 0 : -1;
    }

    @Override // U.T
    public final Q f(int i4, Q q4, boolean z4) {
        a.o(i4, 1);
        Object obj = z4 ? n : null;
        long j4 = -this.f8233f;
        q4.getClass();
        q4.h(null, obj, 0, this.d, j4, C0078c.f2173c, false);
        return q4;
    }

    @Override // U.T
    public final int h() {
        return 1;
    }

    @Override // U.T
    public final Object l(int i4) {
        a.o(i4, 1);
        return n;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c A[PHI: r1
      0x002c: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v5 long) binds: [B:3:0x000c, B:5:0x0010, B:7:0x0016, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // U.T
    public final S m(int i4, S s4, long j4) {
        long j5;
        a.o(i4, 1);
        long j6 = this.g;
        boolean z4 = this.f8235i;
        if (!z4 || this.f8236j || j4 == 0) {
            j5 = j6;
        } else {
            long j7 = this.f8232e;
            if (j7 != -9223372036854775807L) {
                j6 += j4;
                if (j6 <= j7) {
                    j5 = j6;
                }
            }
            j5 = -9223372036854775807L;
        }
        Object obj = S.f2101q;
        s4.b(this.f8238l, this.f8237k, this.f8230b, this.f8231c, -9223372036854775807L, this.f8234h, z4, this.f8239m, j5, this.f8232e, 0, this.f8233f);
        return s4;
    }

    @Override // U.T
    public final int o() {
        return 1;
    }

    public g0(long j4, long j5, long j6, long j7, boolean z4, boolean z5, boolean z6, Object obj, A a4) {
        this(-9223372036854775807L, -9223372036854775807L, j4, j5, j6, j7, z4, z5, false, obj, a4, z6 ? a4.f2027c : null);
    }

    public g0(long j4, long j5, long j6, long j7, long j8, long j9, boolean z4, boolean z5, boolean z6, Object obj, A a4, C0097w c0097w) {
        this.f8230b = j4;
        this.f8231c = j5;
        this.d = j6;
        this.f8232e = j7;
        this.f8233f = j8;
        this.g = j9;
        this.f8234h = z4;
        this.f8235i = z5;
        this.f8236j = z6;
        this.f8237k = obj;
        a4.getClass();
        this.f8238l = a4;
        this.f8239m = c0097w;
    }
}
