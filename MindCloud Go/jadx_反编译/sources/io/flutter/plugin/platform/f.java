package io.flutter.plugin.platform;

import E.i0;
import E.j0;
import E.k0;
import E.l0;
import L2.b0;
import X.G;
import android.app.Activity;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import android.view.Window;
import androidx.datastore.preferences.protobuf.C0147k;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class f implements p043k0.k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6328k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6329l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f6330m;
    public final Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f6331o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Object f6332p;

    public f(W2.d dVar, p017d2.j jVar, W2.d dVar2) {
        this.f6328k = false;
        o oVar = new o(1, this);
        this.f6330m = dVar;
        this.n = jVar;
        jVar.f4966m = oVar;
        this.f6331o = dVar2;
        this.f6329l = 1280;
    }

    public static void a(f fVar, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i4) {
        C1.i iVar;
        LoudnessCodecController loudnessCodecController;
        p043k0.f fVar2 = (p043k0.f) fVar.n;
        MediaCodec mediaCodec = (MediaCodec) fVar.f6330m;
        HandlerThread handlerThread = fVar2.f7146b;
        p000a.a.u(fVar2.f7147c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        mediaCodec.setCallback(fVar2, handler);
        fVar2.f7147c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i4);
        Trace.endSection();
        ((p043k0.l) fVar.f6331o).start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (iVar = (C1.i) fVar.f6332p) != null && ((loudnessCodecController = (LoudnessCodecController) iVar.n) == null || loudnessCodecController.addMediaCodec(mediaCodec))) {
            p000a.a.u(((HashSet) iVar.f205l).add(mediaCodec));
        }
        fVar.f6329l = 1;
    }

    public static String b(int i4, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i4 == 1) {
            sb.append("Audio");
        } else if (i4 == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i4);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // p043k0.k
    public MediaFormat B() {
        MediaFormat mediaFormat;
        p043k0.f fVar = (p043k0.f) this.n;
        synchronized (fVar.f7145a) {
            try {
                mediaFormat = fVar.f7150h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    @Override // p043k0.k
    public void E() {
        ((MediaCodec) this.f6330m).detachOutputSurface();
    }

    @Override // p043k0.k
    public ByteBuffer F(int i4) {
        return ((MediaCodec) this.f6330m).getInputBuffer(i4);
    }

    @Override // p043k0.k
    public void G(Surface surface) {
        ((MediaCodec) this.f6330m).setOutputSurface(surface);
    }

    @Override // p043k0.k
    public ByteBuffer J(int i4) {
        return ((MediaCodec) this.f6330m).getOutputBuffer(i4);
    }

    @Override // p043k0.k
    public int P() {
        ((p043k0.l) this.f6331o).h();
        p043k0.f fVar = (p043k0.f) this.n;
        synchronized (fVar.f7145a) {
            try {
                fVar.b();
                int i4 = -1;
                if (fVar.f7154l > 0 || fVar.f7155m) {
                    return -1;
                }
                C0147k c0147k = fVar.d;
                int i5 = c0147k.f3739a;
                int i6 = c0147k.f3740b;
                if (!(i5 == i6)) {
                    if (i5 == i6) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    i4 = ((int[]) c0147k.d)[i5];
                    c0147k.f3739a = (i5 + 1) & c0147k.f3741c;
                }
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p043k0.k
    public boolean R(p030g3.n nVar) {
        p043k0.f fVar = (p043k0.f) this.n;
        synchronized (fVar.f7145a) {
            fVar.f7156o = nVar;
        }
        return true;
    }

    @Override // p043k0.k
    public void S(ArrayList arrayList) {
        ((MediaCodec) this.f6330m).subscribeToVendorParameters(arrayList);
    }

    @Override // p043k0.k
    public void a0(ArrayList arrayList) {
        ((MediaCodec) this.f6330m).unsubscribeFromVendorParameters(arrayList);
    }

    @Override // p043k0.k
    public void c(int i4, p001a0.b bVar, long j4, int i5) {
        ((p043k0.l) this.f6331o).c(i4, bVar, j4, i5);
    }

    @Override // p043k0.k
    public void d(Bundle bundle) {
        ((p043k0.l) this.f6331o).d(bundle);
    }

    public void e(p030g3.e eVar) {
        d4.a j0Var;
        Window window = ((Activity) this.f6330m).getWindow();
        window.getDecorView();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 35) {
            j0Var = new l0(window);
        } else if (i4 >= 30) {
            j0Var = new k0(window);
        } else {
            j0Var = i4 >= 26 ? new j0(window) : new i0(window);
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 30) {
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(201326592);
        }
        int i6 = eVar.f5666b;
        if (i6 != 0) {
            int iA = M.i.a(i6);
            if (iA == 0) {
                j0Var.M(false);
            } else if (iA == 1) {
                j0Var.M(true);
            }
        }
        Integer num = eVar.f5665a;
        if (num != null && i5 < 35) {
            window.setStatusBarColor(num.intValue());
        }
        Boolean bool = eVar.f5667c;
        if (bool != null && i5 >= 29) {
            window.setStatusBarContrastEnforced(bool.booleanValue());
        }
        if (i5 >= 26) {
            int i7 = eVar.f5668e;
            if (i7 != 0) {
                int iA2 = M.i.a(i7);
                if (iA2 == 0) {
                    j0Var.L(false);
                } else if (iA2 == 1) {
                    j0Var.L(true);
                }
            }
            Integer num2 = eVar.d;
            if (num2 != null && i5 < 35) {
                window.setNavigationBarColor(num2.intValue());
            }
        }
        Integer num3 = eVar.f5669f;
        if (num3 != null && i5 >= 28 && i5 < 35) {
            window.setNavigationBarDividerColor(num3.intValue());
        }
        Boolean bool2 = eVar.g;
        if (bool2 != null && i5 >= 29) {
            window.setNavigationBarContrastEnforced(bool2.booleanValue());
        }
        this.f6332p = eVar;
    }

    @Override // p043k0.k
    public void f(int i4, int i5, long j4, int i6) {
        ((p043k0.l) this.f6331o).f(i4, i5, j4, i6);
    }

    @Override // p043k0.k
    public void flush() {
        ((p043k0.l) this.f6331o).flush();
        ((MediaCodec) this.f6330m).flush();
        p043k0.f fVar = (p043k0.f) this.n;
        synchronized (fVar.f7145a) {
            fVar.f7154l++;
            Handler handler = fVar.f7147c;
            String str = G.f2730a;
            handler.post(new b0(26, fVar));
        }
        ((MediaCodec) this.f6330m).start();
    }

    @Override // p043k0.k
    public int g(MediaCodec.BufferInfo bufferInfo) {
        ((p043k0.l) this.f6331o).h();
        p043k0.f fVar = (p043k0.f) this.n;
        synchronized (fVar.f7145a) {
            try {
                fVar.b();
                if (fVar.f7154l > 0 || fVar.f7155m) {
                    return -1;
                }
                C0147k c0147k = fVar.f7148e;
                int i4 = c0147k.f3739a;
                int i5 = c0147k.f3740b;
                if (i4 == i5) {
                    return -1;
                }
                if (i4 == i5) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                int i6 = ((int[]) c0147k.d)[i4];
                c0147k.f3739a = c0147k.f3741c & (i4 + 1);
                if (i6 >= 0) {
                    fVar.f7150h.getClass();
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) fVar.f7149f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i6 == -2) {
                    fVar.f7150h = (MediaFormat) fVar.g.remove();
                }
                return i6;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h() {
        Activity activity = (Activity) this.f6330m;
        if (this.f6328k) {
            activity.getWindow().getDecorView().setSystemUiVisibility(0);
            V.i.D(activity.getWindow(), false);
        } else {
            activity.getWindow().getDecorView().setSystemUiVisibility(this.f6329l);
        }
        p030g3.e eVar = (p030g3.e) this.f6332p;
        if (eVar != null) {
            e(eVar);
        }
    }

    @Override // p043k0.k
    public void i(long j4, int i4) {
        ((MediaCodec) this.f6330m).releaseOutputBuffer(i4, j4);
    }

    @Override // p043k0.k
    public void j(p098x0.j jVar, Handler handler) {
        ((MediaCodec) this.f6330m).setOnFrameRenderedListener(new p043k0.a(this, jVar, 0), handler);
    }

    @Override // p043k0.k
    public void l(int i4) {
        ((MediaCodec) this.f6330m).releaseOutputBuffer(i4, false);
    }

    @Override // p043k0.k
    public void release() {
        C1.i iVar;
        C1.i iVar2;
        try {
            if (this.f6329l == 1) {
                ((p043k0.l) this.f6331o).shutdown();
                p043k0.f fVar = (p043k0.f) this.n;
                synchronized (fVar.f7145a) {
                    fVar.f7155m = true;
                    fVar.f7146b.quit();
                    fVar.a();
                }
            }
            this.f6329l = 2;
            if (this.f6328k) {
                return;
            }
            try {
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 30 && i4 < 33) {
                    ((MediaCodec) this.f6330m).stop();
                }
            } finally {
                if (Build.VERSION.SDK_INT >= 35 && (iVar2 = (C1.i) this.f6332p) != null) {
                    iVar2.Y((MediaCodec) this.f6330m);
                }
                ((MediaCodec) this.f6330m).release();
                this.f6328k = true;
            }
        } catch (Throwable th) {
            if (!this.f6328k) {
                try {
                    int i5 = Build.VERSION.SDK_INT;
                    if (i5 >= 30 && i5 < 33) {
                        ((MediaCodec) this.f6330m).stop();
                    }
                } finally {
                    if (Build.VERSION.SDK_INT >= 35 && (iVar = (C1.i) this.f6332p) != null) {
                        iVar.Y((MediaCodec) this.f6330m);
                    }
                    ((MediaCodec) this.f6330m).release();
                    this.f6328k = true;
                }
            }
            throw th;
        }
    }

    @Override // p043k0.k
    public void u(int i4) {
        ((MediaCodec) this.f6330m).setVideoScalingMode(i4);
    }

    @Override // p043k0.k
    public void y(io.sentry.android.ndk.a aVar) {
        p043k0.f fVar = (p043k0.f) this.n;
        io.sentry.android.ndk.a aVar2 = new io.sentry.android.ndk.a(15, this, aVar);
        synchronized (fVar.f7145a) {
            fVar.b();
            aVar2.run();
        }
    }

    public f(MediaCodec mediaCodec, HandlerThread handlerThread, p043k0.l lVar, C1.i iVar) {
        this.f6330m = mediaCodec;
        this.n = new p043k0.f(handlerThread);
        this.f6331o = lVar;
        this.f6332p = iVar;
        this.f6329l = 0;
    }
}
