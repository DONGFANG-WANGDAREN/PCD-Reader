package p085t3;

import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.z;
import p006b0.InterfaceC0180o;
import p075r3.h;
import p075r3.w;

/* JADX INFO: loaded from: classes.dex */
public final class b extends w implements z {
    public boolean g;

    @Override // p075r3.w
    public final h a(InterfaceC0180o interfaceC0180o, TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer) {
        if (textureRegistry$SurfaceProducer == null) {
            throw new IllegalArgumentException("surfaceProducer cannot be null to create an ExoPlayerEventListener for TextureVideoPlayer.");
        }
        return new a(interfaceC0180o, this.f8361b, textureRegistry$SurfaceProducer.handlesCropAndRotation());
    }

    @Override // p075r3.w
    public final void b() {
        super.b();
        this.f8362c.release();
    }
}
