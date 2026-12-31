package p032h0;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Parcel;
import android.os.Trace;
import android.view.Surface;
import androidx.lifecycle.k;
import androidx.lifecycle.o;
import androidx.lifecycle.q;
import androidx.lifecycle.s;
import java.util.ArrayDeque;
import p008b2.c;
import p017d2.g;
import p017d2.i;
import p042k.I0;
import p043k0.j;
import p043k0.n;
import p059o1.a;
import p060o2.b;
import p060o2.e;
import p060o2.h;
import p060o2.l;
import p060o2.w;
import p084t2.d;

/* JADX INFO: loaded from: classes.dex */
public final class f implements j, i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5785k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f5786l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f5787m;

    /* JADX WARN: Code duplicated, block: B:34:0x00b2 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:11:0x0024, B:13:0x002f, B:14:0x0034, B:18:0x003a, B:20:0x0046, B:23:0x004d, B:25:0x0050, B:28:0x005e, B:31:0x0064, B:33:0x006e, B:36:0x00da, B:34:0x00b2, B:35:0x00d5), top: B:44:0x0024 }] */
    @Override // p017d2.i
    public void accept(Object obj, Object obj2) {
        g gVar;
        boolean z4;
        c cVar;
        h hVar = (h) obj;
        d dVar = (d) obj2;
        synchronized (this) {
            gVar = (g) ((O.f) this.f5786l).f1313c;
            z4 = this.f5785k;
            O.f fVar = (O.f) this.f5786l;
            cVar = null;
            fVar.f1312b = null;
            fVar.f1313c = null;
        }
        if (gVar == null) {
            dVar.a(Boolean.FALSE);
            return;
        }
        synchronized (hVar.f7761J) {
            try {
                p060o2.g gVar2 = (p060o2.g) hVar.f7761J.remove(gVar);
                if (gVar2 == null) {
                    dVar.a(Boolean.FALSE);
                    return;
                }
                O.f fVarE = gVar2.f7759c.e();
                fVarE.f1312b = null;
                fVarE.f1313c = null;
                if (z4) {
                    c[] cVarArrG = hVar.g();
                    if (cVarArrG != null) {
                        for (c cVar2 : cVarArrG) {
                            if ("location_updates_with_callback".equals(cVar2.f4334k)) {
                                cVar = cVar2;
                                break;
                            }
                        }
                        if (cVar != null && cVar.a() >= 1) {
                            w wVar = (w) hVar.p();
                            int iIdentityHashCode = System.identityHashCode(gVar2);
                            StringBuilder sb = new StringBuilder(String.valueOf(iIdentityHashCode).length() + 18);
                            sb.append("ILocationCallback@");
                            sb.append(iIdentityHashCode);
                            p060o2.j jVar = new p060o2.j(2, null, gVar2, null, sb.toString());
                            e eVar = new e(Boolean.TRUE, dVar);
                            Parcel parcelA = wVar.a();
                            b.b(parcelA, jVar);
                            parcelA.writeStrongBinder(eVar);
                            wVar.b(parcelA, 89);
                        } else {
                            w wVar2 = (w) hVar.p();
                            l lVar = new l(2, null, null, gVar2, null, new p060o2.f(dVar), null);
                            Parcel parcelA2 = wVar2.a();
                            b.b(parcelA2, lVar);
                            wVar2.b(parcelA2, 59);
                        }
                    } else {
                        w wVar3 = (w) hVar.p();
                        l lVar2 = new l(2, null, null, gVar2, null, new p060o2.f(dVar), null);
                        Parcel parcelA3 = wVar3.a();
                        b.b(parcelA3, lVar2);
                        wVar3.b(parcelA3, 59);
                    }
                } else {
                    dVar.a(Boolean.TRUE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p043k0.j
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public io.flutter.plugin.platform.f a(p011c0.e eVar) throws Exception {
        MediaCodec mediaCodecCreateByCodecName;
        p043k0.l eVar2;
        int i4;
        String str = ((n) eVar.f4417a).f7163a;
        io.flutter.plugin.platform.f fVar = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                if (!this.f5785k || Build.VERSION.SDK_INT < 36) {
                    eVar2 = new p043k0.e(mediaCodecCreateByCodecName, (HandlerThread) ((p043k0.b) this.f5787m).get());
                    i4 = 0;
                } else {
                    eVar2 = new p030g3.n(14, mediaCodecCreateByCodecName);
                    i4 = 4;
                }
                io.flutter.plugin.platform.f fVar2 = new io.flutter.plugin.platform.f(mediaCodecCreateByCodecName, (HandlerThread) ((p043k0.b) this.f5786l).get(), eVar2, (C1.i) eVar.f4421f);
                try {
                    Trace.endSection();
                    Surface surface = (Surface) eVar.d;
                    if (surface == null && ((n) eVar.f4417a).f7168h && Build.VERSION.SDK_INT >= 35) {
                        i4 |= 8;
                    }
                    io.flutter.plugin.platform.f.a(fVar2, (MediaFormat) eVar.f4418b, surface, (MediaCrypto) eVar.f4420e, i4);
                    return fVar2;
                } catch (Exception e5) {
                    e = e5;
                    fVar = fVar2;
                    if (fVar != null) {
                        fVar.release();
                    } else if (mediaCodecCreateByCodecName != null) {
                        mediaCodecCreateByCodecName.release();
                    }
                    throw e;
                }
            } catch (Exception e6) {
                e = e6;
            }
        } catch (Exception e7) {
            e = e7;
            mediaCodecCreateByCodecName = null;
        }
    }

    public void c(double d, double d5) {
        double[] dArr = (double[]) this.f5786l;
        double d6 = 1.0d;
        if (!this.f5785k) {
            d6 = 1.0d / (((dArr[7] * d5) + (dArr[3] * d)) + dArr[15]);
        }
        double d7 = ((dArr[4] * d5) + (dArr[0] * d) + dArr[12]) * d6;
        double d8 = ((dArr[5] * d5) + (dArr[1] * d) + dArr[13]) * d6;
        double[] dArr2 = (double[]) this.f5787m;
        if (d7 < dArr2[0]) {
            dArr2[0] = d7;
        } else if (d7 > dArr2[1]) {
            dArr2[1] = d7;
        }
        if (d8 < dArr2[2]) {
            dArr2[2] = d8;
        } else if (d8 > dArr2[3]) {
            dArr2[3] = d8;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.q, java.lang.Object] */
    public void d() {
        ?? r4 = this.f5786l;
        s sVarB = r4.b();
        if (sVarB.f3817c != k.f3808l) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        sVarB.a(new a(0, r4));
        final I0 i1 = (I0) this.f5787m;
        i1.getClass();
        if (i1.f6940a) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        sVarB.a(new o() { // from class: o1.b
            @Override // androidx.lifecycle.o
            public final void a(q qVar, androidx.lifecycle.j jVar) {
                K3.i.e(i1, "this$0");
            }
        });
        i1.f6940a = true;
        this.f5785k = true;
    }

    public synchronized O.f e() {
        return (O.f) this.f5786l;
    }

    public void f(p084t2.h hVar) {
        synchronized (this.f5786l) {
            try {
                if (((ArrayDeque) this.f5787m) == null) {
                    this.f5787m = new ArrayDeque();
                }
                ((ArrayDeque) this.f5787m).add(hVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void g(p084t2.i iVar) {
        p084t2.h hVar;
        synchronized (this.f5786l) {
            if (((ArrayDeque) this.f5787m) != null && !this.f5785k) {
                this.f5785k = true;
                while (true) {
                    synchronized (this.f5786l) {
                        try {
                            hVar = (p084t2.h) ((ArrayDeque) this.f5787m).poll();
                            if (hVar == null) {
                                this.f5785k = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    hVar.a(iVar);
                }
            }
        }
    }
}
