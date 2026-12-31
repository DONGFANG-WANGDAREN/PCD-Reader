package T2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f1996k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f1997l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f1998m;
    public static final b n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final b f1999o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ b[] f2000p;

    static {
        b bVar = new b("WIFI_AP_STATE_DISABLING", 0);
        f1996k = bVar;
        b bVar2 = new b("WIFI_AP_STATE_DISABLED", 1);
        f1997l = bVar2;
        b bVar3 = new b("WIFI_AP_STATE_ENABLING", 2);
        f1998m = bVar3;
        b bVar4 = new b("WIFI_AP_STATE_ENABLED", 3);
        n = bVar4;
        b bVar5 = new b("WIFI_AP_STATE_FAILED", 4);
        f1999o = bVar5;
        f2000p = new b[]{bVar, bVar2, bVar3, bVar4, bVar5};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f2000p.clone();
    }
}
