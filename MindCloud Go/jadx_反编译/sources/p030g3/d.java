package p030g3;

import A2.j;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f5663k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ d[] f5664l;

    static {
        d dVar = new d("PLAIN_TEXT", 0);
        f5663k = dVar;
        f5664l = new d[]{dVar};
    }

    public static d a(String str) {
        for (d dVar : values()) {
            dVar.getClass();
            if ("text/plain".equals(str)) {
                return dVar;
            }
        }
        throw new NoSuchFieldException(j.k("No such ClipboardContentFormat: ", str));
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f5664l.clone();
    }
}
