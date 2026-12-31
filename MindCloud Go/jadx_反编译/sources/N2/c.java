package N2;

import C1.i;
import C1.l;
import android.content.Context;
import android.net.ConnectivityManager;
import h3.f;
import h3.p;

/* JADX INFO: loaded from: classes.dex */
public class c implements p018d3.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p f1303k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public i f1304l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f1305m;

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        f fVar = aVar.f5011b;
        Context context = aVar.f5010a;
        this.f1303k = new p(fVar, "dev.fluttercommunity.plus/connectivity");
        this.f1304l = new i(fVar, "dev.fluttercommunity.plus/connectivity_status");
        l lVar = new l(10, (ConnectivityManager) context.getSystemService("connectivity"));
        l lVar2 = new l(11, lVar);
        this.f1305m = new b(context, lVar);
        this.f1303k.b(lVar2);
        this.f1304l.b0(this.f1305m);
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        this.f1303k.b(null);
        this.f1304l.b0(null);
        this.f1305m.onCancel();
        this.f1303k = null;
        this.f1304l = null;
        this.f1305m = null;
    }
}
