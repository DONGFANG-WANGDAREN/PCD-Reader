package L2;

import com.mindcloudgo.go.MainActivity;
import io.sentry.protocol.SentryThread;

/* JADX INFO: renamed from: L2.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0070v implements J3.o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1177k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ MainActivity f1178l;

    public /* synthetic */ C0070v(MainActivity mainActivity, int i4) {
        this.f1177k = i4;
        this.f1178l = mainActivity;
    }

    @Override // J3.o
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i4 = this.f1177k;
        p097w3.h hVar = p097w3.h.f9088a;
        switch (i4) {
            case 0:
                final int iIntValue = ((Integer) obj).intValue();
                final int iIntValue2 = ((Integer) obj2).intValue();
                final String str = (String) obj3;
                MainActivity.Companion companion = MainActivity.f4623n0;
                K3.i.e(str, "message");
                final MainActivity mainActivity = this.f1178l;
                final int i5 = 1;
                mainActivity.f4639Q.post(new Runnable() { // from class: L2.O
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i5) {
                            case 0:
                                h3.g gVar = mainActivity.f4644V;
                                if (gVar != null) {
                                    gVar.c(p100x3.r.q(new p097w3.c(SentryThread.JsonKeys.STATE, Integer.valueOf(iIntValue)), new p097w3.c("progress", Integer.valueOf(iIntValue2)), new p097w3.c("message", str)));
                                }
                                break;
                            default:
                                h3.g gVar2 = mainActivity.f4642T;
                                if (gVar2 != null) {
                                    gVar2.c(p100x3.r.q(new p097w3.c(SentryThread.JsonKeys.STATE, Integer.valueOf(iIntValue)), new p097w3.c("errorCode", Integer.valueOf(iIntValue2)), new p097w3.c("message", str)));
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final int iIntValue3 = ((Integer) obj).intValue();
                final float fFloatValue = ((Float) obj2).floatValue();
                final String str2 = (String) obj3;
                MainActivity.Companion companion2 = MainActivity.f4623n0;
                K3.i.e(str2, "message");
                final MainActivity mainActivity2 = this.f1178l;
                mainActivity2.f4639Q.post(new Runnable() { // from class: L2.P
                    @Override // java.lang.Runnable
                    public final void run() {
                        h3.g gVar = mainActivity2.f4656h0;
                        if (gVar != null) {
                            gVar.c(p100x3.r.q(new p097w3.c(SentryThread.JsonKeys.STATE, Integer.valueOf(iIntValue3)), new p097w3.c("progress", Float.valueOf(fFloatValue)), new p097w3.c("message", str2)));
                        }
                    }
                });
                break;
            case 2:
                final int iIntValue4 = ((Integer) obj).intValue();
                final int iIntValue5 = ((Integer) obj2).intValue();
                final String str3 = (String) obj3;
                MainActivity.Companion companion3 = MainActivity.f4623n0;
                K3.i.e(str3, "message");
                final MainActivity mainActivity3 = this.f1178l;
                final int i6 = 0;
                mainActivity3.f4639Q.post(new Runnable() { // from class: L2.O
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i6) {
                            case 0:
                                h3.g gVar = mainActivity3.f4644V;
                                if (gVar != null) {
                                    gVar.c(p100x3.r.q(new p097w3.c(SentryThread.JsonKeys.STATE, Integer.valueOf(iIntValue4)), new p097w3.c("progress", Integer.valueOf(iIntValue5)), new p097w3.c("message", str3)));
                                }
                                break;
                            default:
                                h3.g gVar2 = mainActivity3.f4642T;
                                if (gVar2 != null) {
                                    gVar2.c(p100x3.r.q(new p097w3.c(SentryThread.JsonKeys.STATE, Integer.valueOf(iIntValue4)), new p097w3.c("errorCode", Integer.valueOf(iIntValue5)), new p097w3.c("message", str3)));
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final double dDoubleValue = ((Double) obj).doubleValue();
                final double dDoubleValue2 = ((Double) obj2).doubleValue();
                final double dDoubleValue3 = ((Double) obj3).doubleValue();
                final MainActivity mainActivity4 = this.f1178l;
                mainActivity4.f4639Q.post(new Runnable() { // from class: L2.U
                    @Override // java.lang.Runnable
                    public final void run() {
                        h3.g gVar = mainActivity4.f4647Y;
                        if (gVar != null) {
                            gVar.c(p100x3.r.q(new p097w3.c("x", Double.valueOf(dDoubleValue)), new p097w3.c("y", Double.valueOf(dDoubleValue2)), new p097w3.c("z", Double.valueOf(dDoubleValue3))));
                        }
                    }
                });
                break;
        }
        return hVar;
    }
}
