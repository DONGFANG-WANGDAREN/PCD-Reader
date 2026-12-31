package p075r3;

import d4.a;
import p053n0.K;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 r3.o[], still in use, count: 1, list:
  (r0v1 r3.o[]) from 0x0038: INVOKE (r0v1 r3.o[]) STATIC call: d4.a.p(java.lang.Enum[]):C3.b A[MD:(java.lang.Enum[]):C3.b (m)] (LINE:57)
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
public final class o {
    IDLE(0),
    BUFFERING(1),
    READY(2),
    ENDED(3),
    UNKNOWN(4);


    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final K f8344l;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8350k;

    static {
        a.p(oVarArr);
        f8344l = new K();
    }

    public o(int i4) {
        super(str, i);
        this.f8350k = i4;
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f8349r.clone();
    }
}
