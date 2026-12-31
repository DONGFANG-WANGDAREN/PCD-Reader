package p088u3;

import d4.a;
import p054n1.k;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 u3.j[], still in use, count: 1, list:
  (r0v1 u3.j[]) from 0x0042: INVOKE (r0v1 u3.j[]) STATIC call: d4.a.p(java.lang.Enum[]):C3.b A[MD:(java.lang.Enum[]):C3.b (m)] (LINE:67)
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
/* JADX INFO: renamed from: u3.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0351j {
    DEBUG(0),
    ERROR(1),
    LOG(2),
    TIP(3),
    WARNING(4),
    UNKNOWN(5);


    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k f8752l;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8759k;

    static {
        a.p(enumC0351jArr);
        f8752l = new k();
    }

    public EnumC0351j(int i4) {
        super(str, i);
        this.f8759k = i4;
    }

    public static EnumC0351j valueOf(String str) {
        return (EnumC0351j) Enum.valueOf(EnumC0351j.class, str);
    }

    public static EnumC0351j[] values() {
        return (EnumC0351j[]) f8758s.clone();
    }
}
