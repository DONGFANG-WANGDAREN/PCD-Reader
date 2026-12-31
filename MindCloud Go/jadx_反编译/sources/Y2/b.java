package Y2;

import C1.l;
import android.content.res.AssetManager;
import android.os.Trace;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b implements h3.f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final FlutterJNI f3133k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AssetManager f3134l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f3135m;
    public final i n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final l f3136o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3137p;

    public b(FlutterJNI flutterJNI, AssetManager assetManager, long j4) {
        this.f3137p = false;
        p008b2.g gVar = new p008b2.g(18, this);
        this.f3133k = flutterJNI;
        this.f3134l = assetManager;
        this.f3135m = j4;
        i iVar = new i(flutterJNI);
        this.n = iVar;
        iVar.e("flutter/isolate", gVar, null);
        this.f3136o = new l(28, iVar);
        if (flutterJNI.isAttached()) {
            this.f3137p = true;
        }
    }

    public final void a(a aVar, List list) {
        if (this.f3137p) {
            Log.w("DartExecutor", "Attempted to run a DartExecutor that is already running.");
            return;
        }
        p092v3.a.b("DartExecutor#executeDartEntrypoint");
        try {
            Objects.toString(aVar);
            this.f3133k.runBundleAndSnapshotFromLibrary(aVar.f3130a, aVar.f3132c, aVar.f3131b, this.f3134l, list, this.f3135m);
            this.f3137p = true;
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // h3.f
    public final void b(String str, h3.d dVar) {
        this.f3136o.b(str, dVar);
    }

    @Override // h3.f
    public final L1.g c(h3.k kVar) {
        return ((i) this.f3136o.f215l).c(kVar);
    }

    @Override // h3.f
    public final void d(String str, ByteBuffer byteBuffer) {
        this.f3136o.d(str, byteBuffer);
    }

    @Override // h3.f
    public final void e(String str, h3.d dVar, L1.g gVar) {
        this.f3136o.e(str, dVar, gVar);
    }

    @Override // h3.f
    public final void f(String str, ByteBuffer byteBuffer, h3.e eVar) {
        this.f3136o.f(str, byteBuffer, eVar);
    }
}
