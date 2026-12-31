package I1;

import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Build;
import h3.o;

/* JADX INFO: loaded from: classes.dex */
public final class d extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f571a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ConnectivityManager f573c;
    public final /* synthetic */ j d;

    public d(j jVar, o oVar, ConnectivityManager connectivityManager) {
        this.d = jVar;
        this.f572b = oVar;
        this.f573c = connectivityManager;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        super.onAvailable(network);
        if (this.f571a) {
            return;
        }
        this.d.f591m = network;
        this.f572b.c(Boolean.TRUE);
        this.f571a = true;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        super.onLost(network);
        if (Build.VERSION.SDK_INT == 29) {
            this.f573c.unregisterNetworkCallback(this);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        super.onUnavailable();
        if (Build.VERSION.SDK_INT == 29) {
            this.f573c.unregisterNetworkCallback(this);
        }
        if (this.f571a) {
            return;
        }
        this.f572b.c(Boolean.FALSE);
        this.f571a = true;
    }
}
