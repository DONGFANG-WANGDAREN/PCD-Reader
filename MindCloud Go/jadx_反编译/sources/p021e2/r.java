package p021e2;

import H.f;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class r implements IInterface {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IBinder f5211b;

    public r(IBinder iBinder) {
        this.f5211b = iBinder;
    }

    public final void a(u uVar, e eVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(uVar);
            parcelObtain.writeInt(1);
            f.a(eVar, parcelObtain, 0);
            this.f5211b.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f5211b;
    }
}
