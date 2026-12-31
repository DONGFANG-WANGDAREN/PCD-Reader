package p029g2;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import p000a.a;
import p011c0.e;
import p013c2.c;
import p013c2.g;
import p013c2.h;
import p017d2.m;
import p021e2.k;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5655a;

    @Override // p000a.a
    public c d(Context context, Looper looper, e eVar, Object obj, g gVar, h hVar) {
        switch (this.f5655a) {
            case 2:
                eVar.getClass();
                Integer num = (Integer) eVar.f4421f;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new p079s2.a(context, looper, eVar, bundle, gVar, hVar);
            case 3:
                obj.getClass();
                throw new ClassCastException();
            default:
                return super.d(context, looper, eVar, obj, gVar, hVar);
        }
    }

    @Override // p000a.a
    public /* synthetic */ c e(Context context, Looper looper, e eVar, Object obj, m mVar, m mVar2) {
        switch (this.f5655a) {
            case 0:
                return new d(context, looper, eVar, (k) obj, mVar, mVar2);
            case 1:
                return new p060o2.h(context, looper, eVar, mVar, mVar2);
            default:
                return super.e(context, looper, eVar, obj, mVar, mVar2);
        }
    }
}
