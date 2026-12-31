package p021e2;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;
import p033h2.a;

/* JADX INFO: loaded from: classes.dex */
public final class A implements ServiceConnection {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f5141k = new HashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5142l = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5143m;
    public IBinder n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final z f5144o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ComponentName f5145p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C f5146q;

    public A(C c5, z zVar) {
        this.f5146q = c5;
        this.f5144o = zVar;
    }

    public final void a(String str, Executor executor) throws Throwable {
        this.f5142l = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (Build.VERSION.SDK_INT >= 31) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            C c5 = this.f5146q;
            a aVar = c5.d;
            Context context = c5.f5151b;
            try {
                boolean zB = aVar.b(context, str, this.f5144o.a(context), this, executor);
                this.f5143m = zB;
                if (zB) {
                    this.f5146q.f5152c.sendMessageDelayed(this.f5146q.f5152c.obtainMessage(1, this.f5144o), this.f5146q.f5154f);
                } else {
                    this.f5142l = 2;
                    try {
                        C c6 = this.f5146q;
                        c6.d.a(c6.f5151b, this);
                    } catch (IllegalArgumentException unused) {
                    }
                }
                StrictMode.setVmPolicy(vmPolicy);
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                StrictMode.setVmPolicy(vmPolicy);
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f5146q.f5150a) {
            try {
                this.f5146q.f5152c.removeMessages(1, this.f5144o);
                this.n = iBinder;
                this.f5145p = componentName;
                Iterator it = this.f5141k.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f5142l = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f5146q.f5150a) {
            try {
                this.f5146q.f5152c.removeMessages(1, this.f5144o);
                this.n = null;
                this.f5145p = componentName;
                Iterator it = this.f5141k.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f5142l = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
