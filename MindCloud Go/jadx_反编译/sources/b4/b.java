package b4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f4373k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f4374l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f4375m;
    public static final b n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f4376o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ b[] f4377p;

    static {
        b bVar = new b("CPU_ACQUIRED", 0);
        f4373k = bVar;
        b bVar2 = new b("BLOCKING", 1);
        f4374l = bVar2;
        b bVar3 = new b("PARKING", 2);
        f4375m = bVar3;
        b bVar4 = new b("DORMANT", 3);
        n = bVar4;
        b bVar5 = new b("TERMINATED", 4);
        f4376o = bVar5;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5};
        f4377p = bVarArr;
        d4.a.p(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f4377p.clone();
    }
}
