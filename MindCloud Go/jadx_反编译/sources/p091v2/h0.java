package p091v2;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends M {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Object[] f8966s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final h0 f8967t;
    public final transient Object[] n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final transient int f8968o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final transient Object[] f8969p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final transient int f8970q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final transient int f8971r;

    static {
        Object[] objArr = new Object[0];
        f8966s = objArr;
        f8967t = new h0(0, 0, 0, objArr, objArr);
    }

    public h0(int i4, int i5, int i6, Object[] objArr, Object[] objArr2) {
        this.n = objArr;
        this.f8968o = i4;
        this.f8969p = objArr2;
        this.f8970q = i5;
        this.f8971r = i6;
    }

    @Override // p091v2.D
    public final int b(int i4, Object[] objArr) {
        Object[] objArr2 = this.n;
        int i5 = this.f8971r;
        System.arraycopy(objArr2, 0, objArr, i4, i5);
        return i4 + i5;
    }

    @Override // p091v2.D
    public final Object[] c() {
        return this.n;
    }

    @Override // p091v2.D, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f8969p;
            if (objArr.length != 0) {
                int iR = r.r(obj);
                while (true) {
                    int i4 = iR & this.f8970q;
                    Object obj2 = objArr[i4];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iR = i4 + 1;
                }
            }
        }
        return false;
    }

    @Override // p091v2.D
    public final int d() {
        return this.f8971r;
    }

    @Override // p091v2.D
    public final int e() {
        return 0;
    }

    @Override // p091v2.D
    public final boolean f() {
        return false;
    }

    @Override // p091v2.D
    /* JADX INFO: renamed from: g */
    public final p0 iterator() {
        return a().listIterator(0);
    }

    @Override // p091v2.M, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f8968o;
    }

    @Override // p091v2.M
    public final I k() {
        return I.h(this.f8971r, this.n);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f8971r;
    }
}
