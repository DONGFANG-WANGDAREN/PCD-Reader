package V;

import L2.b0;
import X.D;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p006b0.SurfaceHolderCallbackC0190z;

/* JADX INFO: loaded from: classes.dex */
public final class a extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SurfaceHolderCallbackC0190z f2411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f2412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f2413c;

    public a(b bVar, D d, SurfaceHolderCallbackC0190z surfaceHolderCallbackC0190z) {
        this.f2413c = bVar;
        this.f2412b = d;
        this.f2411a = surfaceHolderCallbackC0190z;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.f2412b.c(new b0(5, this));
        }
    }
}
