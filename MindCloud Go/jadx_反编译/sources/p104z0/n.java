package p104z0;

import U.C0091p;
import U.InterfaceC0083h;
import X.s;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class n implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f9364a = new byte[4096];

    @Override // p104z0.F
    public final void c(s sVar, int i4, int i5) {
        sVar.N(i4);
    }

    @Override // p104z0.F
    public final int d(InterfaceC0083h interfaceC0083h, int i4, boolean z4) throws EOFException {
        byte[] bArr = this.f9364a;
        int i5 = interfaceC0083h.read(bArr, 0, Math.min(bArr.length, i4));
        if (i5 != -1) {
            return i5;
        }
        if (z4) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p104z0.F
    public final void a(C0091p c0091p) {
    }

    @Override // p104z0.F
    public final void g(long j4, int i4, int i5, int i6, E e5) {
    }
}
