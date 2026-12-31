package p028g1;

import U.C0090o;
import U.C0091p;
import U.G;
import X.s;
import p000a.a;
import p004a3.e;
import p104z0.F;
import p104z0.q;

/* JADX INFO: loaded from: classes.dex */
public final class t implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f5596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f5597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5598c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F f5600f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5601h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5602i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5603j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5604k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f5605l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5606m;
    public long n;

    public t(String str, int i4, String str2) {
        s sVar = new s(4);
        this.f5596a = sVar;
        sVar.f2798a[0] = -1;
        this.f5597b = new e();
        this.n = -9223372036854775807L;
        this.f5598c = str;
        this.d = i4;
        this.f5599e = str2;
    }

    @Override // p028g1.h
    public final void a() {
        this.f5601h = 0;
        this.f5602i = 0;
        this.f5604k = false;
        this.n = -9223372036854775807L;
    }

    @Override // p028g1.h
    public final void e(s sVar) {
        this.f5600f.getClass();
        while (sVar.a() > 0) {
            int i4 = this.f5601h;
            s sVar2 = this.f5596a;
            if (i4 == 0) {
                byte[] bArr = sVar.f2798a;
                int i5 = sVar.f2799b;
                int i6 = sVar.f2800c;
                while (true) {
                    if (i5 >= i6) {
                        sVar.M(i6);
                        break;
                    }
                    byte b5 = bArr[i5];
                    boolean z4 = (b5 & 255) == 255;
                    boolean z5 = this.f5604k && (b5 & 224) == 224;
                    this.f5604k = z4;
                    if (z5) {
                        sVar.M(i5 + 1);
                        this.f5604k = false;
                        sVar2.f2798a[1] = bArr[i5];
                        this.f5602i = 2;
                        this.f5601h = 1;
                        break;
                    }
                    i5++;
                }
            } else if (i4 == 1) {
                int iMin = Math.min(sVar.a(), 4 - this.f5602i);
                sVar.k(sVar2.f2798a, this.f5602i, iMin);
                int i7 = this.f5602i + iMin;
                this.f5602i = i7;
                if (i7 >= 4) {
                    sVar2.M(0);
                    int iM = sVar2.m();
                    e eVar = this.f5597b;
                    if (eVar.a(iM)) {
                        this.f5606m = eVar.f3381c;
                        if (!this.f5603j) {
                            this.f5605l = (((long) eVar.g) * 1000000) / ((long) eVar.d);
                            C0090o c0090o = new C0090o();
                            c0090o.f2220a = this.g;
                            c0090o.f2229l = G.n(this.f5599e);
                            c0090o.f2230m = G.n((String) eVar.f3380b);
                            c0090o.n = 4096;
                            c0090o.f2211E = eVar.f3382e;
                            c0090o.f2212F = eVar.d;
                            c0090o.d = this.f5598c;
                            c0090o.f2224f = this.d;
                            this.f5600f.a(new C0091p(c0090o));
                            this.f5603j = true;
                        }
                        sVar2.M(0);
                        this.f5600f.e(4, sVar2);
                        this.f5601h = 2;
                    } else {
                        this.f5602i = 0;
                        this.f5601h = 1;
                    }
                }
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException();
                }
                int iMin2 = Math.min(sVar.a(), this.f5606m - this.f5602i);
                this.f5600f.e(iMin2, sVar);
                int i8 = this.f5602i + iMin2;
                this.f5602i = i8;
                if (i8 >= this.f5606m) {
                    a.u(this.n != -9223372036854775807L);
                    this.f5600f.g(this.n, 1, this.f5606m, 0, null);
                    this.n += this.f5605l;
                    this.f5602i = 0;
                    this.f5601h = 0;
                }
            }
        }
    }

    @Override // p028g1.h
    public final void g(q qVar, E e5) {
        e5.a();
        e5.c();
        this.g = (String) e5.f5411e;
        e5.c();
        this.f5600f = qVar.u(e5.f5410c, 1);
    }

    @Override // p028g1.h
    public final void h(long j4, int i4) {
        this.n = j4;
    }

    @Override // p028g1.h
    public final void f(boolean z4) {
    }
}
