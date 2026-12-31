package p056n3;

import d4.a;
import p053n0.K;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 n3.t[], still in use, count: 1, list:
  (r0v1 n3.t[]) from 0x0016: INVOKE (r0v1 n3.t[]) STATIC call: d4.a.p(java.lang.Enum[]):C3.b A[MD:(java.lang.Enum[]):C3.b (m)] (LINE:23)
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
public final class t {
    /* JADX INFO: Fake field, exist only in values array */
    REAR(0),
    /* JADX INFO: Fake field, exist only in values array */
    FRONT(1);


    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final K f7642l;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f7644k;

    static {
        a.p(tVarArr);
        f7642l = new K();
    }

    public t(int i4) {
        super(str, i);
        this.f7644k = i4;
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f7643m.clone();
    }
}
