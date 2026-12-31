package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$SurfaceTextureEntry;
import io.flutter.view.x;
import io.flutter.view.y;

/* JADX INFO: loaded from: classes.dex */
public final class g implements TextureRegistry$SurfaceTextureEntry, y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SurfaceTextureWrapper f6227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6228c;
    public y d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f6229e;

    public g(j jVar, long j4, SurfaceTexture surfaceTexture) {
        this.f6229e = jVar;
        this.f6226a = j4;
        SurfaceTextureWrapper surfaceTextureWrapper = new SurfaceTextureWrapper(surfaceTexture, new b(this, 1));
        this.f6227b = surfaceTextureWrapper;
        surfaceTextureWrapper.surfaceTexture().setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: io.flutter.embedding.engine.renderer.f
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                g gVar = this.f6225k;
                FlutterJNI flutterJNI = gVar.f6229e.f6252a;
                if (gVar.f6228c || !flutterJNI.isAttached()) {
                    return;
                }
                gVar.f6227b.markDirty();
                flutterJNI.scheduleFrame();
            }
        }, new Handler());
    }

    public final void finalize() throws Throwable {
        try {
            if (this.f6228c) {
                return;
            }
            j jVar = this.f6229e;
            jVar.f6255e.post(new h(this.f6226a, jVar.f6252a));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final long id() {
        return this.f6226a;
    }

    @Override // io.flutter.view.y
    public final void onTrimMemory(int i4) {
        y yVar = this.d;
        if (yVar != null) {
            yVar.onTrimMemory(i4);
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void release() {
        if (this.f6228c) {
            return;
        }
        this.f6227b.release();
        long j4 = this.f6226a;
        j jVar = this.f6229e;
        jVar.f6252a.unregisterTexture(j4);
        jVar.h(this);
        this.f6228c = true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void setOnFrameConsumedListener(x xVar) {
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void setOnTrimMemoryListener(y yVar) {
        this.d = yVar;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final SurfaceTexture surfaceTexture() {
        return this.f6227b.surfaceTexture();
    }
}
