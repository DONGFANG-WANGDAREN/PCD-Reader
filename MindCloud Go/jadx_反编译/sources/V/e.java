package V;

import L2.AbstractC0061l;
import U.C0079d;
import X.C;
import X.D;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.io.Serializable;
import p006b0.L;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p087u2.m f2421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f2422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public L f2423c;
    public C0079d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2425f;
    public float g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h f2426h;

    public e(Context context, Looper looper, L l3) {
        d dVar = new d(context, 0);
        this.f2421a = dVar instanceof Serializable ? new p087u2.n(dVar) : new p087u2.o(dVar);
        this.f2423c = l3;
        this.f2422b = new Handler(looper);
        this.f2424e = 0;
    }

    public final void a() {
        int i4 = this.f2424e;
        if (i4 == 1 || i4 == 0 || this.f2426h == null) {
            return;
        }
        AudioManager audioManager = (AudioManager) this.f2421a.get();
        h hVar = this.f2426h;
        if (Build.VERSION.SDK_INT < 26) {
            audioManager.abandonAudioFocus(hVar.f2433b);
            return;
        }
        Object obj = hVar.f2436f;
        obj.getClass();
        audioManager.abandonAudioFocusRequest(AbstractC0061l.m(obj));
    }

    public final void b(int i4) {
        L l3 = this.f2423c;
        if (l3 != null) {
            D d = l3.f4073r;
            d.getClass();
            C cB = D.b();
            cB.f2724a = d.f2726a.obtainMessage(33, i4, 0);
            cB.b();
        }
    }

    public final void c(int i4) {
        if (this.f2424e == i4) {
            return;
        }
        this.f2424e = i4;
        float f3 = i4 == 4 ? 0.2f : 1.0f;
        if (this.g == f3) {
            return;
        }
        this.g = f3;
        L l3 = this.f2423c;
        if (l3 != null) {
            l3.f4073r.e(34);
        }
    }

    public final int d(int i4, boolean z4) {
        int i5;
        int iRequestAudioFocus;
        f fVar;
        boolean z5 = false;
        if (i4 == 1 || (i5 = this.f2425f) != 1) {
            a();
            c(0);
            return 1;
        }
        if (!z4) {
            int i6 = this.f2424e;
            if (i6 == 1) {
                return -1;
            }
            if (i6 == 3) {
                return 0;
            }
        } else if (this.f2424e != 2) {
            h hVar = this.f2426h;
            if (hVar == null) {
                if (hVar == null) {
                    fVar = new f();
                    fVar.f2428b = C0079d.f2176c;
                    fVar.f2427a = i5;
                } else {
                    f fVar2 = new f();
                    fVar2.f2427a = hVar.f2432a;
                    fVar2.f2428b = hVar.d;
                    fVar2.f2429c = hVar.f2435e;
                    fVar = fVar2;
                }
                C0079d c0079d = this.d;
                if (c0079d != null && c0079d.f2177a == 1) {
                    z5 = true;
                }
                c0079d.getClass();
                fVar.f2428b = c0079d;
                fVar.f2429c = z5;
                c cVar = new c(0, this);
                Handler handler = this.f2422b;
                handler.getClass();
                this.f2426h = new h(fVar.f2427a, cVar, handler, fVar.f2428b, fVar.f2429c);
            }
            AudioManager audioManager = (AudioManager) this.f2421a.get();
            h hVar2 = this.f2426h;
            if (Build.VERSION.SDK_INT >= 26) {
                Object obj = hVar2.f2436f;
                obj.getClass();
                iRequestAudioFocus = audioManager.requestAudioFocus(AbstractC0061l.m(obj));
            } else {
                AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = hVar2.f2433b;
                hVar2.d.getClass();
                iRequestAudioFocus = audioManager.requestAudioFocus(onAudioFocusChangeListener, 3, hVar2.f2432a);
            }
            if (iRequestAudioFocus == 1) {
                c(2);
                return 1;
            }
            c(1);
            return -1;
        }
        return 1;
    }
}
