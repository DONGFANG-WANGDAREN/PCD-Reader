package I1;

import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.CountDownLatch;
import p042k.W0;

/* JADX INFO: loaded from: classes.dex */
public final class h extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f582a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f584c;

    public h(W0 w4, CountDownLatch countDownLatch) {
        this.f583b = w4;
        this.f584c = countDownLatch;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        switch (this.f582a) {
            case 0:
                super.onAvailable(network);
                ConnectivityManager connectivityManager = (ConnectivityManager) this.f583b;
                connectivityManager.unregisterNetworkCallback(this);
                new Handler(Looper.getMainLooper()).post(new g((M2.f) this.f584c, connectivityManager.bindProcessToNetwork(network), 0));
                break;
            default:
                K3.i.e(network, "network");
                Log.i("CellularSocketHelper", "蜂窝网络可用: " + network);
                ((W0) this.f583b).n = network;
                ((CountDownLatch) this.f584c).countDown();
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        switch (this.f582a) {
            case 1:
                K3.i.e(network, "network");
                Log.w("CellularSocketHelper", "蜂窝网络丢失: " + network);
                W0 w4 = (W0) this.f583b;
                if (K3.i.a((Network) w4.n, network)) {
                    w4.n = null;
                }
                break;
            default:
                super.onLost(network);
                break;
        }
    }

    public h(j jVar, ConnectivityManager connectivityManager, M2.f fVar) {
        this.f583b = connectivityManager;
        this.f584c = fVar;
    }
}
