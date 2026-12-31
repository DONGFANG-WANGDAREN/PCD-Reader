package R2;

import K3.i;
import android.app.Activity;
import defpackage.d;
import defpackage.e;
import h3.f;
import p042k.W0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements p018d3.b, e, p022e3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f1723k;

    public final void a(defpackage.b bVar) throws a {
        b bVar2 = this.f1723k;
        i.b(bVar2);
        Activity activity = bVar2.f1722a;
        if (activity == null) {
            throw new a();
        }
        i.b(activity);
        boolean z4 = (activity.getWindow().getAttributes().flags & 128) != 0;
        Boolean bool = bVar.f3942a;
        i.b(bool);
        if (bool.booleanValue()) {
            if (z4) {
                return;
            }
            activity.getWindow().addFlags(128);
        } else if (z4) {
            activity.getWindow().clearFlags(128);
        }
    }

    @Override // p022e3.a
    public final void onAttachedToActivity(p022e3.b bVar) {
        i.e(bVar, "binding");
        b bVar2 = this.f1723k;
        if (bVar2 != null) {
            bVar2.f1722a = (Activity) ((W0) bVar).f7003k;
        }
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        i.e(aVar, "flutterPluginBinding");
        f fVar = aVar.f5011b;
        i.d(fVar, "getBinaryMessenger(...)");
        d.a(e.f5016c, fVar, this);
        this.f1723k = new b();
    }

    @Override // p022e3.a
    public final void onDetachedFromActivity() {
        b bVar = this.f1723k;
        if (bVar != null) {
            bVar.f1722a = null;
        }
    }

    @Override // p022e3.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        i.e(aVar, "binding");
        f fVar = aVar.f5011b;
        i.d(fVar, "getBinaryMessenger(...)");
        d.a(e.f5016c, fVar, null);
        this.f1723k = null;
    }

    @Override // p022e3.a
    public final void onReattachedToActivityForConfigChanges(p022e3.b bVar) {
        i.e(bVar, "binding");
        onAttachedToActivity(bVar);
    }
}
