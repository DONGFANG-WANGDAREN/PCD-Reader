package N2;

import C1.l;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.Looper;
import h3.g;
import h3.h;

/* JADX INFO: loaded from: classes.dex */
public final class b extends BroadcastReceiver implements h {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l f1300k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public g f1301l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Handler f1302m = new Handler(Looper.getMainLooper());
    public a n;

    public b(Context context, l lVar) {
        this.f1300k = lVar;
    }

    @Override // h3.h
    public final void onCancel() {
        a aVar = this.n;
        if (aVar != null) {
            ((ConnectivityManager) this.f1300k.f215l).unregisterNetworkCallback(aVar);
            this.n = null;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        g gVar = this.f1301l;
        if (gVar != null) {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f1300k.f215l;
            gVar.c(l.j(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())));
        }
    }

    @Override // h3.h
    public final void s(Object obj, g gVar) {
        this.f1301l = gVar;
        a aVar = new a(this);
        this.n = aVar;
        l lVar = this.f1300k;
        ((ConnectivityManager) lVar.f215l).registerDefaultNetworkCallback(aVar);
        ConnectivityManager connectivityManager = (ConnectivityManager) lVar.f215l;
        this.f1302m.post(new G2.b(7, this, l.j(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork()))));
    }
}
