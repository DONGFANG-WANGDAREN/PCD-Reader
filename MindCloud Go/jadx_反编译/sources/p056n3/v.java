package p056n3;

import d4.a;
import p054n1.k;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 n3.v[], still in use, count: 1, list:
  (r0v1 n3.v[]) from 0x0016: INVOKE (r0v1 n3.v[]) STATIC call: d4.a.p(java.lang.Enum[]):C3.b A[MD:(java.lang.Enum[]):C3.b (m)] (LINE:23)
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
public final class v {
    /* JADX INFO: Fake field, exist only in values array */
    CAMERA(0),
    /* JADX INFO: Fake field, exist only in values array */
    GALLERY(1);


    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k f7647l;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f7649k;

    static {
        a.p(vVarArr);
        f7647l = new k();
    }

    public v(int i4) {
        super(str, i);
        this.f7649k = i4;
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f7648m.clone();
    }
}
