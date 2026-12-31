package U3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: U3.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0115o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2390b = AtomicIntegerFieldUpdater.newUpdater(C0115o.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f2391a;

    public C0115o(Throwable th, boolean z4) {
        this.f2391a = th;
        this._handled$volatile = z4 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f2391a + ']';
    }
}
