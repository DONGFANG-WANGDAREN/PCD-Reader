package L2;

import com.mindcloudgo.go.MainActivity;
import io.sentry.SentryLogEvent;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f997k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ M2.f f998l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Exception f999m;

    public /* synthetic */ N(M2.f fVar, Exception exc, int i4) {
        this.f997k = i4;
        this.f998l = fVar;
        this.f999m = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f997k;
        Exception exc = this.f999m;
        M2.f fVar = this.f998l;
        switch (i4) {
            case 0:
                MainActivity.Companion companion = MainActivity.f4623n0;
                p097w3.c cVar = new p097w3.c("success", Boolean.FALSE);
                p097w3.c cVar2 = new p097w3.c("statusCode", -1);
                p097w3.c cVar3 = new p097w3.c(SentryLogEvent.JsonKeys.BODY, null);
                String message = exc.getMessage();
                if (message == null) {
                    message = "蜂窝 multipart 上传异常";
                }
                fVar.c(p100x3.r.q(cVar, cVar2, cVar3, new p097w3.c("error", message)));
                break;
            default:
                fVar.b("ODIN_QUERY_FAILED", exc.getMessage(), null);
                break;
        }
    }
}
