package I2;

import L1.g;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 I2.a[], still in use, count: 1, list:
  (r0v1 I2.a[]) from 0x0067: INVOKE (r0v1 I2.a[]) STATIC call: d4.a.p(java.lang.Enum[]):C3.b A[MD:(java.lang.Enum[]):C3.b (m), WRAPPED] (LINE:104)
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
public final class a {
    AacLc("aacLc"),
    AacEld("aacEld"),
    AacHe("aacHe"),
    /* JADX INFO: Fake field, exist only in values array */
    AmrNb("amrNb"),
    /* JADX INFO: Fake field, exist only in values array */
    AmrWb("amrWb"),
    /* JADX INFO: Fake field, exist only in values array */
    Flac("flac"),
    /* JADX INFO: Fake field, exist only in values array */
    Pcm16bits("pcm16bits"),
    /* JADX INFO: Fake field, exist only in values array */
    Opus("opus"),
    /* JADX INFO: Fake field, exist only in values array */
    Wav("wav");


    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final g f601l = new g();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ C3.b f605q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f606k;

    static {
        f605q = d4.a.p(new a[]{r0, r1, r2, new a("amrNb"), new a("amrWb"), new a("flac"), new a("pcm16bits"), new a("opus"), new a("wav")});
    }

    public a(String str) {
        super(str, i);
        this.f606k = str;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f604p.clone();
    }
}
