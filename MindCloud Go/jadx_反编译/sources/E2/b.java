package E2;

import C1.l;
import K3.i;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class b extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IntentFilter f347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AudioManager f348c;
    public l d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f350f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f351h;

    public b(Context context) {
        i.e(context, "context");
        this.f346a = context;
        IntentFilter intentFilter = new IntentFilter();
        this.f347b = intentFilter;
        Object systemService = context.getSystemService("audio");
        i.c(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.f348c = (AudioManager) systemService;
        this.f349e = new HashSet();
        intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        i.e(context, "context");
        i.e(intent, "intent");
        int intExtra = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1);
        if (intExtra == 0 || intExtra != 1 || this.f351h) {
            return;
        }
        this.f351h = true;
        l lVar = this.d;
        if (lVar != null) {
            ((J3.a) lVar.f215l).invoke();
        }
    }
}
