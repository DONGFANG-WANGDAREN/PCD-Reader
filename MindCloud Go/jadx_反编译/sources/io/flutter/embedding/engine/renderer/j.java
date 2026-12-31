package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$ImageTextureEntry;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.y;
import io.flutter.view.z;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import p006b0.E;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FlutterJNI f6252a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Surface f6254c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final W2.e f6257h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicLong f6253b = new AtomicLong(0);
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f6255e = new Handler();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f6256f = new HashSet();
    public final ArrayList g = new ArrayList();

    public j(FlutterJNI flutterJNI) {
        W2.e eVar = new W2.e(2, this);
        this.f6257h = eVar;
        this.f6252a = flutterJNI;
        flutterJNI.addIsDisplayingFlutterUiListener(eVar);
    }

    public final void a(k kVar) {
        this.f6252a.addIsDisplayingFlutterUiListener(kVar);
        if (this.d) {
            kVar.b();
        }
    }

    public final void b(y yVar) {
        HashSet hashSet = this.f6256f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((y) ((WeakReference) it.next()).get()) == null) {
                it.remove();
            }
        }
        hashSet.add(new WeakReference(yVar));
    }

    public final TextureRegistry$ImageTextureEntry c() {
        FlutterRenderer$ImageTextureRegistryEntry flutterRenderer$ImageTextureRegistryEntry = new FlutterRenderer$ImageTextureRegistryEntry(this, this.f6253b.getAndIncrement());
        flutterRenderer$ImageTextureRegistryEntry.id();
        this.f6252a.registerImageTexture(flutterRenderer$ImageTextureRegistryEntry.id(), flutterRenderer$ImageTextureRegistryEntry, false);
        return flutterRenderer$ImageTextureRegistryEntry;
    }

    public final TextureRegistry$SurfaceProducer d(int i4) {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 29 || (i5 <= 29 && "HUAWEI".equalsIgnoreCase(Build.MANUFACTURER))) {
            g gVarE = e();
            return new n(gVarE.f6226a, this.f6255e, this.f6252a, gVarE);
        }
        long andIncrement = this.f6253b.getAndIncrement();
        FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer = new FlutterRenderer$ImageReaderSurfaceProducer(this, andIncrement);
        boolean z4 = i4 == 2;
        this.f6252a.registerImageTexture(andIncrement, flutterRenderer$ImageReaderSurfaceProducer, z4);
        if (z4) {
            b(flutterRenderer$ImageReaderSurfaceProducer);
        }
        this.g.add(flutterRenderer$ImageReaderSurfaceProducer);
        return flutterRenderer$ImageReaderSurfaceProducer;
    }

    public final g e() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        long andIncrement = this.f6253b.getAndIncrement();
        surfaceTexture.detachFromGLContext();
        g gVar = new g(this, andIncrement, surfaceTexture);
        this.f6252a.registerTexture(gVar.f6226a, gVar.f6227b);
        b(gVar);
        return gVar;
    }

    public final void f(int i4) {
        Iterator it = this.f6256f.iterator();
        while (it.hasNext()) {
            y yVar = (y) ((WeakReference) it.next()).get();
            if (yVar != null) {
                yVar.onTrimMemory(i4);
            } else {
                it.remove();
            }
        }
    }

    public final void g(k kVar) {
        this.f6252a.removeIsDisplayingFlutterUiListener(kVar);
    }

    public final void h(y yVar) {
        HashSet<WeakReference> hashSet = this.f6256f;
        for (WeakReference weakReference : hashSet) {
            if (weakReference.get() == yVar) {
                hashSet.remove(weakReference);
                return;
            }
        }
    }

    public final void i() {
        for (FlutterRenderer$ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer : this.g) {
            z zVar = flutterRenderer$ImageReaderSurfaceProducer.callback;
            if (zVar != null && flutterRenderer$ImageReaderSurfaceProducer.notifiedDestroy) {
                flutterRenderer$ImageReaderSurfaceProducer.notifiedDestroy = false;
                p085t3.b bVar = (p085t3.b) zVar;
                if (bVar.g) {
                    ((E) bVar.f8363e).H(bVar.f8362c.getSurface());
                    bVar.g = false;
                }
            }
        }
    }

    public final void j() {
        if (this.f6254c != null) {
            this.f6252a.onSurfaceDestroyed();
            if (this.d) {
                this.f6257h.a();
            }
            this.d = false;
            this.f6254c = null;
        }
    }
}
