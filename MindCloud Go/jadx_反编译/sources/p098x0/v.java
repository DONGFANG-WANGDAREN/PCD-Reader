package p098x0;

import android.hardware.display.DisplayManager;
import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public abstract class v implements DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Choreographer f9210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DisplayManager f9211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile long f9212c = -9223372036854775807L;
    public volatile long d = -9223372036854775807L;

    public v(Choreographer choreographer, DisplayManager displayManager) {
        this.f9210a = choreographer;
        this.f9211b = displayManager;
    }

    public abstract void a();

    public abstract void b();

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i4) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i4) {
    }
}
