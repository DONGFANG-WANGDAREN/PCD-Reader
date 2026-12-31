package p098x0;

import X.G;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Choreographer;
import android.view.Choreographer$VsyncCallback;
import p089v.j;

/* JADX INFO: loaded from: classes.dex */
public final class x extends v implements Choreographer$VsyncCallback {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f9213e;

    public x(Choreographer choreographer, DisplayManager displayManager) {
        super(choreographer, displayManager);
        this.f9213e = G.o(null);
    }

    @Override // p098x0.v
    public final void a() {
        this.f9211b.registerDisplayListener(this, G.o(null));
        this.f9210a.postVsyncCallback(this);
    }

    @Override // p098x0.v
    public final void b() {
        this.f9211b.unregisterDisplayListener(this);
        this.f9213e.removeCallbacksAndMessages(null);
        this.f9210a.removeVsyncCallback(this);
        this.f9212c = -9223372036854775807L;
        this.d = -9223372036854775807L;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i4) {
        if (i4 == 0) {
            this.f9210a.postVsyncCallback(this);
        }
    }

    public final void onVsync(Choreographer.FrameData frameData) {
        this.f9212c = frameData.getFrameTimeNanos();
        Choreographer.FrameTimeline[] frameTimelines = frameData.getFrameTimelines();
        if (frameTimelines.length >= 2) {
            long expectedPresentationTimeNanos = frameTimelines[1].getExpectedPresentationTimeNanos() - frameTimelines[0].getExpectedPresentationTimeNanos();
            this.d = expectedPresentationTimeNanos != 0 ? expectedPresentationTimeNanos : -9223372036854775807L;
        } else {
            this.d = -9223372036854775807L;
        }
        this.f9213e.postDelayed(new j(3, this), 500L);
    }
}
