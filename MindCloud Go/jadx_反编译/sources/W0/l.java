package W0;

import X.InterfaceC0132g;
import p091v2.F;
import p091v2.I;

/* JADX INFO: loaded from: classes.dex */
public interface l {
    void a(byte[] bArr, int i4, int i5, k kVar, InterfaceC0132g interfaceC0132g);

    default d b(byte[] bArr, int i4, int i5) {
        F fI = I.i();
        a(bArr, 0, i5, k.f2584c, new E0.a(6, fI));
        return new b(fI.f());
    }

    int c();

    default void reset() {
    }
}
