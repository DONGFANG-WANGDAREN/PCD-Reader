package p043k0;

import X.C0131f;
import X.G;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p001a0.b;

/* JADX INFO: loaded from: classes.dex */
public final class e implements l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ArrayDeque f7138q = new ArrayDeque();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Object f7139r = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MediaCodec f7140k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HandlerThread f7141l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f7142m;
    public final AtomicReference n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0131f f7143o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f7144p;

    public e(MediaCodec mediaCodec, HandlerThread handlerThread) {
        C0131f c0131f = new C0131f();
        this.f7140k = mediaCodec;
        this.f7141l = handlerThread;
        this.f7143o = c0131f;
        this.n = new AtomicReference();
    }

    public static d a() {
        ArrayDeque arrayDeque = f7138q;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new d();
                }
                return (d) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p043k0.l
    public final void c(int i4, b bVar, long j4, int i5) {
        h();
        d dVarA = a();
        dVarA.f7134a = i4;
        dVarA.f7135b = 0;
        dVarA.d = j4;
        dVarA.f7137e = i5;
        MediaCodec.CryptoInfo cryptoInfo = dVarA.f7136c;
        cryptoInfo.numSubSamples = bVar.f3321f;
        int[] iArr = bVar.d;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < iArr.length) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = bVar.f3320e;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < iArr2.length) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, iArr2.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = bVar.f3318b;
        byte[] bArrCopyOf = cryptoInfo.key;
        if (bArr != null) {
            if (bArrCopyOf == null || bArrCopyOf.length < bArr.length) {
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArrCopyOf, 0, bArr.length);
            }
        }
        bArrCopyOf.getClass();
        cryptoInfo.key = bArrCopyOf;
        byte[] bArr2 = bVar.f3317a;
        byte[] bArrCopyOf2 = cryptoInfo.iv;
        if (bArr2 != null) {
            if (bArrCopyOf2 == null || bArrCopyOf2.length < bArr2.length) {
                bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArrCopyOf2, 0, bArr2.length);
            }
        }
        bArrCopyOf2.getClass();
        cryptoInfo.iv = bArrCopyOf2;
        cryptoInfo.mode = bVar.f3319c;
        cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(bVar.g, bVar.f3322h));
        c cVar = this.f7142m;
        String str = G.f2730a;
        cVar.obtainMessage(2, dVarA).sendToTarget();
    }

    @Override // p043k0.l
    public final void d(Bundle bundle) {
        h();
        c cVar = this.f7142m;
        String str = G.f2730a;
        cVar.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // p043k0.l
    public final void f(int i4, int i5, long j4, int i6) {
        h();
        d dVarA = a();
        dVarA.f7134a = i4;
        dVarA.f7135b = i5;
        dVarA.d = j4;
        dVarA.f7137e = i6;
        c cVar = this.f7142m;
        String str = G.f2730a;
        cVar.obtainMessage(1, dVarA).sendToTarget();
    }

    @Override // p043k0.l
    public final void flush() {
        if (this.f7144p) {
            try {
                c cVar = this.f7142m;
                cVar.getClass();
                cVar.removeCallbacksAndMessages(null);
                C0131f c0131f = this.f7143o;
                synchronized (c0131f) {
                    c0131f.f2764b = false;
                }
                c cVar2 = this.f7142m;
                cVar2.getClass();
                cVar2.obtainMessage(3).sendToTarget();
                synchronized (c0131f) {
                    while (!c0131f.f2764b) {
                        c0131f.f2763a.getClass();
                        c0131f.wait();
                    }
                }
            } catch (InterruptedException e5) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e5);
            }
        }
    }

    @Override // p043k0.l
    public final void h() {
        RuntimeException runtimeException = (RuntimeException) this.n.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // p043k0.l
    public final void shutdown() {
        if (this.f7144p) {
            flush();
            this.f7141l.quit();
        }
        this.f7144p = false;
    }

    @Override // p043k0.l
    public final void start() {
        if (this.f7144p) {
            return;
        }
        HandlerThread handlerThread = this.f7141l;
        handlerThread.start();
        this.f7142m = new c(this, handlerThread.getLooper());
        this.f7144p = true;
    }
}
