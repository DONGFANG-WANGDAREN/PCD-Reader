package Z3;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f3311a = 0;

    static {
        Object objE;
        Object objE2;
        Exception exc = new Exception();
        String simpleName = p000a.a.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            objE = B3.a.class.getCanonicalName();
        } catch (Throwable th) {
            objE = p095w1.g.e(th);
        }
        if (p097w3.e.a(objE) != null) {
            objE = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            objE2 = s.class.getCanonicalName();
        } catch (Throwable th2) {
            objE2 = p095w1.g.e(th2);
        }
        if (p097w3.e.a(objE2) != null) {
            objE2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
