package f4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f5368k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ e[] f5369l;

    static {
        e eVar = new e("MEDIA_PLAYER", 0);
        f5368k = eVar;
        e[] eVarArr = {eVar, new e("LOW_LATENCY", 1)};
        f5369l = eVarArr;
        d4.a.p(eVarArr);
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f5369l.clone();
    }
}
