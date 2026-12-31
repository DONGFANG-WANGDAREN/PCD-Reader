package p088u3;

import d4.a;
import p053n0.K;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 u3.q[], still in use, count: 1, list:
  (r0v1 u3.q[]) from 0x001e: INVOKE (r0v1 u3.q[]) STATIC call: d4.a.p(java.lang.Enum[]):C3.b A[MD:(java.lang.Enum[]):C3.b (m)] (LINE:31)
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
/* JADX INFO: renamed from: u3.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0358q {
    /* JADX INFO: Fake field, exist only in values array */
    ALWAYS_ALLOW(0),
    /* JADX INFO: Fake field, exist only in values array */
    COMPATIBILITY_MODE(1),
    /* JADX INFO: Fake field, exist only in values array */
    NEVER_ALLOW(2);


    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final K f8774l;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8776k;

    static {
        a.p(enumC0358qArr);
        f8774l = new K();
    }

    public EnumC0358q(int i4) {
        super(str, i);
        this.f8776k = i4;
    }

    public static EnumC0358q valueOf(String str) {
        return (EnumC0358q) Enum.valueOf(EnumC0358q.class, str);
    }

    public static EnumC0358q[] values() {
        return (EnumC0358q[]) f8775m.clone();
    }
}
