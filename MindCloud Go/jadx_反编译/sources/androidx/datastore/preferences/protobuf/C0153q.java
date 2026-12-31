package androidx.datastore.preferences.protobuf;

import io.sentry.SentryLockReason;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0153q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f3753c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X f3754a = X.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3755b;

    static {
        new C0153q(0);
    }

    public C0153q() {
    }

    public static void b(C0148l c0148l, q0 q0Var, int i4, Object obj) {
        if (q0Var == q0.n) {
            c0148l.C0(i4, 3);
            ((AbstractC0137a) obj).b(c0148l);
            c0148l.C0(i4, 4);
        }
        c0148l.C0(i4, q0Var.f3760l);
        switch (q0Var.ordinal()) {
            case 0:
                c0148l.w0(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                c0148l.u0(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                c0148l.G0(((Long) obj).longValue());
                break;
            case 3:
                c0148l.G0(((Long) obj).longValue());
                break;
            case 4:
                c0148l.y0(((Integer) obj).intValue());
                break;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                c0148l.w0(((Long) obj).longValue());
                break;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                c0148l.u0(((Integer) obj).intValue());
                break;
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                c0148l.o0(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof C0143g)) {
                    c0148l.B0((String) obj);
                } else {
                    c0148l.s0((C0143g) obj);
                }
                break;
            case 9:
                ((AbstractC0137a) obj).b(c0148l);
                break;
            case 10:
                AbstractC0137a abstractC0137a = (AbstractC0137a) obj;
                c0148l.getClass();
                c0148l.E0(((AbstractC0157v) abstractC0137a).a(null));
                abstractC0137a.b(c0148l);
                break;
            case 11:
                if (!(obj instanceof C0143g)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    c0148l.E0(length);
                    c0148l.p0(bArr, 0, length);
                } else {
                    c0148l.s0((C0143g) obj);
                }
                break;
            case 12:
                c0148l.E0(((Integer) obj).intValue());
                break;
            case 13:
                c0148l.y0(((Integer) obj).intValue());
                break;
            case 14:
                c0148l.u0(((Integer) obj).intValue());
                break;
            case SentryLockReason.ANY /* 15 */:
                c0148l.w0(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                c0148l.E0((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                c0148l.G0((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public final void a() {
        if (this.f3755b) {
            return;
        }
        X x = this.f3754a;
        int size = x.f3689k.size();
        for (int i4 = 0; i4 < size; i4++) {
            Map.Entry entryC = x.c(i4);
            if (entryC.getValue() instanceof AbstractC0157v) {
                AbstractC0157v abstractC0157v = (AbstractC0157v) entryC.getValue();
                abstractC0157v.getClass();
                S s4 = S.f3677c;
                s4.getClass();
                s4.a(abstractC0157v.getClass()).d(abstractC0157v);
                abstractC0157v.h();
            }
        }
        if (!x.f3691m) {
            if (x.f3689k.size() > 0) {
                x.c(0).getKey().getClass();
                throw new ClassCastException();
            }
            Iterator it = x.d().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!x.f3691m) {
            x.f3690l = x.f3690l.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(x.f3690l);
            x.f3692o = x.f3692o.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(x.f3692o);
            x.f3691m = true;
        }
        this.f3755b = true;
    }

    public final Object clone() {
        C0153q c0153q = new C0153q();
        X x = this.f3754a;
        if (x.f3689k.size() > 0) {
            Map.Entry entryC = x.c(0);
            if (entryC.getKey() != null) {
                throw new ClassCastException();
            }
            entryC.getValue();
            throw null;
        }
        Iterator it = x.d().iterator();
        if (!it.hasNext()) {
            return c0153q;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            throw new ClassCastException();
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0153q) {
            return this.f3754a.equals(((C0153q) obj).f3754a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3754a.hashCode();
    }

    public C0153q(int i4) {
        a();
        a();
    }
}
