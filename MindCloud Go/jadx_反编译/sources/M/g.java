package M;

import androidx.datastore.preferences.protobuf.AbstractC0138b;
import androidx.datastore.preferences.protobuf.AbstractC0155t;
import androidx.datastore.preferences.protobuf.AbstractC0157v;
import androidx.datastore.preferences.protobuf.AbstractC0159x;
import androidx.datastore.preferences.protobuf.C0156u;
import androidx.datastore.preferences.protobuf.InterfaceC0158w;
import androidx.datastore.preferences.protobuf.Q;
import androidx.datastore.preferences.protobuf.T;
import androidx.datastore.preferences.protobuf.U;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractC0157v {
    private static final g DEFAULT_INSTANCE;
    private static volatile Q PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private InterfaceC0158w strings_ = T.n;

    static {
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        AbstractC0157v.j(g.class, gVar);
    }

    public static void l(g gVar, Set set) {
        InterfaceC0158w interfaceC0158w = gVar.strings_;
        if (!((AbstractC0138b) interfaceC0158w).f3701k) {
            T t4 = (T) interfaceC0158w;
            int i4 = t4.f3681m;
            gVar.strings_ = t4.c(i4 == 0 ? 10 : i4 * 2);
        }
        RandomAccess randomAccess = gVar.strings_;
        Charset charset = AbstractC0159x.f3778a;
        set.getClass();
        if (randomAccess instanceof ArrayList) {
            ((ArrayList) randomAccess).ensureCapacity(set.size() + ((T) randomAccess).f3681m);
        }
        T t5 = (T) randomAccess;
        int i5 = t5.f3681m;
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (t5.f3681m - i5) + " is null.";
                for (int i6 = t5.f3681m - 1; i6 >= i5; i6--) {
                    t5.remove(i6);
                }
                throw new NullPointerException(str);
            }
            t5.add(obj);
        }
    }

    public static g m() {
        return DEFAULT_INSTANCE;
    }

    public static f o() {
        return (f) ((AbstractC0155t) DEFAULT_INSTANCE.c(5));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0157v
    public final Object c(int i4) {
        Q c0156u;
        switch (i.a(i4)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new U(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new g();
            case 4:
                return new f(DEFAULT_INSTANCE);
            case j.STRING_FIELD_NUMBER /* 5 */:
                return DEFAULT_INSTANCE;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                Q q4 = PARSER;
                if (q4 != null) {
                    return q4;
                }
                synchronized (g.class) {
                    try {
                        c0156u = PARSER;
                        if (c0156u == null) {
                            c0156u = new C0156u();
                            PARSER = c0156u;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return c0156u;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final InterfaceC0158w n() {
        return this.strings_;
    }
}
