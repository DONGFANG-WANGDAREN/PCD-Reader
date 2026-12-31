package p088u3;

import d4.a;
import p054n1.k;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 u3.n[], still in use, count: 1, list:
  (r0v1 u3.n[]) from 0x002e: INVOKE (r0v1 u3.n[]) STATIC call: d4.a.p(java.lang.Enum[]):C3.b A[MD:(java.lang.Enum[]):C3.b (m)] (LINE:47)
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
/* JADX INFO: renamed from: u3.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0355n {
    OPEN(0),
    OPEN_MULTIPLE(1),
    SAVE(2),
    UNKNOWN(3);


    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k f8764l;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8769k;

    static {
        a.p(enumC0355nArr);
        f8764l = new k();
    }

    public EnumC0355n(int i4) {
        super(str, i);
        this.f8769k = i4;
    }

    public static EnumC0355n valueOf(String str) {
        return (EnumC0355n) Enum.valueOf(EnumC0355n.class, str);
    }

    public static EnumC0355n[] values() {
        return (EnumC0355n[]) f8768q.clone();
    }
}
