package U3;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: U3.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0108h extends C0115o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2380c = AtomicIntegerFieldUpdater.newUpdater(C0108h.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public C0108h(C0107g c0107g, Throwable th, boolean z4) {
        if (th == null) {
            th = new CancellationException("Continuation " + c0107g + " was cancelled normally");
        }
        super(th, z4);
        this._resumed$volatile = 0;
    }
}
