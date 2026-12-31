package io.flutter.view;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class B implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f6412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C f6413b;

    public B(C c5, long j4) {
        this.f6413b = c5;
        this.f6412a = j4;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j4) {
        long jNanoTime = System.nanoTime() - j4;
        long j5 = jNanoTime < 0 ? 0L : jNanoTime;
        C c5 = this.f6413b;
        c5.f6417b.onVsync(j5, c5.f6416a, this.f6412a);
        c5.f6418c = this;
    }
}
