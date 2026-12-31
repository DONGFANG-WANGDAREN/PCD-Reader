package p006b0;

import K3.i;
import L1.g;
import L2.j0;
import X.AbstractC0126a;
import android.content.Context;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.webkit.WebView;
import p000a.a;
import p004a3.b;
import p011c0.f;
import p011c0.j;
import p011c0.l;
import p011c0.m;
import p088u3.C0344c;
import p088u3.C0350i;
import p088u3.E;
import p088u3.N;

/* JADX INFO: renamed from: b0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0187w implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4314k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f4315l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f4316m;
    public final /* synthetic */ Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f4317o;

    public /* synthetic */ RunnableC0187w(Context context, boolean z4, E e5, m mVar) {
        this.f4316m = context;
        this.f4315l = z4;
        this.n = e5;
        this.f4317o = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4314k) {
            case 0:
                Context context = (Context) this.f4316m;
                boolean z4 = this.f4315l;
                E e5 = (E) this.n;
                m mVar = (m) this.f4317o;
                MediaMetricsManager mediaMetricsManagerE = j.e(context.getSystemService("media_metrics"));
                l lVar = mediaMetricsManagerE == null ? null : new l(context, mediaMetricsManagerE.createPlaybackSession());
                if (lVar == null) {
                    AbstractC0126a.s("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z4) {
                    f fVar = e5.f4003t;
                    fVar.getClass();
                    fVar.f4426f.a(lVar);
                }
                LogSessionId sessionId = lVar.d.getSessionId();
                synchronized (mVar) {
                    b bVar = mVar.f4468b;
                    bVar.getClass();
                    LogSessionId logSessionId = (LogSessionId) bVar.f3376l;
                    LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
                    a.u(logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE));
                    bVar.f3376l = sessionId;
                }
                return;
            default:
                N n = (N) this.f4316m;
                WebView webView = (WebView) this.n;
                String str = (String) this.f4317o;
                boolean z5 = this.f4315l;
                C0350i c0350i = n.f8714a;
                j0 j0Var = new j0(6);
                c0350i.getClass();
                i.e(webView, "webViewArg");
                i.e(str, "urlArg");
                Q2.b bVar2 = c0350i.f8751a;
                bVar2.getClass();
                if (((C0344c) bVar2.f1403m).d(n)) {
                    new B2.b((h3.f) bVar2.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.doUpdateVisitedHistory", bVar2.b(), (g) null).n(p100x3.f.q(new Object[]{n, webView, str, Boolean.valueOf(z5)}), new E(8, j0Var));
                    return;
                } else {
                    p066q.a.h("missing-instance-error", "Callback to `WebViewClient.doUpdateVisitedHistory` failed because native instance was not in the instance manager.", "");
                    return;
                }
        }
    }

    public /* synthetic */ RunnableC0187w(N n, WebView webView, String str, boolean z4) {
        this.f4316m = n;
        this.n = webView;
        this.f4317o = str;
        this.f4315l = z4;
    }
}
