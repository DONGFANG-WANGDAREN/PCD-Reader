package D;

import T2.d;
import X.G;
import java.util.ArrayList;
import java.util.Arrays;
import p001a0.f;
import p053n0.r;
import p053n0.s;
import p072r0.b0;
import p072r0.c0;
import p104z0.C;
import p104z0.l;

/* JADX INFO: loaded from: classes.dex */
public final class b implements C, c0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f225k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f226l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f227m;

    public /* synthetic */ b(int i4, int i5, Object obj) {
        this.f225k = i5;
        this.f227m = obj;
        this.f226l = i4;
    }

    @Override // p072r0.c0
    public void a() throws G3.c {
        G3.c cVar = ((s) this.f227m).f7482v;
        if (cVar != null) {
            throw cVar;
        }
    }

    public void b(long j4) {
        int i4 = this.f226l;
        long[] jArr = (long[]) this.f227m;
        if (i4 == jArr.length) {
            this.f227m = Arrays.copyOf(jArr, i4 * 2);
        }
        long[] jArr2 = (long[]) this.f227m;
        int i5 = this.f226l;
        this.f226l = i5 + 1;
        jArr2[i5] = j4;
    }

    public void c(long[] jArr) {
        int length = this.f226l + jArr.length;
        long[] jArr2 = (long[]) this.f227m;
        if (length > jArr2.length) {
            this.f227m = Arrays.copyOf(jArr2, Math.max(jArr2.length * 2, length));
        }
        System.arraycopy(jArr, 0, (long[]) this.f227m, this.f226l, jArr.length);
        this.f226l = length;
    }

    public long d(int i4) {
        if (i4 >= 0 && i4 < this.f226l) {
            return ((long[]) this.f227m)[i4];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i4 + ", size is " + this.f226l);
    }

    public long e(l lVar) {
        X.s sVar = (X.s) this.f227m;
        int i4 = 0;
        lVar.y(sVar.f2798a, 0, 1, false);
        int i5 = sVar.f2798a[0] & 255;
        if (i5 == 0) {
            return Long.MIN_VALUE;
        }
        int i6 = 128;
        int i7 = 0;
        while ((i5 & i6) == 0) {
            i6 >>= 1;
            i7++;
        }
        int i8 = i5 & (~i6);
        lVar.y(sVar.f2798a, 1, i7, false);
        while (i4 < i7) {
            i4++;
            i8 = (sVar.f2798a[i4] & 255) + (i8 << 8);
        }
        this.f226l = i7 + 1 + this.f226l;
        return i8;
    }

    @Override // p072r0.c0
    public int f(d dVar, f fVar, int i4) {
        s sVar = (s) this.f227m;
        int i5 = this.f226l;
        if (sVar.f7467A) {
            return -3;
        }
        r rVar = (r) sVar.f7476o.get(i5);
        return rVar.f7464c.C(dVar, fVar, i4, rVar.d);
    }

    @Override // p072r0.c0
    public boolean k() {
        s sVar = (s) this.f227m;
        int i4 = this.f226l;
        if (sVar.f7467A) {
            return false;
        }
        r rVar = (r) sVar.f7476o.get(i4);
        return rVar.f7464c.x(rVar.d);
    }

    @Override // p072r0.c0
    public int o(long j4) {
        s sVar = (s) this.f227m;
        int i4 = this.f226l;
        if (sVar.f7467A) {
            return -3;
        }
        r rVar = (r) sVar.f7476o.get(i4);
        b0 b0Var = rVar.f7464c;
        int iV = b0Var.v(j4, rVar.d);
        b0Var.H(iV);
        return iV;
    }

    public String toString() {
        switch (this.f225k) {
            case 2:
                p102y2.a aVar = (p102y2.a) this.f227m;
                ArrayList arrayList = new ArrayList(aVar.f9266l);
                int i4 = 0;
                while (true) {
                    int i5 = aVar.f9266l;
                    if (i4 >= i5) {
                        return "UnsupportedBrands{major=" + G.X(this.f226l) + ", compatible=" + arrayList + "}";
                    }
                    p000a.a.o(i4, i5);
                    arrayList.add(G.X(aVar.f9265k[i4]));
                    i4++;
                }
                break;
            default:
                return super.toString();
        }
    }

    public b(p008b2.a aVar, int i4) {
        this.f225k = 5;
        p021e2.s.d(aVar);
        this.f227m = aVar;
        this.f226l = i4;
    }

    public b(int i4, T0.b[] bVarArr) {
        this.f225k = 3;
        this.f226l = i4;
        this.f227m = bVarArr;
    }

    public b() {
        this.f225k = 1;
        this.f227m = new X.s(8);
    }

    public b(int[] iArr, int i4) {
        p102y2.a aVar;
        this.f225k = 2;
        this.f226l = i4;
        if (iArr != null) {
            p102y2.a aVar2 = p102y2.a.f9264m;
            aVar = iArr.length == 0 ? p102y2.a.f9264m : new p102y2.a(Arrays.copyOf(iArr, iArr.length));
        } else {
            aVar = p102y2.a.f9264m;
        }
        this.f227m = aVar;
    }

    public b(int i4, int i5) {
        this.f225k = i5;
        switch (i5) {
            case 4:
                this.f227m = new long[i4];
                return;
            default:
                if (i4 > 0) {
                    this.f227m = new Object[i4];
                    return;
                }
                throw new IllegalArgumentException("The max pool size must be > 0");
        }
    }

    public b(boolean z4, boolean z5, boolean z6) {
        this.f225k = 6;
        this.f226l = (z4 || z5 || z6) ? 1 : 0;
    }
}
