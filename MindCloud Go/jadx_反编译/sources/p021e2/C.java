package p021e2;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import p033h2.a;
import p052m2.f;

/* JADX INFO: loaded from: classes.dex */
public final class C {
    public static final Object g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static C f5148h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static HandlerThread f5149i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f5150a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile f f5152c;
    public final a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5154f;

    public C(Context context, Looper looper) {
        B b5 = new B(this);
        this.f5151b = context.getApplicationContext();
        f fVar = new f(looper, b5);
        Looper.getMainLooper();
        this.f5152c = fVar;
        if (a.f5966b == null) {
            synchronized (a.f5965a) {
                try {
                    if (a.f5966b == null) {
                        a aVar = new a();
                        new ConcurrentHashMap();
                        a.f5966b = aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        a aVar2 = a.f5966b;
        s.d(aVar2);
        this.d = aVar2;
        this.f5153e = 5000L;
        this.f5154f = 300000L;
    }

    public final void a(String str, ServiceConnection serviceConnection, boolean z4) {
        z zVar = new z(str, z4);
        s.e(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f5150a) {
            try {
                A a4 = (A) this.f5150a.get(zVar);
                if (a4 == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: ".concat(zVar.toString()));
                }
                if (!a4.f5141k.containsKey(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(zVar.toString()));
                }
                a4.f5141k.remove(serviceConnection);
                if (a4.f5141k.isEmpty()) {
                    this.f5152c.sendMessageDelayed(this.f5152c.obtainMessage(0, zVar), this.f5153e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b(z zVar, v vVar, String str) {
        boolean z4;
        synchronized (this.f5150a) {
            try {
                A a4 = (A) this.f5150a.get(zVar);
                if (a4 == null) {
                    a4 = new A(this, zVar);
                    a4.f5141k.put(vVar, vVar);
                    a4.a(str, null);
                    this.f5150a.put(zVar, a4);
                } else {
                    this.f5152c.removeMessages(0, zVar);
                    if (a4.f5141k.containsKey(vVar)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(zVar.toString()));
                    }
                    a4.f5141k.put(vVar, vVar);
                    int i4 = a4.f5142l;
                    if (i4 == 1) {
                        vVar.onServiceConnected(a4.f5145p, a4.n);
                    } else if (i4 == 2) {
                        a4.a(str, null);
                    }
                }
                z4 = a4.f5143m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }
}
