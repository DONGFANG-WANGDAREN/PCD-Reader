package Y3;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class a extends CancellationException {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final transient Object f3164k;

    public a(X3.e eVar) {
        super("Flow was aborted, no more elements needed");
        this.f3164k = eVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
