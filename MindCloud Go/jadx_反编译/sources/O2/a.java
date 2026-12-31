package O2;

import C1.l;
import K3.i;
import T2.d;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import h3.f;
import h3.p;
import p018d3.b;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p f1367k;

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        ConnectivityManager connectivityManager;
        i.e(aVar, "binding");
        f fVar = aVar.f5011b;
        i.d(fVar, "getBinaryMessenger(...)");
        Context context = aVar.f5010a;
        i.d(context, "getApplicationContext(...)");
        this.f1367k = new p(fVar, "dev.fluttercommunity.plus/network_info");
        Object systemService = context.getApplicationContext().getSystemService("wifi");
        i.c(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        WifiManager wifiManager = (WifiManager) systemService;
        if (Build.VERSION.SDK_INT >= 31) {
            Object systemService2 = context.getApplicationContext().getSystemService("connectivity");
            i.c(systemService2, "null cannot be cast to non-null type android.net.ConnectivityManager");
            connectivityManager = (ConnectivityManager) systemService2;
        } else {
            connectivityManager = null;
        }
        l lVar = new l(12, new d(10, wifiManager, connectivityManager));
        p pVar = this.f1367k;
        if (pVar != null) {
            pVar.b(lVar);
        } else {
            i.g("methodChannel");
            throw null;
        }
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        i.e(aVar, "binding");
        p pVar = this.f1367k;
        if (pVar != null) {
            pVar.b(null);
        } else {
            i.g("methodChannel");
            throw null;
        }
    }
}
