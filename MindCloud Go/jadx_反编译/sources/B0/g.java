package B0;

import X.G;
import java.math.RoundingMode;
import p104z0.F;
import p104z0.x;
import p104z0.z;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F f135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f136c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f138f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f139h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f140i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f141j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f142k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f143l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long[] f144m;
    public int[] n;

    public g(int i4, f fVar, F f3) {
        int i5 = fVar.d;
        this.f134a = fVar;
        int iA = fVar.a();
        boolean z4 = true;
        if (iA != 1 && iA != 2) {
            z4 = false;
        }
        p000a.a.i(z4);
        int i6 = (((i4 % 10) + 48) << 8) | ((i4 / 10) + 48);
        this.f136c = (iA == 2 ? 1667497984 : 1651965952) | i6;
        long j4 = ((long) fVar.f130b) * 1000000;
        long j5 = fVar.f131c;
        String str = G.f2730a;
        this.f137e = G.U(i5, j4, j5, RoundingMode.DOWN);
        this.f135b = f3;
        this.d = iA == 2 ? i6 | 1650720768 : -1;
        this.f143l = -1L;
        this.f144m = new long[512];
        this.n = new int[512];
        this.f138f = i5;
    }

    public final z a(int i4) {
        return new z(((this.f137e * ((long) 1)) / ((long) this.f138f)) * ((long) this.n[i4]), this.f144m[i4]);
    }

    public final x b(long j4) {
        if (this.f142k == 0) {
            z zVar = new z(0L, this.f143l);
            return new x(zVar, zVar);
        }
        int i4 = (int) (j4 / ((this.f137e * ((long) 1)) / ((long) this.f138f)));
        int iE = G.e(this.n, i4, true, true);
        if (this.n[iE] == i4) {
            z zVarA = a(iE);
            return new x(zVarA, zVarA);
        }
        z zVarA2 = a(iE);
        int i5 = iE + 1;
        return i5 < this.f144m.length ? new x(zVarA2, a(i5)) : new x(zVarA2, zVarA2);
    }
}
