package androidx.datastore.preferences.protobuf;

import io.sentry.SentryLockReason;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f3653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3654b;

    public G(q0 q0Var, q0 q0Var2, M.j jVar) {
        this.f3653a = new F(q0Var, q0Var2, jVar);
        this.f3654b = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0100  */
    /* JADX WARN: Code duplicated, block: B:41:0x0109  */
    /* JADX WARN: Code duplicated, block: B:43:0x010f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0120  */
    /* JADX WARN: Code duplicated, block: B:45:0x0131  */
    /* JADX WARN: Code duplicated, block: B:47:0x0139  */
    /* JADX WARN: Code duplicated, block: B:49:0x0141  */
    /* JADX WARN: Code duplicated, block: B:50:0x014e  */
    /* JADX WARN: Code duplicated, block: B:51:0x015a  */
    /* JADX WARN: Code duplicated, block: B:53:0x015e  */
    /* JADX WARN: Code duplicated, block: B:55:0x016c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0174  */
    /* JADX WARN: Code duplicated, block: B:57:0x0181  */
    /* JADX WARN: Code duplicated, block: B:58:0x018a  */
    /* JADX WARN: Code duplicated, block: B:60:0x018e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0199  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x01be  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:69:0x01db  */
    public static int a(F f3, Object obj, Object obj2) {
        int iL0;
        int size;
        int iK0;
        int i4;
        q0 q0Var;
        int iJ0;
        int size2;
        int iK1;
        q0 q0Var2 = f3.f3650a;
        int i5 = C0153q.f3753c;
        int iL1 = 1;
        int iJ1 = C0148l.j0(1);
        n0 n0Var = q0.n;
        if (q0Var2 == n0Var) {
            iJ1 *= 2;
        }
        switch (q0Var2.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iL0 = 8;
                i4 = iL0 + iJ1;
                q0Var = f3.f3651b;
                iJ0 = C0148l.j0(2);
                if (q0Var == n0Var) {
                    iJ0 *= 2;
                }
                switch (q0Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case 2:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 3:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 4:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iL1 + iJ0 + i4;
                    case 8:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                            iL1 = iK1 + size2;
                        } else {
                            iL1 = C0148l.i0((String) obj2);
                        }
                        return iL1 + iJ0 + i4;
                    case 9:
                        iL1 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        return iL1 + iJ0 + i4;
                    case 10:
                        size2 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        iK1 = C0148l.k0(size2);
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 11:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iK1 = C0148l.k0(size2);
                        }
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 12:
                        iL1 = C0148l.k0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 13:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case SentryLockReason.ANY /* 15 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 16:
                        int iIntValue = ((Integer) obj2).intValue();
                        iL1 = C0148l.k0((iIntValue >> 31) ^ (iIntValue << 1));
                        return iL1 + iJ0 + i4;
                    case 17:
                        long jLongValue = ((Long) obj2).longValue();
                        iL1 = C0148l.l0((jLongValue >> 63) ^ (jLongValue << 1));
                        return iL1 + iJ0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 1:
                ((Float) obj).getClass();
                iL0 = 4;
                i4 = iL0 + iJ1;
                q0Var = f3.f3651b;
                iJ0 = C0148l.j0(2);
                if (q0Var == n0Var) {
                    iJ0 *= 2;
                }
                switch (q0Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case 2:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 3:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 4:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iL1 + iJ0 + i4;
                    case 8:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                            iL1 = iK1 + size2;
                        } else {
                            iL1 = C0148l.i0((String) obj2);
                        }
                        return iL1 + iJ0 + i4;
                    case 9:
                        iL1 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        return iL1 + iJ0 + i4;
                    case 10:
                        size2 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        iK1 = C0148l.k0(size2);
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 11:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iK1 = C0148l.k0(size2);
                        }
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 12:
                        iL1 = C0148l.k0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 13:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case SentryLockReason.ANY /* 15 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 16:
                        int iIntValue2 = ((Integer) obj2).intValue();
                        iL1 = C0148l.k0((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                        return iL1 + iJ0 + i4;
                    case 17:
                        long jLongValue2 = ((Long) obj2).longValue();
                        iL1 = C0148l.l0((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                        return iL1 + iJ0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 2:
                iL0 = C0148l.l0(((Long) obj).longValue());
                i4 = iL0 + iJ1;
                q0Var = f3.f3651b;
                iJ0 = C0148l.j0(2);
                if (q0Var == n0Var) {
                    iJ0 *= 2;
                }
                switch (q0Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case 2:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 3:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 4:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iL1 + iJ0 + i4;
                    case 8:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                            iL1 = iK1 + size2;
                        } else {
                            iL1 = C0148l.i0((String) obj2);
                        }
                        return iL1 + iJ0 + i4;
                    case 9:
                        iL1 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        return iL1 + iJ0 + i4;
                    case 10:
                        size2 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        iK1 = C0148l.k0(size2);
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 11:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iK1 = C0148l.k0(size2);
                        }
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 12:
                        iL1 = C0148l.k0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 13:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case SentryLockReason.ANY /* 15 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 16:
                        int iIntValue3 = ((Integer) obj2).intValue();
                        iL1 = C0148l.k0((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                        return iL1 + iJ0 + i4;
                    case 17:
                        long jLongValue3 = ((Long) obj2).longValue();
                        iL1 = C0148l.l0((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                        return iL1 + iJ0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 3:
                iL0 = C0148l.l0(((Long) obj).longValue());
                i4 = iL0 + iJ1;
                q0Var = f3.f3651b;
                iJ0 = C0148l.j0(2);
                if (q0Var == n0Var) {
                    iJ0 *= 2;
                }
                switch (q0Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case 2:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 3:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 4:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iL1 + iJ0 + i4;
                    case 8:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                            iL1 = iK1 + size2;
                        } else {
                            iL1 = C0148l.i0((String) obj2);
                        }
                        return iL1 + iJ0 + i4;
                    case 9:
                        iL1 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        return iL1 + iJ0 + i4;
                    case 10:
                        size2 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        iK1 = C0148l.k0(size2);
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 11:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iK1 = C0148l.k0(size2);
                        }
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 12:
                        iL1 = C0148l.k0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 13:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case SentryLockReason.ANY /* 15 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 16:
                        int iIntValue4 = ((Integer) obj2).intValue();
                        iL1 = C0148l.k0((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                        return iL1 + iJ0 + i4;
                    case 17:
                        long jLongValue4 = ((Long) obj2).longValue();
                        iL1 = C0148l.l0((jLongValue4 >> 63) ^ (jLongValue4 << 1));
                        return iL1 + iJ0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 4:
                iL0 = C0148l.l0(((Integer) obj).intValue());
                i4 = iL0 + iJ1;
                q0Var = f3.f3651b;
                iJ0 = C0148l.j0(2);
                if (q0Var == n0Var) {
                    iJ0 *= 2;
                }
                switch (q0Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case 2:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 3:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 4:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iL1 + iJ0 + i4;
                    case 8:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                            iL1 = iK1 + size2;
                        } else {
                            iL1 = C0148l.i0((String) obj2);
                        }
                        return iL1 + iJ0 + i4;
                    case 9:
                        iL1 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        return iL1 + iJ0 + i4;
                    case 10:
                        size2 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        iK1 = C0148l.k0(size2);
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 11:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iK1 = C0148l.k0(size2);
                        }
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 12:
                        iL1 = C0148l.k0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 13:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case SentryLockReason.ANY /* 15 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 16:
                        int iIntValue5 = ((Integer) obj2).intValue();
                        iL1 = C0148l.k0((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                        return iL1 + iJ0 + i4;
                    case 17:
                        long jLongValue5 = ((Long) obj2).longValue();
                        iL1 = C0148l.l0((jLongValue5 >> 63) ^ (jLongValue5 << 1));
                        return iL1 + iJ0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                ((Long) obj).getClass();
                iL0 = 8;
                i4 = iL0 + iJ1;
                q0Var = f3.f3651b;
                iJ0 = C0148l.j0(2);
                if (q0Var == n0Var) {
                    iJ0 *= 2;
                }
                switch (q0Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case 2:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 3:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 4:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iL1 + iJ0 + i4;
                    case 8:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                            iL1 = iK1 + size2;
                        } else {
                            iL1 = C0148l.i0((String) obj2);
                        }
                        return iL1 + iJ0 + i4;
                    case 9:
                        iL1 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        return iL1 + iJ0 + i4;
                    case 10:
                        size2 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        iK1 = C0148l.k0(size2);
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 11:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iK1 = C0148l.k0(size2);
                        }
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 12:
                        iL1 = C0148l.k0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 13:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case SentryLockReason.ANY /* 15 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 16:
                        int iIntValue6 = ((Integer) obj2).intValue();
                        iL1 = C0148l.k0((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                        return iL1 + iJ0 + i4;
                    case 17:
                        long jLongValue6 = ((Long) obj2).longValue();
                        iL1 = C0148l.l0((jLongValue6 >> 63) ^ (jLongValue6 << 1));
                        return iL1 + iJ0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj).getClass();
                iL0 = 4;
                i4 = iL0 + iJ1;
                q0Var = f3.f3651b;
                iJ0 = C0148l.j0(2);
                if (q0Var == n0Var) {
                    iJ0 *= 2;
                }
                switch (q0Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case 2:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 3:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 4:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iL1 + iJ0 + i4;
                    case 8:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                            iL1 = iK1 + size2;
                        } else {
                            iL1 = C0148l.i0((String) obj2);
                        }
                        return iL1 + iJ0 + i4;
                    case 9:
                        iL1 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        return iL1 + iJ0 + i4;
                    case 10:
                        size2 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        iK1 = C0148l.k0(size2);
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 11:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iK1 = C0148l.k0(size2);
                        }
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 12:
                        iL1 = C0148l.k0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 13:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case SentryLockReason.ANY /* 15 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 16:
                        int iIntValue7 = ((Integer) obj2).intValue();
                        iL1 = C0148l.k0((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                        return iL1 + iJ0 + i4;
                    case 17:
                        long jLongValue7 = ((Long) obj2).longValue();
                        iL1 = C0148l.l0((jLongValue7 >> 63) ^ (jLongValue7 << 1));
                        return iL1 + iJ0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Boolean) obj).getClass();
                iL0 = 1;
                i4 = iL0 + iJ1;
                q0Var = f3.f3651b;
                iJ0 = C0148l.j0(2);
                if (q0Var == n0Var) {
                    iJ0 *= 2;
                }
                switch (q0Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case 2:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 3:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 4:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iL1 + iJ0 + i4;
                    case 8:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                            iL1 = iK1 + size2;
                        } else {
                            iL1 = C0148l.i0((String) obj2);
                        }
                        return iL1 + iJ0 + i4;
                    case 9:
                        iL1 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        return iL1 + iJ0 + i4;
                    case 10:
                        size2 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        iK1 = C0148l.k0(size2);
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 11:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iK1 = C0148l.k0(size2);
                        }
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 12:
                        iL1 = C0148l.k0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 13:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case SentryLockReason.ANY /* 15 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 16:
                        int iIntValue8 = ((Integer) obj2).intValue();
                        iL1 = C0148l.k0((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                        return iL1 + iJ0 + i4;
                    case 17:
                        long jLongValue8 = ((Long) obj2).longValue();
                        iL1 = C0148l.l0((jLongValue8 >> 63) ^ (jLongValue8 << 1));
                        return iL1 + iJ0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 8:
                if (obj instanceof C0143g) {
                    size = ((C0143g) obj).size();
                    iK0 = C0148l.k0(size);
                    iL0 = size + iK0;
                } else {
                    iL0 = C0148l.i0((String) obj);
                }
                i4 = iL0 + iJ1;
                q0Var = f3.f3651b;
                iJ0 = C0148l.j0(2);
                if (q0Var == n0Var) {
                    iJ0 *= 2;
                }
                switch (q0Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case 2:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 3:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 4:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iL1 + iJ0 + i4;
                    case 8:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                            iL1 = iK1 + size2;
                        } else {
                            iL1 = C0148l.i0((String) obj2);
                        }
                        return iL1 + iJ0 + i4;
                    case 9:
                        iL1 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        return iL1 + iJ0 + i4;
                    case 10:
                        size2 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        iK1 = C0148l.k0(size2);
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 11:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iK1 = C0148l.k0(size2);
                        }
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 12:
                        iL1 = C0148l.k0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 13:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case SentryLockReason.ANY /* 15 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 16:
                        int iIntValue9 = ((Integer) obj2).intValue();
                        iL1 = C0148l.k0((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                        return iL1 + iJ0 + i4;
                    case 17:
                        long jLongValue9 = ((Long) obj2).longValue();
                        iL1 = C0148l.l0((jLongValue9 >> 63) ^ (jLongValue9 << 1));
                        return iL1 + iJ0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 9:
                iL0 = ((AbstractC0157v) ((AbstractC0137a) obj)).a(null);
                i4 = iL0 + iJ1;
                q0Var = f3.f3651b;
                iJ0 = C0148l.j0(2);
                if (q0Var == n0Var) {
                    iJ0 *= 2;
                }
                switch (q0Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case 2:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 3:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 4:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iL1 + iJ0 + i4;
                    case 8:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                            iL1 = iK1 + size2;
                        } else {
                            iL1 = C0148l.i0((String) obj2);
                        }
                        return iL1 + iJ0 + i4;
                    case 9:
                        iL1 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        return iL1 + iJ0 + i4;
                    case 10:
                        size2 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        iK1 = C0148l.k0(size2);
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 11:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iK1 = C0148l.k0(size2);
                        }
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 12:
                        iL1 = C0148l.k0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 13:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case SentryLockReason.ANY /* 15 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 16:
                        int iIntValue10 = ((Integer) obj2).intValue();
                        iL1 = C0148l.k0((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                        return iL1 + iJ0 + i4;
                    case 17:
                        long jLongValue10 = ((Long) obj2).longValue();
                        iL1 = C0148l.l0((jLongValue10 >> 63) ^ (jLongValue10 << 1));
                        return iL1 + iJ0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 10:
                size = ((AbstractC0157v) ((AbstractC0137a) obj)).a(null);
                iK0 = C0148l.k0(size);
                iL0 = size + iK0;
                i4 = iL0 + iJ1;
                q0Var = f3.f3651b;
                iJ0 = C0148l.j0(2);
                if (q0Var == n0Var) {
                    iJ0 *= 2;
                }
                switch (q0Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case 2:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 3:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 4:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iL1 + iJ0 + i4;
                    case 8:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                            iL1 = iK1 + size2;
                        } else {
                            iL1 = C0148l.i0((String) obj2);
                        }
                        return iL1 + iJ0 + i4;
                    case 9:
                        iL1 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        return iL1 + iJ0 + i4;
                    case 10:
                        size2 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        iK1 = C0148l.k0(size2);
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 11:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iK1 = C0148l.k0(size2);
                        }
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 12:
                        iL1 = C0148l.k0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 13:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case SentryLockReason.ANY /* 15 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 16:
                        int iIntValue11 = ((Integer) obj2).intValue();
                        iL1 = C0148l.k0((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                        return iL1 + iJ0 + i4;
                    case 17:
                        long jLongValue11 = ((Long) obj2).longValue();
                        iL1 = C0148l.l0((jLongValue11 >> 63) ^ (jLongValue11 << 1));
                        return iL1 + iJ0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 11:
                if (obj instanceof C0143g) {
                    size = ((C0143g) obj).size();
                    iK0 = C0148l.k0(size);
                } else {
                    size = ((byte[]) obj).length;
                    iK0 = C0148l.k0(size);
                }
                iL0 = size + iK0;
                i4 = iL0 + iJ1;
                q0Var = f3.f3651b;
                iJ0 = C0148l.j0(2);
                if (q0Var == n0Var) {
                    iJ0 *= 2;
                }
                switch (q0Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case 2:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 3:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 4:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iL1 + iJ0 + i4;
                    case 8:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                            iL1 = iK1 + size2;
                        } else {
                            iL1 = C0148l.i0((String) obj2);
                        }
                        return iL1 + iJ0 + i4;
                    case 9:
                        iL1 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        return iL1 + iJ0 + i4;
                    case 10:
                        size2 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        iK1 = C0148l.k0(size2);
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 11:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iK1 = C0148l.k0(size2);
                        }
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 12:
                        iL1 = C0148l.k0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 13:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case SentryLockReason.ANY /* 15 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 16:
                        int iIntValue12 = ((Integer) obj2).intValue();
                        iL1 = C0148l.k0((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                        return iL1 + iJ0 + i4;
                    case 17:
                        long jLongValue12 = ((Long) obj2).longValue();
                        iL1 = C0148l.l0((jLongValue12 >> 63) ^ (jLongValue12 << 1));
                        return iL1 + iJ0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 12:
                iL0 = C0148l.k0(((Integer) obj).intValue());
                i4 = iL0 + iJ1;
                q0Var = f3.f3651b;
                iJ0 = C0148l.j0(2);
                if (q0Var == n0Var) {
                    iJ0 *= 2;
                }
                switch (q0Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case 2:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 3:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 4:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iL1 + iJ0 + i4;
                    case 8:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                            iL1 = iK1 + size2;
                        } else {
                            iL1 = C0148l.i0((String) obj2);
                        }
                        return iL1 + iJ0 + i4;
                    case 9:
                        iL1 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        return iL1 + iJ0 + i4;
                    case 10:
                        size2 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        iK1 = C0148l.k0(size2);
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 11:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iK1 = C0148l.k0(size2);
                        }
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 12:
                        iL1 = C0148l.k0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 13:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case SentryLockReason.ANY /* 15 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 16:
                        int iIntValue13 = ((Integer) obj2).intValue();
                        iL1 = C0148l.k0((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                        return iL1 + iJ0 + i4;
                    case 17:
                        long jLongValue13 = ((Long) obj2).longValue();
                        iL1 = C0148l.l0((jLongValue13 >> 63) ^ (jLongValue13 << 1));
                        return iL1 + iJ0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 13:
                iL0 = C0148l.l0(((Integer) obj).intValue());
                i4 = iL0 + iJ1;
                q0Var = f3.f3651b;
                iJ0 = C0148l.j0(2);
                if (q0Var == n0Var) {
                    iJ0 *= 2;
                }
                switch (q0Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case 2:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 3:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 4:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iL1 + iJ0 + i4;
                    case 8:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                            iL1 = iK1 + size2;
                        } else {
                            iL1 = C0148l.i0((String) obj2);
                        }
                        return iL1 + iJ0 + i4;
                    case 9:
                        iL1 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        return iL1 + iJ0 + i4;
                    case 10:
                        size2 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        iK1 = C0148l.k0(size2);
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 11:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iK1 = C0148l.k0(size2);
                        }
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 12:
                        iL1 = C0148l.k0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 13:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case SentryLockReason.ANY /* 15 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 16:
                        int iIntValue14 = ((Integer) obj2).intValue();
                        iL1 = C0148l.k0((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                        return iL1 + iJ0 + i4;
                    case 17:
                        long jLongValue14 = ((Long) obj2).longValue();
                        iL1 = C0148l.l0((jLongValue14 >> 63) ^ (jLongValue14 << 1));
                        return iL1 + iJ0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 14:
                ((Integer) obj).getClass();
                iL0 = 4;
                i4 = iL0 + iJ1;
                q0Var = f3.f3651b;
                iJ0 = C0148l.j0(2);
                if (q0Var == n0Var) {
                    iJ0 *= 2;
                }
                switch (q0Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case 2:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 3:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 4:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iL1 + iJ0 + i4;
                    case 8:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                            iL1 = iK1 + size2;
                        } else {
                            iL1 = C0148l.i0((String) obj2);
                        }
                        return iL1 + iJ0 + i4;
                    case 9:
                        iL1 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        return iL1 + iJ0 + i4;
                    case 10:
                        size2 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        iK1 = C0148l.k0(size2);
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 11:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iK1 = C0148l.k0(size2);
                        }
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 12:
                        iL1 = C0148l.k0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 13:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case SentryLockReason.ANY /* 15 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 16:
                        int iIntValue15 = ((Integer) obj2).intValue();
                        iL1 = C0148l.k0((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                        return iL1 + iJ0 + i4;
                    case 17:
                        long jLongValue15 = ((Long) obj2).longValue();
                        iL1 = C0148l.l0((jLongValue15 >> 63) ^ (jLongValue15 << 1));
                        return iL1 + iJ0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case SentryLockReason.ANY /* 15 */:
                ((Long) obj).getClass();
                iL0 = 8;
                i4 = iL0 + iJ1;
                q0Var = f3.f3651b;
                iJ0 = C0148l.j0(2);
                if (q0Var == n0Var) {
                    iJ0 *= 2;
                }
                switch (q0Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case 2:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 3:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 4:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iL1 + iJ0 + i4;
                    case 8:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                            iL1 = iK1 + size2;
                        } else {
                            iL1 = C0148l.i0((String) obj2);
                        }
                        return iL1 + iJ0 + i4;
                    case 9:
                        iL1 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        return iL1 + iJ0 + i4;
                    case 10:
                        size2 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        iK1 = C0148l.k0(size2);
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 11:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iK1 = C0148l.k0(size2);
                        }
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 12:
                        iL1 = C0148l.k0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 13:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case SentryLockReason.ANY /* 15 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 16:
                        int iIntValue16 = ((Integer) obj2).intValue();
                        iL1 = C0148l.k0((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                        return iL1 + iJ0 + i4;
                    case 17:
                        long jLongValue16 = ((Long) obj2).longValue();
                        iL1 = C0148l.l0((jLongValue16 >> 63) ^ (jLongValue16 << 1));
                        return iL1 + iJ0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 16:
                int iIntValue17 = ((Integer) obj).intValue();
                iL0 = C0148l.k0((iIntValue17 >> 31) ^ (iIntValue17 << 1));
                i4 = iL0 + iJ1;
                q0Var = f3.f3651b;
                iJ0 = C0148l.j0(2);
                if (q0Var == n0Var) {
                    iJ0 *= 2;
                }
                switch (q0Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case 2:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 3:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 4:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iL1 + iJ0 + i4;
                    case 8:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                            iL1 = iK1 + size2;
                        } else {
                            iL1 = C0148l.i0((String) obj2);
                        }
                        return iL1 + iJ0 + i4;
                    case 9:
                        iL1 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        return iL1 + iJ0 + i4;
                    case 10:
                        size2 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        iK1 = C0148l.k0(size2);
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 11:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iK1 = C0148l.k0(size2);
                        }
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 12:
                        iL1 = C0148l.k0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 13:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case SentryLockReason.ANY /* 15 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 16:
                        int iIntValue18 = ((Integer) obj2).intValue();
                        iL1 = C0148l.k0((iIntValue18 >> 31) ^ (iIntValue18 << 1));
                        return iL1 + iJ0 + i4;
                    case 17:
                        long jLongValue17 = ((Long) obj2).longValue();
                        iL1 = C0148l.l0((jLongValue17 >> 63) ^ (jLongValue17 << 1));
                        return iL1 + iJ0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 17:
                long jLongValue18 = ((Long) obj).longValue();
                iL0 = C0148l.l0((jLongValue18 >> 63) ^ (jLongValue18 << 1));
                i4 = iL0 + iJ1;
                q0Var = f3.f3651b;
                iJ0 = C0148l.j0(2);
                if (q0Var == n0Var) {
                    iJ0 *= 2;
                }
                switch (q0Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case 2:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 3:
                        iL1 = C0148l.l0(((Long) obj2).longValue());
                        return iL1 + iJ0 + i4;
                    case 4:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_FIELD_NUMBER /* 5 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Boolean) obj2).getClass();
                        return iL1 + iJ0 + i4;
                    case 8:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                            iL1 = iK1 + size2;
                        } else {
                            iL1 = C0148l.i0((String) obj2);
                        }
                        return iL1 + iJ0 + i4;
                    case 9:
                        iL1 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        return iL1 + iJ0 + i4;
                    case 10:
                        size2 = ((AbstractC0157v) ((AbstractC0137a) obj2)).a(null);
                        iK1 = C0148l.k0(size2);
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 11:
                        if (obj2 instanceof C0143g) {
                            size2 = ((C0143g) obj2).size();
                            iK1 = C0148l.k0(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            iK1 = C0148l.k0(size2);
                        }
                        iL1 = iK1 + size2;
                        return iL1 + iJ0 + i4;
                    case 12:
                        iL1 = C0148l.k0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 13:
                        iL1 = C0148l.l0(((Integer) obj2).intValue());
                        return iL1 + iJ0 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iL1 = 4;
                        return iL1 + iJ0 + i4;
                    case SentryLockReason.ANY /* 15 */:
                        ((Long) obj2).getClass();
                        iL1 = 8;
                        return iL1 + iJ0 + i4;
                    case 16:
                        int iIntValue19 = ((Integer) obj2).intValue();
                        iL1 = C0148l.k0((iIntValue19 >> 31) ^ (iIntValue19 << 1));
                        return iL1 + iJ0 + i4;
                    case 17:
                        long jLongValue19 = ((Long) obj2).longValue();
                        iL1 = C0148l.l0((jLongValue19 >> 63) ^ (jLongValue19 << 1));
                        return iL1 + iJ0 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }
}
