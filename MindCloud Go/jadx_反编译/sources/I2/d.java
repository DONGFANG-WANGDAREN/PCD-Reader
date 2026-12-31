package I2;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 I2.d[], still in use, count: 1, list:
  (r0v1 I2.d[]) from 0x0024: INVOKE (r0v1 I2.d[]) STATIC call: d4.a.p(java.lang.Enum[]):C3.b A[MD:(java.lang.Enum[]):C3.b (m)] (LINE:37)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    PAUSE(0),
    RECORD(1),
    STOP(2);


    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f628k;

    static {
        d4.a.p(dVarArr);
    }

    public d(int i4) {
        super(str, i);
        this.f628k = i4;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f627o.clone();
    }
}
