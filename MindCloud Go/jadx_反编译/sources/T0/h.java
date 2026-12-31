package T0;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class h implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1858c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1859e;

    @Override // T0.e
    public int a() {
        return -1;
    }

    @Override // T0.e
    public int b() {
        return this.f1856a;
    }

    @Override // T0.e
    public int c() {
        X.s sVar = (X.s) this.f1859e;
        int i4 = this.f1857b;
        if (i4 == 8) {
            return sVar.z();
        }
        if (i4 == 16) {
            return sVar.G();
        }
        int i5 = this.f1858c;
        this.f1858c = i5 + 1;
        if (i5 % 2 != 0) {
            return this.d & 15;
        }
        int iZ = sVar.z();
        this.d = iZ;
        return (iZ & 240) >> 4;
    }

    public long d() {
        int i4 = this.f1858c;
        if (i4 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = (long[]) this.f1859e;
        int i5 = this.f1856a;
        long j4 = jArr[i5];
        this.f1856a = this.d & (i5 + 1);
        this.f1858c = i4 - 1;
        return j4;
    }
}
