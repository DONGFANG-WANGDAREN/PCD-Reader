package p104z0;

import U.C0091p;
import U.InterfaceC0083h;
import X.s;

/* JADX INFO: loaded from: classes.dex */
public interface F {
    void a(C0091p c0091p);

    default int b(InterfaceC0083h interfaceC0083h, int i4, boolean z4) {
        return d(interfaceC0083h, i4, z4);
    }

    void c(s sVar, int i4, int i5);

    int d(InterfaceC0083h interfaceC0083h, int i4, boolean z4);

    default void e(int i4, s sVar) {
        c(sVar, i4, 0);
    }

    void g(long j4, int i4, int i5, int i6, E e5);

    default void f(long j4) {
    }
}
