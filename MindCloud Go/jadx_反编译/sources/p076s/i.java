package p076s;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p005b.a;
import p005b.b;
import p005b.c;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Handler.Callback, ServiceConnection {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f8399k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Handler f8400l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f8401m = new HashMap();
    public HashSet n = new HashSet();

    public i(Context context) {
        this.f8399k = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f8400l = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(h hVar) {
        boolean z4;
        ComponentName componentName = hVar.f8395a;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + hVar.d.size() + " queued tasks");
        }
        ArrayDeque arrayDeque = hVar.d;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (hVar.f8396b) {
            z4 = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.f8399k;
            boolean zBindService = context.bindService(component, this, 33);
            hVar.f8396b = zBindService;
            if (zBindService) {
                hVar.f8398e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z4 = hVar.f8396b;
        }
        if (!z4 || hVar.f8397c == null) {
            b(hVar);
            return;
        }
        while (true) {
            f fVar = (f) arrayDeque.peek();
            if (fVar == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Sending task " + fVar);
                }
                fVar.a(hVar.f8397c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Remote service has died: " + componentName);
                }
            } catch (RemoteException e5) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e5);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(hVar);
    }

    public final void b(h hVar) {
        ComponentName componentName = hVar.f8395a;
        ArrayDeque arrayDeque = hVar.d;
        Handler handler = this.f8400l;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i4 = hVar.f8398e;
        int i5 = i4 + 1;
        hVar.f8398e = i5;
        if (i5 <= 6) {
            int i6 = (1 << i4) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i6 + " ms");
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i6);
            return;
        }
        Log.w("NotifManCompat", "Giving up on delivering " + arrayDeque.size() + " tasks to " + componentName + " after " + hVar.f8398e + " retries");
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i4 = message.what;
        c cVar = null;
        if (i4 == 0) {
            f fVar = (f) message.obj;
            String string = Settings.Secure.getString(this.f8399k.getContentResolver(), "enabled_notification_listeners");
            synchronized (j.f8402b) {
                if (string != null) {
                    try {
                        if (!string.equals(j.f8403c)) {
                            String[] strArrSplit = string.split(":", -1);
                            HashSet hashSet2 = new HashSet(strArrSplit.length);
                            for (String str : strArrSplit) {
                                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                                if (componentNameUnflattenFromString != null) {
                                    hashSet2.add(componentNameUnflattenFromString.getPackageName());
                                }
                            }
                            j.d = hashSet2;
                            j.f8403c = string;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                hashSet = j.d;
            }
            if (!hashSet.equals(this.n)) {
                this.n = hashSet;
                List<ResolveInfo> listQueryIntentServices = this.f8399k.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet<ComponentName> hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : listQueryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                for (ComponentName componentName2 : hashSet3) {
                    if (!this.f8401m.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                        }
                        this.f8401m.put(componentName2, new h(componentName2));
                    }
                }
                Iterator it = this.f8401m.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                        }
                        h hVar = (h) entry.getValue();
                        if (hVar.f8396b) {
                            this.f8399k.unbindService(this);
                            hVar.f8396b = false;
                        }
                        hVar.f8397c = null;
                        it.remove();
                    }
                }
            }
            for (h hVar2 : this.f8401m.values()) {
                hVar2.d.add(fVar);
                a(hVar2);
            }
        } else if (i4 == 1) {
            g gVar = (g) message.obj;
            ComponentName componentName3 = gVar.f8393a;
            IBinder iBinder = gVar.f8394b;
            h hVar3 = (h) this.f8401m.get(componentName3);
            if (hVar3 != null) {
                int i5 = b.f3944b;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(c.f3945a);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof c)) {
                        a aVar = new a();
                        aVar.f3943b = iBinder;
                        cVar = aVar;
                    } else {
                        cVar = (c) iInterfaceQueryLocalInterface;
                    }
                }
                hVar3.f8397c = cVar;
                hVar3.f8398e = 0;
                a(hVar3);
                return true;
            }
        } else if (i4 == 2) {
            h hVar4 = (h) this.f8401m.get((ComponentName) message.obj);
            if (hVar4 != null) {
                if (hVar4.f8396b) {
                    this.f8399k.unbindService(this);
                    hVar4.f8396b = false;
                }
                hVar4.f8397c = null;
                return true;
            }
        } else {
            if (i4 != 3) {
                return false;
            }
            h hVar5 = (h) this.f8401m.get((ComponentName) message.obj);
            if (hVar5 != null) {
                a(hVar5);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.f8400l.obtainMessage(1, new g(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.f8400l.obtainMessage(2, componentName).sendToTarget();
    }
}
