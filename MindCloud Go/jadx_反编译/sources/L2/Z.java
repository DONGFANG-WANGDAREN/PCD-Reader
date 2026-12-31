package L2;

import android.net.ConnectivityManager;
import android.net.Network;
import com.mindcloudgo.go.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Network f1032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f1033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f1034c;
    public final /* synthetic */ ConnectivityManager d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ K3.o f1035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ M2.f f1036f;

    public Z(Network network, MainActivity mainActivity, String str, ConnectivityManager connectivityManager, K3.o oVar, M2.f fVar) {
        this.f1032a = network;
        this.f1033b = mainActivity;
        this.f1034c = str;
        this.d = connectivityManager;
        this.f1035e = oVar;
        this.f1036f = fVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        K3.i.e(network, "network");
        Network network2 = this.f1032a;
        if (network2 == null || !network.equals(network2)) {
            MainActivity mainActivity = this.f1033b;
            mainActivity.f4637O = network;
            mainActivity.f4638P = this.f1034c;
            ConnectivityManager connectivityManager = this.d;
            synchronized (mainActivity) {
                if (connectivityManager.bindProcessToNetwork(network)) {
                    mainActivity.f4640R = null;
                }
            }
            K3.o oVar = this.f1035e;
            MainActivity mainActivity2 = this.f1033b;
            M2.f fVar = this.f1036f;
            if (oVar.f897k) {
                return;
            }
            oVar.f897k = true;
            mainActivity2.runOnUiThread(new I(fVar, true, 5));
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        K3.i.e(network, "network");
        if (K3.i.a(this.f1033b.f4637O, network)) {
            MainActivity mainActivity = this.f1033b;
            mainActivity.f4637O = null;
            mainActivity.f4638P = null;
        }
        MainActivity mainActivity2 = this.f1033b;
        ConnectivityManager connectivityManager = this.d;
        synchronized (mainActivity2) {
            if (K3.i.a(connectivityManager.getBoundNetworkForProcess(), network) && connectivityManager.bindProcessToNetwork(null)) {
                mainActivity2.f4640R = null;
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        try {
            this.d.unregisterNetworkCallback(this);
        } catch (Throwable th) {
            p095w1.g.e(th);
        }
        MainActivity mainActivity = this.f1033b;
        if (mainActivity.f4636N == this) {
            mainActivity.f4636N = null;
        }
        mainActivity.f4637O = null;
        mainActivity.f4638P = null;
        K3.o oVar = this.f1035e;
        if (oVar.f897k) {
            return;
        }
        oVar.f897k = true;
        mainActivity.runOnUiThread(new I(this.f1036f, false, 5));
    }
}
