package Q2;

import K3.i;
import android.app.Activity;
import android.content.Context;
import h3.p;
import java.util.concurrent.atomic.AtomicBoolean;
import p042k.W0;
import p093w.k;

/* JADX INFO: loaded from: classes.dex */
public final class c implements p018d3.b, p022e3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f1405k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d f1406l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p f1407m;

    @Override // p022e3.a
    public final void onAttachedToActivity(p022e3.b bVar) {
        i.e(bVar, "binding");
        d dVar = this.f1406l;
        if (dVar == null) {
            i.g("manager");
            throw null;
        }
        W0 w4 = (W0) bVar;
        w4.a(dVar);
        b bVar2 = this.f1405k;
        if (bVar2 != null) {
            bVar2.f1402l = (Activity) w4.f7003k;
        } else {
            i.g("share");
            throw null;
        }
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        i.e(aVar, "binding");
        this.f1407m = new p(aVar.f5011b, "dev.fluttercommunity.plus/share");
        Context context = aVar.f5010a;
        i.d(context, "getApplicationContext(...)");
        d dVar = new d();
        dVar.f1409l = new AtomicBoolean(true);
        this.f1406l = dVar;
        i.e(context, "context");
        i.e(dVar, "manager");
        b bVar = new b();
        bVar.f1401k = context;
        bVar.f1402l = null;
        bVar.f1403m = dVar;
        bVar.n = k.h(new J2.a(3, bVar));
        bVar.f1404o = k.h(new a(0));
        this.f1405k = bVar;
        d dVar2 = this.f1406l;
        if (dVar2 == null) {
            i.g("manager");
            throw null;
        }
        T2.d dVar3 = new T2.d(bVar, dVar2);
        p pVar = this.f1407m;
        if (pVar != null) {
            pVar.b(dVar3);
        } else {
            i.g("methodChannel");
            throw null;
        }
    }

    @Override // p022e3.a
    public final void onDetachedFromActivity() {
        b bVar = this.f1405k;
        if (bVar != null) {
            bVar.f1402l = null;
        } else {
            i.g("share");
            throw null;
        }
    }

    @Override // p022e3.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        i.e(aVar, "binding");
        p pVar = this.f1407m;
        if (pVar != null) {
            pVar.b(null);
        } else {
            i.g("methodChannel");
            throw null;
        }
    }

    @Override // p022e3.a
    public final void onReattachedToActivityForConfigChanges(p022e3.b bVar) {
        i.e(bVar, "binding");
        onAttachedToActivity(bVar);
    }
}
