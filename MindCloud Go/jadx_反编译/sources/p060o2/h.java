package p060o2;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.a;
import p008b2.c;
import p011c0.e;
import p017d2.m;
import p057o.j;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final j f7760I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final j f7761J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final j f7762K;

    public h(Context context, Looper looper, e eVar, m mVar, m mVar2) {
        super(context, looper, 23, eVar, mVar, mVar2);
        this.f7760I = new j(0);
        this.f7761J = new j(0);
        this.f7762K = new j(0);
    }

    @Override // p013c2.c
    public final int d() {
        return 11717000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface m(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof w ? (w) iInterfaceQueryLocalInterface : new w(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", 1);
    }

    @Override // com.google.android.gms.common.internal.a
    public final c[] n() {
        return p069q2.j.f8043a;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String q() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String r() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // com.google.android.gms.common.internal.a
    public final void t() {
        System.currentTimeMillis();
        synchronized (this.f7760I) {
            this.f7760I.clear();
        }
        synchronized (this.f7761J) {
            this.f7761J.clear();
        }
        synchronized (this.f7762K) {
            this.f7762K.clear();
        }
    }
}
