package Y1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f3122k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f3123l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f3124m;
    public static final /* synthetic */ a[] n;

    static {
        a aVar = new a("WIDTH", 0);
        f3122k = aVar;
        a aVar2 = new a("HEIGHT", 1);
        f3123l = aVar2;
        a aVar3 = new a("BOTH", 2);
        f3124m = aVar3;
        n = new a[]{aVar, aVar2, aVar3};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) n.clone();
    }
}
