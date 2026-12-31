package p097w3;

import d4.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ b[] f9079k;

    /* JADX INFO: Fake field, exist only in values array */
    b EF5;

    static {
        b[] bVarArr = {new b("SYNCHRONIZED", 0), new b("PUBLICATION", 1), new b("NONE", 2)};
        f9079k = bVarArr;
        a.p(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f9079k.clone();
    }
}
