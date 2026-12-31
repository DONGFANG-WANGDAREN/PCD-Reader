package J2;

import K3.i;
import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.util.Log;
import com.mindcloudgo.go.MainActivity;
import g4.g;
import g4.m;
import io.sentry.flutter.SafeReplayRecorderCallbacks;
import io.sentry.flutter.SentryFlutterPlugin;
import p042k.W0;
import p097w3.h;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements J3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f653k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f654l;

    public /* synthetic */ a(int i4, Object obj) {
        this.f653k = i4;
        this.f654l = obj;
    }

    @Override // J3.a
    public final Object invoke() {
        g gVar;
        int i4 = this.f653k;
        h hVar = h.f9088a;
        Object obj = this.f654l;
        switch (i4) {
            case 0:
                f fVar = ((b) obj).f657c;
                if (fVar != null && fVar.a()) {
                    fVar.f670c.set(true);
                    fVar.d.set(true);
                }
                return hVar;
            case 1:
                MainActivity.Companion companion = MainActivity.f4623n0;
                return Boolean.valueOf(((ConnectivityManager) obj).bindProcessToNetwork(null));
            case 2:
                MainActivity.Companion companion2 = MainActivity.f4623n0;
                Object systemService = ((W0) obj).f7003k.getSystemService("connectivity");
                i.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                Network[] allNetworks = connectivityManager.getAllNetworks();
                i.d(allNetworks, "getAllNetworks(...)");
                boolean zBindProcessToNetwork = false;
                for (Network network : allNetworks) {
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                    if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                        zBindProcessToNetwork = connectivityManager.bindProcessToNetwork(network);
                        Log.i("CellularSocketHelper", "进程绑定到 WiFi 网络: " + network + ", 结果: " + zBindProcessToNetwork);
                        return Boolean.valueOf(zBindProcessToNetwork);
                    }
                }
                Log.w("CellularSocketHelper", "WiFi 网络不可用，无法绑定进程");
                return Boolean.valueOf(zBindProcessToNetwork);
            case 3:
                Q2.b bVar = (Q2.b) obj;
                StringBuilder sb = new StringBuilder();
                Context context = (Activity) bVar.f1402l;
                if (context == null) {
                    context = (Context) bVar.f1401k;
                }
                sb.append(context.getPackageName());
                sb.append(".flutter.share_provider");
                return sb.toString();
            case 4:
                m mVar = (m) obj;
                if (mVar.n && (gVar = mVar.f5761e) != null) {
                    gVar.start();
                }
                return hVar;
            default:
                return SentryFlutterPlugin.Companion.setupReplay$lambda$1((SafeReplayRecorderCallbacks) obj);
        }
    }
}
