package p020e0;

import U.A;
import U.C0078c;
import U.C0097w;
import U.Q;
import U.S;
import U.T;
import X.G;
import java.util.List;
import p000a.a;
import p024f0.c;
import p024f0.h;
import p024f0.m;

/* JADX INFO: loaded from: classes.dex */
public final class e extends T {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5055c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5057f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f5058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f5059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final A f5060j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0097w f5061k;

    public e(long j4, long j5, long j6, int i4, long j7, long j8, long j9, c cVar, A a4, C0097w c0097w) {
        a.u(cVar.d == (c0097w != null));
        this.f5054b = j4;
        this.f5055c = j5;
        this.d = j6;
        this.f5056e = i4;
        this.f5057f = j7;
        this.g = j8;
        this.f5058h = j9;
        this.f5059i = cVar;
        this.f5060j = a4;
        this.f5061k = c0097w;
    }

    @Override // U.T
    public final int b(Object obj) {
        int iIntValue;
        if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.f5056e) >= 0 && iIntValue < h()) {
            return iIntValue;
        }
        return -1;
    }

    @Override // U.T
    public final Q f(int i4, Q q4, boolean z4) {
        a.o(i4, h());
        c cVar = this.f5059i;
        String str = z4 ? cVar.b(i4).f5280a : null;
        Integer numValueOf = z4 ? Integer.valueOf(this.f5056e + i4) : null;
        long jD = cVar.d(i4);
        long jM = G.M(cVar.b(i4).f5281b - cVar.b(0).f5281b) - this.f5057f;
        q4.getClass();
        q4.h(str, numValueOf, 0, jD, jM, C0078c.f2173c, false);
        return q4;
    }

    @Override // U.T
    public final int h() {
        return this.f5059i.f5263m.size();
    }

    @Override // U.T
    public final Object l(int i4) {
        a.o(i4, h());
        return Integer.valueOf(this.f5056e + i4);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c7  */
    @Override // U.T
    public final S m(int i4, S s4, long j4) {
        boolean z4;
        long j5;
        long j6;
        boolean z5;
        long j7;
        i iVarD;
        a.o(i4, 1);
        c cVar = this.f5059i;
        boolean z6 = cVar.d;
        long jA = this.f5058h;
        if (z6 && cVar.f5256e != -9223372036854775807L && cVar.f5254b == -9223372036854775807L) {
            long j8 = 0;
            if (j4 > 0) {
                jA += j4;
                if (jA > this.g) {
                    z4 = true;
                    j6 = -9223372036854775807L;
                    j5 = -9223372036854775807L;
                }
                Object obj = S.f2101q;
                if (cVar.d || cVar.f5256e == j5 || cVar.f5254b != j5) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                s4.b(this.f5060j, cVar, this.f5054b, this.f5055c, this.d, true, z5, this.f5061k, j6, this.g, h() - 1, this.f5057f);
                return s4;
            }
            long j9 = this.f5057f + jA;
            long jD = cVar.d(0);
            int i5 = 0;
            while (i5 < cVar.f5263m.size() - 1 && j9 >= jD) {
                j9 -= jD;
                i5++;
                jD = cVar.d(i5);
            }
            h hVarB = cVar.b(i5);
            List list = hVarB.f5282c;
            z4 = true;
            int size = list.size();
            j5 = -9223372036854775807L;
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    j7 = j8;
                    i6 = -1;
                    break;
                }
                j7 = j8;
                if (((p024f0.a) list.get(i6)).f5246b == 2) {
                    break;
                }
                i6++;
                j8 = j7;
            }
            if (i6 != -1 && (iVarD = ((m) ((p024f0.a) hVarB.f5282c.get(i6)).f5247c.get(0)).d()) != null && iVarD.z(jD) != j7) {
                jA = (iVarD.a(iVarD.b(j9, jD)) + jA) - j9;
            }
        } else {
            z4 = true;
            j5 = -9223372036854775807L;
        }
        j6 = jA;
        Object obj2 = S.f2101q;
        if (cVar.d) {
            z5 = false;
        } else {
            z5 = false;
        }
        s4.b(this.f5060j, cVar, this.f5054b, this.f5055c, this.d, true, z5, this.f5061k, j6, this.g, h() - 1, this.f5057f);
        return s4;
    }

    @Override // U.T
    public final int o() {
        return 1;
    }
}
