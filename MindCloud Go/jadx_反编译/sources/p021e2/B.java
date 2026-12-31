package p021e2;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class B implements Handler.Callback {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C f5147k;

    public /* synthetic */ B(C c5) {
        this.f5147k = c5;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i4 = message.what;
        if (i4 == 0) {
            synchronized (this.f5147k.f5150a) {
                try {
                    z zVar = (z) message.obj;
                    A a4 = (A) this.f5147k.f5150a.get(zVar);
                    if (a4 != null && a4.f5141k.isEmpty()) {
                        if (a4.f5143m) {
                            a4.f5146q.f5152c.removeMessages(1, a4.f5144o);
                            C c5 = a4.f5146q;
                            c5.d.a(c5.f5151b, a4);
                            a4.f5143m = false;
                            a4.f5142l = 2;
                        }
                        this.f5147k.f5150a.remove(zVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i4 != 1) {
            return false;
        }
        synchronized (this.f5147k.f5150a) {
            try {
                z zVar2 = (z) message.obj;
                A a5 = (A) this.f5147k.f5150a.get(zVar2);
                if (a5 != null && a5.f5142l == 3) {
                    Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback ".concat(String.valueOf(zVar2)), new Exception());
                    ComponentName componentName = a5.f5145p;
                    if (componentName == null) {
                        zVar2.getClass();
                        componentName = null;
                    }
                    if (componentName == null) {
                        String str = zVar2.f5224b;
                        s.d(str);
                        componentName = new ComponentName(str, "unknown");
                    }
                    a5.onServiceDisconnected(componentName);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
