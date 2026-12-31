package X;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f2784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f2785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f2786c;

    public p(q qVar, v0.f fVar, Executor executor) {
        this.f2786c = qVar;
        this.f2784a = new WeakReference(fVar);
        this.f2785b = executor;
    }
}
