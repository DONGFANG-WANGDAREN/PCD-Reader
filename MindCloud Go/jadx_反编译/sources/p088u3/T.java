package p088u3;

import d4.a;
import p054n1.k;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 u3.T[], still in use, count: 1, list:
  (r0v1 u3.T[]) from 0x004f: INVOKE (r0v1 u3.T[]) STATIC call: d4.a.p(java.lang.Enum[]):C3.b A[MD:(java.lang.Enum[]):C3.b (m)] (LINE:80)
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
public final class T {
    /* JADX INFO: Fake field, exist only in values array */
    SYSTEM_BARS(0),
    /* JADX INFO: Fake field, exist only in values array */
    DISPLAY_CUTOUT(1),
    /* JADX INFO: Fake field, exist only in values array */
    CAPTION_BAR(2),
    /* JADX INFO: Fake field, exist only in values array */
    IME(3),
    /* JADX INFO: Fake field, exist only in values array */
    MANDATORY_SYSTEM_GESTURES(4),
    /* JADX INFO: Fake field, exist only in values array */
    NAVIGATION_BARS(5),
    /* JADX INFO: Fake field, exist only in values array */
    STATUS_BARS(6),
    /* JADX INFO: Fake field, exist only in values array */
    SYSTEM_GESTURES(7),
    /* JADX INFO: Fake field, exist only in values array */
    TAPPABLE_ELEMENT(8);


    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k f8727l;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8729k;

    static {
        a.p(tArr);
        f8727l = new k();
    }

    public T(int i4) {
        super(str, i);
        this.f8729k = i4;
    }

    public static T valueOf(String str) {
        return (T) Enum.valueOf(T.class, str);
    }

    public static T[] values() {
        return (T[]) f8728m.clone();
    }
}
