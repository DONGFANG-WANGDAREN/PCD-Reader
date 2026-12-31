package J1;

import C1.i;
import L1.g;
import L1.h;
import L1.k;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.baseflow.geolocator.GeolocatorLocationService;
import h3.p;
import java.util.HashMap;
import java.util.HashSet;
import p042k.W0;

/* JADX INFO: loaded from: classes.dex */
public class d implements p018d3.b, p022e3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final M1.a f639k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final L1.f f640l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final g f641m;
    public GeolocatorLocationService n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public W0 f642o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public W0 f643p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final c f644q = new c(this);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public i f645r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p022e3.b f646s;

    public d() {
        M1.a aVar;
        L1.f fVar;
        g gVar;
        synchronized (M1.a.class) {
            try {
                if (M1.a.n == null) {
                    M1.a.n = new M1.a();
                }
                aVar = M1.a.n;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f639k = aVar;
        synchronized (L1.f.class) {
            try {
                if (L1.f.f929l == null) {
                    L1.f.f929l = new L1.f();
                }
                fVar = L1.f.f929l;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f640l = fVar;
        synchronized (g.class) {
            try {
                if (g.f931k == null) {
                    g.f931k = new g();
                }
                gVar = g.f931k;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.f641m = gVar;
    }

    @Override // p022e3.a
    public final void onAttachedToActivity(p022e3.b bVar) {
        this.f646s = bVar;
        if (bVar != null) {
            ((W0) bVar).a(this.f640l);
            ((W0) this.f646s).b(this.f639k);
        }
        W0 w4 = this.f642o;
        if (w4 != null) {
            w4.f7007p = (Activity) ((W0) bVar).f7003k;
        }
        W0 w5 = this.f643p;
        if (w5 != null) {
            Activity activity = (Activity) ((W0) bVar).f7003k;
            if (activity == null && ((h) w5.f7008q) != null && ((i) w5.f7005m) != null) {
                w5.o();
            }
            w5.n = activity;
        }
        GeolocatorLocationService geolocatorLocationService = this.n;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.f4561o = (Activity) ((W0) this.f646s).f7003k;
        }
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        k kVar;
        W0 w4 = new W0();
        M1.a aVar2 = this.f639k;
        w4.f7004l = aVar2;
        L1.f fVar = this.f640l;
        w4.f7005m = fVar;
        w4.n = this.f641m;
        w4.f7006o = new HashMap();
        this.f642o = w4;
        Context context = aVar.f5010a;
        h3.f fVar2 = aVar.f5011b;
        if (((p) w4.f7008q) != null) {
            Log.w("MethodCallHandlerImpl", "Setting a method call handler before the last was disposed.");
            p pVar = (p) w4.f7008q;
            if (pVar == null) {
                Log.d("MethodCallHandlerImpl", "Tried to stop listening when no MethodChannel had been initialized.");
            } else {
                pVar.b(null);
                w4.f7008q = null;
            }
        }
        p pVar2 = new p(fVar2, "flutter.baseflow.com/geolocator_android");
        w4.f7008q = pVar2;
        pVar2.b(w4);
        w4.f7003k = context;
        W0 w5 = new W0();
        w5.f7004l = aVar2;
        w5.f7007p = fVar;
        this.f643p = w5;
        if (((i) w5.f7005m) != null) {
            Log.w("FlutterGeolocator", "Setting a event call handler before the last was disposed.");
            w5.o();
        }
        i iVar = new i(fVar2, "flutter.baseflow.com/geolocator_updates_android");
        w5.f7005m = iVar;
        iVar.b0(w5);
        w5.f7003k = context;
        i iVar2 = new i(1, false);
        this.f645r = iVar2;
        iVar2.f206m = context;
        if (((i) iVar2.f205l) != null) {
            Log.w("LocationServiceHandler", "Setting a event call handler before the last was disposed.");
            if (((i) iVar2.f205l) != null) {
                Context context2 = (Context) iVar2.f206m;
                if (context2 != null && (kVar = (k) iVar2.n) != null) {
                    context2.unregisterReceiver(kVar);
                }
                ((i) iVar2.f205l).b0(null);
                iVar2.f205l = null;
            }
        }
        i iVar3 = new i(fVar2, "flutter.baseflow.com/geolocator_service_updates_android");
        iVar2.f205l = iVar3;
        iVar3.b0(iVar2);
        iVar2.f206m = context;
        context.bindService(new Intent(context, (Class<?>) GeolocatorLocationService.class), this.f644q, 1);
    }

    @Override // p022e3.a
    public final void onDetachedFromActivity() {
        p022e3.b bVar = this.f646s;
        if (bVar != null) {
            ((W0) bVar).m(this.f640l);
            ((HashSet) ((W0) this.f646s).f7005m).remove(this.f639k);
        }
        W0 w4 = this.f642o;
        if (w4 != null) {
            w4.f7007p = null;
        }
        W0 w5 = this.f643p;
        if (w5 != null) {
            if (((h) w5.f7008q) != null && ((i) w5.f7005m) != null) {
                w5.o();
            }
            w5.n = null;
        }
        GeolocatorLocationService geolocatorLocationService = this.n;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.f4561o = null;
        }
        if (this.f646s != null) {
            this.f646s = null;
        }
    }

    @Override // p022e3.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        Context context = aVar.f5010a;
        GeolocatorLocationService geolocatorLocationService = this.n;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.f4560m--;
            Log.d("FlutterGeolocator", "Flutter engine disconnected. Connected engine count " + geolocatorLocationService.f4560m);
        }
        context.unbindService(this.f644q);
        W0 w4 = this.f642o;
        if (w4 != null) {
            p pVar = (p) w4.f7008q;
            if (pVar == null) {
                Log.d("MethodCallHandlerImpl", "Tried to stop listening when no MethodChannel had been initialized.");
            } else {
                pVar.b(null);
                w4.f7008q = null;
            }
            this.f642o.f7007p = null;
            this.f642o = null;
        }
        W0 w5 = this.f643p;
        if (w5 != null) {
            w5.o();
            this.f643p.f7006o = null;
            this.f643p = null;
        }
        i iVar = this.f645r;
        if (iVar != null) {
            iVar.f206m = null;
            if (((i) iVar.f205l) != null) {
                ((i) iVar.f205l).b0(null);
                iVar.f205l = null;
            }
            this.f645r = null;
        }
        GeolocatorLocationService geolocatorLocationService2 = this.n;
        if (geolocatorLocationService2 != null) {
            geolocatorLocationService2.f4561o = null;
        }
    }

    @Override // p022e3.a
    public final void onReattachedToActivityForConfigChanges(p022e3.b bVar) {
        onAttachedToActivity(bVar);
    }
}
