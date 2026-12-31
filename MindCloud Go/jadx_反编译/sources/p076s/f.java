package p076s;

import android.app.Notification;
import android.os.Parcel;
import p005b.a;
import p005b.c;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Notification f8392c;

    public f(String str, int i4, Notification notification) {
        this.f8390a = str;
        this.f8391b = i4;
        this.f8392c = notification;
    }

    public final void a(c cVar) {
        String str = this.f8390a;
        int i4 = this.f8391b;
        Notification notification = this.f8392c;
        a aVar = (a) cVar;
        aVar.getClass();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(c.f3945a);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i4);
            parcelObtain.writeString(null);
            parcelObtain.writeTypedObject(notification, 0);
            aVar.f3943b.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
        sb.append(this.f8390a);
        sb.append(", id:");
        return p066q.a.e(sb, this.f8391b, ", tag:null]");
    }
}
