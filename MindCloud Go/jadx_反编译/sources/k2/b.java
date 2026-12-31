package k2;

import O.m;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f7266b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f7267a;

    static {
        b bVar = new b();
        bVar.f7267a = null;
        f7266b = bVar;
    }

    public static m a(Context context) {
        m mVar;
        b bVar = f7266b;
        synchronized (bVar) {
            try {
                if (bVar.f7267a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    bVar.f7267a = new m(context, (byte) 0);
                }
                mVar = bVar.f7267a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mVar;
    }
}
