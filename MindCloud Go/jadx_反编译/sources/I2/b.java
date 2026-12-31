package I2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f607k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f608l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f609m;
    public static final /* synthetic */ b[] n;

    static {
        b bVar = new b("NONE", 0);
        f607k = bVar;
        b bVar2 = new b("PAUSE", 1);
        f608l = bVar2;
        b bVar3 = new b("PAUSE_RESUME", 2);
        f609m = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        n = bVarArr;
        d4.a.p(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) n.clone();
    }
}
