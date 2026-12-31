package p042k;

import J.b;
import J.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class R0 extends c {
    public static final Parcelable.Creator<R0> CREATOR = new b(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6964m;
    public boolean n;

    public R0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f6964m = parcel.readInt();
        this.n = parcel.readInt() != 0;
    }

    @Override // J.c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        super.writeToParcel(parcel, i4);
        parcel.writeInt(this.f6964m);
        parcel.writeInt(this.n ? 1 : 0);
    }
}
