package p088u3;

import K3.i;
import L1.g;
import L2.j0;
import Q2.b;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import h3.f;
import java.util.Objects;
import p066q.a;
import p072r0.Y;
import p092v3.d;
import p097w3.e;

/* JADX INFO: loaded from: classes.dex */
public final class K extends I {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f8702h = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0350i f8703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8704c = false;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8705e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8706f = false;
    public boolean g = false;

    public K(C0350i c0350i) {
        this.f8703b = c0350i;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        j0 j0Var = new j0(5);
        C0350i c0350i = this.f8703b;
        c0350i.getClass();
        i.e(consoleMessage, "messageArg");
        b bVar = c0350i.f8751a;
        bVar.getClass();
        if (((C0344c) bVar.f1403m).d(this)) {
            new B2.b((f) bVar.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onConsoleMessage", bVar.b(), (g) null).n(p100x3.f.q(new Object[]{this, consoleMessage}), new Y(19, j0Var));
        } else {
            a.h("missing-instance-error", "Callback to `WebChromeClient.onConsoleMessage` failed because native instance was not in the instance manager.", "");
        }
        return this.d;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        j0 j0Var = new j0(5);
        C0350i c0350i = this.f8703b;
        c0350i.getClass();
        b bVar = c0350i.f8751a;
        bVar.getClass();
        if (((C0344c) bVar.f1403m).d(this)) {
            new B2.b((f) bVar.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsHidePrompt", bVar.b(), (g) null).n(d.h(this), new Y(21, j0Var));
        } else {
            a.h("missing-instance-error", "Callback to `WebChromeClient.onGeolocationPermissionsHidePrompt` failed because native instance was not in the instance manager.", "");
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        j0 j0Var = new j0(5);
        C0350i c0350i = this.f8703b;
        c0350i.getClass();
        i.e(str, "originArg");
        i.e(callback, "callbackArg");
        b bVar = c0350i.f8751a;
        bVar.getClass();
        if (((C0344c) bVar.f1403m).d(this)) {
            new B2.b((f) bVar.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsShowPrompt", bVar.b(), (g) null).n(p100x3.f.q(new Object[]{this, str, callback}), new Y(20, j0Var));
        } else {
            a.h("missing-instance-error", "Callback to `WebChromeClient.onGeolocationPermissionsShowPrompt` failed because native instance was not in the instance manager.", "");
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        j0 j0Var = new j0(5);
        C0350i c0350i = this.f8703b;
        c0350i.getClass();
        b bVar = c0350i.f8751a;
        bVar.getClass();
        if (((C0344c) bVar.f1403m).d(this)) {
            new B2.b((f) bVar.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onHideCustomView", bVar.b(), (g) null).n(d.h(this), new Y(15, j0Var));
        } else {
            a.h("missing-instance-error", "Callback to `WebChromeClient.onHideCustomView` failed because native instance was not in the instance manager.", "");
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        if (!this.f8705e) {
            return false;
        }
        J j4 = new J(this, jsResult, 1);
        B2.d dVar = new B2.d(4, j4);
        C0350i c0350i = this.f8703b;
        c0350i.getClass();
        i.e(webView, "webViewArg");
        i.e(str, "urlArg");
        i.e(str2, "messageArg");
        b bVar = c0350i.f8751a;
        bVar.getClass();
        if (((C0344c) bVar.f1403m).d(this)) {
            new B2.b((f) bVar.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsAlert", bVar.b(), (g) null).n(p100x3.f.q(new Object[]{this, webView, str, str2}), new z(dVar, 1));
            return true;
        }
        Throwable thA = e.a(p095w1.g.e(new C0342a("missing-instance-error", "Callback to `WebChromeClient.onJsAlert` failed because native instance was not in the instance manager.", "")));
        b bVar2 = j4.f8700l.f8703b.f8751a;
        Objects.requireNonNull(thA);
        bVar2.getClass();
        b.e(thA);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        if (!this.f8706f) {
            return false;
        }
        J j4 = new J(this, jsResult, 0);
        B2.d dVar = new B2.d(4, j4);
        C0350i c0350i = this.f8703b;
        c0350i.getClass();
        i.e(webView, "webViewArg");
        i.e(str, "urlArg");
        i.e(str2, "messageArg");
        b bVar = c0350i.f8751a;
        bVar.getClass();
        if (((C0344c) bVar.f1403m).d(this)) {
            new B2.b((f) bVar.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsConfirm", bVar.b(), (g) null).n(p100x3.f.q(new Object[]{this, webView, str, str2}), new z(dVar, 3));
            return true;
        }
        Throwable thA = e.a(p095w1.g.e(new C0342a("missing-instance-error", "Callback to `WebChromeClient.onJsConfirm` failed because native instance was not in the instance manager.", "")));
        b bVar2 = j4.f8700l.f8703b.f8751a;
        Objects.requireNonNull(thA);
        bVar2.getClass();
        b.e(thA);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (!this.g) {
            return false;
        }
        S2.a aVar = new S2.a(2, this, jsPromptResult);
        B2.d dVar = new B2.d(4, aVar);
        C0350i c0350i = this.f8703b;
        c0350i.getClass();
        i.e(webView, "webViewArg");
        i.e(str, "urlArg");
        i.e(str2, "messageArg");
        i.e(str3, "defaultValueArg");
        b bVar = c0350i.f8751a;
        bVar.getClass();
        if (((C0344c) bVar.f1403m).d(this)) {
            new B2.b((f) bVar.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsPrompt", bVar.b(), (g) null).n(p100x3.f.q(new Object[]{this, webView, str, str2, str3}), new z(dVar, 0));
            return true;
        }
        Throwable thA = e.a(p095w1.g.e(new C0342a("missing-instance-error", "Callback to `WebChromeClient.onJsPrompt` failed because native instance was not in the instance manager.", "")));
        b bVar2 = ((K) aVar.f1803l).f8703b.f8751a;
        Objects.requireNonNull(thA);
        bVar2.getClass();
        b.e(thA);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        j0 j0Var = new j0(5);
        C0350i c0350i = this.f8703b;
        c0350i.getClass();
        i.e(permissionRequest, "requestArg");
        b bVar = c0350i.f8751a;
        bVar.getClass();
        if (((C0344c) bVar.f1403m).d(this)) {
            new B2.b((f) bVar.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onPermissionRequest", bVar.b(), (g) null).n(p100x3.f.q(new Object[]{this, permissionRequest}), new Y(17, j0Var));
        } else {
            a.h("missing-instance-error", "Callback to `WebChromeClient.onPermissionRequest` failed because native instance was not in the instance manager.", "");
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i4) {
        long j4 = i4;
        j0 j0Var = new j0(5);
        C0350i c0350i = this.f8703b;
        c0350i.getClass();
        i.e(webView, "webViewArg");
        b bVar = c0350i.f8751a;
        bVar.getClass();
        if (((C0344c) bVar.f1403m).d(this)) {
            new B2.b((f) bVar.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onProgressChanged", bVar.b(), (g) null).n(p100x3.f.q(new Object[]{this, webView, Long.valueOf(j4)}), new Y(16, j0Var));
        } else {
            a.h("missing-instance-error", "Callback to `WebChromeClient.onProgressChanged` failed because native instance was not in the instance manager.", "");
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        j0 j0Var = new j0(5);
        C0350i c0350i = this.f8703b;
        c0350i.getClass();
        i.e(view, "viewArg");
        i.e(customViewCallback, "callbackArg");
        b bVar = c0350i.f8751a;
        bVar.getClass();
        if (((C0344c) bVar.f1403m).d(this)) {
            new B2.b((f) bVar.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowCustomView", bVar.b(), (g) null).n(p100x3.f.q(new Object[]{this, view, customViewCallback}), new Y(18, j0Var));
        } else {
            a.h("missing-instance-error", "Callback to `WebChromeClient.onShowCustomView` failed because native instance was not in the instance manager.", "");
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        boolean z4 = this.f8704c;
        S2.b bVar = new S2.b(this, z4, valueCallback);
        B2.d dVar = new B2.d(4, bVar);
        C0350i c0350i = this.f8703b;
        c0350i.getClass();
        i.e(webView, "webViewArg");
        i.e(fileChooserParams, "paramsArg");
        b bVar2 = c0350i.f8751a;
        bVar2.getClass();
        if (((C0344c) bVar2.f1403m).d(this)) {
            new B2.b((f) bVar2.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowFileChooser", bVar2.b(), (g) null).n(p100x3.f.q(new Object[]{this, webView, fileChooserParams}), new z(dVar, 2));
            return z4;
        }
        bVar.invoke(new F(p095w1.g.e(new C0342a("missing-instance-error", "Callback to `WebChromeClient.onShowFileChooser` failed because native instance was not in the instance manager.", ""))));
        return z4;
    }
}
