package U3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: U3.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0120u {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final EnumC0120u f2398k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final EnumC0120u f2399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ EnumC0120u[] f2400m;

    static {
        EnumC0120u enumC0120u = new EnumC0120u("DEFAULT", 0);
        f2398k = enumC0120u;
        EnumC0120u enumC0120u2 = new EnumC0120u("LAZY", 1);
        EnumC0120u enumC0120u3 = new EnumC0120u("ATOMIC", 2);
        f2399l = enumC0120u3;
        EnumC0120u[] enumC0120uArr = {enumC0120u, enumC0120u2, enumC0120u3, new EnumC0120u("UNDISPATCHED", 3)};
        f2400m = enumC0120uArr;
        d4.a.p(enumC0120uArr);
    }

    public static EnumC0120u valueOf(String str) {
        return (EnumC0120u) Enum.valueOf(EnumC0120u.class, str);
    }

    public static EnumC0120u[] values() {
        return (EnumC0120u[]) f2400m.clone();
    }
}
