package v0;

import X.G;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8843c;
    public int d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8841a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8842b = 65536;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8844e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a[] f8845f = new a[100];

    public final synchronized a a() {
        a aVar;
        try {
            int i4 = this.d + 1;
            this.d = i4;
            int i5 = this.f8844e;
            if (i5 > 0) {
                a[] aVarArr = this.f8845f;
                int i6 = i5 - 1;
                this.f8844e = i6;
                aVar = aVarArr[i6];
                aVar.getClass();
                this.f8845f[this.f8844e] = null;
            } else {
                a aVar2 = new a(new byte[this.f8842b], 0);
                a[] aVarArr2 = this.f8845f;
                if (i4 > aVarArr2.length) {
                    this.f8845f = (a[]) Arrays.copyOf(aVarArr2, aVarArr2.length * 2);
                }
                aVar = aVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVar;
    }

    public final synchronized void b(T0.d dVar) {
        while (dVar != null) {
            try {
                a[] aVarArr = this.f8845f;
                int i4 = this.f8844e;
                this.f8844e = i4 + 1;
                a aVar = (a) dVar.f1849m;
                aVar.getClass();
                aVarArr[i4] = aVar;
                this.d--;
                dVar = (T0.d) dVar.n;
                if (dVar == null || ((a) dVar.f1849m) == null) {
                    dVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }

    public final synchronized void c(int i4) {
        boolean z4 = i4 < this.f8843c;
        this.f8843c = i4;
        if (z4) {
            d();
        }
    }

    public final synchronized void d() {
        int iMax = Math.max(0, G.g(this.f8843c, this.f8842b) - this.d);
        int i4 = this.f8844e;
        if (iMax >= i4) {
            return;
        }
        Arrays.fill(this.f8845f, iMax, i4, (Object) null);
        this.f8844e = iMax;
    }
}
