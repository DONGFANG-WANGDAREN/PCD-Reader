package p043k0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.datastore.preferences.protobuf.C0147k;
import java.util.ArrayDeque;
import p006b0.G;
import p030g3.n;

/* JADX INFO: loaded from: classes.dex */
public final class f extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerThread f7146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f7147c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MediaFormat f7150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MediaFormat f7151i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public MediaCodec.CodecException f7152j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public MediaCodec.CryptoException f7153k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f7154l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7155m;
    public IllegalStateException n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public n f7156o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7145a = new Object();
    public final C0147k d = new C0147k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0147k f7148e = new C0147k();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque f7149f = new ArrayDeque();
    public final ArrayDeque g = new ArrayDeque();

    public f(HandlerThread handlerThread) {
        this.f7146b = handlerThread;
    }

    public final void a() {
        ArrayDeque arrayDeque = this.g;
        if (!arrayDeque.isEmpty()) {
            this.f7151i = (MediaFormat) arrayDeque.getLast();
        }
        C0147k c0147k = this.d;
        c0147k.f3740b = c0147k.f3739a;
        C0147k c0147k2 = this.f7148e;
        c0147k2.f3740b = c0147k2.f3739a;
        this.f7149f.clear();
        arrayDeque.clear();
    }

    public final void b() {
        IllegalStateException illegalStateException = this.n;
        if (illegalStateException != null) {
            this.n = null;
            throw illegalStateException;
        }
        MediaCodec.CodecException codecException = this.f7152j;
        if (codecException != null) {
            this.f7152j = null;
            throw codecException;
        }
        MediaCodec.CryptoException cryptoException = this.f7153k;
        if (cryptoException == null) {
            return;
        }
        this.f7153k = null;
        throw cryptoException;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f7145a) {
            this.f7153k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f7145a) {
            this.f7152j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i4) {
        G g;
        synchronized (this.f7145a) {
            this.d.a(i4);
            n nVar = this.f7156o;
            if (nVar != null && (g = ((r) nVar.f5707l).f7213S) != null) {
                g.a();
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i4, MediaCodec.BufferInfo bufferInfo) {
        G g;
        synchronized (this.f7145a) {
            try {
                MediaFormat mediaFormat = this.f7151i;
                if (mediaFormat != null) {
                    this.f7148e.a(-2);
                    this.g.add(mediaFormat);
                    this.f7151i = null;
                }
                this.f7148e.a(i4);
                this.f7149f.add(bufferInfo);
                n nVar = this.f7156o;
                if (nVar != null && (g = ((r) nVar.f5707l).f7213S) != null) {
                    g.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f7145a) {
            this.f7148e.a(-2);
            this.g.add(mediaFormat);
            this.f7151i = null;
        }
    }
}
