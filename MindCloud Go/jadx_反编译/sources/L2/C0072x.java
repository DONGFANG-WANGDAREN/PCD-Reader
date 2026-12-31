package L2;

import com.mindcloudgo.go.MainActivity;
import io.sentry.protocol.SentryThread;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: L2.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0072x implements Function2 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1181k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ MainActivity f1182l;

    public /* synthetic */ C0072x(MainActivity mainActivity, int i4) {
        this.f1181k = i4;
        this.f1182l = mainActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i4 = this.f1181k;
        final int i5 = 1;
        final int i6 = 0;
        final MainActivity mainActivity = this.f1182l;
        p097w3.h hVar = p097w3.h.f9088a;
        switch (i4) {
            case 0:
                final int iIntValue = ((Integer) obj).intValue();
                final String str = (String) obj2;
                MainActivity.Companion companion = MainActivity.f4623n0;
                K3.i.e(str, "json");
                final int i7 = 3;
                mainActivity.f4639Q.post(new Runnable() { // from class: L2.F
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i7) {
                            case 0:
                                h3.g gVar = mainActivity.f4645W;
                                if (gVar != null) {
                                    gVar.c(p100x3.r.q(new p097w3.c("progress", Integer.valueOf(iIntValue)), new p097w3.c("message", str)));
                                }
                                break;
                            case 1:
                                h3.g gVar2 = mainActivity.f4654f0;
                                if (gVar2 != null) {
                                    gVar2.c(p100x3.r.q(new p097w3.c("progress", Integer.valueOf(iIntValue)), new p097w3.c("message", str)));
                                }
                                break;
                            case 2:
                                h3.g gVar3 = mainActivity.f4648Z;
                                if (gVar3 != null) {
                                    gVar3.c(p100x3.r.q(new p097w3.c("action", Integer.valueOf(iIntValue)), new p097w3.c("json", str)));
                                }
                                break;
                            default:
                                h3.g gVar4 = mainActivity.f4650b0;
                                if (gVar4 != null) {
                                    gVar4.c(p100x3.r.q(new p097w3.c("action", Integer.valueOf(iIntValue)), new p097w3.c("json", str)));
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final int iIntValue2 = ((Integer) obj).intValue();
                final int iIntValue3 = ((Integer) obj2).intValue();
                mainActivity.f4639Q.post(new Runnable() { // from class: L2.G
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i6) {
                            case 0:
                                h3.g gVar = mainActivity.f4652d0;
                                if (gVar != null) {
                                    gVar.c(p100x3.r.q(new p097w3.c("panoId", Integer.valueOf(iIntValue2)), new p097w3.c("subId", Integer.valueOf(iIntValue3))));
                                }
                                break;
                            default:
                                h3.g gVar2 = mainActivity.f4653e0;
                                if (gVar2 != null) {
                                    gVar2.c(p100x3.r.q(new p097w3.c("panoId", Integer.valueOf(iIntValue2)), new p097w3.c(SentryThread.JsonKeys.STATE, Integer.valueOf(iIntValue3))));
                                }
                                break;
                        }
                    }
                });
                break;
            case 2:
                final int iIntValue4 = ((Integer) obj).intValue();
                final int iIntValue5 = ((Integer) obj2).intValue();
                mainActivity.f4639Q.post(new Runnable() { // from class: L2.G
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i5) {
                            case 0:
                                h3.g gVar = mainActivity.f4652d0;
                                if (gVar != null) {
                                    gVar.c(p100x3.r.q(new p097w3.c("panoId", Integer.valueOf(iIntValue4)), new p097w3.c("subId", Integer.valueOf(iIntValue5))));
                                }
                                break;
                            default:
                                h3.g gVar2 = mainActivity.f4653e0;
                                if (gVar2 != null) {
                                    gVar2.c(p100x3.r.q(new p097w3.c("panoId", Integer.valueOf(iIntValue4)), new p097w3.c(SentryThread.JsonKeys.STATE, Integer.valueOf(iIntValue5))));
                                }
                                break;
                        }
                    }
                });
                break;
            case 3:
                final int iIntValue6 = ((Integer) obj).intValue();
                final String str2 = (String) obj2;
                MainActivity.Companion companion2 = MainActivity.f4623n0;
                K3.i.e(str2, "message");
                mainActivity.f4639Q.post(new Runnable() { // from class: L2.F
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i5) {
                            case 0:
                                h3.g gVar = mainActivity.f4645W;
                                if (gVar != null) {
                                    gVar.c(p100x3.r.q(new p097w3.c("progress", Integer.valueOf(iIntValue6)), new p097w3.c("message", str2)));
                                }
                                break;
                            case 1:
                                h3.g gVar2 = mainActivity.f4654f0;
                                if (gVar2 != null) {
                                    gVar2.c(p100x3.r.q(new p097w3.c("progress", Integer.valueOf(iIntValue6)), new p097w3.c("message", str2)));
                                }
                                break;
                            case 2:
                                h3.g gVar3 = mainActivity.f4648Z;
                                if (gVar3 != null) {
                                    gVar3.c(p100x3.r.q(new p097w3.c("action", Integer.valueOf(iIntValue6)), new p097w3.c("json", str2)));
                                }
                                break;
                            default:
                                h3.g gVar4 = mainActivity.f4650b0;
                                if (gVar4 != null) {
                                    gVar4.c(p100x3.r.q(new p097w3.c("action", Integer.valueOf(iIntValue6)), new p097w3.c("json", str2)));
                                }
                                break;
                        }
                    }
                });
                break;
            case 4:
                final int iIntValue7 = ((Integer) obj).intValue();
                final String str3 = (String) obj2;
                MainActivity.Companion companion3 = MainActivity.f4623n0;
                K3.i.e(str3, "message");
                mainActivity.f4639Q.post(new Runnable() { // from class: L2.F
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i6) {
                            case 0:
                                h3.g gVar = mainActivity.f4645W;
                                if (gVar != null) {
                                    gVar.c(p100x3.r.q(new p097w3.c("progress", Integer.valueOf(iIntValue7)), new p097w3.c("message", str3)));
                                }
                                break;
                            case 1:
                                h3.g gVar2 = mainActivity.f4654f0;
                                if (gVar2 != null) {
                                    gVar2.c(p100x3.r.q(new p097w3.c("progress", Integer.valueOf(iIntValue7)), new p097w3.c("message", str3)));
                                }
                                break;
                            case 2:
                                h3.g gVar3 = mainActivity.f4648Z;
                                if (gVar3 != null) {
                                    gVar3.c(p100x3.r.q(new p097w3.c("action", Integer.valueOf(iIntValue7)), new p097w3.c("json", str3)));
                                }
                                break;
                            default:
                                h3.g gVar4 = mainActivity.f4650b0;
                                if (gVar4 != null) {
                                    gVar4.c(p100x3.r.q(new p097w3.c("action", Integer.valueOf(iIntValue7)), new p097w3.c("json", str3)));
                                }
                                break;
                        }
                    }
                });
                break;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                final int iIntValue8 = ((Integer) obj).intValue();
                final String str4 = (String) obj2;
                MainActivity.Companion companion4 = MainActivity.f4623n0;
                K3.i.e(str4, "json");
                final int i8 = 2;
                mainActivity.f4639Q.post(new Runnable() { // from class: L2.F
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i8) {
                            case 0:
                                h3.g gVar = mainActivity.f4645W;
                                if (gVar != null) {
                                    gVar.c(p100x3.r.q(new p097w3.c("progress", Integer.valueOf(iIntValue8)), new p097w3.c("message", str4)));
                                }
                                break;
                            case 1:
                                h3.g gVar2 = mainActivity.f4654f0;
                                if (gVar2 != null) {
                                    gVar2.c(p100x3.r.q(new p097w3.c("progress", Integer.valueOf(iIntValue8)), new p097w3.c("message", str4)));
                                }
                                break;
                            case 2:
                                h3.g gVar3 = mainActivity.f4648Z;
                                if (gVar3 != null) {
                                    gVar3.c(p100x3.r.q(new p097w3.c("action", Integer.valueOf(iIntValue8)), new p097w3.c("json", str4)));
                                }
                                break;
                            default:
                                h3.g gVar4 = mainActivity.f4650b0;
                                if (gVar4 != null) {
                                    gVar4.c(p100x3.r.q(new p097w3.c("action", Integer.valueOf(iIntValue8)), new p097w3.c("json", str4)));
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final long jLongValue = ((Long) obj).longValue();
                final long jLongValue2 = ((Long) obj2).longValue();
                MainActivity.Companion companion5 = MainActivity.f4623n0;
                final MainActivity mainActivity2 = this.f1182l;
                mainActivity2.runOnUiThread(new Runnable() { // from class: L2.W
                    @Override // java.lang.Runnable
                    public final void run() {
                        h3.g gVar = mainActivity2.f4655g0;
                        if (gVar != null) {
                            gVar.c(p100x3.r.q(new p097w3.c("processedBytes", Long.valueOf(jLongValue)), new p097w3.c("totalBytes", Long.valueOf(jLongValue2))));
                        }
                    }
                });
                break;
        }
        return hVar;
    }
}
