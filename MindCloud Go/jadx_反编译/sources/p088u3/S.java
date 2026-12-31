package p088u3;

import L2.j0;
import Q2.b;
import W2.n;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import h3.f;
import io.flutter.plugin.platform.g;
import p066q.a;
import p072r0.Y;

/* JADX INFO: loaded from: classes.dex */
public final class S extends WebView implements g {
    public static final /* synthetic */ int n = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0350i f8724k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WebViewClient f8725l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public I f8726m;

    public S(C0350i c0350i) {
        super((Context) c0350i.f8751a.f1401k);
        this.f8724k = c0350i;
        this.f8725l = new WebViewClient();
        this.f8726m = new I();
        setWebViewClient(this.f8725l);
        setWebChromeClient(this.f8726m);
    }

    @Override // android.webkit.WebView
    public WebChromeClient getWebChromeClient() {
        return this.f8726m;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        n nVar;
        super.onAttachedToWindow();
        this.f8724k.f8751a.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            ViewParent parent = this;
            while (true) {
                if (parent.getParent() == null) {
                    nVar = null;
                    break;
                }
                parent = parent.getParent();
                if (parent instanceof n) {
                    nVar = (n) parent;
                    break;
                }
            }
            if (nVar != null) {
                nVar.setImportantForAutofill(1);
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onScrollChanged(final int i4, final int i5, final int i6, final int i7) {
        super.onScrollChanged(i4, i5, i6, i7);
        this.f8724k.f8751a.f(new Runnable() { // from class: u3.Q
            @Override // java.lang.Runnable
            public final void run() {
                S s4 = this.f8720k;
                C0350i c0350i = s4.f8724k;
                long j4 = i4;
                long j5 = i5;
                long j6 = i6;
                long j7 = i7;
                j0 j0Var = new j0(7);
                c0350i.getClass();
                b bVar = c0350i.f8751a;
                bVar.getClass();
                if (((C0344c) bVar.f1403m).d(s4)) {
                    new B2.b((f) bVar.f1402l, "dev.flutter.pigeon.webview_flutter_android.WebView.onScrollChanged", bVar.b(), (L1.g) null).n(p100x3.f.q(new Object[]{s4, Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6), Long.valueOf(j7)}), new Y(24, j0Var));
                } else {
                    a.h("missing-instance-error", "Callback to `WebView.onScrollChanged` failed because native instance was not in the instance manager.", "");
                }
            }
        });
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        super.setWebChromeClient(webChromeClient);
        if (!(webChromeClient instanceof I)) {
            throw new AssertionError("Client must be a SecureWebChromeClient.");
        }
        I i4 = (I) webChromeClient;
        this.f8726m = i4;
        i4.f8698a = this.f8725l;
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        this.f8725l = webViewClient;
        this.f8726m.f8698a = webViewClient;
    }

    @Override // io.flutter.plugin.platform.g
    public final void a() {
    }

    @Override // io.flutter.plugin.platform.g
    public View getView() {
        return this;
    }
}
