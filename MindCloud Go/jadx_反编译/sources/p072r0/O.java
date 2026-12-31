package p072r0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final O f8096k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final O f8097l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final O f8098m;
    public static final /* synthetic */ O[] n;

    static {
        O o4 = new O("PASS_THROUGH", 0);
        f8096k = o4;
        O o5 = new O("DISCARD_AFTER_NEXT_SAMPLE_METADATA", 1);
        f8097l = o5;
        O o6 = new O("DISCARDING", 2);
        f8098m = o6;
        n = new O[]{o4, o5, o6};
    }

    public static O valueOf(String str) {
        return (O) Enum.valueOf(O.class, str);
    }

    public static O[] values() {
        return (O[]) n.clone();
    }
}
