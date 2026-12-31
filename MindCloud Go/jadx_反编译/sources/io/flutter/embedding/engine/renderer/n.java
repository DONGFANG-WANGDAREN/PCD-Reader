package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$GLTextureConsumer;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.z;

/* JADX INFO: loaded from: classes.dex */
public final class n implements TextureRegistry$SurfaceProducer, TextureRegistry$GLTextureConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6260c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Surface f6261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f6262f;
    public final Handler g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final FlutterJNI f6263h;

    public n(long j4, Handler handler, FlutterJNI flutterJNI, g gVar) {
        this.f6258a = j4;
        this.g = handler;
        this.f6263h = flutterJNI;
        this.f6262f = gVar;
    }

    public final void finalize() throws Throwable {
        try {
            if (this.d) {
                return;
            }
            release();
            this.g.post(new h(this.f6258a, this.f6263h));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final Surface getForcedNewSurface() {
        this.f6261e = null;
        return getSurface();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getHeight() {
        return this.f6260c;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final Surface getSurface() {
        Surface surface = this.f6261e;
        if (surface == null || !surface.isValid()) {
            this.f6261e = new Surface(this.f6262f.f6227b.surfaceTexture());
        }
        return this.f6261e;
    }

    @Override // io.flutter.view.TextureRegistry$GLTextureConsumer
    public final SurfaceTexture getSurfaceTexture() {
        return this.f6262f.f6227b.surfaceTexture();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getWidth() {
        return this.f6259b;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final boolean handlesCropAndRotation() {
        return true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final long id() {
        return this.f6258a;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void release() {
        this.f6262f.release();
        this.f6261e.release();
        this.f6261e = null;
        this.d = true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void scheduleFrame() {
        this.f6263h.markTextureFrameAvailable(this.f6258a);
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setCallback(z zVar) {
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setSize(int i4, int i5) {
        this.f6259b = i4;
        this.f6260c = i5;
        this.f6262f.f6227b.surfaceTexture().setDefaultBufferSize(i4, i5);
    }
}
