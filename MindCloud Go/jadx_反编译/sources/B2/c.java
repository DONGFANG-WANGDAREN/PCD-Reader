package B2;

import K3.i;
import android.app.Activity;
import android.content.Context;
import h3.p;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p042k.W0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements p018d3.b, p022e3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p f165k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f166l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C2.a f167m;
    public p022e3.b n;

    @Override // p022e3.a
    public final void onAttachedToActivity(p022e3.b bVar) {
        i.e(bVar, "binding");
        this.n = bVar;
        C2.a aVar = this.f167m;
        if (aVar != null) {
            W0 w4 = (W0) bVar;
            aVar.f223l = (Activity) w4.f7003k;
            w4.b(aVar);
        }
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        i.e(aVar, "binding");
        C2.a aVar2 = new C2.a();
        this.f167m = aVar2;
        h3.f fVar = aVar.f5011b;
        i.d(fVar, "getBinaryMessenger(...)");
        Context context = aVar.f5010a;
        i.d(context, "getApplicationContext(...)");
        this.f166l = new b(aVar2, fVar, context);
        p pVar = new p(fVar, "com.llfbandit.record/messages");
        this.f165k = pVar;
        pVar.b(this.f166l);
    }

    @Override // p022e3.a
    public final void onDetachedFromActivity() {
        C2.a aVar = this.f167m;
        if (aVar != null) {
            aVar.f223l = null;
            p022e3.b bVar = this.n;
            if (bVar != null) {
                ((HashSet) ((W0) bVar).f7005m).remove(aVar);
            }
        }
        this.n = null;
    }

    @Override // p022e3.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        i.e(aVar, "binding");
        p pVar = this.f165k;
        if (pVar != null) {
            pVar.b(null);
        }
        this.f165k = null;
        b bVar = this.f166l;
        if (bVar != null) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) bVar.f164o;
            for (Object obj : concurrentHashMap.entrySet()) {
                i.d(obj, "next(...)");
                Map.Entry entry = (Map.Entry) obj;
                Object value = entry.getValue();
                i.d(value, "<get-value>(...)");
                Object key = entry.getKey();
                i.d(key, "<get-key>(...)");
                bVar.f((g) value, (String) key, null);
            }
            concurrentHashMap.clear();
        }
        this.f166l = null;
    }

    @Override // p022e3.a
    public final void onReattachedToActivityForConfigChanges(p022e3.b bVar) {
        i.e(bVar, "binding");
        onDetachedFromActivity();
        onAttachedToActivity(bVar);
    }
}
