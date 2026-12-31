package p096w2;

import java.io.OutputStream;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class f extends OutputStream {
    public final String toString() {
        return "ByteStreams.nullOutputStream()";
    }

    @Override // java.io.OutputStream
    public final void write(int i4) {
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        bArr.getClass();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i4, int i5) {
        bArr.getClass();
        a.s(i4, i5 + i4, bArr.length);
    }
}
