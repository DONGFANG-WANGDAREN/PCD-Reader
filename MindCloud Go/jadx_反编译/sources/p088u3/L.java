package p088u3;

import K3.i;
import L1.g;
import L2.j0;
import Q2.b;
import android.webkit.WebView;
import h3.f;
import p066q.a;
import p072r0.Y;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8707k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ N f8708l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ WebView f8709m;
    public final /* synthetic */ String n;

    public /* synthetic */ L(N n, WebView webView, String str, int i4) {
        this.f8707k = i4;
        this.f8708l = n;
        this.f8709m = webView;
        this.n = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8707k) {
            case 0:
                N n = this.f8708l;
                C0350i c0350i = n.f8714a;
                j0 j0Var = new j0(6);
                c0350i.getClass();
                WebView webView = this.f8709m;
                i.e(webView, "webViewArg");
                String str = this.n;
                i.e(str, "urlArg");
                b bVar = c0350i.f8751a;
                bVar.getClass();
                if (!((C0344c) bVar.f1403m).d(n)) {
                    a.h("missing-instance-error", "Callback to `WebViewClient.onPageStarted` failed because native instance was not in the instance manager.", "");
                } else {
                    new B2.b((f) bVar.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageStarted", bVar.b(), (g) null).n(p100x3.f.q(new Object[]{n, webView, str}), new Y(28, j0Var));
                }
                break;
            case 1:
                N n4 = this.f8708l;
                C0350i c0350i2 = n4.f8714a;
                j0 j0Var2 = new j0(6);
                c0350i2.getClass();
                WebView webView2 = this.f8709m;
                i.e(webView2, "viewArg");
                String str2 = this.n;
                i.e(str2, "urlArg");
                b bVar2 = c0350i2.f8751a;
                bVar2.getClass();
                if (!((C0344c) bVar2.f1403m).d(n4)) {
                    a.h("missing-instance-error", "Callback to `WebViewClient.onLoadResource` failed because native instance was not in the instance manager.", "");
                } else {
                    new B2.b((f) bVar2.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onLoadResource", bVar2.b(), (g) null).n(p100x3.f.q(new Object[]{n4, webView2, str2}), new Y(26, j0Var2));
                }
                break;
            case 2:
                N n5 = this.f8708l;
                C0350i c0350i3 = n5.f8714a;
                j0 j0Var3 = new j0(6);
                c0350i3.getClass();
                WebView webView3 = this.f8709m;
                i.e(webView3, "webViewArg");
                String str3 = this.n;
                i.e(str3, "urlArg");
                b bVar3 = c0350i3.f8751a;
                bVar3.getClass();
                if (!((C0344c) bVar3.f1403m).d(n5)) {
                    a.h("missing-instance-error", "Callback to `WebViewClient.onPageFinished` failed because native instance was not in the instance manager.", "");
                } else {
                    new B2.b((f) bVar3.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageFinished", bVar3.b(), (g) null).n(p100x3.f.q(new Object[]{n5, webView3, str3}), new E(3, j0Var3));
                }
                break;
            default:
                N n6 = this.f8708l;
                C0350i c0350i4 = n6.f8714a;
                j0 j0Var4 = new j0(6);
                c0350i4.getClass();
                WebView webView4 = this.f8709m;
                i.e(webView4, "viewArg");
                String str4 = this.n;
                i.e(str4, "urlArg");
                b bVar4 = c0350i4.f8751a;
                bVar4.getClass();
                if (!((C0344c) bVar4.f1403m).d(n6)) {
                    a.h("missing-instance-error", "Callback to `WebViewClient.onPageCommitVisible` failed because native instance was not in the instance manager.", "");
                } else {
                    new B2.b((f) bVar4.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageCommitVisible", bVar4.b(), (g) null).n(p100x3.f.q(new Object[]{n6, webView4, str4}), new E(1, j0Var4));
                }
                break;
        }
    }
}
