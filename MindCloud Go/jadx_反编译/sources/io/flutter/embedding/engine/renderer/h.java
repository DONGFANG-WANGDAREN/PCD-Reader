package io.flutter.embedding.engine.renderer;

import io.flutter.embedding.engine.FlutterJNI;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f6230k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final FlutterJNI f6231l;

    public h(long j4, FlutterJNI flutterJNI) {
        this.f6230k = j4;
        this.f6231l = flutterJNI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FlutterJNI flutterJNI = this.f6231l;
        if (flutterJNI.isAttached()) {
            flutterJNI.unregisterTexture(this.f6230k);
        }
    }
}
