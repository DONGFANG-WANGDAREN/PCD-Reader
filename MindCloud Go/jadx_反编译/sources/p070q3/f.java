package p070q3;

import C1.i;
import android.app.Activity;
import android.util.Log;
import p018d3.b;
import p022e3.a;
import p042k.W0;

/* JADX INFO: loaded from: classes.dex */
public final class f implements b, a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public i f8052k;

    @Override // p022e3.a
    public final void onAttachedToActivity(p022e3.b bVar) {
        i iVar = this.f8052k;
        if (iVar == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
        } else {
            iVar.n = (Activity) ((W0) bVar).f7003k;
        }
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        i iVar = new i(aVar.f5010a);
        this.f8052k = iVar;
        i.c0(aVar.f5011b, iVar);
    }

    @Override // p022e3.a
    public final void onDetachedFromActivity() {
        i iVar = this.f8052k;
        if (iVar == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
        } else {
            iVar.n = null;
        }
    }

    @Override // p022e3.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        if (this.f8052k == null) {
            Log.wtf("UrlLauncherPlugin", "Already detached from the engine.");
        } else {
            i.c0(aVar.f5011b, null);
            this.f8052k = null;
        }
    }

    @Override // p022e3.a
    public final void onReattachedToActivityForConfigChanges(p022e3.b bVar) {
        onAttachedToActivity(bVar);
    }
}
