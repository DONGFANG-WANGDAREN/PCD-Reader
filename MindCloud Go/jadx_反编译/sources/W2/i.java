package W2;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;

/* JADX INFO: loaded from: classes.dex */
public final class i implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ j f2625k;

    public i(j jVar) {
        this.f2625k = jVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i4, int i5) {
        j jVar = this.f2625k;
        jVar.f2626k = true;
        if (jVar.f2628m == null || jVar.f2627l) {
            return;
        }
        jVar.c();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        j jVar = this.f2625k;
        jVar.f2626k = false;
        io.flutter.embedding.engine.renderer.j jVar2 = jVar.f2628m;
        if (jVar2 != null && !jVar.f2627l) {
            if (jVar2 == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            jVar2.j();
            Surface surface = jVar.n;
            if (surface != null) {
                surface.release();
                jVar.n = null;
            }
        }
        Surface surface2 = jVar.n;
        if (surface2 == null) {
            return true;
        }
        surface2.release();
        jVar.n = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i4, int i5) {
        j jVar = this.f2625k;
        io.flutter.embedding.engine.renderer.j jVar2 = jVar.f2628m;
        if (jVar2 == null || jVar.f2627l) {
            return;
        }
        if (jVar2 == null) {
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
        jVar2.f6252a.onSurfaceChanged(i4, i5);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
