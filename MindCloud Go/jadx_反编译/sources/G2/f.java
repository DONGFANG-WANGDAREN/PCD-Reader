package G2;

import K3.i;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes.dex */
public final class f extends HandlerThread implements a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public volatile boolean f457A;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final I2.c f458k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d4.a f459l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MediaFormat f460m;
    public final J2.f n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f461o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Handler f462p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public MediaCodec f463q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public F2.c f464r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final LinkedList f465s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f466t;
    public long u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f467v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f468w;
    public boolean x;
    public MediaFormat y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public volatile Semaphore f469z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(I2.c cVar, d4.a aVar, MediaFormat mediaFormat, J2.f fVar, String str) {
        super("MediaCodecEncoder Thread");
        i.e(mediaFormat, "mediaFormat");
        this.f458k = cVar;
        this.f459l = aVar;
        this.f460m = mediaFormat;
        this.n = fVar;
        this.f461o = str;
        this.f465s = new LinkedList();
        this.f467v = -1;
    }

    @Override // G2.a
    public final void a() {
        if (this.f457A) {
            return;
        }
        this.f457A = true;
        Semaphore semaphore = new Semaphore(0);
        this.f469z = semaphore;
        Handler handler = this.f462p;
        if (handler != null) {
            handler.post(new c(this, 1));
        }
        try {
            semaphore.acquire();
        } finally {
            quitSafely();
        }
    }

    @Override // G2.a
    public final void b(byte[] bArr) {
        if (this.f457A) {
            return;
        }
        e eVar = new e(bArr);
        Handler handler = this.f462p;
        if (handler != null) {
            handler.post(new b(0, this, eVar));
        }
    }

    @Override // G2.a
    public final void c() {
        start();
        Handler handler = new Handler(getLooper());
        this.f462p = handler;
        handler.post(new c(this, 0));
    }

    public final void d(Exception exc) {
        this.f457A = true;
        f();
        J2.f fVar = this.n;
        fVar.getClass();
        i.e(exc, "ex");
        fVar.d();
        fVar.f669b.a(exc);
    }

    public final void e() {
        MediaCodec mediaCodec = this.f463q;
        if (mediaCodec == null) {
            return;
        }
        try {
            e eVar = (e) this.f465s.peekFirst();
            if (eVar == null) {
                if (this.f469z != null) {
                    mediaCodec.queueInputBuffer(this.f467v, 0, 0, (long) (this.u / this.f466t), 4);
                    this.f467v = -1;
                    return;
                }
                return;
            }
            ByteBuffer inputBuffer = mediaCodec.getInputBuffer(this.f467v);
            i.b(inputBuffer);
            int iMin = Math.min(inputBuffer.capacity(), eVar.f455a.length - eVar.f456b);
            long j4 = (long) (this.u / this.f466t);
            inputBuffer.put(eVar.f455a, eVar.f456b, iMin);
            mediaCodec.queueInputBuffer(this.f467v, 0, iMin, j4, 0);
            this.u += (long) iMin;
            int i4 = eVar.f456b + iMin;
            eVar.f456b = i4;
            if (i4 >= eVar.f455a.length) {
                this.f465s.pop();
            }
            this.f467v = -1;
        } catch (Exception e5) {
            d(e5);
        }
    }

    public final void f() {
        try {
            MediaCodec mediaCodec = this.f463q;
            if (mediaCodec != null) {
                mediaCodec.stop();
            }
            MediaCodec mediaCodec2 = this.f463q;
            if (mediaCodec2 != null) {
                mediaCodec2.release();
            }
            this.f463q = null;
            F2.c cVar = this.f464r;
            if (cVar != null) {
                cVar.release();
            }
            this.f464r = null;
            Semaphore semaphore = this.f469z;
            if (semaphore != null) {
                semaphore.release();
            }
            this.f469z = null;
        } catch (Throwable th) {
            MediaCodec mediaCodec3 = this.f463q;
            if (mediaCodec3 != null) {
                mediaCodec3.release();
            }
            this.f463q = null;
            throw th;
        }
    }

    public final void g() {
        F2.c cVar;
        MediaFormat mediaFormat;
        if (this.x || (cVar = this.f464r) == null || (mediaFormat = this.y) == null || !cVar.e(mediaFormat)) {
            return;
        }
        this.x = true;
        this.f468w = cVar.f(mediaFormat);
        cVar.start();
        Log.d("MediaCodecEncoder", "Container setup done: " + mediaFormat);
    }
}
