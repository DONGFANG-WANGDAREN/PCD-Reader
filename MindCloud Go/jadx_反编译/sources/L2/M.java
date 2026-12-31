package L2;

import com.mindcloudgo.go.MainActivity;
import io.sentry.SentryLogEvent;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f994k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ M2.f f995l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0053d f996m;

    public /* synthetic */ M(M2.f fVar, C0053d c0053d, int i4) {
        this.f994k = i4;
        this.f995l = fVar;
        this.f996m = c0053d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f994k;
        C0053d c0053d = this.f996m;
        M2.f fVar = this.f995l;
        switch (i4) {
            case 0:
                MainActivity.Companion companion = MainActivity.f4623n0;
                fVar.c(p100x3.r.q(new p097w3.c("success", Boolean.valueOf(c0053d.f1052a)), new p097w3.c("statusCode", Integer.valueOf(c0053d.f1053b)), new p097w3.c(SentryLogEvent.JsonKeys.BODY, c0053d.f1054c), new p097w3.c("error", c0053d.d)));
                break;
            case 1:
                MainActivity.Companion companion2 = MainActivity.f4623n0;
                fVar.c(p100x3.r.q(new p097w3.c("success", Boolean.valueOf(c0053d.f1052a)), new p097w3.c("statusCode", Integer.valueOf(c0053d.f1053b)), new p097w3.c("error", c0053d.d)));
                break;
            case 2:
                MainActivity.Companion companion3 = MainActivity.f4623n0;
                fVar.c(p100x3.r.q(new p097w3.c("success", Boolean.valueOf(c0053d.f1052a)), new p097w3.c("statusCode", Integer.valueOf(c0053d.f1053b)), new p097w3.c(SentryLogEvent.JsonKeys.BODY, c0053d.f1054c), new p097w3.c("error", c0053d.d)));
                break;
            default:
                MainActivity.Companion companion4 = MainActivity.f4623n0;
                fVar.c(p100x3.r.q(new p097w3.c("success", Boolean.valueOf(c0053d.f1052a)), new p097w3.c("statusCode", Integer.valueOf(c0053d.f1053b)), new p097w3.c(SentryLogEvent.JsonKeys.BODY, c0053d.f1054c), new p097w3.c("error", c0053d.d)));
                break;
        }
    }
}
