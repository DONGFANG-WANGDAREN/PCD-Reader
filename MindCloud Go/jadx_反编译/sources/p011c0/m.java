package p011c0;

import android.media.metrics.LogSessionId;
import android.os.Build;
import p004a3.b;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f4466c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f4468b;

    static {
        new m("");
        f4466c = new m("preload");
    }

    public m(String str) {
        b bVar;
        this.f4467a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            bVar = new b(3);
            bVar.f3376l = LogSessionId.LOG_SESSION_ID_NONE;
        } else {
            bVar = null;
        }
        this.f4468b = bVar;
    }

    public final synchronized LogSessionId a() {
        b bVar;
        bVar = this.f4468b;
        bVar.getClass();
        return (LogSessionId) bVar.f3376l;
    }
}
