package p087u2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public abstract class k implements e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final g f8661k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ k[] f8662l;

    static {
        g gVar = new g();
        f8661k = gVar;
        f8662l = new k[]{gVar, new k() { // from class: u2.h
            @Override // p087u2.e
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new k() { // from class: u2.i
            @Override // p087u2.e
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new k() { // from class: u2.j
            @Override // p087u2.e
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f8662l.clone();
    }
}
