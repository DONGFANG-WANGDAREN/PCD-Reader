package I1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class f extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f576a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f578c;

    public f(p017d2.j jVar) {
        this.f578c = jVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f576a) {
            case 0:
                ((h3.g) this.f577b).c(((j) this.f578c).f().toString());
                return;
            default:
                Uri data = intent.getData();
                if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
                    Object obj = ((p017d2.j) this.f578c).f4966m;
                    throw null;
                }
                return;
        }
    }

    public f(j jVar, h3.g gVar) {
        this.f578c = jVar;
        this.f577b = gVar;
    }
}
