package M;

import androidx.datastore.preferences.protobuf.AbstractC0155t;
import androidx.datastore.preferences.protobuf.AbstractC0157v;
import androidx.datastore.preferences.protobuf.C0145i;
import androidx.datastore.preferences.protobuf.C0147k;
import androidx.datastore.preferences.protobuf.C0150n;
import androidx.datastore.preferences.protobuf.C0156u;
import androidx.datastore.preferences.protobuf.C0161z;
import androidx.datastore.preferences.protobuf.H;
import androidx.datastore.preferences.protobuf.Q;
import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.U;
import androidx.datastore.preferences.protobuf.V;
import androidx.datastore.preferences.protobuf.b0;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AbstractC0157v {
    private static final e DEFAULT_INSTANCE;
    private static volatile Q PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private H preferences_ = H.f3655l;

    static {
        e eVar = new e();
        DEFAULT_INSTANCE = eVar;
        AbstractC0157v.j(e.class, eVar);
    }

    public static H l(e eVar) {
        H h5 = eVar.preferences_;
        if (!h5.f3656k) {
            eVar.preferences_ = h5.b();
        }
        return eVar.preferences_;
    }

    public static c n() {
        return (c) ((AbstractC0155t) DEFAULT_INSTANCE.c(5));
    }

    public static e o(FileInputStream fileInputStream) {
        e eVar = DEFAULT_INSTANCE;
        C0145i c0145i = new C0145i(fileInputStream);
        C0150n c0150nA = C0150n.a();
        AbstractC0157v abstractC0157vI = eVar.i();
        try {
            S s4 = S.f3677c;
            s4.getClass();
            V vA = s4.a(abstractC0157vI.getClass());
            C0147k c0147k = c0145i.f3737b;
            if (c0147k == null) {
                c0147k = new C0147k(c0145i);
            }
            vA.g(abstractC0157vI, c0147k, c0150nA);
            vA.d(abstractC0157vI);
            if (AbstractC0157v.f(abstractC0157vI, true)) {
                return (e) abstractC0157vI;
            }
            throw new C0161z(new b0().getMessage());
        } catch (b0 e5) {
            throw new C0161z(e5.getMessage());
        } catch (C0161z e6) {
            if (e6.f3780k) {
                throw new C0161z(e6.getMessage(), e6);
            }
            throw e6;
        } catch (IOException e7) {
            if (e7.getCause() instanceof C0161z) {
                throw ((C0161z) e7.getCause());
            }
            throw new C0161z(e7.getMessage(), e7);
        } catch (RuntimeException e8) {
            if (e8.getCause() instanceof C0161z) {
                throw ((C0161z) e8.getCause());
            }
            throw e8;
        }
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
                return new U(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", d.f1193a});
            case 3:
                return new e();
            case 4:
                return new c(DEFAULT_INSTANCE);
            case j.STRING_FIELD_NUMBER /* 5 */:
                return DEFAULT_INSTANCE;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                Q q4 = PARSER;
                if (q4 != null) {
                    return q4;
                }
                synchronized (e.class) {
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

    public final Map m() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
