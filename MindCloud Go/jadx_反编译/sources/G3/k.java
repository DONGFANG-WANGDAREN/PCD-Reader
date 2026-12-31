package G3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k f494k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ k[] f495l;

    static {
        k kVar = new k("TOP_DOWN", 0);
        f494k = kVar;
        k[] kVarArr = {kVar, new k("BOTTOM_UP", 1)};
        f495l = kVarArr;
        d4.a.p(kVarArr);
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f495l.clone();
    }
}
