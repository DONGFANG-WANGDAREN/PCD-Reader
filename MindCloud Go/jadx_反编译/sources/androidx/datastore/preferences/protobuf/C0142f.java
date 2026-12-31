package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0142f extends C0143g {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f3713o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f3714p;

    public C0142f(byte[] bArr, int i4, int i5) {
        super(bArr);
        C0143g.b(i4, i4 + i5, bArr.length);
        this.f3713o = i4;
        this.f3714p = i5;
    }

    @Override // androidx.datastore.preferences.protobuf.C0143g
    public final byte a(int i4) {
        int i5 = this.f3714p;
        if (((i5 - (i4 + 1)) | i4) >= 0) {
            return this.f3718l[this.f3713o + i4];
        }
        if (i4 < 0) {
            throw new ArrayIndexOutOfBoundsException(A2.j.i(i4, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(A2.j.h(i4, i5, "Index > length: ", ", "));
    }

    @Override // androidx.datastore.preferences.protobuf.C0143g
    public final void d(byte[] bArr, int i4) {
        System.arraycopy(this.f3718l, this.f3713o, bArr, 0, i4);
    }

    @Override // androidx.datastore.preferences.protobuf.C0143g
    public final int e() {
        return this.f3713o;
    }

    @Override // androidx.datastore.preferences.protobuf.C0143g
    public final byte f(int i4) {
        return this.f3718l[this.f3713o + i4];
    }

    @Override // androidx.datastore.preferences.protobuf.C0143g
    public final int size() {
        return this.f3714p;
    }
}
