package V;

import L2.b0;
import X.B;
import X.D;
import android.content.Context;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import p006b0.SurfaceHolderCallbackC0190z;
import p104z0.F;
import p104z0.y;

/* JADX INFO: loaded from: classes.dex */
public final class b implements p104z0.q {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2414k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f2415l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f2416m;
    public final Object n;

    public b(p104z0.q qVar, W0.j jVar) {
        this.f2415l = qVar;
        this.f2416m = jVar;
        this.n = new SparseArray();
    }

    public void a() {
        D d = (D) this.n;
        if (this.f2414k) {
            d.c(new b0(4, this));
            this.f2414k = false;
        }
    }

    @Override // p104z0.q
    public void f() {
        SparseArray sparseArray = (SparseArray) this.n;
        ((p104z0.q) this.f2415l).f();
        if (this.f2414k) {
            for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                ((W0.n) sparseArray.valueAt(i4)).f2596i = true;
            }
        }
    }

    @Override // p104z0.q
    public void o(y yVar) {
        ((p104z0.q) this.f2415l).o(yVar);
    }

    @Override // p104z0.q
    public F u(int i4, int i5) {
        SparseArray sparseArray = (SparseArray) this.n;
        p104z0.q qVar = (p104z0.q) this.f2415l;
        if (i5 != 3) {
            this.f2414k = true;
            return qVar.u(i4, i5);
        }
        W0.n nVar = (W0.n) sparseArray.get(i4);
        if (nVar != null) {
            return nVar;
        }
        W0.n nVar2 = new W0.n(qVar.u(i4, i5), (W0.j) this.f2416m);
        sparseArray.put(i4, nVar2);
        return nVar2;
    }

    public b(Context context, Looper looper, Looper looper2, SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z, B b5) {
        this.f2415l = context.getApplicationContext();
        this.n = b5.a(looper, null);
        this.f2416m = new a(this, b5.a(looper2, null), surfaceHolderCallbackC0190z);
    }

    public b(Context context, p086u0.p pVar, Boolean bool) {
        AudioManager audioManagerJ = context == null ? null : i.j(context);
        if (audioManagerJ != null && (bool == null || !bool.booleanValue())) {
            Spatializer spatializer = audioManagerJ.getSpatializer();
            this.f2415l = spatializer;
            this.f2414k = spatializer.getImmersiveAudioLevel() != 0;
            p086u0.k kVar = new p086u0.k(pVar);
            this.n = kVar;
            Looper looperMyLooper = Looper.myLooper();
            looperMyLooper.getClass();
            Handler handler = new Handler(looperMyLooper);
            this.f2416m = handler;
            spatializer.addOnSpatializerStateChangedListener(new p006b0.D(1, handler), kVar);
            return;
        }
        this.f2415l = null;
        this.f2414k = false;
        this.f2416m = null;
        this.n = null;
    }
}
