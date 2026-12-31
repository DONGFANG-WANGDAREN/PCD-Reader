package f4;

import K3.i;
import android.content.Context;
import android.media.AudioManager;
import g4.l;
import g4.m;
import h3.g;
import h3.n;
import h3.o;
import h3.p;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p017d2.j;
import p100x3.r;

/* JADX INFO: loaded from: classes.dex */
public final class d implements p018d3.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j f5363k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Context f5364l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public h3.f f5365m;
    public j n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ConcurrentHashMap f5366o = new ConcurrentHashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a f5367p = new a(false, false, 2, 1, 1, 0);

    public static void c(m mVar, boolean z4) {
        mVar.f5759b.k0("audio.onPrepared", r.n(new p097w3.c("value", Boolean.valueOf(z4))));
    }

    public final AudioManager a() {
        Context context = this.f5364l;
        if (context == null) {
            i.g("context");
            throw null;
        }
        Object systemService = context.getApplicationContext().getSystemService("audio");
        i.c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return (AudioManager) systemService;
    }

    public final void b(String str) {
        i.e(str, "message");
        j jVar = this.f5363k;
        if (jVar != null) {
            jVar.k0("audio.onLog", r.n(new p097w3.c("value", str)));
        } else {
            i.g("globalEvents");
            throw null;
        }
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        i.e(aVar, "binding");
        Context context = aVar.f5010a;
        i.d(context, "getApplicationContext(...)");
        this.f5364l = context;
        h3.f fVar = aVar.f5011b;
        i.d(fVar, "getBinaryMessenger(...)");
        this.f5365m = fVar;
        this.n = new j(this);
        final int i4 = 0;
        new p(fVar, "xyz.luan/audioplayers").b(new n(this) { // from class: f4.b

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public final /* synthetic */ d f5361l;

            {
                this.f5361l = this;
            }

            @Override // h3.n
            public final void onMethodCall(h3.m mVar, o oVar) {
                switch (i4) {
                    case 0:
                        i.e(mVar, "call");
                        M2.f fVar2 = (M2.f) oVar;
                        try {
                            new c(2, this.f5361l, d.class, "methodHandler", "methodHandler(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", 0, 0, 0).invoke(mVar, fVar2);
                        } catch (Throwable th) {
                            fVar2.b("Unexpected AndroidAudioError", th.getMessage(), th);
                            return;
                        }
                        break;
                    default:
                        i.e(mVar, "call");
                        M2.f fVar3 = (M2.f) oVar;
                        try {
                            new c(2, this.f5361l, d.class, "globalMethodHandler", "globalMethodHandler(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", 0, 0, 1).invoke(mVar, fVar3);
                        } catch (Throwable th2) {
                            fVar3.b("Unexpected AndroidAudioError", th2.getMessage(), th2);
                        }
                        break;
                }
            }
        });
        final int i5 = 1;
        new p(fVar, "xyz.luan/audioplayers.global").b(new n(this) { // from class: f4.b

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public final /* synthetic */ d f5361l;

            {
                this.f5361l = this;
            }

            @Override // h3.n
            public final void onMethodCall(h3.m mVar, o oVar) {
                switch (i5) {
                    case 0:
                        i.e(mVar, "call");
                        M2.f fVar2 = (M2.f) oVar;
                        try {
                            new c(2, this.f5361l, d.class, "methodHandler", "methodHandler(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", 0, 0, 0).invoke(mVar, fVar2);
                        } catch (Throwable th) {
                            fVar2.b("Unexpected AndroidAudioError", th.getMessage(), th);
                            return;
                        }
                        break;
                    default:
                        i.e(mVar, "call");
                        M2.f fVar3 = (M2.f) oVar;
                        try {
                            new c(2, this.f5361l, d.class, "globalMethodHandler", "globalMethodHandler(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", 0, 0, 1).invoke(mVar, fVar3);
                        } catch (Throwable th2) {
                            fVar3.b("Unexpected AndroidAudioError", th2.getMessage(), th2);
                        }
                        break;
                }
            }
        });
        this.f5363k = new j(new C1.i(fVar, "xyz.luan/audioplayers.global/events"));
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        i.e(aVar, "binding");
        ConcurrentHashMap concurrentHashMap = this.f5366o;
        Collection<m> collectionValues = concurrentHashMap.values();
        i.d(collectionValues, "<get-values>(...)");
        for (m mVar : collectionValues) {
            mVar.e();
            j jVar = mVar.f5759b;
            g gVar = (g) jVar.f4966m;
            if (gVar != null) {
                gVar.a();
                jVar.f4966m = null;
            }
            ((C1.i) jVar.f4965l).b0(null);
        }
        concurrentHashMap.clear();
        j jVar2 = this.n;
        if (jVar2 == null) {
            i.g("soundPoolManager");
            throw null;
        }
        HashMap map = (HashMap) jVar2.f4966m;
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            l lVar = (l) ((Map.Entry) it.next()).getValue();
            lVar.f5755a.release();
            lVar.f5756b.clear();
            lVar.f5757c.clear();
        }
        map.clear();
        j jVar3 = this.f5363k;
        if (jVar3 == null) {
            i.g("globalEvents");
            throw null;
        }
        g gVar2 = (g) jVar3.f4966m;
        if (gVar2 != null) {
            gVar2.a();
            jVar3.f4966m = null;
        }
        ((C1.i) jVar3.f4965l).b0(null);
    }
}
