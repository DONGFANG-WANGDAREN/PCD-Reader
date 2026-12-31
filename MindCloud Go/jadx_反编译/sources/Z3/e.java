package Z3;

/* JADX INFO: loaded from: classes.dex */
public final class e extends RuntimeException {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final transient p106z3.h f3289k;

    public e(p106z3.h hVar) {
        this.f3289k = hVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.f3289k.toString();
    }
}
