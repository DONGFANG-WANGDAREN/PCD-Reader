package p054n1;

import J.b;
import J.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class A extends c {
    public static final Parcelable.Creator<A> CREATOR = new b(3);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Parcelable f7506m;

    public A(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f7506m = parcel.readParcelable(classLoader == null ? t.class.getClassLoader() : classLoader);
    }

    @Override // J.c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        super.writeToParcel(parcel, i4);
        parcel.writeParcelable(this.f7506m, 0);
    }
}
