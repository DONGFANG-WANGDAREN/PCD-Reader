package p098x0;

import X.AbstractC0126a;
import X.G;
import android.view.Choreographer;
import android.view.Display;

/* JADX INFO: loaded from: classes.dex */
public final class w extends v implements Choreographer.FrameCallback {
    @Override // p098x0.v
    public final void a() {
        long refreshRate;
        this.f9211b.registerDisplayListener(this, G.o(null));
        this.f9210a.postFrameCallback(this);
        Display display = this.f9211b.getDisplay(0);
        if (display != null) {
            refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
        } else {
            AbstractC0126a.s("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            refreshRate = -9223372036854775807L;
        }
        this.d = refreshRate;
    }

    @Override // p098x0.v
    public final void b() {
        this.f9211b.unregisterDisplayListener(this);
        this.f9210a.removeFrameCallback(this);
        this.f9212c = -9223372036854775807L;
        this.d = -9223372036854775807L;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j4) {
        this.f9212c = j4;
        this.f9210a.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i4) {
        long refreshRate;
        if (i4 == 0) {
            this.f9210a.postFrameCallback(this);
            Display display = this.f9211b.getDisplay(0);
            if (display != null) {
                refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            } else {
                AbstractC0126a.s("VideoFrameReleaseHelper", "Unable to query display refresh rate");
                refreshRate = -9223372036854775807L;
            }
            this.d = refreshRate;
        }
    }
}
