package p088u3;

import A2.c;
import K3.i;
import L1.g;
import L2.j0;
import Q2.b;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import h3.f;
import io.sentry.android.core.q;
import io.sentry.android.core.z;
import p006b0.RunnableC0187w;
import p066q.a;

/* JADX INFO: loaded from: classes.dex */
public final class N extends WebViewClient {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f8713c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0350i f8714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8715b = false;

    public N(C0350i c0350i) {
        this.f8714a = c0350i;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z4) {
        this.f8714a.f8751a.f(new RunnableC0187w(this, webView, str, z4));
    }

    @Override // android.webkit.WebViewClient
    public final void onFormResubmission(WebView webView, Message message, Message message2) {
        this.f8714a.f8751a.f(new q(this, webView, message, message2, 4));
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        this.f8714a.f8751a.f(new L(this, webView, str, 1));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        this.f8714a.f8751a.f(new L(this, webView, str, 3));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        this.f8714a.f8751a.f(new L(this, webView, str, 2));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f8714a.f8751a.f(new L(this, webView, str, 0));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        this.f8714a.f8751a.f(new c(this, webView, clientCertRequest, 12));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        this.f8714a.f8751a.f(new q(this, webView, webResourceRequest, webResourceError, 6));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.f8714a.f8751a.f(new z(this, webView, httpAuthHandler, str, str2, 2));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        this.f8714a.f8751a.f(new q(this, webView, webResourceRequest, webResourceResponse, 7));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        this.f8714a.f8751a.f(new z(this, webView, str, str2, str3, 1));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.f8714a.f8751a.f(new q(this, webView, sslErrorHandler, sslError, 5));
    }

    @Override // android.webkit.WebViewClient
    public final void onScaleChanged(final WebView webView, final float f3, final float f5) {
        this.f8714a.f8751a.f(new Runnable() { // from class: u3.M
            @Override // java.lang.Runnable
            public final void run() {
                N n = this.f8710k;
                C0350i c0350i = n.f8714a;
                double d = f3;
                double d5 = f5;
                j0 j0Var = new j0(6);
                c0350i.getClass();
                WebView webView2 = webView;
                i.e(webView2, "viewArg");
                b bVar = c0350i.f8751a;
                bVar.getClass();
                if (((C0344c) bVar.f1403m).d(n)) {
                    new B2.b((f) bVar.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onScaleChanged", bVar.b(), (g) null).n(p100x3.f.q(new Object[]{n, webView2, Double.valueOf(d), Double.valueOf(d5)}), new E(7, j0Var));
                } else {
                    a.h("missing-instance-error", "Callback to `WebViewClient.onScaleChanged` failed because native instance was not in the instance manager.", "");
                }
            }
        });
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        this.f8714a.f8751a.f(new c(this, webView, webResourceRequest, 13));
        return webResourceRequest.isForMainFrame() && this.f8715b;
    }

    @Override // android.webkit.WebViewClient
    public final void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
    }
}
