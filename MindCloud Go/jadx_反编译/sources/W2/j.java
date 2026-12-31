package W2;

import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import io.flutter.embedding.engine.FlutterJNI;

/* JADX INFO: loaded from: classes.dex */
public final class j extends TextureView implements io.flutter.embedding.engine.renderer.m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2626k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2627l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.j f2628m;
    public Surface n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f2629o;

    public j(d dVar) {
        super(dVar, null);
        this.f2626k = false;
        this.f2627l = false;
        this.f2629o = false;
        setSurfaceTextureListener(new i(this));
        this.f2629o = p000a.a.V(getContext());
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void a() {
        if (this.f2628m == null) {
            Log.w("FlutterTextureView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (getWindowToken() != null) {
            io.flutter.embedding.engine.renderer.j jVar = this.f2628m;
            if (jVar == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            jVar.j();
            Surface surface = this.n;
            if (surface != null) {
                surface.release();
                this.n = null;
            }
        }
        this.f2628m = null;
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void b(io.flutter.embedding.engine.renderer.j jVar) {
        io.flutter.embedding.engine.renderer.j jVar2 = this.f2628m;
        if (jVar2 != null) {
            jVar2.j();
        }
        this.f2628m = jVar;
        resume();
    }

    public final void c() {
        if (this.f2628m == null || getSurfaceTexture() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getSurfaceTexture() are non-null.");
        }
        Surface surface = this.n;
        if (surface != null) {
            surface.release();
            this.n = null;
        }
        Surface surface2 = new Surface(getSurfaceTexture());
        this.n = surface2;
        io.flutter.embedding.engine.renderer.j jVar = this.f2628m;
        boolean z4 = this.f2627l;
        FlutterJNI flutterJNI = jVar.f6252a;
        if (!z4) {
            jVar.j();
        }
        jVar.f6254c = surface2;
        if (z4) {
            flutterJNI.onSurfaceWindowChanged(surface2);
        } else {
            flutterJNI.onSurfaceCreated(surface2);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public io.flutter.embedding.engine.renderer.j getAttachedRenderer() {
        return this.f2628m;
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        if (!this.f2629o) {
            super.onMeasure(i4, i5);
            return;
        }
        int mode = View.MeasureSpec.getMode(i4);
        setMeasuredDimension(Math.max(View.MeasureSpec.getSize(i4), mode == 0 ? 1 : 0), Math.max(View.MeasureSpec.getSize(i5), View.MeasureSpec.getMode(i5) == 0 ? 1 : 0));
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void pause() {
        if (this.f2628m == null) {
            Log.w("FlutterTextureView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.f2627l = true;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void resume() {
        if (this.f2628m == null) {
            Log.w("FlutterTextureView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (this.f2626k) {
            c();
        }
        this.f2627l = false;
    }

    public void setRenderSurface(Surface surface) {
        this.n = surface;
    }
}
