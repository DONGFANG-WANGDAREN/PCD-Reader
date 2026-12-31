package io.flutter.plugin.platform;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public final class z implements i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.g f6400k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public SurfaceTexture f6401l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Surface f6402m;
    public int n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6403o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f6404p = false;

    public z(io.flutter.embedding.engine.renderer.g gVar) {
        y yVar = new y(this);
        this.f6400k = gVar;
        this.f6401l = gVar.f6227b.surfaceTexture();
        gVar.d = yVar;
    }

    @Override // io.flutter.plugin.platform.i
    public final void a(int i4, int i5) {
        this.n = i4;
        this.f6403o = i5;
        SurfaceTexture surfaceTexture = this.f6401l;
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i4, i5);
        }
    }

    @Override // io.flutter.plugin.platform.i
    public final int getHeight() {
        return this.f6403o;
    }

    @Override // io.flutter.plugin.platform.i
    public final long getId() {
        return this.f6400k.f6226a;
    }

    @Override // io.flutter.plugin.platform.i
    public final Surface getSurface() {
        Surface surface = this.f6402m;
        if (surface == null || this.f6404p) {
            if (surface != null) {
                surface.release();
                this.f6402m = null;
            }
            this.f6402m = new Surface(this.f6401l);
            this.f6404p = false;
        }
        SurfaceTexture surfaceTexture = this.f6401l;
        if (surfaceTexture == null || surfaceTexture.isReleased()) {
            return null;
        }
        return this.f6402m;
    }

    @Override // io.flutter.plugin.platform.i
    public final int getWidth() {
        return this.n;
    }

    @Override // io.flutter.plugin.platform.i
    public final void release() {
        this.f6401l = null;
        Surface surface = this.f6402m;
        if (surface != null) {
            surface.release();
            this.f6402m = null;
        }
    }
}
