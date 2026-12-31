package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final S f3677c = new S();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f3679b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f3678a = new E();

    public final V a(Class cls) {
        V vW;
        Class cls2;
        AbstractC0159x.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f3679b;
        V v4 = (V) concurrentHashMap.get(cls);
        if (v4 != null) {
            return v4;
        }
        E e5 = this.f3678a;
        e5.getClass();
        Class cls3 = W.f3685a;
        if (!AbstractC0157v.class.isAssignableFrom(cls) && (cls2 = W.f3685a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        U uA = ((D) e5.f3649a).a(cls);
        int i4 = uA.d;
        AbstractC0137a abstractC0137a = uA.f3682a;
        if ((i4 & 2) == 2) {
            if (AbstractC0157v.class.isAssignableFrom(cls)) {
                vW = new N(W.f3687c, AbstractC0152p.f3751a, abstractC0137a);
            } else {
                d0 d0Var = W.f3686b;
                C0151o c0151o = AbstractC0152p.f3752b;
                if (c0151o == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                vW = new N(d0Var, c0151o, abstractC0137a);
            }
        } else if (AbstractC0157v.class.isAssignableFrom(cls)) {
            C0151o c0151o2 = null;
            O o4 = P.f3676b;
            B b5 = C.f3646b;
            d0 d0Var2 = W.f3687c;
            if (M.i.a(uA.a()) != 1) {
                c0151o2 = AbstractC0152p.f3751a;
            }
            C0151o c0151o3 = c0151o2;
            I i5 = J.f3658b;
            int[] iArr = M.n;
            if (!(uA instanceof U)) {
                uA.getClass();
                throw new ClassCastException();
            }
            vW = M.w(uA, o4, b5, d0Var2, c0151o3, i5);
        } else {
            C0151o c0151o4 = null;
            O o5 = P.f3675a;
            B b6 = C.f3645a;
            d0 d0Var3 = W.f3686b;
            if (M.i.a(uA.a()) != 1 && (c0151o4 = AbstractC0152p.f3752b) == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            C0151o c0151o5 = c0151o4;
            I i6 = J.f3657a;
            int[] iArr2 = M.n;
            if (!(uA instanceof U)) {
                uA.getClass();
                throw new ClassCastException();
            }
            vW = M.w(uA, o5, b6, d0Var3, c0151o5, i6);
        }
        V v5 = (V) concurrentHashMap.putIfAbsent(cls, vW);
        return v5 != null ? v5 : vW;
    }
}
