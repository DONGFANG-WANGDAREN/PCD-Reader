package p021e2;

import H.f;
import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import p026f2.a;

/* JADX INFO: loaded from: classes.dex */
public final class n extends a {
    public static final Parcelable.Creator<n> CREATOR = new f(9);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5199k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Account f5200l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f5201m;
    public final GoogleSignInAccount n;

    public n(int i4, Account account, int i5, GoogleSignInAccount googleSignInAccount) {
        this.f5199k = i4;
        this.f5200l = account;
        this.f5201m = i5;
        this.n = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iD0 = k2.a.d0(parcel, 20293);
        k2.a.g0(parcel, 1, 4);
        parcel.writeInt(this.f5199k);
        k2.a.Z(parcel, 2, this.f5200l, i4);
        k2.a.g0(parcel, 3, 4);
        parcel.writeInt(this.f5201m);
        k2.a.Z(parcel, 4, this.n, i4);
        k2.a.f0(parcel, iD0);
    }
}
