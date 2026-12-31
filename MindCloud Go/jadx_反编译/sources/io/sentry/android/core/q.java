package io.sentry.android.core;

import L2.j0;
import android.app.Activity;
import android.graphics.Canvas;
import android.net.http.SslError;
import android.os.Message;
import android.view.View;
import android.view.Window;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.SentryOptions;
import io.sentry.android.core.internal.util.FirstDrawDoneListener;
import io.sentry.android.core.internal.util.ScreenshotUtils;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import p072r0.Y;
import p088u3.C0344c;
import p088u3.C0350i;
import p088u3.E;
import p088u3.N;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6603k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6604l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f6605m;
    public final /* synthetic */ Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f6606o;

    public /* synthetic */ q(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f6603k = i4;
        this.f6604l = obj;
        this.f6605m = obj2;
        this.n = obj3;
        this.f6606o = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6603k) {
            case 0:
                ((EnvelopeFileObserverIntegration) this.f6604l).lambda$register$0((IScopes) this.f6605m, (SentryOptions) this.n, (String) this.f6606o);
                break;
            case 1:
                ((ScreenshotEventProcessor) this.f6604l).lambda$captureViewHierarchy$1((AtomicReference) this.f6605m, (Activity) this.n, (CountDownLatch) this.f6606o);
                break;
            case 2:
                FirstDrawDoneListener.lambda$registerForNextDraw$0((Window) this.f6604l, (Window.Callback) this.f6605m, (Runnable) this.n, (BuildInfoProvider) this.f6606o);
                break;
            case 3:
                ScreenshotUtils.lambda$captureScreenshot$1((View) this.f6604l, (Canvas) this.f6605m, (ILogger) this.n, (CountDownLatch) this.f6606o);
                break;
            case 4:
                N n = (N) this.f6604l;
                WebView webView = (WebView) this.f6605m;
                Message message = (Message) this.n;
                Message message2 = (Message) this.f6606o;
                C0350i c0350i = n.f8714a;
                j0 j0Var = new j0(6);
                c0350i.getClass();
                K3.i.e(webView, "viewArg");
                K3.i.e(message, "dontResendArg");
                K3.i.e(message2, "resendArg");
                Q2.b bVar = c0350i.f8751a;
                bVar.getClass();
                if (!((C0344c) bVar.f1403m).d(n)) {
                    p066q.a.h("missing-instance-error", "Callback to `WebViewClient.onFormResubmission` failed because native instance was not in the instance manager.", "");
                } else {
                    new B2.b((h3.f) bVar.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onFormResubmission", bVar.b(), (L1.g) null).n(p100x3.f.q(new Object[]{n, webView, message, message2}), new E(5, j0Var));
                }
                break;
            case M.j.STRING_FIELD_NUMBER /* 5 */:
                N n4 = (N) this.f6604l;
                WebView webView2 = (WebView) this.f6605m;
                SslErrorHandler sslErrorHandler = (SslErrorHandler) this.n;
                SslError sslError = (SslError) this.f6606o;
                C0350i c0350i2 = n4.f8714a;
                j0 j0Var2 = new j0(6);
                c0350i2.getClass();
                K3.i.e(webView2, "viewArg");
                K3.i.e(sslErrorHandler, "handlerArg");
                K3.i.e(sslError, "errorArg");
                Q2.b bVar2 = c0350i2.f8751a;
                bVar2.getClass();
                if (!((C0344c) bVar2.f1403m).d(n4)) {
                    p066q.a.h("missing-instance-error", "Callback to `WebViewClient.onReceivedSslError` failed because native instance was not in the instance manager.", "");
                } else {
                    new B2.b((h3.f) bVar2.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedSslError", bVar2.b(), (L1.g) null).n(p100x3.f.q(new Object[]{n4, webView2, sslErrorHandler, sslError}), new E(6, j0Var2));
                }
                break;
            case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                N n5 = (N) this.f6604l;
                WebView webView3 = (WebView) this.f6605m;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.n;
                WebResourceError webResourceError = (WebResourceError) this.f6606o;
                C0350i c0350i3 = n5.f8714a;
                j0 j0Var3 = new j0(6);
                c0350i3.getClass();
                K3.i.e(webView3, "webViewArg");
                K3.i.e(webResourceRequest, "requestArg");
                K3.i.e(webResourceError, "errorArg");
                Q2.b bVar3 = c0350i3.f8751a;
                bVar3.getClass();
                if (!((C0344c) bVar3.f1403m).d(n5)) {
                    p066q.a.h("missing-instance-error", "Callback to `WebViewClient.onReceivedRequestError` failed because native instance was not in the instance manager.", "");
                } else {
                    new B2.b((h3.f) bVar3.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestError", bVar3.b(), (L1.g) null).n(p100x3.f.q(new Object[]{n5, webView3, webResourceRequest, webResourceError}), new E(2, j0Var3));
                }
                break;
            default:
                N n6 = (N) this.f6604l;
                WebView webView4 = (WebView) this.f6605m;
                WebResourceRequest webResourceRequest2 = (WebResourceRequest) this.n;
                WebResourceResponse webResourceResponse = (WebResourceResponse) this.f6606o;
                C0350i c0350i4 = n6.f8714a;
                j0 j0Var4 = new j0(6);
                c0350i4.getClass();
                K3.i.e(webView4, "webViewArg");
                K3.i.e(webResourceRequest2, "requestArg");
                K3.i.e(webResourceResponse, "responseArg");
                Q2.b bVar4 = c0350i4.f8751a;
                bVar4.getClass();
                if (!((C0344c) bVar4.f1403m).d(n6)) {
                    p066q.a.h("missing-instance-error", "Callback to `WebViewClient.onReceivedHttpError` failed because native instance was not in the instance manager.", "");
                } else {
                    new B2.b((h3.f) bVar4.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpError", bVar4.b(), (L1.g) null).n(p100x3.f.q(new Object[]{n6, webView4, webResourceRequest2, webResourceResponse}), new Y(25, j0Var4));
                }
                break;
        }
    }
}
