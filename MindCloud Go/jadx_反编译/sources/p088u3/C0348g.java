package p088u3;

import K3.i;
import L1.g;
import Q2.b;
import android.net.http.SslCertificate;
import android.net.http.SslError;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.webkit.ClientCertRequest;
import android.webkit.ConsoleMessage;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.HttpAuthHandler;
import android.webkit.PermissionRequest;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import defpackage.f;
import h3.t;
import java.nio.ByteBuffer;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p092v3.d;
import p097w3.e;

/* JADX INFO: renamed from: u3.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0348g extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f8749e;

    public C0348g(b bVar) {
        super(3);
        this.f8749e = bVar;
    }

    public static final void l(String str, Object obj, Throwable th) {
        Log.w("PigeonProxyApiBaseCodec", "Failed to create new Dart proxy instance of " + str + ": " + obj + ". " + th);
    }

    @Override // defpackage.f, h3.u
    public final Object f(byte b5, ByteBuffer byteBuffer) {
        i.e(byteBuffer, "buffer");
        if (b5 != -128) {
            return super.f(b5, byteBuffer);
        }
        Object objE = e(byteBuffer);
        i.c(objE, "null cannot be cast to non-null type kotlin.Long");
        long jLongValue = ((Long) objE).longValue();
        Object objE2 = ((C0344c) this.f8749e.f1403m).e(jLongValue);
        if (objE2 == null) {
            Log.e("PigeonProxyApiBaseCodec", "Failed to find instance with identifier: " + jLongValue);
        }
        return objE2;
    }

    @Override // defpackage.f, h3.u
    public final void k(t tVar, Object obj) {
        EnumC0355n enumC0355n;
        EnumC0351j enumC0351j;
        b bVar = this.f8749e;
        h3.f fVar = (h3.f) bVar.f1402l;
        C0344c c0344c = (C0344c) bVar.f1403m;
        if ((obj instanceof Boolean) || (obj instanceof byte[]) || (obj instanceof Double) || (obj instanceof double[]) || (obj instanceof float[]) || (obj instanceof Integer) || (obj instanceof int[]) || (obj instanceof List) || (obj instanceof Long) || (obj instanceof long[]) || (obj instanceof Map) || (obj instanceof String) || (obj instanceof EnumC0355n) || (obj instanceof EnumC0351j) || (obj instanceof r) || (obj instanceof G) || (obj instanceof EnumC0358q) || (obj instanceof T) || obj == null) {
            super.k(tVar, obj);
            return;
        }
        if (obj instanceof WebResourceRequest) {
            WebResourceRequest webResourceRequest = (WebResourceRequest) obj;
            C0347f c0347f = new C0347f(0, obj);
            if (!c0344c.d(webResourceRequest)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebResourceRequest.pigeon_newInstance", bVar.b(), (g) null).n(p100x3.f.q(new Object[]{Long.valueOf(c0344c.b(webResourceRequest)), webResourceRequest.getUrl().toString(), Boolean.valueOf(webResourceRequest.isForMainFrame()), Boolean.valueOf(webResourceRequest.isRedirect()), Boolean.valueOf(webResourceRequest.hasGesture()), webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders() == null ? Collections.EMPTY_MAP : webResourceRequest.getRequestHeaders()}), new io.sentry.util.b(29, c0347f));
            }
        } else if (obj instanceof WebResourceResponse) {
            WebResourceResponse webResourceResponse = (WebResourceResponse) obj;
            C0347f c0347f2 = new C0347f(25, obj);
            if (!c0344c.d(webResourceResponse)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebResourceResponse.pigeon_newInstance", bVar.b(), (g) null).n(p100x3.f.q(new Long[]{Long.valueOf(c0344c.b(webResourceResponse)), Long.valueOf(webResourceResponse.getStatusCode())}), new B(0, c0347f2));
            }
        } else if (obj instanceof WebResourceError) {
            WebResourceError webResourceError = (WebResourceError) obj;
            C0347f c0347f3 = new C0347f(12, obj);
            if (!c0344c.d(webResourceError)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebResourceError.pigeon_newInstance", bVar.b(), (g) null).n(p100x3.f.q(new Object[]{Long.valueOf(c0344c.b(webResourceError)), Long.valueOf(webResourceError.getErrorCode()), webResourceError.getDescription().toString()}), new io.sentry.util.b(28, c0347f3));
            }
        } else if (obj instanceof P) {
            P p2 = (P) obj;
            C0347f c0347f4 = new C0347f(13, obj);
            if (!c0344c.d(p2)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebViewPoint.pigeon_newInstance", bVar.b(), (g) null).n(p100x3.f.q(new Long[]{Long.valueOf(c0344c.b(p2)), Long.valueOf(p2.f8718a), Long.valueOf(p2.f8719b)}), new B(7, c0347f4));
            }
        } else if (obj instanceof ConsoleMessage) {
            ConsoleMessage consoleMessage = (ConsoleMessage) obj;
            C0347f c0347f5 = new C0347f(14, obj);
            if (!c0344c.d(consoleMessage)) {
                long jB = c0344c.b(consoleMessage);
                long jLineNumber = consoleMessage.lineNumber();
                String strMessage = consoleMessage.message();
                int i4 = AbstractC0352k.f8760a[consoleMessage.messageLevel().ordinal()];
                if (i4 == 1) {
                    enumC0351j = EnumC0351j.TIP;
                } else if (i4 == 2) {
                    enumC0351j = EnumC0351j.LOG;
                } else if (i4 == 3) {
                    enumC0351j = EnumC0351j.WARNING;
                } else if (i4 != 4) {
                    enumC0351j = i4 != 5 ? EnumC0351j.UNKNOWN : EnumC0351j.DEBUG;
                } else {
                    enumC0351j = EnumC0351j.ERROR;
                }
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.ConsoleMessage.pigeon_newInstance", bVar.b(), (g) null).n(p100x3.f.q(new Object[]{Long.valueOf(jB), Long.valueOf(jLineNumber), strMessage, enumC0351j, consoleMessage.sourceId()}), new io.sentry.util.b(11, c0347f5));
            }
        } else if (obj instanceof CookieManager) {
            CookieManager cookieManager = (CookieManager) obj;
            C0347f c0347f6 = new C0347f(15, obj);
            if (!c0344c.d(cookieManager)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.CookieManager.pigeon_newInstance", bVar.b(), (g) null).n(d.h(Long.valueOf(c0344c.b(cookieManager))), new io.sentry.util.b(12, c0347f6));
            }
        } else if (obj instanceof WebView) {
            WebView webView = (WebView) obj;
            C0347f c0347f7 = new C0347f(16, obj);
            if (!c0344c.d(webView)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_newInstance", bVar.b(), (g) null).n(d.h(Long.valueOf(c0344c.b(webView))), new B(4, c0347f7));
            }
        } else if (obj instanceof WebSettings) {
            WebSettings webSettings = (WebSettings) obj;
            C0347f c0347f8 = new C0347f(17, obj);
            if (!c0344c.d(webSettings)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.pigeon_newInstance", bVar.b(), (g) null).n(d.h(Long.valueOf(c0344c.b(webSettings))), new B(1, c0347f8));
            }
        } else if (obj instanceof C0357p) {
            if (!c0344c.d((C0357p) obj)) {
                l("JavaScriptChannel", obj, e.a(p095w1.g.e(new C0342a("new-instance-error", "Attempting to create a new Dart instance of JavaScriptChannel, but the class has a nonnull callback method.", ""))));
            }
        } else if (obj instanceof WebViewClient) {
            WebViewClient webViewClient = (WebViewClient) obj;
            C0347f c0347f9 = new C0347f(11, obj);
            if (!c0344c.d(webViewClient)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_newInstance", bVar.b(), (g) null).n(d.h(Long.valueOf(c0344c.b(webViewClient))), new B(5, c0347f9));
            }
        } else if (obj instanceof DownloadListener) {
            if (!c0344c.d((DownloadListener) obj)) {
                l("DownloadListener", obj, e.a(p095w1.g.e(new C0342a("new-instance-error", "Attempting to create a new Dart instance of DownloadListener, but the class has a nonnull callback method.", ""))));
            }
        } else if (obj instanceof K) {
            if (!c0344c.d((K) obj)) {
                l("WebChromeClient", obj, e.a(p095w1.g.e(new C0342a("new-instance-error", "Attempting to create a new Dart instance of WebChromeClient, but the class has a nonnull callback method.", ""))));
            }
        } else if (obj instanceof C0356o) {
            C0356o c0356o = (C0356o) obj;
            C0347f c0347f10 = new C0347f(18, obj);
            if (!c0344c.d(c0356o)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.pigeon_newInstance", bVar.b(), (g) null).n(d.h(Long.valueOf(c0344c.b(c0356o))), new io.sentry.util.b(16, c0347f10));
            }
        } else if (obj instanceof WebStorage) {
            WebStorage webStorage = (WebStorage) obj;
            C0347f c0347f11 = new C0347f(19, obj);
            if (!c0344c.d(webStorage)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.WebStorage.pigeon_newInstance", bVar.b(), (g) null).n(d.h(Long.valueOf(c0344c.b(webStorage))), new B(2, c0347f11));
            }
        } else if (obj instanceof WebChromeClient.FileChooserParams) {
            WebChromeClient.FileChooserParams fileChooserParams = (WebChromeClient.FileChooserParams) obj;
            C0347f c0347f12 = new C0347f(20, obj);
            if (!c0344c.d(fileChooserParams)) {
                long jB2 = c0344c.b(fileChooserParams);
                boolean zIsCaptureEnabled = fileChooserParams.isCaptureEnabled();
                List listAsList = Arrays.asList(fileChooserParams.getAcceptTypes());
                int mode = fileChooserParams.getMode();
                if (mode == 0) {
                    enumC0355n = EnumC0355n.OPEN;
                } else if (mode != 1) {
                    enumC0355n = mode != 3 ? EnumC0355n.UNKNOWN : EnumC0355n.SAVE;
                } else {
                    enumC0355n = EnumC0355n.OPEN_MULTIPLE;
                }
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.FileChooserParams.pigeon_newInstance", bVar.b(), (g) null).n(p100x3.f.q(new Object[]{Long.valueOf(jB2), Boolean.valueOf(zIsCaptureEnabled), listAsList, enumC0355n, fileChooserParams.getFilenameHint()}), new io.sentry.util.b(15, c0347f12));
            }
        } else if (obj instanceof PermissionRequest) {
            PermissionRequest permissionRequest = (PermissionRequest) obj;
            C0347f c0347f13 = new C0347f(21, obj);
            if (!c0344c.d(permissionRequest)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.pigeon_newInstance", bVar.b(), (g) null).n(p100x3.f.q(new Object[]{Long.valueOf(c0344c.b(permissionRequest)), Arrays.asList(permissionRequest.getResources())}), new io.sentry.util.b(20, c0347f13));
            }
        } else if (obj instanceof WebChromeClient.CustomViewCallback) {
            WebChromeClient.CustomViewCallback customViewCallback = (WebChromeClient.CustomViewCallback) obj;
            C0347f c0347f14 = new C0347f(22, obj);
            if (!c0344c.d(customViewCallback)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.pigeon_newInstance", bVar.b(), (g) null).n(d.h(Long.valueOf(c0344c.b(customViewCallback))), new io.sentry.util.b(13, c0347f14));
            }
        } else if (obj instanceof View) {
            View view = (View) obj;
            C0347f c0347f15 = new C0347f(23, obj);
            if (!c0344c.d(view)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.View.pigeon_newInstance", bVar.b(), (g) null).n(d.h(Long.valueOf(c0344c.b(view))), new io.sentry.util.b(27, c0347f15));
            }
        } else if (obj instanceof GeolocationPermissions.Callback) {
            GeolocationPermissions.Callback callback = (GeolocationPermissions.Callback) obj;
            C0347f c0347f16 = new C0347f(24, obj);
            if (!c0344c.d(callback)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.pigeon_newInstance", bVar.b(), (g) null).n(d.h(Long.valueOf(c0344c.b(callback))), new io.sentry.util.b(17, c0347f16));
            }
        } else if (obj instanceof HttpAuthHandler) {
            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj;
            C0347f c0347f17 = new C0347f(1, obj);
            if (!c0344c.d(httpAuthHandler)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.pigeon_newInstance", bVar.b(), (g) null).n(d.h(Long.valueOf(c0344c.b(httpAuthHandler))), new io.sentry.util.b(18, c0347f17));
            }
        } else if (obj instanceof Message) {
            Message message = (Message) obj;
            C0347f c0347f18 = new C0347f(2, obj);
            if (!c0344c.d(message)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.AndroidMessage.pigeon_newInstance", bVar.b(), (g) null).n(d.h(Long.valueOf(c0344c.b(message))), new io.sentry.util.b(8, c0347f18));
            }
        } else if (obj instanceof ClientCertRequest) {
            ClientCertRequest clientCertRequest = (ClientCertRequest) obj;
            C0347f c0347f19 = new C0347f(3, obj);
            if (!c0344c.d(clientCertRequest)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.pigeon_newInstance", bVar.b(), (g) null).n(d.h(Long.valueOf(c0344c.b(clientCertRequest))), new io.sentry.util.b(10, c0347f19));
            }
        } else if (obj instanceof PrivateKey) {
            PrivateKey privateKey = (PrivateKey) obj;
            C0347f c0347f20 = new C0347f(4, obj);
            if (!c0344c.d(privateKey)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.PrivateKey.pigeon_newInstance", bVar.b(), (g) null).n(d.h(Long.valueOf(c0344c.b(privateKey))), new io.sentry.util.b(21, c0347f20));
            }
        } else if (obj instanceof X509Certificate) {
            X509Certificate x509Certificate = (X509Certificate) obj;
            C0347f c0347f21 = new C0347f(5, obj);
            if (!c0344c.d(x509Certificate)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.X509Certificate.pigeon_newInstance", bVar.b(), (g) null).n(d.h(Long.valueOf(c0344c.b(x509Certificate))), new B(8, c0347f21));
            }
        } else if (obj instanceof SslErrorHandler) {
            SslErrorHandler sslErrorHandler = (SslErrorHandler) obj;
            C0347f c0347f22 = new C0347f(6, obj);
            if (!c0344c.d(sslErrorHandler)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.pigeon_newInstance", bVar.b(), (g) null).n(d.h(Long.valueOf(c0344c.b(sslErrorHandler))), new io.sentry.util.b(26, c0347f22));
            }
        } else if (obj instanceof SslError) {
            SslError sslError = (SslError) obj;
            C0347f c0347f23 = new C0347f(7, obj);
            if (!c0344c.d(sslError)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.SslError.pigeon_newInstance", bVar.b(), (g) null).n(p100x3.f.q(new Object[]{Long.valueOf(c0344c.b(sslError)), sslError.getCertificate(), sslError.getUrl()}), new io.sentry.util.b(24, c0347f23));
            }
        } else if (obj instanceof SslCertificate.DName) {
            SslCertificate.DName dName = (SslCertificate.DName) obj;
            C0347f c0347f24 = new C0347f(8, obj);
            if (!c0344c.d(dName)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.pigeon_newInstance", bVar.b(), (g) null).n(d.h(Long.valueOf(c0344c.b(dName))), new io.sentry.util.b(23, c0347f24));
            }
        } else if (obj instanceof SslCertificate) {
            SslCertificate sslCertificate = (SslCertificate) obj;
            C0347f c0347f25 = new C0347f(9, obj);
            if (!c0344c.d(sslCertificate)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.pigeon_newInstance", bVar.b(), (g) null).n(d.h(Long.valueOf(c0344c.b(sslCertificate))), new io.sentry.util.b(22, c0347f25));
            }
        } else if (obj instanceof Certificate) {
            Certificate certificate = (Certificate) obj;
            C0347f c0347f26 = new C0347f(10, obj);
            if (!c0344c.d(certificate)) {
                new B2.b(fVar, "dev.flutter.pigeon.webview_flutter_android.Certificate.pigeon_newInstance", bVar.b(), (g) null).n(d.h(Long.valueOf(c0344c.b(certificate))), new io.sentry.util.b(9, c0347f26));
            }
        }
        if (c0344c.d(obj)) {
            tVar.write(128);
            c0344c.f();
            Long l3 = (Long) c0344c.f8735b.get(new C0343b(obj));
            if (l3 != null) {
                c0344c.d.put(l3, obj);
            }
            k(tVar, l3);
            return;
        }
        throw new IllegalArgumentException("Unsupported value: '" + obj + "' of type '" + obj.getClass().getName() + "'");
    }
}
