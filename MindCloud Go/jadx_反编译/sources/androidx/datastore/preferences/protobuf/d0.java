package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {
    public static c0 a(Object obj) {
        AbstractC0157v abstractC0157v = (AbstractC0157v) obj;
        c0 c0Var = abstractC0157v.unknownFields;
        if (c0Var != c0.f3704f) {
            return c0Var;
        }
        c0 c0Var2 = new c0(0, new int[8], new Object[8], true);
        abstractC0157v.unknownFields = c0Var2;
        return c0Var2;
    }

    public static boolean b(int i4, C0147k c0147k, Object obj) throws C0161z {
        AbstractC0146j abstractC0146j = (AbstractC0146j) c0147k.d;
        int i5 = c0147k.f3739a;
        int i6 = i5 >>> 3;
        int i7 = i5 & 7;
        if (i7 == 0) {
            c0147k.x(0);
            ((c0) obj).c(i6 << 3, Long.valueOf(abstractC0146j.n()));
            return true;
        }
        if (i7 == 1) {
            c0147k.x(1);
            ((c0) obj).c((i6 << 3) | 1, Long.valueOf(abstractC0146j.k()));
            return true;
        }
        if (i7 == 2) {
            ((c0) obj).c((i6 << 3) | 2, c0147k.f());
            return true;
        }
        if (i7 != 3) {
            if (i7 == 4) {
                return false;
            }
            if (i7 != 5) {
                throw C0161z.b();
            }
            c0147k.x(5);
            ((c0) obj).c(5 | (i6 << 3), Integer.valueOf(abstractC0146j.j()));
            return true;
        }
        c0 c0Var = new c0(0, new int[8], new Object[8], true);
        int i8 = i6 << 3;
        int i9 = i8 | 4;
        int i10 = i4 + 1;
        if (i10 >= 100) {
            throw new C0161z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c0147k.b() != Integer.MAX_VALUE && b(i10, c0147k, c0Var)) {
        }
        if (i9 != c0147k.f3739a) {
            throw new C0161z("Protocol message end-group tag did not match expected tag.");
        }
        if (c0Var.f3708e) {
            c0Var.f3708e = false;
        }
        ((c0) obj).c(i8 | 3, c0Var);
        return true;
    }
}
