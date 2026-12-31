package L2;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import io.sentry.HttpStatusCodeRange;
import io.sentry.rrweb.RRWebVideoEvent;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: L2.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class TextureViewSurfaceTextureListenerC0060k extends TextureView implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final Context f1119A;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1120k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f1121l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h3.p f1122m;
    public final AtomicBoolean n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public DatagramSocket f1123o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Thread f1124p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Thread f1125q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public MediaCodec f1126r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Surface f1127s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayBlockingQueue f1128t;
    public final ArrayList u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f1129v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f1130w;
    public final Handler x;
    public long y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f1131z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextureViewSurfaceTextureListenerC0060k(Context context, int i4, String str, h3.p pVar) {
        super(context);
        K3.i.e(context, "context");
        K3.i.e(pVar, "statsChannel");
        this.f1120k = i4;
        this.f1121l = str;
        this.f1122m = pVar;
        this.n = new AtomicBoolean(false);
        this.f1128t = new ArrayBlockingQueue(512);
        this.u = new ArrayList();
        this.x = new Handler(Looper.getMainLooper());
        this.f1119A = context.getApplicationContext();
        setSurfaceTextureListener(this);
    }

    public final void a(DatagramSocket datagramSocket) {
        try {
            Object systemService = this.f1119A.getSystemService("connectivity");
            K3.i.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            Network[] allNetworks = connectivityManager.getAllNetworks();
            K3.i.d(allNetworks, "getAllNetworks(...)");
            for (Network network : allNetworks) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                    network.bindSocket(datagramSocket);
                    Log.i("FrontUsbPreview", "udp socket bound to WiFi network: " + network);
                    return;
                }
            }
            Log.w("FrontUsbPreview", "WiFi network unavailable, udp socket not bound");
        } catch (Exception e5) {
            Log.e("FrontUsbPreview", "bind udp socket to WiFi failed", e5);
        }
    }

    public final void b() {
        ArrayList arrayList;
        int i4 = 0;
        while (true) {
            arrayList = this.u;
            if (i4 > arrayList.size() - 4) {
                i4 = -1;
                break;
            }
            if (((Number) arrayList.get(i4)).byteValue() == 0 && ((Number) arrayList.get(i4 + 1)).byteValue() == 0) {
                int i5 = i4 + 2;
                if (((Number) arrayList.get(i5)).byteValue() == 1 || (((Number) arrayList.get(i5)).byteValue() == 0 && ((Number) arrayList.get(i4 + 3)).byteValue() == 1)) {
                    break;
                }
            }
            i4++;
        }
        if (i4 < 0) {
            arrayList.clear();
            return;
        }
        if (i4 > 0) {
            arrayList.subList(0, i4).clear();
        }
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        byte[] bArr = new byte[size];
        int size2 = arrayList.size();
        for (int i6 = 0; i6 < size2; i6++) {
            Object obj = arrayList.get(i6);
            K3.i.d(obj, "get(...)");
            bArr[i6] = ((Number) obj).byteValue();
        }
        arrayList.clear();
        MediaCodec mediaCodec = this.f1126r;
        if (mediaCodec == null) {
            return;
        }
        try {
            int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(5000L);
            if (iDequeueInputBuffer >= 0) {
                ByteBuffer inputBuffer = mediaCodec.getInputBuffer(iDequeueInputBuffer);
                if (inputBuffer == null) {
                    return;
                }
                inputBuffer.clear();
                if (size > inputBuffer.capacity()) {
                    Log.e("FrontUsbPreview", "access unit too large: " + size + ", input=" + inputBuffer.capacity());
                    return;
                }
                inputBuffer.put(bArr);
                mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, size, 33333 * this.f1129v, 0);
                this.f1129v++;
            }
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            while (true) {
                int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
                if (iDequeueOutputBuffer < 0) {
                    return;
                } else {
                    mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, true);
                }
            }
        } catch (Exception e5) {
            Log.e("FrontUsbPreview", "queue frame failed", e5);
        }
    }

    public final void c() {
        if (this.n.getAndSet(false)) {
            try {
                DatagramSocket datagramSocket = this.f1123o;
                if (datagramSocket != null) {
                    datagramSocket.close();
                }
            } catch (Exception unused) {
            }
            this.f1123o = null;
            try {
                Thread thread = this.f1124p;
                if (thread != null) {
                    thread.join(800L);
                }
            } catch (InterruptedException unused2) {
            }
            this.f1124p = null;
            Thread thread2 = this.f1125q;
            if (thread2 != null) {
                thread2.interrupt();
            }
            try {
                Thread thread3 = this.f1125q;
                if (thread3 != null) {
                    thread3.join(800L);
                }
            } catch (InterruptedException unused3) {
            }
            this.f1125q = null;
            try {
                MediaCodec mediaCodec = this.f1126r;
                if (mediaCodec != null) {
                    mediaCodec.stop();
                }
            } catch (Exception unused4) {
            }
            try {
                MediaCodec mediaCodec2 = this.f1126r;
                if (mediaCodec2 != null) {
                    mediaCodec2.release();
                }
            } catch (Exception unused5) {
            }
            this.f1126r = null;
            try {
                Surface surface = this.f1127s;
                if (surface != null) {
                    surface.release();
                }
            } catch (Exception unused6) {
            }
            this.f1127s = null;
            this.f1128t.clear();
            this.u.clear();
            Log.i("FrontUsbPreview", "preview stopped");
        }
    }

    public final void d(int i4) {
        this.y += (long) i4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j4 = jCurrentTimeMillis - this.f1131z;
        if (j4 < 1000) {
            return;
        }
        final long j5 = (this.y * 1000) / j4;
        this.y = 0L;
        this.f1131z = jCurrentTimeMillis;
        this.x.post(new Runnable() { // from class: L2.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f1116k.f1122m.a("videoBandwidth", p100x3.r.p(new p097w3.c("bytesPerSecond", Long.valueOf(j5))), null);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i4, int i5) {
        K3.i.e(surfaceTexture, "surfaceTexture");
        Surface surface = new Surface(surfaceTexture);
        int i6 = this.f1120k;
        if (this.n.getAndSet(true)) {
            return;
        }
        this.f1127s = surface;
        try {
            String str = T3.o.U(this.f1121l, RRWebVideoEvent.REPLAY_ENCODING) ? "video/avc" : "video/hevc";
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, 1280, 720);
            K3.i.d(mediaFormatCreateVideoFormat, "createVideoFormat(...)");
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(str);
            mediaCodecCreateDecoderByType.configure(mediaFormatCreateVideoFormat, surface, (MediaCrypto) null, 0);
            mediaCodecCreateDecoderByType.start();
            this.f1126r = mediaCodecCreateDecoderByType;
            DatagramSocket datagramSocket = new DatagramSocket(i6);
            datagramSocket.setReuseAddress(true);
            datagramSocket.setSoTimeout(HttpStatusCodeRange.DEFAULT_MIN);
            a(datagramSocket);
            this.f1123o = datagramSocket;
            this.y = 0L;
            this.f1131z = System.currentTimeMillis();
            final int i7 = 0;
            Thread thread = new Thread(new Runnable(this) { // from class: L2.i

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ TextureViewSurfaceTextureListenerC0060k f1091l;

                {
                    this.f1091l = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i7) {
                        case 0:
                            TextureViewSurfaceTextureListenerC0060k textureViewSurfaceTextureListenerC0060k = this.f1091l;
                            ArrayBlockingQueue arrayBlockingQueue = textureViewSurfaceTextureListenerC0060k.f1128t;
                            AtomicBoolean atomicBoolean = textureViewSurfaceTextureListenerC0060k.n;
                            byte[] bArr = new byte[65535];
                            while (atomicBoolean.get()) {
                                try {
                                    DatagramPacket datagramPacket = new DatagramPacket(bArr, 65535);
                                    DatagramSocket datagramSocket2 = textureViewSurfaceTextureListenerC0060k.f1123o;
                                    if (datagramSocket2 != null) {
                                        datagramSocket2.receive(datagramPacket);
                                    }
                                    if (datagramPacket.getLength() > 0) {
                                        textureViewSurfaceTextureListenerC0060k.d(datagramPacket.getLength());
                                        byte[] data = datagramPacket.getData();
                                        K3.i.d(data, "getData(...)");
                                        byte[] bArrCopyOf = Arrays.copyOf(data, datagramPacket.getLength());
                                        K3.i.d(bArrCopyOf, "copyOf(...)");
                                        if (!arrayBlockingQueue.offer(bArrCopyOf)) {
                                            arrayBlockingQueue.poll();
                                            if (!arrayBlockingQueue.offer(bArrCopyOf)) {
                                                Log.w("FrontUsbPreview", "drop udp packet: queue full");
                                            }
                                        }
                                        long j4 = textureViewSurfaceTextureListenerC0060k.f1130w + 1;
                                        textureViewSurfaceTextureListenerC0060k.f1130w = j4;
                                        if (j4 % 300 == 0) {
                                            Log.i("FrontUsbPreview", "udp packets=" + j4 + " queue=" + arrayBlockingQueue.size());
                                        }
                                    }
                                } catch (SocketException e5) {
                                    if (atomicBoolean.get()) {
                                        Log.e("FrontUsbPreview", "udp socket error", e5);
                                    }
                                } catch (Exception e6) {
                                    if (atomicBoolean.get()) {
                                        Log.e("FrontUsbPreview", "udp receive error", e6);
                                    }
                                }
                            }
                            break;
                        default:
                            TextureViewSurfaceTextureListenerC0060k textureViewSurfaceTextureListenerC0060k2 = this.f1091l;
                            ArrayBlockingQueue arrayBlockingQueue2 = textureViewSurfaceTextureListenerC0060k2.f1128t;
                            AtomicBoolean atomicBoolean2 = textureViewSurfaceTextureListenerC0060k2.n;
                            while (true) {
                                if (!atomicBoolean2.get() && arrayBlockingQueue2.isEmpty()) {
                                    break;
                                } else {
                                    try {
                                        byte[] bArr2 = (byte[]) arrayBlockingQueue2.poll(500L, TimeUnit.MILLISECONDS);
                                        if (bArr2 != null) {
                                            int length = bArr2.length;
                                            ArrayList arrayList = textureViewSurfaceTextureListenerC0060k2.u;
                                            if (arrayList.size() + length > 2097152) {
                                                arrayList.clear();
                                            }
                                            for (byte b5 : bArr2) {
                                                arrayList.add(Byte.valueOf(b5));
                                            }
                                            if (bArr2.length < 1024) {
                                                textureViewSurfaceTextureListenerC0060k2.b();
                                            }
                                        }
                                    } catch (InterruptedException unused) {
                                        if (!atomicBoolean2.get()) {
                                            return;
                                        }
                                    } catch (Exception e7) {
                                        if (atomicBoolean2.get()) {
                                            Log.e("FrontUsbPreview", "decode loop error", e7);
                                        }
                                    }
                                }
                            }
                            break;
                    }
                }
            }, "front-usb-preview-udp");
            thread.start();
            this.f1124p = thread;
            final int i8 = 1;
            Thread thread2 = new Thread(new Runnable(this) { // from class: L2.i

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ TextureViewSurfaceTextureListenerC0060k f1091l;

                {
                    this.f1091l = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i8) {
                        case 0:
                            TextureViewSurfaceTextureListenerC0060k textureViewSurfaceTextureListenerC0060k = this.f1091l;
                            ArrayBlockingQueue arrayBlockingQueue = textureViewSurfaceTextureListenerC0060k.f1128t;
                            AtomicBoolean atomicBoolean = textureViewSurfaceTextureListenerC0060k.n;
                            byte[] bArr = new byte[65535];
                            while (atomicBoolean.get()) {
                                try {
                                    DatagramPacket datagramPacket = new DatagramPacket(bArr, 65535);
                                    DatagramSocket datagramSocket2 = textureViewSurfaceTextureListenerC0060k.f1123o;
                                    if (datagramSocket2 != null) {
                                        datagramSocket2.receive(datagramPacket);
                                    }
                                    if (datagramPacket.getLength() > 0) {
                                        textureViewSurfaceTextureListenerC0060k.d(datagramPacket.getLength());
                                        byte[] data = datagramPacket.getData();
                                        K3.i.d(data, "getData(...)");
                                        byte[] bArrCopyOf = Arrays.copyOf(data, datagramPacket.getLength());
                                        K3.i.d(bArrCopyOf, "copyOf(...)");
                                        if (!arrayBlockingQueue.offer(bArrCopyOf)) {
                                            arrayBlockingQueue.poll();
                                            if (!arrayBlockingQueue.offer(bArrCopyOf)) {
                                                Log.w("FrontUsbPreview", "drop udp packet: queue full");
                                            }
                                        }
                                        long j4 = textureViewSurfaceTextureListenerC0060k.f1130w + 1;
                                        textureViewSurfaceTextureListenerC0060k.f1130w = j4;
                                        if (j4 % 300 == 0) {
                                            Log.i("FrontUsbPreview", "udp packets=" + j4 + " queue=" + arrayBlockingQueue.size());
                                        }
                                    }
                                } catch (SocketException e5) {
                                    if (atomicBoolean.get()) {
                                        Log.e("FrontUsbPreview", "udp socket error", e5);
                                    }
                                } catch (Exception e6) {
                                    if (atomicBoolean.get()) {
                                        Log.e("FrontUsbPreview", "udp receive error", e6);
                                    }
                                }
                            }
                            break;
                        default:
                            TextureViewSurfaceTextureListenerC0060k textureViewSurfaceTextureListenerC0060k2 = this.f1091l;
                            ArrayBlockingQueue arrayBlockingQueue2 = textureViewSurfaceTextureListenerC0060k2.f1128t;
                            AtomicBoolean atomicBoolean2 = textureViewSurfaceTextureListenerC0060k2.n;
                            while (true) {
                                if (!atomicBoolean2.get() && arrayBlockingQueue2.isEmpty()) {
                                    break;
                                } else {
                                    try {
                                        byte[] bArr2 = (byte[]) arrayBlockingQueue2.poll(500L, TimeUnit.MILLISECONDS);
                                        if (bArr2 != null) {
                                            int length = bArr2.length;
                                            ArrayList arrayList = textureViewSurfaceTextureListenerC0060k2.u;
                                            if (arrayList.size() + length > 2097152) {
                                                arrayList.clear();
                                            }
                                            for (byte b5 : bArr2) {
                                                arrayList.add(Byte.valueOf(b5));
                                            }
                                            if (bArr2.length < 1024) {
                                                textureViewSurfaceTextureListenerC0060k2.b();
                                            }
                                        }
                                    } catch (InterruptedException unused) {
                                        if (!atomicBoolean2.get()) {
                                            return;
                                        }
                                    } catch (Exception e7) {
                                        if (atomicBoolean2.get()) {
                                            Log.e("FrontUsbPreview", "decode loop error", e7);
                                        }
                                    }
                                }
                            }
                            break;
                    }
                }
            }, "front-usb-preview-decode");
            thread2.start();
            this.f1125q = thread2;
            Log.i("FrontUsbPreview", "preview started: udp=" + i6 + " codec=" + str);
        } catch (Exception e5) {
            Log.e("FrontUsbPreview", "start preview failed", e5);
            c();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        K3.i.e(surfaceTexture, "surfaceTexture");
        c();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i4, int i5) {
        K3.i.e(surfaceTexture, "surfaceTexture");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        K3.i.e(surfaceTexture, "surfaceTexture");
    }
}
