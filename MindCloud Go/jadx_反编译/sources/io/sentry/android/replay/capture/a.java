package io.sentry.android.replay.capture;

import K3.i;
import L1.g;
import L2.j0;
import Q2.b;
import h3.f;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.protocol.SentryId;
import java.util.Date;
import kotlin.jvm.functions.Function1;
import p072r0.Y;
import p088u3.C0344c;
import p088u3.C0350i;
import p088u3.C0354m;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6645k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f6646l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f6647m;
    public final /* synthetic */ Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f6648o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f6649p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f6650q;

    public /* synthetic */ a(BaseCaptureStrategy baseCaptureStrategy, long j4, Date date, SentryId sentryId, ScreenshotRecorderConfig screenshotRecorderConfig, Function1 function1, int i4) {
        this.f6645k = i4;
        this.f6650q = baseCaptureStrategy;
        this.f6646l = j4;
        this.f6647m = date;
        this.n = sentryId;
        this.f6648o = screenshotRecorderConfig;
        this.f6649p = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6645k) {
            case 0:
                BufferCaptureStrategy.createCurrentSegment$lambda$5((BufferCaptureStrategy) this.f6650q, this.f6646l, (Date) this.f6647m, (SentryId) this.n, (ScreenshotRecorderConfig) this.f6648o, (Function1) this.f6649p);
                break;
            case 1:
                SessionCaptureStrategy.createCurrentSegment$lambda$4((SessionCaptureStrategy) this.f6650q, this.f6646l, (Date) this.f6647m, (SentryId) this.n, (ScreenshotRecorderConfig) this.f6648o, (Function1) this.f6649p);
                break;
            default:
                C0354m c0354m = (C0354m) this.f6650q;
                String str = (String) this.f6647m;
                String str2 = (String) this.n;
                String str3 = (String) this.f6648o;
                String str4 = (String) this.f6649p;
                C0350i c0350i = c0354m.f8763a;
                j0 j0Var = new j0(4);
                i.e(str, "urlArg");
                i.e(str2, "userAgentArg");
                i.e(str3, "contentDispositionArg");
                i.e(str4, "mimetypeArg");
                b bVar = c0350i.f8751a;
                bVar.getClass();
                if (!((C0344c) bVar.f1403m).d(c0354m)) {
                    p066q.a.h("missing-instance-error", "Callback to `DownloadListener.onDownloadStart` failed because native instance was not in the instance manager.", "");
                } else {
                    new B2.b((f) bVar.f1402l, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.onDownloadStart", bVar.b(), (g) null).n(p100x3.f.q(new Object[]{c0354m, str, str2, str3, str4, Long.valueOf(this.f6646l)}), new Y(7, j0Var));
                }
                break;
        }
    }

    public /* synthetic */ a(C0354m c0354m, String str, String str2, String str3, String str4, long j4) {
        this.f6645k = 2;
        this.f6650q = c0354m;
        this.f6647m = str;
        this.n = str2;
        this.f6648o = str3;
        this.f6649p = str4;
        this.f6646l = j4;
    }
}
