package p075r3;

import C1.i;
import F0.e;
import L2.C0057h;
import Y.r;
import android.content.Context;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.Surface;
import h3.f;
import io.flutter.embedding.engine.renderer.j;
import io.flutter.plugin.platform.o;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.sentry.protocol.SdkVersion;
import java.io.File;
import java.util.HashMap;
import java.util.Objects;
import p006b0.E;
import p018d3.b;
import p066q.a;
import p080s3.c;
import p080s3.d;

/* JADX INFO: loaded from: classes.dex */
public class C implements b, InterfaceC0341c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Q2.b f8308l;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LongSparseArray f8307k = new LongSparseArray();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final r f8309m = new r();
    public long n = 1;

    public static e e(f fVar) {
        String str = fVar.f8322a;
        if (str.startsWith("asset:")) {
            if (str.startsWith("asset:///")) {
                return new l(str, 0);
            }
            throw new IllegalArgumentException("assetUrl must start with 'asset:///'");
        }
        if (str.startsWith("rtsp:")) {
            if (str.startsWith("rtsp://")) {
                return new l(str, 1);
            }
            throw new IllegalArgumentException("rtspUrl must start with 'rtsp://'");
        }
        q qVar = fVar.f8323b;
        int i4 = 1;
        if (qVar != null) {
            int iOrdinal = qVar.ordinal();
            if (iOrdinal == 0) {
                i4 = 3;
            } else if (iOrdinal == 1) {
                i4 = 4;
            } else if (iOrdinal == 2) {
                i4 = 2;
            }
        }
        return new i(str, i4, new HashMap(fVar.f8324c), fVar.d);
    }

    public final long a(f fVar) {
        e eVarE = e(fVar);
        long j4 = this.n;
        this.n = 1 + j4;
        String string = Long.toString(j4);
        Q2.b bVar = this.f8308l;
        Context context = (Context) bVar.f1401k;
        d dVar = new d(x.a((f) bVar.f1402l, string), eVarE.e(), this.f8309m, null, new c(context, eVarE, 0));
        f fVar2 = (f) this.f8308l.f1402l;
        String string2 = Long.toString(j4);
        A.f8305a.getClass();
        z.b(fVar2, dVar, string2);
        dVar.d = new p011c0.b(fVar2, string2);
        this.f8307k.put(j4, dVar);
        return j4;
    }

    public final v b(f fVar) {
        e eVarE = e(fVar);
        long j4 = this.n;
        this.n = 1 + j4;
        String string = Long.toString(j4);
        j jVar = (j) this.f8308l.f1404o;
        jVar.getClass();
        TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducerD = jVar.d(1);
        Q2.b bVar = this.f8308l;
        p085t3.b bVar2 = new p085t3.b(x.a((f) bVar.f1402l, string), eVarE.e(), this.f8309m, textureRegistry$SurfaceProducerD, new c((Context) bVar.f1401k, eVarE, 1));
        bVar2.g = true;
        textureRegistry$SurfaceProducerD.setCallback(bVar2);
        Surface surface = textureRegistry$SurfaceProducerD.getSurface();
        ((E) bVar2.f8363e).H(surface);
        bVar2.g = surface == null;
        f fVar2 = (f) this.f8308l.f1402l;
        String string2 = Long.toString(j4);
        A.f8305a.getClass();
        z.b(fVar2, bVar2, string2);
        bVar2.d = new p011c0.b(fVar2, string2);
        this.f8307k.put(j4, bVar2);
        return new v(j4, textureRegistry$SurfaceProducerD.id());
    }

    public final void c(long j4) {
        LongSparseArray longSparseArray = this.f8307k;
        w wVar = (w) longSparseArray.get(j4);
        if (wVar != null) {
            wVar.b();
            longSparseArray.remove(j4);
            return;
        }
        String strC = "No player found with playerId <" + j4 + ">";
        if (longSparseArray.size() == 0) {
            strC = a.c(strC, " and no active players created by the plugin.");
        }
        throw new IllegalStateException(strC);
    }

    public final String d(String str, String str2) {
        if (str2 == null) {
            return ((B) this.f8308l.f1403m).f8306a.b(str);
        }
        p009b3.c cVar = ((B) this.f8308l.n).f8306a;
        StringBuilder sb = new StringBuilder(SdkVersion.JsonKeys.PACKAGES);
        String str3 = File.separator;
        sb.append(str3);
        sb.append(str2);
        sb.append(str3);
        sb.append(str);
        return cVar.b(sb.toString());
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        i iVarO = i.O();
        Context context = aVar.f5010a;
        f fVar = aVar.f5011b;
        p009b3.c cVar = (p009b3.c) iVarO.f205l;
        B b5 = new B(cVar);
        B b6 = new B(cVar);
        j jVar = aVar.f5012c;
        Q2.b bVar = new Q2.b();
        bVar.f1401k = context;
        bVar.f1402l = fVar;
        bVar.f1403m = b5;
        bVar.n = b6;
        bVar.f1404o = jVar;
        this.f8308l = bVar;
        InterfaceC0341c.f8314f.getClass();
        C0340b.b(fVar, this);
        o oVar = aVar.d;
        LongSparseArray longSparseArray = this.f8307k;
        Objects.requireNonNull(longSparseArray);
        oVar.c("plugins.flutter.dev/video_player_android", new C0057h(new io.sentry.util.b(5, longSparseArray)));
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        if (this.f8308l == null) {
            Log.wtf("VideoPlayerPlugin", "Detached from the engine before registering to it.");
        }
        Q2.b bVar = this.f8308l;
        f fVar = aVar.f5011b;
        bVar.getClass();
        InterfaceC0341c.f8314f.getClass();
        C0340b.b(fVar, null);
        this.f8308l = null;
        int i4 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.f8307k;
            if (i4 >= longSparseArray.size()) {
                longSparseArray.clear();
                return;
            } else {
                ((w) longSparseArray.valueAt(i4)).b();
                i4++;
            }
        }
    }
}
