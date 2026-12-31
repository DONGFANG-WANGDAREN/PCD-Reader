package N2;

import C1.l;
import L2.b0;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f1299a;

    public a(b bVar) {
        this.f1299a = bVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        b bVar = this.f1299a;
        bVar.f1302m.post(new G2.b(7, bVar, l.j(((ConnectivityManager) bVar.f1300k.f215l).getNetworkCapabilities(network))));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        b bVar = this.f1299a;
        bVar.f1300k.getClass();
        bVar.f1302m.post(new G2.b(7, bVar, l.j(networkCapabilities)));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        b bVar = this.f1299a;
        bVar.f1302m.postDelayed(new b0(2, bVar), 500L);
    }
}
