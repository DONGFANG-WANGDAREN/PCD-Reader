package p076s;

import C1.i;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import p053n0.n;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8376a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f8379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f8380f;
    public PendingIntent g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8381h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n f8383j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Bundle f8385l;
    public String n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f8387o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Notification f8388p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f8389q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f8377b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f8378c = new ArrayList();
    public final ArrayList d = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f8382i = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8384k = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8386m = 0;

    public c(Context context, String str) {
        Notification notification = new Notification();
        this.f8388p = notification;
        this.f8376a = context;
        this.n = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f8381h = 0;
        this.f8389q = new ArrayList();
        this.f8387o = true;
    }

    public static CharSequence b(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final Notification a() {
        Bundle bundle;
        i iVar = new i(this);
        Notification.Builder builder = (Notification.Builder) iVar.f205l;
        c cVar = (c) iVar.f206m;
        n nVar = cVar.f8383j;
        if (nVar != null) {
            new Notification.BigTextStyle(builder).setBigContentTitle(null).bigText((CharSequence) nVar.f7455l);
        }
        Notification notificationBuild = Build.VERSION.SDK_INT >= 26 ? builder.build() : builder.build();
        if (nVar != null) {
            cVar.f8383j.getClass();
        }
        if (nVar != null && (bundle = notificationBuild.extras) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", "androidx.core.app.NotificationCompat$BigTextStyle");
        }
        return notificationBuild;
    }

    public final void c(int i4, boolean z4) {
        Notification notification = this.f8388p;
        if (z4) {
            notification.flags = i4 | notification.flags;
        } else {
            notification.flags = (~i4) & notification.flags;
        }
    }

    public final void d(n nVar) {
        if (this.f8383j != nVar) {
            this.f8383j = nVar;
            if (((c) nVar.f7454k) != this) {
                nVar.f7454k = this;
                d(nVar);
            }
        }
    }
}
