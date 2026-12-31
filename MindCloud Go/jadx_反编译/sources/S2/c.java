package S2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f1808k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c f1809l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f1810m;
    public static final c n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ c[] f1811o;

    static {
        c cVar = new c("GRANTED", 0);
        f1808k = cVar;
        c cVar2 = new c("UPGRADE_TO_FINE", 1);
        f1809l = cVar2;
        c cVar3 = new c("DENIED", 2);
        f1810m = cVar3;
        c cVar4 = new c("ERROR_NO_ACTIVITY", 3);
        n = cVar4;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4};
        f1811o = cVarArr;
        d4.a.p(cVarArr);
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f1811o.clone();
    }
}
