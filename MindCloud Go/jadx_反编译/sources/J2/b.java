package J2;

import C1.i;
import M.j;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.util.Log;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.functions.Function1;
import p100x3.h;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T2.d f656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f657c;
    public double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I2.c f658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function1 f659f;
    public final D2.c g;

    public b(i iVar, T2.d dVar, Context context) {
        K3.i.e(iVar, "recorderStateStreamHandler");
        K3.i.e(dVar, "recorderRecordStreamHandler");
        K3.i.e(context, "appContext");
        this.f655a = iVar;
        this.f656b = dVar;
        this.d = -160.0d;
        D2.c cVar = new D2.c(context, new a(0, this), new B2.d(1, this));
        this.g = cVar;
        HashMap map = cVar.d;
        map.clear();
        int i4 = 0;
        while (true) {
            AudioManager audioManager = cVar.f241c;
            if (i4 >= 7) {
                cVar.f242e = audioManager.getMode();
                cVar.f243f = audioManager.isSpeakerphoneOn();
                return;
            } else {
                int iIntValue = D2.c.f238i[i4].intValue();
                map.put(Integer.valueOf(iIntValue), Integer.valueOf(audioManager.getStreamVolume(iIntValue)));
                i4++;
            }
        }
    }

    public final void a(Exception exc) {
        K3.i.e(exc, "ex");
        Log.e("b", exc.getMessage(), exc);
        i iVar = this.f655a;
        iVar.getClass();
        ((Handler) iVar.n).post(new G2.b(5, iVar, exc));
        T2.d dVar = this.f656b;
        dVar.getClass();
        ((Handler) dVar.f2006m).post(new G2.b(2, dVar, exc));
    }

    @Override // J2.c
    public final void b() {
        f(null);
    }

    @Override // J2.c
    public final List c() {
        e eVar;
        f fVar = this.f657c;
        double d = -160.0d;
        if (fVar != null && (eVar = fVar.f673h) != null) {
            d = eVar.n;
        }
        if (d > this.d) {
            this.d = d;
        }
        return h.o(Double.valueOf(d), Double.valueOf(this.d));
    }

    @Override // J2.c
    public final void cancel() {
        String str;
        f fVar = this.f657c;
        if (fVar != null) {
            fVar.f672f = true;
            if (fVar.a()) {
                fVar.d();
                return;
            }
            if (fVar.g != null || (str = fVar.f668a.f610a) == null) {
                return;
            }
            try {
                File file = new File(str);
                if (file.exists()) {
                    file.delete();
                }
            } catch (SecurityException unused) {
            }
        }
    }

    @Override // J2.c
    public final void d(I2.c cVar) throws InterruptedException {
        d4.a aVar;
        this.f658e = cVar;
        f fVar = new f(cVar, this);
        this.f657c = fVar;
        I2.a aVar2 = cVar.f624r;
        String str = cVar.f610a;
        if (str == null) {
            switch (aVar2.ordinal()) {
                case 0:
                case 1:
                case 2:
                    aVar = new H2.a(0);
                    break;
                case 3:
                    aVar = new H2.b(0);
                    break;
                case 4:
                    aVar = new H2.b(1);
                    break;
                case j.STRING_FIELD_NUMBER /* 5 */:
                    aVar = new H2.b(2);
                    break;
                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                    aVar = new H2.a(1);
                    break;
                case j.DOUBLE_FIELD_NUMBER /* 7 */:
                    aVar = new H2.b(3);
                    break;
                case 8:
                    aVar = new H2.a(2);
                    break;
                default:
                    throw new Q1.a();
            }
            if (!aVar.T(cVar)) {
                throw new IllegalArgumentException(p066q.a.d("Streaming is not supported for encoder '", aVar2.f606k, "'"));
            }
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Thread thread = new Thread(new G2.b(1, fVar, countDownLatch));
        thread.setName("RecordThread-" + str);
        thread.setDaemon(true);
        thread.start();
        fVar.g = thread;
        countDownLatch.await();
        this.g.a(cVar, true);
    }

    @Override // J2.c
    public final boolean e() {
        f fVar = this.f657c;
        return (fVar == null || fVar.g == null || !fVar.d.get()) ? false : true;
    }

    @Override // J2.c
    public final void f(Function1 function1) {
        f fVar;
        this.f659f = function1;
        f fVar2 = this.f657c;
        if (fVar2 == null) {
            g();
        } else {
            if (fVar2 == null || !fVar2.a() || (fVar = this.f657c) == null) {
                return;
            }
            fVar.d();
        }
    }

    public final void g() {
        this.f657c = null;
        this.g.b(this.f658e);
        Function1 function1 = this.f659f;
        if (function1 != null) {
            I2.c cVar = this.f658e;
            function1.invoke(cVar != null ? cVar.f610a : null);
        }
        this.f659f = null;
        this.f655a.Z(I2.d.STOP);
        this.d = -160.0d;
    }

    @Override // J2.c
    public final boolean isRecording() {
        f fVar = this.f657c;
        return fVar != null && fVar.a();
    }

    @Override // J2.c
    public final void pause() {
        if (isRecording()) {
            this.g.b(this.f658e);
        }
        f fVar = this.f657c;
        if (fVar == null || !fVar.a()) {
            return;
        }
        fVar.f670c.set(true);
        fVar.d.set(true);
    }

    @Override // J2.c
    public final void resume() {
        I2.c cVar;
        if (e() && (cVar = this.f658e) != null) {
            this.g.a(cVar, false);
        }
        f fVar = this.f657c;
        if (fVar == null || fVar.g == null || !fVar.d.get()) {
            return;
        }
        fVar.b();
    }
}
