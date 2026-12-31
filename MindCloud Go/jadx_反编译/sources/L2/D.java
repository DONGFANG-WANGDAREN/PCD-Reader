package L2;

import com.example.mindcloudgo.UsbBridge;
import com.mindcloudgo.go.MainActivity;
import com.mindcloudgo.go.OdinCaptureService;
import io.sentry.android.core.internal.util.AndroidThreadChecker;
import io.sentry.android.ndk.SentryNdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f969k;

    public /* synthetic */ D(int i4) {
        this.f969k = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f969k) {
            case 0:
                MainActivity.Companion companion = MainActivity.f4623n0;
                i0 i0Var = i0.f1096a;
                i0.a();
                break;
            case 1:
                i0 i0Var2 = i0.f1096a;
                i0.a();
                break;
            case 2:
                OdinCaptureService odinCaptureService = OdinCaptureService.f4683p;
                if (odinCaptureService != null) {
                    odinCaptureService.b();
                }
                break;
            case 3:
                UsbBridge.requestPermissionFromNative$lambda$2();
                break;
            case 4:
                AndroidThreadChecker.lambda$new$0();
                break;
            default:
                SentryNdk.lambda$static$0();
                break;
        }
    }
}
