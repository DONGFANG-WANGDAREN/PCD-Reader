package N1;

import T2.d;
import android.app.Activity;
import android.content.Context;
import h3.p;
import java.util.HashSet;
import p008b2.g;
import p042k.W0;

/* JADX INFO: loaded from: classes.dex */
public final class a implements p018d3.b, p022e3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f1292k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p f1293l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p022e3.b f1294m;

    @Override // p022e3.a
    public final void onAttachedToActivity(p022e3.b bVar) {
        W0 w4 = (W0) bVar;
        Activity activity = (Activity) w4.f7003k;
        c cVar = this.f1292k;
        if (cVar != null) {
            cVar.f1297m = activity;
        }
        this.f1294m = bVar;
        w4.a(cVar);
        ((W0) this.f1294m).b(this.f1292k);
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        Context context = aVar.f5010a;
        this.f1292k = new c(context);
        p pVar = new p(aVar.f5011b, "flutter.baseflow.com/permissions/methods");
        this.f1293l = pVar;
        pVar.b(new d(context, new g(6), this.f1292k, new L1.g()));
    }

    @Override // p022e3.a
    public final void onDetachedFromActivity() {
        c cVar = this.f1292k;
        if (cVar != null) {
            cVar.f1297m = null;
        }
        p022e3.b bVar = this.f1294m;
        if (bVar != null) {
            ((W0) bVar).m(cVar);
            p022e3.b bVar2 = this.f1294m;
            ((HashSet) ((W0) bVar2).f7005m).remove(this.f1292k);
        }
        this.f1294m = null;
    }

    @Override // p022e3.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        this.f1293l.b(null);
        this.f1293l = null;
    }

    @Override // p022e3.a
    public final void onReattachedToActivityForConfigChanges(p022e3.b bVar) {
        onAttachedToActivity(bVar);
    }
}
