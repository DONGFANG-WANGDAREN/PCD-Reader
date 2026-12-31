package K3;

import io.sentry.android.replay.capture.BaseCaptureStrategy;

/* JADX INFO: loaded from: classes.dex */
public final class k extends n implements R3.c, R3.d {
    public k(String str, String str2) {
        super(b.f884k, BaseCaptureStrategy.class, str, str2, 0);
    }

    @Override // R3.c
    public final void a() {
        if (this.f896q) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        R3.a aVarD = d();
        if (aVarD == this) {
            throw new I3.a("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ((k) ((R3.d) aVarD)).a();
    }

    @Override // K3.c
    public final R3.a b() {
        s.f901a.getClass();
        return this;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        a();
        throw null;
    }
}
