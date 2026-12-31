package Y2;

import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class g implements h3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FlutterJNI f3148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f3150c = new AtomicBoolean(false);

    public g(FlutterJNI flutterJNI, int i4) {
        this.f3148a = flutterJNI;
        this.f3149b = i4;
    }

    @Override // h3.e
    public final void a(ByteBuffer byteBuffer) throws Throwable {
        if (this.f3150c.getAndSet(true)) {
            throw new IllegalStateException("Reply already submitted");
        }
        int i4 = this.f3149b;
        FlutterJNI flutterJNI = this.f3148a;
        if (byteBuffer == null) {
            flutterJNI.invokePlatformMessageEmptyResponseCallback(i4);
        } else {
            flutterJNI.invokePlatformMessageResponseCallback(i4, byteBuffer, byteBuffer.position());
        }
    }
}
