package io.sentry.android.core;

import L2.j0;
import android.view.View;
import android.webkit.HttpAuthHandler;
import android.webkit.WebView;
import io.sentry.ILogger;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import p072r0.Y;
import p088u3.C0344c;
import p088u3.C0350i;
import p088u3.E;
import p088u3.N;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6628k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6629l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f6630m;
    public final /* synthetic */ Object n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f6631o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f6632p;

    public /* synthetic */ z(Object obj, View view, Object obj2, Object obj3, Object obj4, int i4) {
        this.f6628k = i4;
        this.f6629l = obj;
        this.f6630m = view;
        this.n = obj2;
        this.f6631o = obj3;
        this.f6632p = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6628k) {
            case 0:
                ViewHierarchyEventProcessor.lambda$snapshotViewHierarchy$0((AtomicReference) this.f6629l, this.f6630m, (List) this.n, (CountDownLatch) this.f6631o, (ILogger) this.f6632p);
                break;
            case 1:
                N n = (N) this.f6629l;
                WebView webView = (WebView) this.f6630m;
                String str = (String) this.n;
                String str2 = (String) this.f6631o;
                String str3 = (String) this.f6632p;
                C0350i c0350i = n.f8714a;
                j0 j0Var = new j0(6);
                c0350i.getClass();
                K3.i.e(webView, "viewArg");
                K3.i.e(str, "realmArg");
                K3.i.e(str3, "argsArg");
                Q2.b bVar = c0350i.f8751a;
                bVar.getClass();
                if (!((C0344c) bVar.f1403m).d(n)) {
                    p066q.a.h("missing-instance-error", "Callback to `WebViewClient.onReceivedLoginRequest` failed because native instance was not in the instance manager.", "");
                } else {
                    new B2.b((h3.f) bVar.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedLoginRequest", bVar.b(), (L1.g) null).n(p100x3.f.q(new Object[]{n, webView, str, str2, str3}), new Y(27, j0Var));
                }
                break;
            default:
                N n4 = (N) this.f6629l;
                WebView webView2 = (WebView) this.f6630m;
                HttpAuthHandler httpAuthHandler = (HttpAuthHandler) this.n;
                String str4 = (String) this.f6631o;
                String str5 = (String) this.f6632p;
                C0350i c0350i2 = n4.f8714a;
                j0 j0Var2 = new j0(6);
                c0350i2.getClass();
                K3.i.e(webView2, "webViewArg");
                K3.i.e(httpAuthHandler, "handlerArg");
                K3.i.e(str4, "hostArg");
                K3.i.e(str5, "realmArg");
                Q2.b bVar2 = c0350i2.f8751a;
                bVar2.getClass();
                if (!((C0344c) bVar2.f1403m).d(n4)) {
                    p066q.a.h("missing-instance-error", "Callback to `WebViewClient.onReceivedHttpAuthRequest` failed because native instance was not in the instance manager.", "");
                } else {
                    new B2.b((h3.f) bVar2.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpAuthRequest", bVar2.b(), (L1.g) null).n(p100x3.f.q(new Object[]{n4, webView2, httpAuthHandler, str4, str5}), new E(4, j0Var2));
                }
                break;
        }
    }
}
