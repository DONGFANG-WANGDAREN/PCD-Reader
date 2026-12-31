package p021e2;

import H.f;
import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import p008b2.c;
import p026f2.a;

/* JADX INFO: loaded from: classes.dex */
public final class e extends a {
    public static final Parcelable.Creator<e> CREATOR = new f(14);
    public static final Scope[] y = new Scope[0];

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final c[] f5164z = new c[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5165k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5166l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f5167m;
    public String n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public IBinder f5168o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Scope[] f5169p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Bundle f5170q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Account f5171r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c[] f5172s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public c[] f5173t;
    public final boolean u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f5174v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5175w;
    public final String x;

    public e(int i4, int i5, int i6, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, c[] cVarArr, c[] cVarArr2, boolean z4, int i7, boolean z5, String str2) {
        scopeArr = scopeArr == null ? y : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        c[] cVarArr3 = f5164z;
        cVarArr = cVarArr == null ? cVarArr3 : cVarArr;
        cVarArr2 = cVarArr2 == null ? cVarArr3 : cVarArr2;
        this.f5165k = i4;
        this.f5166l = i5;
        this.f5167m = i6;
        if ("com.google.android.gms".equals(str)) {
            this.n = "com.google.android.gms";
        } else {
            this.n = str;
        }
        if (i4 < 2) {
            Account accountA = null;
            if (iBinder != null) {
                int i8 = AbstractBinderC0204a.f5156c;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                IInterface d = iInterfaceQueryLocalInterface instanceof f ? (f) iInterfaceQueryLocalInterface : new D(iBinder);
                if (d != null) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        try {
                            accountA = ((D) d).a();
                        } catch (RemoteException unused) {
                            Log.w("AccountAccessor", "Remote account accessor probably died");
                        }
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        throw th;
                    }
                }
            }
            this.f5171r = accountA;
        } else {
            this.f5168o = iBinder;
            this.f5171r = account;
        }
        this.f5169p = scopeArr;
        this.f5170q = bundle;
        this.f5172s = cVarArr;
        this.f5173t = cVarArr2;
        this.u = z4;
        this.f5174v = i7;
        this.f5175w = z5;
        this.x = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        f.a(this, parcel, i4);
    }
}
