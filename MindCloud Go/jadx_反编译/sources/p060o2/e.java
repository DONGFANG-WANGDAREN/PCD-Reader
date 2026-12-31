package p060o2;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import d4.a;
import p052m2.b;
import p052m2.c;
import p084t2.d;

/* JADX INFO: loaded from: classes.dex */
public final class e extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7757c;
    public final /* synthetic */ d d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Boolean bool, d dVar) {
        super("com.google.android.gms.common.api.internal.IStatusCallback", 0);
        this.f7757c = bool;
        this.d = dVar;
    }

    @Override // p052m2.b
    public final boolean f(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 != 1) {
            return false;
        }
        Status status = (Status) c.a(parcel, Status.CREATOR);
        c.b(parcel);
        a.N(status, this.f7757c, this.d);
        return true;
    }
}
