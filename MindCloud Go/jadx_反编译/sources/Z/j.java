package Z;

import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class j extends InputStream {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h f3224k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k f3225l;
    public boolean n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3227o = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final byte[] f3226m = new byte[1];

    public j(h hVar, k kVar) {
        this.f3224k = hVar;
        this.f3225l = kVar;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f3227o) {
            return;
        }
        this.f3224k.close();
        this.f3227o = true;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f3226m;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i5) {
        p000a.a.u(!this.f3227o);
        boolean z4 = this.n;
        h hVar = this.f3224k;
        if (!z4) {
            hVar.g(this.f3225l);
            this.n = true;
        }
        int i6 = hVar.read(bArr, i4, i5);
        if (i6 == -1) {
            return -1;
        }
        return i6;
    }
}
