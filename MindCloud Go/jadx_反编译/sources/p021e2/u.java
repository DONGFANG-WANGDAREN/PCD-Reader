package p021e2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.a;
import p052m2.b;
import p060o2.h;

/* JADX INFO: loaded from: classes.dex */
public final class u extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f5216c;
    public final int d;

    public u(a aVar, int i4) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 1);
        this.f5216c = aVar;
        this.d = i4;
    }

    @Override // p052m2.b
    public final boolean g(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            int i5 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) p055n2.a.a(parcel, Bundle.CREATOR);
            p055n2.a.b(parcel);
            s.e(this.f5216c, "onPostInitComplete can be called only once per call to getRemoteService");
            a aVar = this.f5216c;
            int i6 = this.d;
            aVar.getClass();
            w wVar = new w(aVar, i5, strongBinder, bundle);
            t tVar = aVar.f4597o;
            tVar.sendMessage(tVar.obtainMessage(1, i6, -1, wVar));
            this.f5216c = null;
        } else if (i4 == 2) {
            parcel.readInt();
            p055n2.a.b(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i4 != 3) {
                return false;
            }
            int i7 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            y yVar = (y) p055n2.a.a(parcel, y.CREATOR);
            p055n2.a.b(parcel);
            a aVar2 = this.f5216c;
            s.e(aVar2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            s.d(yVar);
            aVar2.f4591E = yVar;
            if (aVar2 instanceof h) {
                C0207d c0207d = yVar.n;
                h hVarB = h.b();
                i iVar = c0207d == null ? null : c0207d.f5159k;
                synchronized (hVarB) {
                    try {
                        if (iVar == null) {
                            iVar = h.f5185c;
                        } else {
                            i iVar2 = (i) hVarB.f5186a;
                            if (iVar2 == null || iVar2.f5187k < iVar.f5187k) {
                            }
                        }
                        hVarB.f5186a = iVar;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Bundle bundle2 = yVar.f5220k;
            s.e(this.f5216c, "onPostInitComplete can be called only once per call to getRemoteService");
            a aVar3 = this.f5216c;
            int i8 = this.d;
            aVar3.getClass();
            w wVar2 = new w(aVar3, i7, strongBinder2, bundle2);
            t tVar2 = aVar3.f4597o;
            tVar2.sendMessage(tVar2.obtainMessage(1, i8, -1, wVar2));
            this.f5216c = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
