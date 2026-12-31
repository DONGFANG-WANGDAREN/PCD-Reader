package L1;

import U.U;
import X.InterfaceC0132g;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import com.google.android.gms.common.api.Status;
import io.sentry.IScope;
import io.sentry.ITransaction;
import io.sentry.Scope;
import io.sentry.android.core.internal.gestures.SentryGestureListener;
import p021e2.s;
import p072r0.B;
import p072r0.H;
import p091v2.F;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements p084t2.b, Scope.IWithTransaction, InterfaceC0132g, p086u0.m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f917k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f918l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f919m;

    public /* synthetic */ c(Object obj, Object obj2, Object obj3) {
        this.f917k = obj;
        this.f918l = obj2;
        this.f919m = obj3;
    }

    @Override // p086u0.m
    public a0 a(int i4, U u, int[] iArr) {
        p086u0.j jVar = (p086u0.j) this.f917k;
        String str = (String) this.f918l;
        String str2 = (String) this.f919m;
        F fI = I.i();
        for (int i5 = 0; i5 < u.f2117a; i5++) {
            fI.b(new p086u0.l(i4, u, i5, jVar, iArr[i5], str, str2));
        }
        return fI.f();
    }

    @Override // io.sentry.Scope.IWithTransaction
    public void accept(ITransaction iTransaction) {
        ((SentryGestureListener) this.f917k).lambda$applyScope$3((IScope) this.f918l, (ITransaction) this.f919m, iTransaction);
    }

    @Override // p084t2.b
    public void c(Exception exc) {
        e eVar = (e) this.f917k;
        Activity activity = (Activity) this.f918l;
        K1.a aVar = (K1.a) this.f919m;
        if (!(exc instanceof p013c2.j)) {
            if (((p013c2.d) exc).f4523k.f4583k == 8502) {
                eVar.h(eVar.f927f);
                return;
            } else {
                aVar.onError(3);
                return;
            }
        }
        if (activity == null) {
            aVar.onError(3);
            return;
        }
        Status status = ((p013c2.j) exc).f4523k;
        if (status.f4583k != 6) {
            aVar.onError(3);
            return;
        }
        try {
            int i4 = eVar.f926e;
            PendingIntent pendingIntent = status.f4585m;
            if (pendingIntent != null) {
                s.d(pendingIntent);
                activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i4, null, 0, 0, 0);
            }
        } catch (IntentSender.SendIntentException unused) {
            aVar.onError(3);
        }
    }

    @Override // X.InterfaceC0132g
    public void accept(Object obj) {
        p027g0.e eVar = (p027g0.e) this.f917k;
        ((H) obj).h(eVar.f5375a, (B) this.f918l, (p058o0.g) this.f919m);
    }
}
