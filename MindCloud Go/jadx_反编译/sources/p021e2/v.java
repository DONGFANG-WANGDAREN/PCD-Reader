package p021e2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.internal.a;

/* JADX INFO: loaded from: classes.dex */
public final class v implements ServiceConnection {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5217k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ a f5218l;

    public v(a aVar, int i4) {
        this.f5218l = aVar;
        this.f5217k = i4;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i4;
        int i5;
        a aVar = this.f5218l;
        if (iBinder == null) {
            synchronized (aVar.f4598p) {
                i4 = aVar.f4604w;
            }
            if (i4 == 3) {
                aVar.f4590D = true;
                i5 = 5;
            } else {
                i5 = 4;
            }
            t tVar = aVar.f4597o;
            tVar.sendMessage(tVar.obtainMessage(i5, aVar.f4592F.get(), 16));
            return;
        }
        synchronized (aVar.f4599q) {
            try {
                a aVar2 = this.f5218l;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                aVar2.f4600r = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof r)) ? new r(iBinder) : (r) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        a aVar3 = this.f5218l;
        int i6 = this.f5217k;
        x xVar = new x(aVar3, 0);
        t tVar2 = aVar3.f4597o;
        tVar2.sendMessage(tVar2.obtainMessage(7, i6, -1, xVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        a aVar;
        synchronized (this.f5218l.f4599q) {
            aVar = this.f5218l;
            aVar.f4600r = null;
        }
        int i4 = this.f5217k;
        t tVar = aVar.f4597o;
        tVar.sendMessage(tVar.obtainMessage(6, i4, 1));
    }
}
