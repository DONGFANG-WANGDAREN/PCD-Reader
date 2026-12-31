package p021e2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.a;
import p013c2.g;
import p013c2.h;

/* JADX INFO: loaded from: classes.dex */
public final class w extends p {
    public final IBinder g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a f5219h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(a aVar, int i4, IBinder iBinder, Bundle bundle) {
        super(aVar, i4, bundle);
        this.f5219h = aVar;
        this.g = iBinder;
    }

    @Override // p021e2.p
    public final void a(p008b2.a aVar) {
        h hVar = this.f5219h.y;
        if (hVar != null) {
            ((h) hVar.f5186a).a(aVar);
        }
        System.currentTimeMillis();
    }

    @Override // p021e2.p
    public final boolean b() {
        IBinder iBinder = this.g;
        try {
            s.d(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            a aVar = this.f5219h;
            if (!aVar.q().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + aVar.q() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface iInterfaceM = aVar.m(iBinder);
            if (iInterfaceM == null || !(a.u(aVar, 2, 4, iInterfaceM) || a.u(aVar, 3, 4, iInterfaceM))) {
                return false;
            }
            aVar.f4589C = null;
            h hVar = aVar.x;
            if (hVar == null) {
                return true;
            }
            ((g) hVar.f5186a).d();
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
