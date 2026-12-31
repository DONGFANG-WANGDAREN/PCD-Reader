package p053n0;

import L2.b0;
import android.os.Handler;
import android.os.HandlerThread;
import java.io.Closeable;
import java.io.OutputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class y implements Closeable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final OutputStream f7497k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HandlerThread f7498l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Handler f7499m;

    public y(z zVar, OutputStream outputStream) {
        this.f7497k = outputStream;
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:RtspMessageChannel:Sender");
        this.f7498l = handlerThread;
        handlerThread.start();
        this.f7499m = new Handler(handlerThread.getLooper());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        HandlerThread handlerThread = this.f7498l;
        Objects.requireNonNull(handlerThread);
        this.f7499m.post(new b0(27, handlerThread));
        try {
            handlerThread.join();
        } catch (InterruptedException unused) {
            handlerThread.interrupt();
        }
    }
}
