package X2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import h3.p;
import h3.v;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.r;
import io.flutter.plugin.platform.s;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c implements p092v3.b {
    public static long y = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final HashMap f2909z = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FlutterJNI f2910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.j f2911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y2.b f2912c;
    public final d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p037i3.a f2913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1.i f2914f;
    public final p030g3.c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p004a3.b f2915h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p030g3.a f2916i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p030g3.a f2917j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p030g3.k f2918k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p017d2.j f2919l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p004a3.b f2920m;
    public final p004a3.b n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p030g3.m f2921o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p004a3.b f2922p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p030g3.b f2923q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final p017d2.j f2924r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final s f2925s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final r f2926t;
    public final p017d2.j u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final long f2928w;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final HashSet f2927v = new HashSet();
    public final a x = new a(this);

    public c(Context context, FlutterJNI flutterJNI, s sVar, boolean z4, boolean z5) {
        AssetManager assets;
        long j4 = y;
        y = 1 + j4;
        this.f2928w = j4;
        f2909z.put(Long.valueOf(j4), this);
        try {
            assets = context.createPackageContext(context.getPackageName(), 0).getAssets();
        } catch (PackageManager.NameNotFoundException unused) {
            assets = context.getAssets();
        }
        C1.i iVarO = C1.i.O();
        if (flutterJNI == null) {
            Object obj = iVarO.f206m;
            flutterJNI = new FlutterJNI();
        }
        this.f2910a = flutterJNI;
        Y2.b bVar = new Y2.b(flutterJNI, assets, this.f2928w);
        this.f2912c = bVar;
        flutterJNI.setPlatformMessageHandler(bVar.n);
        C1.i.O().getClass();
        this.f2914f = new C1.i(bVar, flutterJNI);
        new p(bVar, "flutter/deferredcomponent", v.f5984b).b(new p004a3.b(14, new L1.g()));
        C1.i.O().getClass();
        new HashMap();
        this.g = new p030g3.c(bVar);
        p017d2.j jVar = new p017d2.j(bVar, 10);
        this.f2915h = new p004a3.b(bVar, 18);
        this.f2916i = new p030g3.a(bVar, 1);
        this.f2917j = new p030g3.a(bVar, 0);
        this.f2919l = new p017d2.j(bVar, 11);
        p017d2.j jVar2 = new p017d2.j(bVar, context.getPackageManager());
        this.f2918k = new p030g3.k(bVar, z5);
        this.f2920m = new p004a3.b(bVar, 25);
        this.n = new p004a3.b(bVar, 27);
        p030g3.m mVar = new p030g3.m(bVar);
        this.f2921o = mVar;
        this.f2922p = new p004a3.b(bVar, 29);
        this.f2923q = new p030g3.b(bVar);
        this.f2924r = new p017d2.j(bVar, 16);
        p037i3.a aVar = new p037i3.a(context, jVar);
        this.f2913e = aVar;
        p009b3.c cVar = (p009b3.c) iVarO.f205l;
        if (!flutterJNI.isAttached()) {
            cVar.e(context.getApplicationContext());
            cVar.a(context, null);
        }
        r rVar = new r();
        rVar.f6356k = sVar.f6376k;
        rVar.f6359o = flutterJNI;
        sVar.f6379o = flutterJNI;
        flutterJNI.addEngineLifecycleListener(this.x);
        flutterJNI.setPlatformViewsController(sVar);
        flutterJNI.setPlatformViewsController2(rVar);
        flutterJNI.setLocalizationPlugin(aVar);
        iVarO.getClass();
        flutterJNI.setDeferredComponentManager(null);
        flutterJNI.setSettingsChannel(mVar);
        if (!flutterJNI.isAttached()) {
            flutterJNI.attachToNative();
            if (!flutterJNI.isAttached()) {
                throw new RuntimeException("FlutterEngine failed to attach to its native Object reference.");
            }
        }
        this.f2911b = new io.flutter.embedding.engine.renderer.j(flutterJNI);
        this.f2925s = sVar;
        this.f2926t = rVar;
        p017d2.j jVar3 = new p017d2.j(24, false);
        jVar3.f4965l = sVar;
        jVar3.f4966m = rVar;
        this.u = jVar3;
        d dVar = new d(context.getApplicationContext(), this, cVar);
        this.d = dVar;
        aVar.b(context.getResources().getConfiguration());
        if (z4) {
            Objects.requireNonNull((C1.i) cVar.f4362e);
            V.i.A(this);
        }
        p092v3.d.a(context, this);
        dVar.a(new p045k3.a(jVar2));
    }
}
