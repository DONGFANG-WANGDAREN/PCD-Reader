package p052m2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements IInterface {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IBinder f7330c;
    public final String d;

    public /* synthetic */ a(IBinder iBinder, String str, int i4) {
        this.f7329b = i4;
        this.f7330c = iBinder;
        this.d = str;
    }

    public Parcel a() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.d);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        switch (this.f7329b) {
            case 0:
                break;
        }
        return this.f7330c;
    }

    public void b(Parcel parcel, int i4) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f7330c.transact(i4, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
