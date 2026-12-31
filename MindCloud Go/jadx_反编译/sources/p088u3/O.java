package p088u3;

import K3.i;
import L1.g;
import L2.C0057h;
import android.app.Activity;
import android.content.Context;
import h3.f;
import h3.l;
import p018d3.b;
import p022e3.a;
import p042k.W0;
import p053n0.K;
import p054n1.k;
import p072r0.Y;
import u1.n;

/* JADX INFO: loaded from: classes.dex */
public class O implements b, a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p018d3.a f8716k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Q2.b f8717l;

    @Override // p022e3.a
    public final void onAttachedToActivity(p022e3.b bVar) {
        Q2.b bVar2 = this.f8717l;
        if (bVar2 != null) {
            bVar2.f1401k = (Activity) ((W0) bVar).f7003k;
        }
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        this.f8716k = aVar;
        f fVar = aVar.f5011b;
        Context context = aVar.f5010a;
        C0356o c0356o = new C0356o(context.getAssets(), aVar.f5013e);
        i.e(fVar, "binaryMessenger");
        Q2.b bVar = new Q2.b();
        bVar.f1402l = fVar;
        bVar.f1403m = new C0344c(new n(new C0346e(fVar)));
        bVar.f1401k = context;
        bVar.f1404o = c0356o;
        this.f8717l = bVar;
        aVar.d.c("plugins.flutter.io/webview", new C0057h((C0344c) bVar.f1403m));
        Q2.b bVar2 = this.f8717l;
        bVar2.getClass();
        p097w3.f fVar2 = C0346e.f8745b;
        f fVar3 = (f) bVar2.f1402l;
        k2.a.J(fVar3, (C0344c) bVar2.f1403m);
        d4.a.O(fVar3, new C0350i(bVar2, 1));
        d4.a.Q(fVar3, new C0350i(bVar2, 14));
        p000a.a.c0(fVar3, new C0350i(bVar2, 11));
        new B2.b(fVar3, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.pigeon_defaultConstructor", bVar2.b(), (g) null).o(new io.sentry.util.b(19, new C0350i(bVar2, 5)));
        C0350i c0350i = new C0350i(bVar2, 13);
        l lVarB = bVar2.b();
        new B2.b(fVar3, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_defaultConstructor", lVarB, (g) null).o(new B(6, c0350i));
        new B2.b(fVar3, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.setSynchronousReturnValueForShouldOverrideUrlLoading", lVarB, (g) null).o(new E(9, c0350i));
        new B2.b(fVar3, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.pigeon_defaultConstructor", bVar2.b(), (g) null).o(new io.sentry.util.b(14, new C0350i(bVar2, 2)));
        V.i.H(fVar3, new C0350i(bVar2, 10));
        k2.a.K(fVar3, new C0350i(bVar2, 3));
        C0350i c0350i2 = new C0350i(bVar2, 12);
        l lVarB2 = bVar2.b();
        new B2.b(fVar3, "dev.flutter.pigeon.webview_flutter_android.WebStorage.instance", lVarB2, (g) null).o(new B(3, c0350i2));
        new B2.b(fVar3, "dev.flutter.pigeon.webview_flutter_android.WebStorage.deleteAllData", lVarB2, (g) null).o(new Y(23, c0350i2));
        K k4 = new K();
        l lVarB3 = bVar2.b();
        new B2.b(fVar3, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.grant", lVarB3, (g) null).o(new Y(10, k4));
        new B2.b(fVar3, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.deny", lVarB3, (g) null).o(new Y(11, k4));
        new B2.b(fVar3, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.onCustomViewHidden", bVar2.b(), (g) null).o(new Y(6, new K()));
        k2.a.L(fVar3, new C0350i(bVar2, 9));
        new B2.b(fVar3, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.invoke", bVar2.b(), (g) null).o(new Y(8, new K()));
        V.i.G(fVar3, new C0350i(bVar2, 4));
        new B2.b(fVar3, "dev.flutter.pigeon.webview_flutter_android.AndroidMessage.sendToTarget", bVar2.b(), (g) null).o(new Y(4, new k()));
        p000a.a.a0(fVar3, new C0350i(bVar2, 0));
        k kVar = new k();
        l lVarB4 = bVar2.b();
        new B2.b(fVar3, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.cancel", lVarB4, (g) null).o(new Y(13, kVar));
        new B2.b(fVar3, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.proceed", lVarB4, (g) null).o(new Y(14, kVar));
        C0350i c0350i3 = new C0350i(bVar2, 8);
        l lVarB5 = bVar2.b();
        new B2.b(fVar3, "dev.flutter.pigeon.webview_flutter_android.SslError.getPrimaryError", lVarB5, (g) null).o(new Y(12, c0350i3));
        new B2.b(fVar3, "dev.flutter.pigeon.webview_flutter_android.SslError.hasError", lVarB5, (g) null).o(new io.sentry.util.b(25, c0350i3));
        d4.a.P(fVar3, new C0350i(bVar2, 6));
        p000a.a.b0(fVar3, new C0350i(bVar2, 7));
        new B2.b(fVar3, "dev.flutter.pigeon.webview_flutter_android.Certificate.getEncoded", bVar2.b(), (g) null).o(new Y(5, new K()));
        new B2.b(fVar3, "dev.flutter.pigeon.webview_flutter_android.WebSettingsCompat.setPaymentRequestEnabled", bVar2.b(), (g) null).o(new Y(22, new k()));
        new B2.b(fVar3, "dev.flutter.pigeon.webview_flutter_android.WebViewFeature.isFeatureSupported", bVar2.b(), (g) null).o(new E(10, new K()));
    }

    @Override // p022e3.a
    public final void onDetachedFromActivity() {
        this.f8717l.f1401k = this.f8716k.f5010a;
    }

    @Override // p022e3.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f8717l.f1401k = this.f8716k.f5010a;
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        Q2.b bVar = this.f8717l;
        if (bVar != null) {
            p097w3.f fVar = C0346e.f8745b;
            f fVar2 = (f) bVar.f1402l;
            k2.a.J(fVar2, null);
            d4.a.O(fVar2, null);
            d4.a.Q(fVar2, null);
            p000a.a.c0(fVar2, null);
            new B2.b(fVar2, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.pigeon_defaultConstructor", new defpackage.f(3), (g) null).o(null);
            defpackage.f fVar3 = new defpackage.f(3);
            new B2.b(fVar2, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_defaultConstructor", fVar3, (g) null).o(null);
            new B2.b(fVar2, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.setSynchronousReturnValueForShouldOverrideUrlLoading", fVar3, (g) null).o(null);
            new B2.b(fVar2, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.pigeon_defaultConstructor", new defpackage.f(3), (g) null).o(null);
            V.i.H(fVar2, null);
            k2.a.K(fVar2, null);
            defpackage.f fVar4 = new defpackage.f(3);
            new B2.b(fVar2, "dev.flutter.pigeon.webview_flutter_android.WebStorage.instance", fVar4, (g) null).o(null);
            new B2.b(fVar2, "dev.flutter.pigeon.webview_flutter_android.WebStorage.deleteAllData", fVar4, (g) null).o(null);
            defpackage.f fVar5 = new defpackage.f(3);
            new B2.b(fVar2, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.grant", fVar5, (g) null).o(null);
            new B2.b(fVar2, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.deny", fVar5, (g) null).o(null);
            new B2.b(fVar2, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.onCustomViewHidden", new defpackage.f(3), (g) null).o(null);
            k2.a.L(fVar2, null);
            new B2.b(fVar2, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.invoke", new defpackage.f(3), (g) null).o(null);
            V.i.G(fVar2, null);
            new B2.b(fVar2, "dev.flutter.pigeon.webview_flutter_android.AndroidMessage.sendToTarget", new defpackage.f(3), (g) null).o(null);
            p000a.a.a0(fVar2, null);
            defpackage.f fVar6 = new defpackage.f(3);
            new B2.b(fVar2, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.cancel", fVar6, (g) null).o(null);
            new B2.b(fVar2, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.proceed", fVar6, (g) null).o(null);
            defpackage.f fVar7 = new defpackage.f(3);
            new B2.b(fVar2, "dev.flutter.pigeon.webview_flutter_android.SslError.getPrimaryError", fVar7, (g) null).o(null);
            new B2.b(fVar2, "dev.flutter.pigeon.webview_flutter_android.SslError.hasError", fVar7, (g) null).o(null);
            d4.a.P(fVar2, null);
            p000a.a.b0(fVar2, null);
            new B2.b(fVar2, "dev.flutter.pigeon.webview_flutter_android.Certificate.getEncoded", new defpackage.f(3), (g) null).o(null);
            new B2.b(fVar2, "dev.flutter.pigeon.webview_flutter_android.WebSettingsCompat.setPaymentRequestEnabled", new defpackage.f(3), (g) null).o(null);
            new B2.b(fVar2, "dev.flutter.pigeon.webview_flutter_android.WebViewFeature.isFeatureSupported", new defpackage.f(3), (g) null).o(null);
            C0344c c0344c = (C0344c) this.f8717l.f1403m;
            c0344c.g.removeCallbacks(c0344c.f8739h);
            c0344c.f8741j = true;
            this.f8717l = null;
        }
    }

    @Override // p022e3.a
    public final void onReattachedToActivityForConfigChanges(p022e3.b bVar) {
        this.f8717l.f1401k = (Activity) ((W0) bVar).f7003k;
    }
}
