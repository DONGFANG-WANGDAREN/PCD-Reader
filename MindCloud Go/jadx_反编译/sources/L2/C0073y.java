package L2;

import com.mindcloudgo.go.MainActivity;
import io.sentry.protocol.SentryThread;
import kotlin.Function;

/* JADX INFO: renamed from: L2.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0073y implements Function {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1183k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ MainActivity f1184l;

    public /* synthetic */ C0073y(MainActivity mainActivity, int i4) {
        this.f1183k = i4;
        this.f1184l = mainActivity;
    }

    public final void b(Integer num, Number number, Number number2, Object obj) {
        switch (this.f1183k) {
            case 0:
                final int iIntValue = num.intValue();
                final double dDoubleValue = ((Double) number).doubleValue();
                final double dDoubleValue2 = ((Double) number2).doubleValue();
                final double dDoubleValue3 = ((Double) obj).doubleValue();
                final MainActivity mainActivity = this.f1184l;
                mainActivity.f4639Q.post(new Runnable() { // from class: L2.T
                    @Override // java.lang.Runnable
                    public final void run() {
                        h3.g gVar = mainActivity.f4651c0;
                        if (gVar != null) {
                            gVar.c(p100x3.r.q(new p097w3.c("panoId", Integer.valueOf(iIntValue)), new p097w3.c("x", Double.valueOf(dDoubleValue)), new p097w3.c("y", Double.valueOf(dDoubleValue2)), new p097w3.c("z", Double.valueOf(dDoubleValue3))));
                        }
                    }
                });
                break;
            default:
                final int iIntValue2 = num.intValue();
                final int iIntValue3 = ((Integer) number).intValue();
                final int iIntValue4 = ((Integer) number2).intValue();
                final String str = (String) obj;
                MainActivity.Companion companion = MainActivity.f4623n0;
                final MainActivity mainActivity2 = this.f1184l;
                mainActivity2.f4639Q.post(new Runnable() { // from class: L2.S
                    @Override // java.lang.Runnable
                    public final void run() {
                        h3.g gVar = mainActivity2.f4646X;
                        if (gVar != null) {
                            gVar.c(p100x3.r.q(new p097w3.c(SentryThread.JsonKeys.STATE, Integer.valueOf(iIntValue2)), new p097w3.c("errorCode", Integer.valueOf(iIntValue3)), new p097w3.c("progress", Integer.valueOf(iIntValue4)), new p097w3.c("message", str)));
                        }
                    }
                });
                break;
        }
    }
}
