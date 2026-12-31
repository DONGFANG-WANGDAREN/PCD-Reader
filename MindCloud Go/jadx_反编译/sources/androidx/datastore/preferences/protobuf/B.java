package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class B {
    public static InterfaceC0158w a(long j4, Object obj) {
        InterfaceC0158w interfaceC0158w = (InterfaceC0158w) i0.f3733c.h(j4, obj);
        if (((AbstractC0138b) interfaceC0158w).f3701k) {
            return interfaceC0158w;
        }
        T t4 = (T) interfaceC0158w;
        int i4 = t4.f3681m;
        T tC = t4.c(i4 == 0 ? 10 : i4 * 2);
        i0.o(obj, j4, tC);
        return tC;
    }
}
