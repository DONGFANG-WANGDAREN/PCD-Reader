package p079s2;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import p011c0.e;
import p013c2.c;
import p013c2.g;
import p013c2.h;

/* JADX INFO: loaded from: classes.dex */
public final class a extends com.google.android.gms.common.internal.a implements c {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final boolean f8481I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final e f8482J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final Bundle f8483K;
    public final Integer L;

    public a(Context context, Looper looper, e eVar, Bundle bundle, g gVar, h hVar) {
        super(context, looper, 44, eVar, gVar, hVar);
        this.f8481I = true;
        this.f8482J = eVar;
        this.f8483K = bundle;
        this.L = (Integer) eVar.f4421f;
    }

    @Override // p013c2.c
    public final int d() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.a, p013c2.c
    public final boolean l() {
        return this.f8481I;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface m(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof d ? (d) iInterfaceQueryLocalInterface : new d(iBinder, "com.google.android.gms.signin.internal.ISignInService", 0);
    }

    @Override // com.google.android.gms.common.internal.a
    public final Bundle o() {
        e eVar = this.f8482J;
        boolean zEquals = this.f4596m.getPackageName().equals((String) eVar.f4419c);
        Bundle bundle = this.f8483K;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) eVar.f4419c);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String q() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String r() {
        return "com.google.android.gms.signin.service.START";
    }
}
