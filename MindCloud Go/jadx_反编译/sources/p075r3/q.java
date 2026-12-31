package p075r3;

import d4.a;
import p054n1.k;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 r3.q[], still in use, count: 1, list:
  (r0v1 r3.q[]) from 0x001e: INVOKE (r0v1 r3.q[]) STATIC call: d4.a.p(java.lang.Enum[]):C3.b A[MD:(java.lang.Enum[]):C3.b (m)] (LINE:31)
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
public final class q {
    /* JADX INFO: Fake field, exist only in values array */
    DASH(0),
    /* JADX INFO: Fake field, exist only in values array */
    HLS(1),
    /* JADX INFO: Fake field, exist only in values array */
    SS(2);


    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k f8351l;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8353k;

    static {
        a.p(qVarArr);
        f8351l = new k();
    }

    public q(int i4) {
        super(str, i);
        this.f8353k = i4;
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f8352m.clone();
    }
}
