package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k f3807k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k f3808l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final k f3809m;
    public static final k n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final k f3810o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ k[] f3811p;

    static {
        k kVar = new k("DESTROYED", 0);
        f3807k = kVar;
        k kVar2 = new k("INITIALIZED", 1);
        f3808l = kVar2;
        k kVar3 = new k("CREATED", 2);
        f3809m = kVar3;
        k kVar4 = new k("STARTED", 3);
        n = kVar4;
        k kVar5 = new k("RESUMED", 4);
        f3810o = kVar5;
        f3811p = new k[]{kVar, kVar2, kVar3, kVar4, kVar5};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f3811p.clone();
    }
}
