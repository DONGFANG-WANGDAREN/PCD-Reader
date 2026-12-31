package S2;

import K3.i;
import X.q;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import h3.g;
import io.flutter.plugins.urllauncher.WebViewActivity;
import p015d0.C0192b;
import p015d0.C0194d;

/* JADX INFO: loaded from: classes.dex */
public final class d extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1813b;

    public /* synthetic */ d(int i4, Object obj) {
        this.f1812a = i4;
        this.f1813b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        e eVar;
        g gVar;
        switch (this.f1812a) {
            case 0:
                i.e(context, "context");
                i.e(intent, "intent");
                if (intent.getBooleanExtra("resultsUpdated", false) && (gVar = (eVar = (e) this.f1813b).f1823v) != null) {
                    gVar.c(eVar.d());
                    break;
                }
                break;
            case 1:
                ((q) this.f1813b).f2788a.execute(new G2.b(11, this, context));
                break;
            case 2:
                if (!isInitialStickyBroadcast()) {
                    C0194d c0194d = (C0194d) this.f1813b;
                    c0194d.a(C0192b.c(context, intent, c0194d.f4826i, c0194d.f4825h));
                }
                break;
            default:
                if ("close action".equals(intent.getAction())) {
                    ((WebViewActivity) this.f1813b).finish();
                }
                break;
        }
    }
}
